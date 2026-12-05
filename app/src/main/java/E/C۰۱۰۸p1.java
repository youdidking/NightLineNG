package E;

import p۰۶۲s0.InterfaceC۰۷۷۸m;

/* JADX INFO: renamed from: E.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۰۸p1 implements p۰۴۶n.U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۱۶۰۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۱۶۰۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۱۶۰۵c;

    public C۰۱۰۸p1(boolean z3, float f3, long j3) {
        this.f۱۶۰۳a = z3;
        this.f۱۶۰۴b = f3;
        this.f۱۶۰۵c = j3;
    }

    @Override // p۰۴۶n.U
    public final InterfaceC۰۷۷۸m b(p۰۵۵q.k kVar) {
        B b3 = new B(1, this);
        return new D(kVar, this.f۱۶۰۳a, this.f۱۶۰۴b, b3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۱۰۸p1)) {
            return false;
        }
        C۰۱۰۸p1 r5 = (C۰۱۰۸p1) obj;
        if (this.f۱۶۰۳a == r5.f۱۶۰۳a && N0.e.a(this.f۱۶۰۴b, r5.f۱۶۰۴b) && p۰۴۵m2.j.a(null, null)) {
            return p۰۰۱a0.u.c(this.f۱۶۰۵c, r5.f۱۶۰۵c);
        }
        return false;
    }

    public final int hashCode() {
        int iA = p۰۳۸l.H.a(this.f۱۶۰۴b, Boolean.hashCode(this.f۱۶۰۳a) * 31, 961);
        int i3 = p۰۰۱a0.u.f۶۹۸۳h;
        return Long.hashCode(this.f۱۶۰۵c) + iA;
    }
}
