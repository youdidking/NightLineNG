package Z;

import X.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f۶۷۸۸a = k.b(0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f۶۷۸۹b = 0;

    public static final boolean a(long j3, long j4) {
        return j3 == j4;
    }

    public static final float b(long j3) {
        return Float.intBitsToFloat((int) (j3 >> 32));
    }

    public static final float c(long j3) {
        return Float.intBitsToFloat((int) (j3 & 4294967295L));
    }

    public static String d(long j3) {
        StringBuilder sb;
        float fC;
        if (b(j3) == c(j3)) {
            sb = new StringBuilder("CornerRadius.circular(");
            fC = b(j3);
        } else {
            sb = new StringBuilder("CornerRadius.elliptical(");
            sb.append(Y0.d.U(b(j3)));
            sb.append(", ");
            fC = c(j3);
        }
        sb.append(Y0.d.U(fC));
        sb.append(')');
        return sb.toString();
    }
}
