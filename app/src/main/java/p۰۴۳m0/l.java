package p۰۴۳m0;

import T.p;
import W.c;
import Y1.n;
import p۰۴۵m2.q;
import p۰۴۵m2.u;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۷۷l;
import p۰۶۲s0.m0;
import p۰۶۲s0.r0;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.C۰۸۴۰q;
import p۰۶۵t0.J;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p implements r0, m0, InterfaceC۰۷۷۷l {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public n f۹۲۴۴u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۹۲۴۵v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۹۲۴۶w;

    @Override // T.p
    public final void B0() {
        K0();
    }

    public final void I0() {
        n nVar;
        u uVar = new u();
        AbstractC۰۷۷۲g.w(this, new k(uVar, 2));
        l lVar = (l) uVar.f۹۳۱۲h;
        if (lVar == null || (nVar = lVar.f۹۲۴۴u) == null) {
            nVar = this.f۹۲۴۴u;
        }
        o oVar = (o) AbstractC۰۷۷۲g.i(this, AbstractC۰۸۲۷j0.f۱۱۲۷۲s);
        if (oVar != null) {
            C۰۸۴۰q r3 = (C۰۸۴۰q) oVar;
            if (nVar == null) {
                n.f۹۲۴۸a.getClass();
                nVar = p.f۹۲۴۹a;
            }
            J.f۱۱۰۸۰a.a(r3.f۱۱۳۱۹a, nVar);
        }
    }

    public final void J0() {
        q qVar = new q();
        qVar.f۹۳۰۸h = true;
        if (!this.f۹۲۴۵v) {
            AbstractC۰۷۷۲g.x(this, new c(qVar));
        }
        if (qVar.f۹۳۰۸h) {
            I0();
        }
    }

    public final void K0() {
        n nVar;
        o oVar;
        if (this.f۹۲۴۶w) {
            this.f۹۲۴۶w = false;
            if (this.f۶۴۸۲t) {
                u uVar = new u();
                AbstractC۰۷۷۲g.w(this, new k(uVar, 0));
                l lVar = (l) uVar.f۹۳۱۲h;
                if (lVar != null) {
                    lVar.I0();
                    nVar = n.f۶۷۷۲a;
                } else {
                    nVar = null;
                }
                if (nVar != null || (oVar = (o) AbstractC۰۷۷۲g.i(this, AbstractC۰۸۲۷j0.f۱۱۲۷۲s)) == null) {
                    return;
                }
                n.f۹۲۴۸a.getClass();
                J.f۱۱۰۸۰a.a(((C۰۸۴۰q) oVar).f۱۱۳۱۹a, p.f۹۲۴۹a);
            }
        }
    }

    @Override // p۰۶۲s0.m0
    public final void T() {
        K0();
    }

    @Override // p۰۶۲s0.m0
    public final void m0(h hVar, i iVar, long j3) {
        if (iVar == i.f۹۲۳۹i) {
            if (p.d(hVar.f۹۲۳۷c, 4)) {
                this.f۹۲۴۶w = true;
                J0();
            } else if (p.d(hVar.f۹۲۳۷c, 5)) {
                K0();
            }
        }
    }

    @Override // p۰۶۲s0.r0
    public final /* bridge */ /* synthetic */ Object x() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }
}
