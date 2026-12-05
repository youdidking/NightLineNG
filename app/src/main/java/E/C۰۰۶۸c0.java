package E;

import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۷۷l;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: renamed from: E.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۶۸c0 extends T.p implements InterfaceC۰۷۷۷l, InterfaceC۰۷۸۸x {
    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final p۰۵۶q0.I h(p۰۵۶q0.J j3, p۰۵۶q0.G g3, long j4) {
        float f3 = 0;
        float fO = X.k.o(((N0.e) AbstractC۰۷۷۲g.i(this, O.f۱۰۴۴a)).f۴۵۹۷h, f3);
        p۰۵۶q0.P pA = g3.a(j4);
        boolean z3 = this.f۶۴۸۲t && (Float.isNaN(fO) ^ true) && Float.compare(fO, f3) > 0;
        int iL = true ^ Float.isNaN(fO) ? j3.l(fO) : 0;
        int iMax = z3 ? Math.max(pA.f۱۰۰۴۴h, iL) : pA.f۱۰۰۴۴h;
        int iMax2 = z3 ? Math.max(pA.f۱۰۰۴۵i, iL) : pA.f۱۰۰۴۵i;
        return j3.v0(iMax, iMax2, Z1.x.f۶۸۷۸h, new C۰۰۶۵b0(iMax, pA, iMax2));
    }
}
