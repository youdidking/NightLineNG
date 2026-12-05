package E;

/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۱۱۰۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۱۱۰۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۱۱۰۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۱۱۰۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f۱۱۰۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f۱۱۰۷f;

    public T(long j3, long j4, long j5, long j6, long j7, long j8) {
        this.f۱۱۰۲a = j3;
        this.f۱۱۰۳b = j4;
        this.f۱۱۰۴c = j5;
        this.f۱۱۰۵d = j6;
        this.f۱۱۰۶e = j7;
        this.f۱۱۰۷f = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof T)) {
            return false;
        }
        T t3 = (T) obj;
        return p۰۰۱a0.u.c(this.f۱۱۰۲a, t3.f۱۱۰۲a) && p۰۰۱a0.u.c(this.f۱۱۰۳b, t3.f۱۱۰۳b) && p۰۰۱a0.u.c(this.f۱۱۰۴c, t3.f۱۱۰۴c) && p۰۰۱a0.u.c(this.f۱۱۰۵d, t3.f۱۱۰۵d) && p۰۰۱a0.u.c(this.f۱۱۰۶e, t3.f۱۱۰۶e) && p۰۰۱a0.u.c(this.f۱۱۰۷f, t3.f۱۱۰۷f);
    }

    public final int hashCode() {
        int i3 = p۰۰۱a0.u.f۶۹۸۳h;
        return Long.hashCode(this.f۱۱۰۷f) + p۰۳۸l.H.b(p۰۳۸l.H.b(p۰۳۸l.H.b(p۰۳۸l.H.b(Long.hashCode(this.f۱۱۰۲a) * 31, 31, this.f۱۱۰۳b), 31, this.f۱۱۰۴c), 31, this.f۱۱۰۵d), 31, this.f۱۱۰۶e);
    }
}
