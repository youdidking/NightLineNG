package p۰۵۸r;

import B2.q;
import T.p;
import Z1.x;
import p۰۳۶k0.c;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: loaded from: classes.dex */
public final class L extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f۱۰۱۵۶u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f۱۰۱۵۷v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f۱۰۱۵۸w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f۱۰۱۵۹x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f۱۰۱۶۰y;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        int iL = j3.l(this.f۱۰۱۵۸w) + j3.l(this.f۱۰۱۵۶u);
        int iL2 = j3.l(this.f۱۰۱۵۹x) + j3.l(this.f۱۰۱۵۷v);
        P pA = g3.a(c.o0(-iL, -iL2, j4));
        return j3.v0(c.R(pA.f۱۰۰۴۴h + iL, j4), c.Q(pA.f۱۰۰۴۵i + iL2, j4), x.f۶۸۷۸h, new q(this, pA, j3, 15));
    }
}
