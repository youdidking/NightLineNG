package R;

import G0.C۰۱۷۲l;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p۰۴۱l2.c f۶۲۹۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۶۲۹۴f;

    public f(int i3, l lVar, p۰۴۱l2.c cVar) {
        super(i3, lVar);
        this.f۶۲۹۳e = cVar;
        this.f۶۲۹۴f = 1;
    }

    @Override // R.g
    public final void c() {
        if (this.f۶۲۹۷c) {
            return;
        }
        l();
        this.f۶۲۹۷c = true;
        synchronized (n.f۶۳۲۰b) {
            int i3 = this.f۶۲۹۸d;
            if (i3 >= 0) {
                n.u(i3);
                this.f۶۲۹۸d = -1;
            }
        }
    }

    @Override // R.g
    public final p۰۴۱l2.c f() {
        return this.f۶۲۹۳e;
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
        this.f۶۲۹۴f++;
    }

    @Override // R.g
    public final void l() {
        int i3 = this.f۶۲۹۴f - 1;
        this.f۶۲۹۴f = i3;
        if (i3 == 0) {
            a();
        }
    }

    @Override // R.g
    public final void n(w wVar) {
        C۰۱۷۲l r3 = n.f۶۳۱۹a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    @Override // R.g
    public final g t(p۰۴۱l2.c cVar) {
        n.d(this);
        return new e(this.f۶۲۹۶b, this.f۶۲۹۵a, n.l(cVar, this.f۶۲۹۳e, true), this);
    }

    @Override // R.g
    public final void m() {
    }
}
