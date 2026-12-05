package p۰۶۲s0;

import H.C۰۲۱۴u;
import T.p;
import Y0.d;
import p۰۳۱j.v;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: s0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۷۷۹n extends p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f۱۰۷۱۱u = c0.f(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p f۱۰۷۱۲v;

    @Override // T.p
    public final void D0() {
        super.D0();
        for (p pVar = this.f۱۰۷۱۲v; pVar != null; pVar = pVar.f۶۴۷۵m) {
            pVar.D0();
        }
    }

    @Override // T.p
    public final void E0() {
        for (p pVar = this.f۱۰۷۱۲v; pVar != null; pVar = pVar.f۶۴۷۵m) {
            pVar.E0();
        }
        super.E0();
    }

    @Override // T.p
    public final void F0() {
        super.F0();
        for (p pVar = this.f۱۰۷۱۲v; pVar != null; pVar = pVar.f۶۴۷۵m) {
            pVar.F0();
        }
    }

    @Override // T.p
    public final void G0(p pVar) {
        this.f۶۴۷۰h = pVar;
        for (p pVar2 = this.f۱۰۷۱۲v; pVar2 != null; pVar2 = pVar2.f۶۴۷۵m) {
            pVar2.G0(pVar);
        }
    }

    @Override // T.p
    public final void H0(b0 b0Var) {
        this.f۶۴۷۷o = b0Var;
        for (p pVar = this.f۱۰۷۱۲v; pVar != null; pVar = pVar.f۶۴۷۵m) {
            pVar.H0(b0Var);
        }
    }

    public final void I0(InterfaceC۰۷۷۸m r7) {
        p pVar = ((p) r7).f۶۴۷۰h;
        if (pVar != r7) {
            p pVar2 = r7 instanceof p ? (p) r7 : null;
            p pVar3 = pVar2 != null ? pVar2.f۶۴۷۴l : null;
            if (pVar != this.f۶۴۷۰h || !j.a(pVar3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node".toString());
            }
            return;
        }
        if (!(!pVar.f۶۴۸۲t)) {
            d.R("Cannot delegate to an already attached node");
            throw null;
        }
        pVar.G0(this.f۶۴۷۰h);
        int i3 = this.f۶۴۷۲j;
        int iG = c0.g(pVar);
        pVar.f۶۴۷۲j = iG;
        int i4 = this.f۶۴۷۲j;
        int i5 = iG & 2;
        if (i5 != 0 && (i4 & 2) != 0 && !(this instanceof InterfaceC۰۷۸۸x)) {
            d.R("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + pVar);
            throw null;
        }
        pVar.f۶۴۷۵m = this.f۱۰۷۱۲v;
        this.f۱۰۷۱۲v = pVar;
        pVar.f۶۴۷۴l = this;
        K0(iG | i4, false);
        if (this.f۶۴۸۲t) {
            if (i5 == 0 || (i3 & 2) != 0) {
                H0(this.f۶۴۷۷o);
            } else {
                C۰۲۱۴u r8 = AbstractC۰۷۷۲g.t(this).C;
                this.f۶۴۷۰h.H0(null);
                r8.k();
            }
            pVar.y0();
            pVar.E0();
            c0.a(pVar);
        }
    }

    public final void J0(InterfaceC۰۷۷۸m r7) {
        p pVar = null;
        for (p pVar2 = this.f۱۰۷۱۲v; pVar2 != null; pVar2 = pVar2.f۶۴۷۵m) {
            if (pVar2 == r7) {
                boolean z3 = pVar2.f۶۴۸۲t;
                if (z3) {
                    v vVar = c0.f۱۰۶۶۴a;
                    if (!z3) {
                        d.R("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    c0.b(pVar2, -1, 2);
                    pVar2.F0();
                    pVar2.z0();
                }
                pVar2.G0(pVar2);
                pVar2.f۶۴۷۳k = 0;
                if (pVar == null) {
                    this.f۱۰۷۱۲v = pVar2.f۶۴۷۵m;
                } else {
                    pVar.f۶۴۷۵m = pVar2.f۶۴۷۵m;
                }
                pVar2.f۶۴۷۵m = null;
                pVar2.f۶۴۷۴l = null;
                int i3 = this.f۶۴۷۲j;
                int iG = c0.g(this);
                K0(iG, true);
                if (this.f۶۴۸۲t && (i3 & 2) != 0 && (iG & 2) == 0) {
                    C۰۲۱۴u r8 = AbstractC۰۷۷۲g.t(this).C;
                    this.f۶۴۷۰h.H0(null);
                    r8.k();
                    return;
                }
                return;
            }
            pVar = pVar2;
        }
        throw new IllegalStateException(("Could not find delegate: " + r7).toString());
    }

    public final void K0(int i3, boolean z3) {
        p pVar;
        int i4 = this.f۶۴۷۲j;
        this.f۶۴۷۲j = i3;
        if (i4 != i3) {
            p pVar2 = this.f۶۴۷۰h;
            if (pVar2 == this) {
                this.f۶۴۷۳k = i3;
            }
            if (this.f۶۴۸۲t) {
                p pVar3 = this;
                while (pVar3 != null) {
                    i3 |= pVar3.f۶۴۷۲j;
                    pVar3.f۶۴۷۲j = i3;
                    if (pVar3 == pVar2) {
                        break;
                    } else {
                        pVar3 = pVar3.f۶۴۷۴l;
                    }
                }
                if (z3 && pVar3 == pVar2) {
                    i3 = c0.g(pVar2);
                    pVar2.f۶۴۷۲j = i3;
                }
                int i5 = i3 | ((pVar3 == null || (pVar = pVar3.f۶۴۷۵m) == null) ? 0 : pVar.f۶۴۷۳k);
                while (pVar3 != null) {
                    i5 |= pVar3.f۶۴۷۲j;
                    pVar3.f۶۴۷۳k = i5;
                    pVar3 = pVar3.f۶۴۷۴l;
                }
            }
        }
    }

    @Override // T.p
    public final void y0() {
        super.y0();
        for (p pVar = this.f۱۰۷۱۲v; pVar != null; pVar = pVar.f۶۴۷۵m) {
            pVar.H0(this.f۶۴۷۷o);
            if (!pVar.f۶۴۸۲t) {
                pVar.y0();
            }
        }
    }

    @Override // T.p
    public final void z0() {
        for (p pVar = this.f۱۰۷۱۲v; pVar != null; pVar = pVar.f۶۴۷۵m) {
            pVar.z0();
        }
        super.z0();
    }
}
