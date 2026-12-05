package N0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۴۶۰۰a;

    public /* synthetic */ h(long j3) {
        this.f۴۶۰۰a = j3;
    }

    public static final boolean a(long j3, long j4) {
        return j3 == j4;
    }

    public static final long b(long j3, long j4) {
        return (((long) (((int) (j3 >> 32)) - ((int) (j4 >> 32)))) << 32) | (((long) (((int) (j3 & 4294967295L)) - ((int) (j4 & 4294967295L)))) & 4294967295L);
    }

    public static final long c(long j3, long j4) {
        return (((long) (((int) (j3 >> 32)) + ((int) (j4 >> 32)))) << 32) | (((long) (((int) (j3 & 4294967295L)) + ((int) (j4 & 4294967295L)))) & 4294967295L);
    }

    public static String d(long j3) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j3 >> 32));
        sb.append(", ");
        return A.k.j(sb, (int) (j3 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f۴۶۰۰a == ((h) obj).f۴۶۰۰a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۴۶۰۰a);
    }

    public final String toString() {
        return d(this.f۴۶۰۰a);
    }
}
