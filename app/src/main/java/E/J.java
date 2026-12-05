package E;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۹۸۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۹۹۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۹۹۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۹۹۲d;

    public J(long j3, long j4, long j5, long j6) {
        this.f۹۸۹a = j3;
        this.f۹۹۰b = j4;
        this.f۹۹۱c = j5;
        this.f۹۹۲d = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof J)) {
            return false;
        }
        J j3 = (J) obj;
        return p۰۰۱a0.u.c(this.f۹۸۹a, j3.f۹۸۹a) && p۰۰۱a0.u.c(this.f۹۹۰b, j3.f۹۹۰b) && p۰۰۱a0.u.c(this.f۹۹۱c, j3.f۹۹۱c) && p۰۰۱a0.u.c(this.f۹۹۲d, j3.f۹۹۲d);
    }

    public final int hashCode() {
        int i3 = p۰۰۱a0.u.f۶۹۸۳h;
        return Long.hashCode(this.f۹۹۲d) + p۰۳۸l.H.b(p۰۳۸l.H.b(Long.hashCode(this.f۹۸۹a) * 31, 31, this.f۹۹۰b), 31, this.f۹۹۱c);
    }
}
