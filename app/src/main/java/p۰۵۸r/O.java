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
public final class O extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public M f۱۰۱۶۵u;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        float f3 = 0;
        if (Float.compare(this.f۱۰۱۶۵u.c(j3.getLayoutDirection()), f3) < 0 || Float.compare(this.f۱۰۱۶۵u.d(), f3) < 0 || Float.compare(this.f۱۰۱۶۵u.a(j3.getLayoutDirection()), f3) < 0 || Float.compare(this.f۱۰۱۶۵u.b(), f3) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
        int iL = j3.l(this.f۱۰۱۶۵u.a(j3.getLayoutDirection())) + j3.l(this.f۱۰۱۶۵u.c(j3.getLayoutDirection()));
        int iL2 = j3.l(this.f۱۰۱۶۵u.b()) + j3.l(this.f۱۰۱۶۵u.d());
        P pA = g3.a(c.o0(-iL, -iL2, j4));
        return j3.v0(c.R(pA.f۱۰۰۴۴h + iL, j4), c.Q(pA.f۱۰۰۴۵i + iL2, j4), x.f۶۸۷۸h, new q(pA, j3, this, 16));
    }
}
