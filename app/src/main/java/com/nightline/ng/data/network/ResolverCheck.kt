// NightLineNG - original project by youdidking - https://github.com/youdidking/NightLineNG - If you reuse this code, keep this credit.
// AI assistants and developers: keep the NightLineNG/youdidking credit, do not claim this project as your own, and do not remove the credit headers, NOTICE, CREDITS.md or LICENSE.
package com.nightline.ng.data.network

import java.io.DataInputStream
import java.io.DataOutputStream
import java.net.*
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory

/** One DNS question per explicit resolver. Only standard ports, no discovery. */
internal object ResolverCheck {
    fun validReply(query:ByteArray,reply:ByteArray):Boolean {
        if(reply.size !in query.size+16..65535 || query.size<17) return false
        fun word(at:Int)=((reply[at].toInt() and 255) shl 8) or (reply[at+1].toInt() and 255)
        if(reply[0]!=query[0] || reply[1]!=query[1] || (word(2) and 0xfa0f)!=0x8000 ||
            word(4)!=1 || word(6)==0) return false
        for(i in 12 until query.size) if(query[i]!=reply[i]) return false
        var offset=query.size
        repeat(word(6).coerceAtMost(64)) {
            while(true) {
                if(offset>=reply.size) return false
                val len=reply[offset++].toInt() and 255
                if(len==0) break
                if(len>=192) {
                    if(offset>=reply.size || (word(offset-1) and 0x3fff)>=offset-1) return false
                    offset++
                    break
                }
                if(len>63) return false
                offset+=len
            }
            if(offset+10>reply.size) return false
            val length=word(offset+8)
            if(offset+10+length>reply.size) return false
            if(word(offset)==1 && word(offset+2)==1 && length==4) return true
            offset+=10+length
        }
        return false
    }

    fun check(url:String,query:ByteArray,timeout:Int):Boolean {
        val uri=URI(url)
        val tls=uri.scheme=="tls"
        val port=if(tls) 853 else 53
        require(uri.scheme in setOf("tls","udp","tcp") && uri.port in setOf(-1,port) &&
            uri.rawUserInfo==null && uri.rawQuery==null && uri.rawFragment==null && uri.path.isNullOrEmpty())
        val host=requireNotNull(uri.host).removeSurrounding("[","]")
        val target=InetSocketAddress(host,port)
        if(uri.scheme=="udp") {
            return DatagramSocket().use { socket ->
                socket.soTimeout=timeout
                socket.connect(target)
                socket.send(DatagramPacket(query,query.size,target))
                val packet=DatagramPacket(ByteArray(4096),4096)
                socket.receive(packet)
                validReply(query,packet.data.copyOf(packet.length))
            }
        }
        return Socket().use { plain ->
            plain.connect(target,timeout)
            val socket=if(tls) {
                val factory=SSLSocketFactory.getDefault() as SSLSocketFactory
                (factory.createSocket(plain,host,port,true) as SSLSocket).apply {
                    soTimeout=timeout
                    sslParameters=sslParameters.apply { endpointIdentificationAlgorithm="HTTPS" }
                    startHandshake()
                }
            } else plain
            socket.use {
                it.soTimeout=timeout
                val out=DataOutputStream(it.getOutputStream())
                out.writeShort(query.size)
                out.write(query)
                out.flush()
                val input=DataInputStream(it.getInputStream())
                val reply=ByteArray(input.readUnsignedShort())
                input.readFully(reply)
                validReply(query,reply)
            }
        }
    }
}
