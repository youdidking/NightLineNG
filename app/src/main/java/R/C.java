package R;

import H.C۰۱۸۱d;

/* JADX INFO: loaded from: classes.dex */
public final class C extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f۶۲۷۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۶۲۷۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f۶۲۷۳g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p۰۴۱l2.c f۶۲۷۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f۶۲۷۵i;

    public C(g gVar, p۰۴۱l2.c cVar, boolean z3) {
        p۰۴۱l2.c cVarF;
        super(0, l.f۶۳۱۱l);
        this.f۶۲۷۱e = gVar;
        this.f۶۲۷۲f = false;
        this.f۶۲۷۳g = z3;
        this.f۶۲۷۴h = n.l(cVar, (gVar == null || (cVarF = gVar.f()) == null) ? ((C۰۴۳۳b) n.f۶۳۲۷i.get()).f۶۲۸۰e : cVarF, false);
        this.f۶۲۷۵i = C۰۱۸۱d.C();
    }

    @Override // R.g
    public final void c() {
        g gVar;
        this.f۶۲۹۷c = true;
        if (!this.f۶۲۷۳g || (gVar = this.f۶۲۷۱e) == null) {
            return;
        }
        gVar.c();
    }

    @Override // R.g
    public final int d() {
        return u().d();
    }

    @Override // R.g
    public final l e() {
        return u().e();
    }

    @Override // R.g
    public final p۰۴۱l2.c f() {
        return this.f۶۲۷۴h;
    }

    @Override // R.g
    public final boolean g() {
        return u().g();
    }

    @Override // R.g
    public final p۰۴۱l2.c i() {
        return null;
    }

    @Override // R.g
    public final void k() {
        s.g();
        throw null;
    }

    @Override // R.g
    public final void l() {
        s.g();
        throw null;
    }

    @Override // R.g
    public final void m() {
        u().m();
    }

    @Override // R.g
    public final void n(w wVar) {
        u().n(wVar);
    }

    @Override // R.g
    public final g t(p۰۴۱l2.c cVar) {
        p۰۴۱l2.c cVarL = n.l(cVar, this.f۶۲۷۴h, true);
        return !this.f۶۲۷۲f ? n.h(u().t(null), cVarL, true) : u().t(cVarL);
    }

    public final g u() {
        g gVar = this.f۶۲۷۱e;
        return gVar == null ? (g) n.f۶۳۲۷i.get() : gVar;
    }
}
