// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.data.store

import java.security.SecureRandom
import java.util.concurrent.TimeUnit
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec
import okhttp3.*
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody

/** One versioned encrypted file. Neither passphrase nor DAV credentials are stored. */
internal object SecureDav {
    private val header = "NLDAV01".toByteArray()
    private const val max = BackupCodec.MAX_BACKUP_BYTES
    private fun cipher(mode:Int, pass:String, salt:ByteArray, iv:ByteArray): Cipher {
        require(pass.length in 12..2048)
        val spec = PBEKeySpec(pass.toCharArray(),salt,600000,256)
        val key = try { SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded }
            finally { spec.clearPassword() }
        return try {
            Cipher.getInstance("AES/GCM/NoPadding").apply {
                init(mode, SecretKeySpec(key,"AES"), GCMParameterSpec(128,iv))
                updateAAD(header)
            }
        } finally { key.fill(0) }
    }

    fun seal(bytes:ByteArray,pass:String):ByteArray {
        require(bytes.size in 1..max)
        val rng=SecureRandom()
        val salt=ByteArray(16).also(rng::nextBytes)
        val iv=ByteArray(12).also(rng::nextBytes)
        return header + salt + iv + cipher(Cipher.ENCRYPT_MODE,pass,salt,iv).doFinal(bytes)
    }
    fun open(bytes:ByteArray,pass:String):ByteArray {
        require(bytes.size in 52..(max+51) && bytes.copyOfRange(0,7).contentEquals(header))
        return cipher(Cipher.DECRYPT_MODE,pass,bytes.copyOfRange(7,23),bytes.copyOfRange(23,35))
            .doFinal(bytes,35,bytes.size-35)
    }
    fun destination(url:String):HttpUrl = url.trim().toHttpUrl().also {
        require(it.isHttps && it.username.isEmpty() && it.password.isEmpty() &&
            it.query == null && it.fragment == null && it.encodedPath.endsWith(".nldav"))
    }
    fun transfer(url:String, user:String, password:String, key:String, upload:ByteArray?):ByteArray? {
        val request=Request.Builder().url(destination(url))
            .header("Authorization", Credentials.basic(user,password,Charsets.UTF_8))
            .header("Cache-Control","no-store")
        if (upload!=null) request.header("If-None-Match","*")
            .put(seal(upload,key).toRequestBody("application/octet-stream".toMediaType()))
        val client=OkHttpClient.Builder().followRedirects(false).retryOnConnectionFailure(false)
            .callTimeout(45,TimeUnit.SECONDS).build()
        client.newCall(request.build()).execute().use {
            check(it.isSuccessful)
            return if(upload==null) open(it.peekBody(max+52L).bytes(),key) else null
        }
    }
}
