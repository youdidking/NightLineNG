package H0;

import B0.C۰۰۳۴f;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۳۴f f۲۹۱۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۲۹۲۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B0.I f۲۹۲۱c;

    static {
        p۰۸۷z.s sVar = Q.n.f۶۱۶۶a;
    }

    public A(C۰۰۳۴f r3, long j3, B0.I i3) {
        this.f۲۹۱۹a = r3;
        this.f۲۹۲۰b = p۰۳۶k0.c.N(r3.f۴۶۳a.length(), j3);
        this.f۲۹۲۱c = i3 != null ? new B0.I(p۰۳۶k0.c.N(r3.f۴۶۳a.length(), i3.f۴۳۸a)) : null;
    }

    public static A a(A a3, C۰۰۳۴f r3, long j3, int i3) {
        if ((i3 & 1) != 0) {
            r3 = a3.f۲۹۱۹a;
        }
        if ((i3 & 2) != 0) {
            j3 = a3.f۲۹۲۰b;
        }
        B0.I i4 = (i3 & 4) != 0 ? a3.f۲۹۲۱c : null;
        a3.getClass();
        return new A(r3, j3, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        return B0.I.a(this.f۲۹۲۰b, a3.f۲۹۲۰b) && p۰۴۵m2.j.a(this.f۲۹۲۱c, a3.f۲۹۲۱c) && p۰۴۵m2.j.a(this.f۲۹۱۹a, a3.f۲۹۱۹a);
    }

    public final int hashCode() {
        int iHashCode = this.f۲۹۱۹a.hashCode() * 31;
        int i3 = B0.I.f۴۳۷c;
        int iB = p۰۳۸l.H.b(iHashCode, 31, this.f۲۹۲۰b);
        B0.I i4 = this.f۲۹۲۱c;
        return iB + (i4 != null ? Long.hashCode(i4.f۴۳۸a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f۲۹۱۹a) + "', selection=" + ((Object) B0.I.g(this.f۲۹۲۰b)) + ", composition=" + this.f۲۹۲۱c + ')';
    }

    public A(String str, long j3, int i3) {
        this(new C۰۰۳۴f((i3 & 1) != 0 ? "" : str, null, 6), (i3 & 2) != 0 ? B0.I.f۴۳۶b : j3, (B0.I) null);
    }
}
