package androidx.compose.ui.input.pointer;

import T.p;
import p۰۴۳m0.C۰۶۳۷a;
import p۰۴۳m0.k;
import p۰۴۳m0.l;
import p۰۴۳m0.n;
import p۰۴۵m2.j;
import p۰۴۵m2.u;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;
import p۰۷۹x.L;

/* JADX INFO: loaded from: classes.dex */
public final class PointerHoverIconModifierElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f۷۲۳۵b = L.f۱۱۸۰۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۷۲۳۶c;

    public PointerHoverIconModifierElement(boolean z3) {
        this.f۷۲۳۶c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) obj;
        return j.a(this.f۷۲۳۵b, pointerHoverIconModifierElement.f۷۲۳۵b) && this.f۷۲۳۶c == pointerHoverIconModifierElement.f۷۲۳۶c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۷۲۳۶c) + (((C۰۶۳۷a) this.f۷۲۳۵b).f۹۲۱۴b * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        boolean z3 = this.f۷۲۳۶c;
        C۰۶۳۷a r3 = L.f۱۱۸۰۱b;
        l lVar = new l();
        lVar.f۹۲۴۴u = r3;
        lVar.f۹۲۴۵v = z3;
        return lVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        l lVar = (l) pVar;
        n nVar = lVar.f۹۲۴۴u;
        n nVar2 = this.f۷۲۳۵b;
        if (!j.a(nVar, nVar2)) {
            lVar.f۹۲۴۴u = nVar2;
            if (lVar.f۹۲۴۶w) {
                lVar.J0();
            }
        }
        boolean z3 = lVar.f۹۲۴۵v;
        boolean z4 = this.f۷۲۳۶c;
        if (z3 != z4) {
            lVar.f۹۲۴۵v = z4;
            boolean z5 = lVar.f۹۲۴۶w;
            if (z4) {
                if (z5) {
                    lVar.I0();
                }
            } else if (z5 && z5) {
                if (!z4) {
                    u uVar = new u();
                    AbstractC۰۷۷۲g.x(lVar, new k(uVar, 1));
                    l lVar2 = (l) uVar.f۹۳۱۲h;
                    if (lVar2 != null) {
                        lVar = lVar2;
                    }
                }
                lVar.I0();
            }
        }
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f۷۲۳۵b + ", overrideDescendants=" + this.f۷۲۳۶c + ')';
    }
}
