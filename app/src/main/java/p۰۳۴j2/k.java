package p۰۳۴j2;

import Y0.d;
import Z1.m;
import androidx.datastore.preferences.protobuf.C۰۴۷۲j;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import p۰۴۵m2.j;
import p۰۷۱u2.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends X.k {
    public static void Q(File file, File file2) throws IllegalAccessException, IOException, InvocationTargetException {
        if (!file.exists()) {
            throw new b(file, null, "The source file doesn't exist.");
        }
        if (file2.exists() && !file2.delete()) {
            throw new b(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new C۰۴۷۲j(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                d.p(fileInputStream, fileOutputStream, 8192);
                X.d.q(fileOutputStream, null);
                X.d.q(fileInputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                X.d.q(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static void R(File file) {
        j.f(file, "<this>");
        j jVar = j.f۸۶۹۱h;
        g gVar = new g(new i(file));
        while (true) {
            boolean z3 = true;
            while (gVar.hasNext()) {
                File file2 = (File) gVar.next();
                if (file2.delete() || !file2.exists()) {
                    if (z3) {
                    }
                }
                z3 = false;
            }
            return;
        }
    }

    public static byte[] S(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i3 = (int) length;
            byte[] bArrCopyOf = new byte[i3];
            int i4 = i3;
            int i5 = 0;
            while (i4 > 0) {
                int i6 = fileInputStream.read(bArrCopyOf, i5, i4);
                if (i6 < 0) {
                    break;
                }
                i4 -= i6;
                i5 += i6;
            }
            if (i4 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                j.e(bArrCopyOf, "copyOf(...)");
            } else {
                int i7 = fileInputStream.read();
                if (i7 != -1) {
                    a aVar = new a(8193);
                    aVar.write(i7);
                    d.p(fileInputStream, aVar, 8192);
                    int size = aVar.size() + i3;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrA = aVar.a();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    j.e(bArrCopyOf, "copyOf(...)");
                    m.X(i3, 0, aVar.size(), bArrA, bArrCopyOf);
                }
            }
            X.d.q(fileInputStream, null);
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                X.d.q(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static String T(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        Charset charset = a.f۱۱۶۰۰a;
        j.f(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strK = d.K(inputStreamReader);
            X.d.q(inputStreamReader, null);
            return strK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                X.d.q(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static void U(File file, String str) {
        Charset charset = a.f۱۱۶۰۰a;
        j.f(str, "text");
        j.f(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            V(fileOutputStream, str, charset);
            X.d.q(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                X.d.q(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void V(FileOutputStream fileOutputStream, String str, Charset charset) throws IOException {
        j.f(str, "text");
        j.f(charset, "charset");
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            j.e(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        j.c(charsetEncoderOnUnmappableCharacter);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192 * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        j.e(byteBufferAllocate, "allocate(...)");
        int i3 = 0;
        int i4 = 0;
        while (i3 < str.length()) {
            int iMin = Math.min(8192 - i4, str.length() - i3);
            int i5 = i3 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            j.e(cArrArray, "array(...)");
            str.getChars(i3, i5, cArrArray, i4);
            charBufferAllocate.limit(iMin + i4);
            i4 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i5 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.".toString());
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i4 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i3 = i5;
        }
    }
}
