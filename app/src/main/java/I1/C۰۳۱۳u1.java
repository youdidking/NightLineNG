package I1;

/* JADX INFO: renamed from: I1.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۱۳u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۳۹۴۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۳۹۵۰b;

    public C۰۳۱۳u1(long j3, long j4) {
        this.f۳۹۴۹a = j3;
        this.f۳۹۵۰b = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۳۱۳u1)) {
            return false;
        }
        C۰۳۱۳u1 r8 = (C۰۳۱۳u1) obj;
        return this.f۳۹۴۹a == r8.f۳۹۴۹a && this.f۳۹۵۰b == r8.f۳۹۵۰b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۳۹۵۰b) + (Long.hashCode(this.f۳۹۴۹a) * 31);
    }

    public final String toString() {
        return "SpeedResult(bytes=" + this.f۳۹۴۹a + ", durationMs=" + this.f۳۹۵۰b + ")";
    }
}
