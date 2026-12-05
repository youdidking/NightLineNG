package p۰۵۸r;

import A.i;
import N0.a;
import T.p;
import X.k;
import Z1.x;
import p۰۳۶k0.c;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: renamed from: r.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۶۵z extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f۱۰۲۸۲u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f۱۰۲۸۳v;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        int iJ;
        int iH;
        int iG;
        int iS;
        if (!a.d(j4) || this.f۱۰۲۸۲u == 1) {
            iJ = a.j(j4);
            iH = a.h(j4);
        } else {
            iJ = k.s(Math.round(a.h(j4) * this.f۱۰۲۸۳v), a.j(j4), a.h(j4));
            iH = iJ;
        }
        if (!a.c(j4) || this.f۱۰۲۸۲u == 2) {
            int i3 = a.i(j4);
            iG = a.g(j4);
            iS = i3;
        } else {
            iS = k.s(Math.round(a.g(j4) * this.f۱۰۲۸۳v), a.i(j4), a.g(j4));
            iG = iS;
        }
        P pA = g3.a(c.c(iJ, iH, iS, iG));
        return j3.v0(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i, x.f۶۸۷۸h, new i(pA, 7));
    }
}
