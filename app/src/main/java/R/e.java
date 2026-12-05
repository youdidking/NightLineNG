package R;

import G0.C۰۱۷۲l;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p۰۴۱l2.c f۶۲۹۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f۶۲۹۲f;

    public e(int i3, l lVar, p۰۴۱l2.c cVar, g gVar) {
        super(i3, lVar);
        this.f۶۲۹۱e = cVar;
        this.f۶۲۹۲f = gVar;
        gVar.k();
    }

    @Override // R.g
    public final void c() {
        if (this.f۶۲۹۷c) {
            return;
        }
        int i3 = this.f۶۲۹۶b;
        g gVar = this.f۶۲۹۲f;
        if (i3 != gVar.d()) {
            a();
        }
        gVar.l();
        this.f۶۲۹۷c = true;
        synchronized (n.f۶۳۲۰b) {
            int i4 = this.f۶۲۹۸d;
            if (i4 >= 0) {
                n.u(i4);
                this.f۶۲۹۸d = -1;
            }
        }
    }

    @Override // R.g
    public final p۰۴۱l2.c f() {
        return this.f۶۲۹۱e;
    }

    @Override // R.g
    public final boolean g() {
        return true;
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
    public final void n(w wVar) {
        C۰۱۷۲l r3 = n.f۶۳۱۹a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    @Override // R.g
    public final g t(p۰۴۱l2.c cVar) {
        return new e(this.f۶۲۹۶b, this.f۶۲۹۵a, n.l(cVar, this.f۶۲۹۱e, true), this.f۶۲۹۲f);
    }

    @Override // R.g
    public final void m() {
    }
}
