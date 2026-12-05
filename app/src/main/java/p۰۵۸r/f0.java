package p۰۵۸r;

import N0.a;
import T.p;
import X.k;
import Z1.x;
import p۰۳۶k0.c;
import p۰۴۱l2.e;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f۱۰۲۳۶u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۱۰۲۳۷v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e f۱۰۲۳۸w;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        P pA = g3.a(c.c(this.f۱۰۲۳۶u != 1 ? 0 : a.j(j4), (this.f۱۰۲۳۶u == 1 || !this.f۱۰۲۳۷v) ? a.h(j4) : Integer.MAX_VALUE, this.f۱۰۲۳۶u == 2 ? a.i(j4) : 0, (this.f۱۰۲۳۶u == 2 || !this.f۱۰۲۳۷v) ? a.g(j4) : Integer.MAX_VALUE));
        int iS = k.s(pA.f۱۰۰۴۴h, a.j(j4), a.h(j4));
        int iS2 = k.s(pA.f۱۰۰۴۵i, a.i(j4), a.g(j4));
        return j3.v0(iS, iS2, x.f۶۸۷۸h, new e0(this, iS, pA, iS2, j3));
    }
}
