package N0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۴۵۹۸a;

    public static String a(long j3) {
        if (j3 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) e.b(Float.intBitsToFloat((int) (j3 >> 32)))) + ", " + ((Object) e.b(Float.intBitsToFloat((int) (j3 & 4294967295L)))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f۴۵۹۸a == ((f) obj).f۴۵۹۸a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۴۵۹۸a);
    }

    public final String toString() {
        return a(this.f۴۵۹۸a);
    }
}
