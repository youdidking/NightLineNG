package go;

import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class SeqLib {
    private SeqLib() {
    }

    public static String currentProcessName() {
        try {
            byte[] bArr = new byte[256];
            FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
            try {
                int i3 = fileInputStream.read(bArr);
                fileInputStream.close();
                if (i3 <= 0) {
                    return null;
                }
                int i4 = 0;
                while (i4 < i3 && bArr[i4] != 0) {
                    i4++;
                }
                return new String(bArr, 0, i4, "UTF-8");
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | RuntimeException unused) {
            return null;
        }
    }

    public static String libraryForProcessName(String str) {
        return (str == null || !str.endsWith(":singbox")) ? "gojni" : "box";
    }
}
