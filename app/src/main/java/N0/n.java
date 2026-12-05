package N0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۴۶۱۴a;

    public static final boolean a(long j3, long j4) {
        return j3 == j4;
    }

    public static String b(long j3) {
        if (a(j3, 0L)) {
            return "Unspecified";
        }
        if (a(j3, 4294967296L)) {
            return "Sp";
        }
        return a(j3, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f۴۶۱۴a == ((n) obj).f۴۶۱۴a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۴۶۱۴a);
    }

    public final String toString() {
        return b(this.f۴۶۱۴a);
    }
}
