package W;

import B.X;
import B2.q;
import T.p;
import android.view.DragEvent;
import p۰۴۵m2.j;
import p۰۴۵m2.u;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.r0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p implements r0, InterfaceC۰۷۷۸m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public d f۶۶۲۱u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f۶۶۲۲v;

    @Override // T.p
    public final void B0() {
        this.f۶۶۲۲v = null;
        this.f۶۶۲۱u = null;
    }

    public final boolean I0(X x3) {
        d dVar = this.f۶۶۲۱u;
        if (dVar == null && (dVar = this.f۶۶۲۲v) == null) {
            return false;
        }
        return dVar.I0(x3);
    }

    public final void J0(X x3) {
        d dVar = this.f۶۶۲۲v;
        if (dVar == null && (dVar = this.f۶۶۲۱u) == null) {
            return;
        }
        dVar.J0(x3);
    }

    public final void K0(X x3) {
        d dVar = this.f۶۶۲۲v;
        if (dVar != null) {
            dVar.K0(x3);
        }
        d dVar2 = this.f۶۶۲۱u;
        if (dVar2 != null) {
            dVar2.K0(x3);
        }
        this.f۶۶۲۱u = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public final void L0(X x3) {
        r0 r0Var;
        d dVar;
        d dVar2 = this.f۶۶۲۱u;
        if (dVar2 != null) {
            DragEvent dragEvent = (DragEvent) x3.f۲۳۱h;
            if (p۰۰۰a.a.N(dVar2, X.d.g(dragEvent.getX(), dragEvent.getY()))) {
                dVar = dVar2;
            } else {
                if (this.f۶۴۷۰h.f۶۴۸۲t) {
                    u uVar = new u();
                    AbstractC۰۷۷۲g.x(this, new q(uVar, this, x3, 4));
                    r0Var = (r0) uVar.f۹۳۱۲h;
                } else {
                    r0Var = null;
                }
                dVar = (d) r0Var;
            }
        } else {
            if (this.f۶۴۷۰h.f۶۴۸۲t) {
                r0Var = null;
            } else {
                u uVar2 = new u();
                AbstractC۰۷۷۲g.x(this, new q(uVar2, this, x3, 4));
                r0Var = (r0) uVar2.f۹۳۱۲h;
            }
            dVar = (d) r0Var;
        }
        if (dVar == null || dVar2 != null) {
            if (dVar == null && dVar2 != null) {
                d dVar3 = this.f۶۶۲۲v;
                if (dVar3 != null) {
                    dVar3.J0(x3);
                    dVar3.L0(x3);
                }
            } else if (!j.a(dVar, dVar2)) {
                if (dVar != null) {
                    dVar.J0(x3);
                    dVar.L0(x3);
                }
                if (dVar2 != null) {
                }
            } else if (dVar != null) {
                dVar.L0(x3);
            } else {
                d dVar4 = this.f۶۶۲۲v;
                if (dVar4 != null) {
                    dVar4.L0(x3);
                }
            }
            dVar2.K0(x3);
        } else {
            dVar.J0(x3);
            dVar.L0(x3);
            dVar2 = this.f۶۶۲۲v;
            if (dVar2 != null) {
                dVar2.K0(x3);
            }
        }
        this.f۶۶۲۱u = dVar;
    }

    public final void M0(X x3) {
        d dVar = this.f۶۶۲۲v;
        if (dVar == null && (dVar = this.f۶۶۲۱u) == null) {
            return;
        }
        dVar.M0(x3);
    }

    @Override // p۰۶۲s0.r0
    public final Object x() {
        return b.f۶۶۱۸a;
    }
}
