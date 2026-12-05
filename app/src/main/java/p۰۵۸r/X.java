package p۰۵۸r;

import A.i;
import N0.a;
import N0.e;
import T.p;
import Z1.x;
import p۰۳۶k0.c;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: loaded from: classes.dex */
public final class X extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f۱۰۱۸۰u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f۱۰۱۸۱v;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int d(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        int iM = g3.M(i3);
        int iL = !e.a(this.f۱۰۱۸۰u, Float.NaN) ? r3.l(this.f۱۰۱۸۰u) : 0;
        return iM < iL ? iL : iM;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int e(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        int iC = g3.c(i3);
        int iL = !e.a(this.f۱۰۱۸۱v, Float.NaN) ? r3.l(this.f۱۰۱۸۱v) : 0;
        return iC < iL ? iL : iC;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int g(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        int iV = g3.V(i3);
        int iL = !e.a(this.f۱۰۱۸۱v, Float.NaN) ? r3.l(this.f۱۰۱۸۱v) : 0;
        return iV < iL ? iL : iV;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        int iJ;
        int i3 = 0;
        if (e.a(this.f۱۰۱۸۰u, Float.NaN) || a.j(j4) != 0) {
            iJ = a.j(j4);
        } else {
            iJ = j3.l(this.f۱۰۱۸۰u);
            int iH = a.h(j4);
            if (iJ > iH) {
                iJ = iH;
            }
            if (iJ < 0) {
                iJ = 0;
            }
        }
        int iH2 = a.h(j4);
        if (e.a(this.f۱۰۱۸۱v, Float.NaN) || a.i(j4) != 0) {
            i3 = a.i(j4);
        } else {
            int iL = j3.l(this.f۱۰۱۸۱v);
            int iG = a.g(j4);
            if (iL > iG) {
                iL = iG;
            }
            if (iL >= 0) {
                i3 = iL;
            }
        }
        P pA = g3.a(c.c(iJ, iH2, i3, a.g(j4)));
        return j3.v0(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i, x.f۶۸۷۸h, new i(pA, 10));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int i(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        int iA = g3.A(i3);
        int iL = !e.a(this.f۱۰۱۸۰u, Float.NaN) ? r3.l(this.f۱۰۱۸۰u) : 0;
        return iA < iL ? iL : iA;
    }
}
