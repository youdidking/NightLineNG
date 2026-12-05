package E;

/* JADX INFO: renamed from: E.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۸۵i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۱۴۹۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۱۴۹۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۱۴۹۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۱۴۹۴d;

    public C۰۰۸۵i(long j3, long j4, long j5, long j6) {
        this.f۱۴۹۱a = j3;
        this.f۱۴۹۲b = j4;
        this.f۱۴۹۳c = j5;
        this.f۱۴۹۴d = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C۰۰۸۵i)) {
            return false;
        }
        C۰۰۸۵i r7 = (C۰۰۸۵i) obj;
        return p۰۰۱a0.u.c(this.f۱۴۹۱a, r7.f۱۴۹۱a) && p۰۰۱a0.u.c(this.f۱۴۹۲b, r7.f۱۴۹۲b) && p۰۰۱a0.u.c(this.f۱۴۹۳c, r7.f۱۴۹۳c) && p۰۰۱a0.u.c(this.f۱۴۹۴d, r7.f۱۴۹۴d);
    }

    public final int hashCode() {
        int i3 = p۰۰۱a0.u.f۶۹۸۳h;
        return Long.hashCode(this.f۱۴۹۴d) + p۰۳۸l.H.b(p۰۳۸l.H.b(Long.hashCode(this.f۱۴۹۱a) * 31, 31, this.f۱۴۹۲b), 31, this.f۱۴۹۳c);
    }
}
