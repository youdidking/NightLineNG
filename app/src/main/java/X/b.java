package X;

import B.e0;
import T.p;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.G;
import p۰۶۲s0.InterfaceC۰۷۸۱p;
import p۰۶۲s0.d0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p implements d0, a, InterfaceC۰۷۸۱p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c f۶۶۵۹u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۶۶۶۰v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public p۰۴۱l2.c f۶۶۶۱w;

    public b(c cVar, p۰۴۱l2.c cVar2) {
        this.f۶۶۵۹u = cVar;
        this.f۶۶۶۱w = cVar2;
        cVar.f۶۶۶۲h = this;
    }

    public final void I0() {
        this.f۶۶۶۰v = false;
        this.f۶۶۵۹u.f۶۶۶۳i = null;
        AbstractC۰۷۷۲g.m(this);
    }

    @Override // X.a
    public final N0.b b() {
        return AbstractC۰۷۷۲g.t(this).f۱۰۴۹۶x;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(G g3) {
        boolean z3 = this.f۶۶۶۰v;
        c cVar = this.f۶۶۵۹u;
        if (!z3) {
            cVar.f۶۶۶۳i = null;
            AbstractC۰۷۷۲g.q(this, new e0(this, 4, cVar));
            if (cVar.f۶۶۶۳i == null) {
                Y0.d.S("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.f۶۶۶۰v = true;
        }
        g gVar = cVar.f۶۶۶۳i;
        p۰۴۵m2.j.c(gVar);
        gVar.f۶۶۶۵h.i(g3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void e0() {
        I0();
    }

    @Override // X.a
    public final long f() {
        return p۰۰۰a.a.l0(AbstractC۰۷۷۲g.r(this, 128).f۱۰۰۴۶j);
    }

    @Override // X.a
    public final N0.k getLayoutDirection() {
        return AbstractC۰۷۷۲g.t(this).f۱۰۴۹۷y;
    }

    @Override // p۰۶۲s0.d0
    public final void q0() {
        I0();
    }

    @Override // T.p
    public final void B0() {
    }
}
