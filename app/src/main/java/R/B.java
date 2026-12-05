package R;

import H.C۰۱۸۱d;

/* JADX INFO: loaded from: classes.dex */
public final class B extends C۰۴۳۴c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C۰۴۳۴c f۶۲۶۵o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f۶۲۶۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f۶۲۶۷q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p۰۴۱l2.c f۶۲۶۸r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p۰۴۱l2.c f۶۲۶۹s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f۶۲۷۰t;

    public B(C۰۴۳۴c r3, p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2, boolean z3, boolean z4) {
        p۰۴۱l2.c cVarI;
        p۰۴۱l2.c cVarX;
        super(0, l.f۶۳۱۱l, n.l(cVar, (r3 == null || (cVarX = r3.f()) == null) ? ((C۰۴۳۳b) n.f۶۳۲۷i.get()).f۶۲۸۰e : cVarX, z3), n.b(cVar2, (r3 == null || (cVarI = r3.i()) == null) ? ((C۰۴۳۳b) n.f۶۳۲۷i.get()).f۶۲۸۱f : cVarI));
        this.f۶۲۶۵o = r3;
        this.f۶۲۶۶p = z3;
        this.f۶۲۶۷q = z4;
        this.f۶۲۶۸r = this.f۶۲۸۰e;
        this.f۶۲۶۹s = this.f۶۲۸۱f;
        this.f۶۲۷۰t = C۰۱۸۱d.C();
    }

    @Override // R.C۰۴۳۴c
    public final void A(p۰۳۱j.B b3) {
        s.g();
        throw null;
    }

    @Override // R.C۰۴۳۴c
    public final C۰۴۳۴c B(p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2) {
        p۰۴۱l2.c cVarL = n.l(cVar, this.f۶۲۶۸r, true);
        p۰۴۱l2.c cVarB = n.b(cVar2, this.f۶۲۶۹s);
        return !this.f۶۲۶۶p ? new B(C().B(null, cVarB), cVarL, cVarB, false, true) : C().B(cVarL, cVarB);
    }

    public final C۰۴۳۴c C() {
        C۰۴۳۴c r3 = this.f۶۲۶۵o;
        return r3 == null ? (C۰۴۳۴c) n.f۶۳۲۷i.get() : r3;
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void c() {
        C۰۴۳۴c r3;
        this.f۶۲۹۷c = true;
        if (!this.f۶۲۶۷q || (r3 = this.f۶۲۶۵o) == null) {
            return;
        }
        r3.c();
    }

    @Override // R.g
    public final int d() {
        return C().d();
    }

    @Override // R.g
    public final l e() {
        return C().e();
    }

    @Override // R.C۰۴۳۴c, R.g
    public final p۰۴۱l2.c f() {
        return this.f۶۲۶۸r;
    }

    @Override // R.C۰۴۳۴c, R.g
    public final boolean g() {
        return C().g();
    }

    @Override // R.C۰۴۳۴c, R.g
    public final int h() {
        return C().h();
    }

    @Override // R.C۰۴۳۴c, R.g
    public final p۰۴۱l2.c i() {
        return this.f۶۲۶۹s;
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void k() {
        s.g();
        throw null;
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void l() {
        s.g();
        throw null;
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void m() {
        C().m();
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void n(w wVar) {
        C().n(wVar);
    }

    @Override // R.g
    public final void q(int i3) {
        s.g();
        throw null;
    }

    @Override // R.g
    public final void r(l lVar) {
        s.g();
        throw null;
    }

    @Override // R.C۰۴۳۴c, R.g
    public final void s(int i3) {
        C().s(i3);
    }

    @Override // R.C۰۴۳۴c, R.g
    public final g t(p۰۴۱l2.c cVar) {
        p۰۴۱l2.c cVarL = n.l(cVar, this.f۶۲۶۸r, true);
        return !this.f۶۲۶۶p ? n.h(C().t(null), cVarL, true) : C().t(cVarL);
    }

    @Override // R.C۰۴۳۴c
    public final s v() {
        return C().v();
    }

    @Override // R.C۰۴۳۴c
    public final p۰۳۱j.B w() {
        return C().w();
    }

    @Override // R.C۰۴۳۴c
    /* JADX INFO: renamed from: x */
    public final p۰۴۱l2.c f() {
        return this.f۶۲۶۸r;
    }
}
