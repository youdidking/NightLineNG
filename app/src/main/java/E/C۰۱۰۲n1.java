package E;

import D.C۰۰۶۰h;

/* JADX INFO: renamed from: E.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۰۲n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۱۵۸۴a = p۰۰۱a0.u.f۶۹۸۲g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۰۶۰h f۱۵۸۵b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۱۰۲n1)) {
            return false;
        }
        C۰۱۰۲n1 r8 = (C۰۱۰۲n1) obj;
        return p۰۰۱a0.u.c(this.f۱۵۸۴a, r8.f۱۵۸۴a) && p۰۴۵m2.j.a(this.f۱۵۸۵b, r8.f۱۵۸۵b);
    }

    public final int hashCode() {
        int i3 = p۰۰۱a0.u.f۶۹۸۳h;
        int iHashCode = Long.hashCode(this.f۱۵۸۴a) * 31;
        C۰۰۶۰h r3 = this.f۱۵۸۵b;
        return iHashCode + (r3 != null ? r3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleConfiguration(color=");
        p۰۳۸l.H.f(this.f۱۵۸۴a, sb, ", rippleAlpha=");
        sb.append(this.f۱۵۸۵b);
        sb.append(')');
        return sb.toString();
    }
}
