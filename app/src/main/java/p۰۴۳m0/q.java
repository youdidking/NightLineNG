package p۰۴۳m0;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۹۲۵۰a;

    public static final boolean a(long j3, long j4) {
        return j3 == j4;
    }

    public static String b(long j3) {
        return "PointerId(value=" + j3 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f۹۲۵۰a == ((q) obj).f۹۲۵۰a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۹۲۵۰a);
    }

    public final String toString() {
        return b(this.f۹۲۵۰a);
    }
}
