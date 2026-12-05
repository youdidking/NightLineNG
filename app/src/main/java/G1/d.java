package G1;

import p۰۰۱a0.u;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۲۴۸۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۲۴۸۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۲۴۸۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۲۴۸۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f۲۴۸۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f۲۴۸۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f۲۴۹۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f۲۴۹۱h;

    public d(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.f۲۴۸۴a = j3;
        this.f۲۴۸۵b = j4;
        this.f۲۴۸۶c = j5;
        this.f۲۴۸۷d = j6;
        this.f۲۴۸۸e = j7;
        this.f۲۴۸۹f = j8;
        this.f۲۴۹۰g = j9;
        this.f۲۴۹۱h = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return u.c(this.f۲۴۸۴a, dVar.f۲۴۸۴a) && u.c(this.f۲۴۸۵b, dVar.f۲۴۸۵b) && u.c(this.f۲۴۸۶c, dVar.f۲۴۸۶c) && u.c(this.f۲۴۸۷d, dVar.f۲۴۸۷d) && u.c(this.f۲۴۸۸e, dVar.f۲۴۸۸e) && u.c(this.f۲۴۸۹f, dVar.f۲۴۸۹f) && u.c(this.f۲۴۹۰g, dVar.f۲۴۹۰g) && u.c(this.f۲۴۹۱h, dVar.f۲۴۹۱h);
    }

    public final int hashCode() {
        int i3 = u.f۶۹۸۳h;
        return Long.hashCode(this.f۲۴۹۱h) + H.b(H.b(H.b(H.b(H.b(H.b(Long.hashCode(this.f۲۴۸۴a) * 31, 31, this.f۲۴۸۵b), 31, this.f۲۴۸۶c), 31, this.f۲۴۸۷d), 31, this.f۲۴۸۸e), 31, this.f۲۴۸۹f), 31, this.f۲۴۹۰g);
    }

    public final String toString() {
        String strI = u.i(this.f۲۴۸۴a);
        String strI2 = u.i(this.f۲۴۸۵b);
        String strI3 = u.i(this.f۲۴۸۶c);
        String strI4 = u.i(this.f۲۴۸۷d);
        String strI5 = u.i(this.f۲۴۸۸e);
        String strI6 = u.i(this.f۲۴۸۹f);
        String strI7 = u.i(this.f۲۴۹۰g);
        String strI8 = u.i(this.f۲۴۹۱h);
        StringBuilder sb = new StringBuilder("StatusColors(success=");
        sb.append(strI);
        sb.append(", onSuccess=");
        sb.append(strI2);
        sb.append(", error=");
        A.k.s(sb, strI3, ", onError=", strI4, ", warning=");
        A.k.s(sb, strI5, ", onWarning=", strI6, ", idle=");
        sb.append(strI7);
        sb.append(", onIdle=");
        sb.append(strI8);
        sb.append(")");
        return sb.toString();
    }
}
