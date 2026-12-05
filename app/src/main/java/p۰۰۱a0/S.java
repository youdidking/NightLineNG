package p۰۰۱a0;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f۶۹۴۳b = K.i(0.5f, 0.5f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f۶۹۴۴c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۶۹۴۵a;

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
        return "TransformOrigin(packedValue=" + j3 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof S) {
            return this.f۶۹۴۵a == ((S) obj).f۶۹۴۵a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۶۹۴۵a);
    }

    public final String toString() {
        return d(this.f۶۹۴۵a);
    }
}
