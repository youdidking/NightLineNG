package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۴۸۴w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f۷۴۱۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f۷۴۱۵b;

    static {
        Charset.forName("US-ASCII");
        f۷۴۱۴a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f۷۴۱۵b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C۰۴۷۰h(bArr, 0, 0, false).h(0);
        } catch (C۰۴۸۶y e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j3) {
        return (int) (j3 ^ (j3 >>> 32));
    }
}
