package p۰۵۸r;

import N0.a;
import N0.e;
import T.p;
import X.k;
import Z1.x;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: renamed from: r.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۴۲b extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C۰۷۲۹n f۱۰۲۱۳u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f۱۰۲۱۴v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f۱۰۲۱۵w;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        C۰۷۲۹n r3 = this.f۱۰۲۱۳u;
        float f3 = this.f۱۰۲۱۴v;
        float f4 = this.f۱۰۲۱۵w;
        boolean z3 = r3 instanceof C۰۷۲۹n;
        P pA = g3.a(z3 ? a.a(j4, 0, 0, 0, 0, 11) : a.a(j4, 0, 0, 0, 0, 14));
        int iZ = pA.Z(r3);
        if (iZ == Integer.MIN_VALUE) {
            iZ = 0;
        }
        int i3 = z3 ? pA.f۱۰۰۴۵i : pA.f۱۰۰۴۴h;
        int iG = (z3 ? a.g(j4) : a.h(j4)) - i3;
        int iS = k.s((!e.a(f3, Float.NaN) ? j3.l(f3) : 0) - iZ, 0, iG);
        int iS2 = k.s(((!e.a(f4, Float.NaN) ? j3.l(f4) : 0) - i3) + iZ, 0, iG - iS);
        int iMax = z3 ? pA.f۱۰۰۴۴h : Math.max(pA.f۱۰۰۴۴h + iS + iS2, a.j(j4));
        int iMax2 = z3 ? Math.max(pA.f۱۰۰۴۵i + iS + iS2, a.i(j4)) : pA.f۱۰۰۴۵i;
        return j3.v0(iMax, iMax2, x.f۶۸۷۸h, new C۰۷۴۱a(r3, f3, iS, iMax, iS2, pA, iMax2));
    }
}
