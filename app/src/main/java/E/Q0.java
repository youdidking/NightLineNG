package E;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۱۰۷۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۱۰۷۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۱۰۷۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۱۰۷۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f۱۰۷۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f۱۰۷۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f۱۰۷۶g;

    public Q0(long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        this.f۱۰۷۰a = j3;
        this.f۱۰۷۱b = j4;
        this.f۱۰۷۲c = j5;
        this.f۱۰۷۳d = j6;
        this.f۱۰۷۴e = j7;
        this.f۱۰۷۵f = j8;
        this.f۱۰۷۶g = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Q0)) {
            return false;
        }
        Q0 q3 = (Q0) obj;
        return p۰۰۱a0.u.c(this.f۱۰۷۰a, q3.f۱۰۷۰a) && p۰۰۱a0.u.c(this.f۱۰۷۳d, q3.f۱۰۷۳d) && p۰۰۱a0.u.c(this.f۱۰۷۱b, q3.f۱۰۷۱b) && p۰۰۱a0.u.c(this.f۱۰۷۴e, q3.f۱۰۷۴e) && p۰۰۱a0.u.c(this.f۱۰۷۲c, q3.f۱۰۷۲c) && p۰۰۱a0.u.c(this.f۱۰۷۵f, q3.f۱۰۷۵f) && p۰۰۱a0.u.c(this.f۱۰۷۶g, q3.f۱۰۷۶g);
    }

    public final int hashCode() {
        int i3 = p۰۰۱a0.u.f۶۹۸۳h;
        return Long.hashCode(this.f۱۰۷۶g) + p۰۳۸l.H.b(p۰۳۸l.H.b(p۰۳۸l.H.b(p۰۳۸l.H.b(p۰۳۸l.H.b(Long.hashCode(this.f۱۰۷۰a) * 31, 31, this.f۱۰۷۳d), 31, this.f۱۰۷۱b), 31, this.f۱۰۷۴e), 31, this.f۱۰۷۲c), 31, this.f۱۰۷۵f);
    }
}
