package p۰۵۸r;

import A.i;
import N0.a;
import N0.b;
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
public final class V extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f۱۰۱۷۳u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f۱۰۱۷۴v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f۱۰۱۷۵w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f۱۰۱۷۶x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f۱۰۱۷۷y;

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public final long I0(b bVar) {
        int iL;
        int iL2;
        int iL3;
        int i3 = 0;
        if (e.a(this.f۱۰۱۷۵w, Float.NaN)) {
            iL = Integer.MAX_VALUE;
        } else {
            iL = bVar.l(this.f۱۰۱۷۵w);
            if (iL < 0) {
                iL = 0;
            }
        }
        if (e.a(this.f۱۰۱۷۶x, Float.NaN)) {
            iL2 = Integer.MAX_VALUE;
        } else {
            iL2 = bVar.l(this.f۱۰۱۷۶x);
            if (iL2 < 0) {
                iL2 = 0;
            }
        }
        if (e.a(this.f۱۰۱۷۳u, Float.NaN)) {
            iL3 = 0;
        } else {
            iL3 = bVar.l(this.f۱۰۱۷۳u);
            if (iL3 > iL) {
                iL3 = iL;
            }
            if (iL3 < 0) {
                iL3 = 0;
            }
            if (iL3 == Integer.MAX_VALUE) {
                iL3 = 0;
            }
        }
        if (!e.a(this.f۱۰۱۷۴v, Float.NaN)) {
            int iL4 = bVar.l(this.f۱۰۱۷۴v);
            if (iL4 > iL2) {
                iL4 = iL2;
            }
            if (iL4 < 0) {
                iL4 = 0;
            }
            if (iL4 != Integer.MAX_VALUE) {
                i3 = iL4;
            }
        }
        return c.c(iL3, iL, i3, iL2);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int d(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        long jI0 = I0(r3);
        return a.f(jI0) ? a.h(jI0) : c.R(g3.M(i3), jI0);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int e(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        long jI0 = I0(r3);
        return a.e(jI0) ? a.g(jI0) : c.Q(g3.c(i3), jI0);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int g(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        long jI0 = I0(r3);
        return a.e(jI0) ? a.g(jI0) : c.Q(g3.V(i3), jI0);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        int iJ;
        int iH;
        int i3;
        int iG;
        long jC;
        long jI0 = I0(j3);
        if (this.f۱۰۱۷۷y) {
            jC = c.P(j4, jI0);
        } else {
            if (e.a(this.f۱۰۱۷۳u, Float.NaN)) {
                iJ = a.j(j4);
                int iH2 = a.h(jI0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = a.j(jI0);
            }
            if (e.a(this.f۱۰۱۷۵w, Float.NaN)) {
                iH = a.h(j4);
                int iJ2 = a.j(jI0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = a.h(jI0);
            }
            if (e.a(this.f۱۰۱۷۴v, Float.NaN)) {
                i3 = a.i(j4);
                int iG2 = a.g(jI0);
                if (i3 > iG2) {
                    i3 = iG2;
                }
            } else {
                i3 = a.i(jI0);
            }
            if (e.a(this.f۱۰۱۷۶x, Float.NaN)) {
                iG = a.g(j4);
                int i4 = a.i(jI0);
                if (iG < i4) {
                    iG = i4;
                }
            } else {
                iG = a.g(jI0);
            }
            jC = c.c(iJ, iH, i3, iG);
        }
        P pA = g3.a(jC);
        return j3.v0(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i, x.f۶۸۷۸h, new i(pA, 9));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int i(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        long jI0 = I0(r3);
        return a.f(jI0) ? a.h(jI0) : c.R(g3.A(i3), jI0);
    }
}
