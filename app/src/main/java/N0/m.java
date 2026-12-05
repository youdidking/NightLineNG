package N0;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n[] f۴۶۱۱b = {new n(0), new n(4294967296L), new n(8589934592L)};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f۴۶۱۲c = p۰۳۶k0.c.q0(Float.NaN, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۴۶۱۳a;

    public /* synthetic */ m(long j3) {
        this.f۴۶۱۳a = j3;
    }

    public static final boolean a(long j3, long j4) {
        return j3 == j4;
    }

    public static final long b(long j3) {
        return f۴۶۱۱b[(int) ((j3 & 1095216660480L) >>> 32)].f۴۶۱۴a;
    }

    public static final float c(long j3) {
        return Float.intBitsToFloat((int) (j3 & 4294967295L));
    }

    public static String d(long j3) {
        StringBuilder sb;
        String str;
        long jB = b(j3);
        if (n.a(jB, 0L)) {
            return "Unspecified";
        }
        if (n.a(jB, 4294967296L)) {
            sb = new StringBuilder();
            sb.append(c(j3));
            str = ".sp";
        } else {
            if (!n.a(jB, 8589934592L)) {
                return "Invalid";
            }
            sb = new StringBuilder();
            sb.append(c(j3));
            str = ".em";
        }
        sb.append(str);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f۴۶۱۳a == ((m) obj).f۴۶۱۳a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۴۶۱۳a);
    }

    public final String toString() {
        return d(this.f۴۶۱۳a);
    }
}
