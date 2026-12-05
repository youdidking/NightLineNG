package p۰۵۸r;

import A.i;
import N0.a;
import T.p;
import Z1.x;
import p۰۳۶k0.c;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: loaded from: classes.dex */
public final class G extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f۱۰۱۴۵u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۱۰۱۴۶v;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int d(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return this.f۱۰۱۴۵u == 1 ? g3.A(i3) : g3.M(i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int e(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return g3.c(i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int g(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return g3.V(i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, p۰۵۶q0.G g3, long j4) {
        int iA = this.f۱۰۱۴۵u == 1 ? g3.A(a.g(j4)) : g3.M(a.g(j4));
        if (iA < 0) {
            iA = 0;
        }
        if (iA >= 0) {
            long jS = c.S(iA, iA, 0, Integer.MAX_VALUE);
            if (this.f۱۰۱۴۶v) {
                jS = c.P(j4, jS);
            }
            P pA = g3.a(jS);
            return j3.v0(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i, x.f۶۸۷۸h, new i(pA, 8));
        }
        c.z0("width(" + iA + ") must be >= 0");
        throw null;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int i(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return this.f۱۰۱۴۵u == 1 ? g3.A(i3) : g3.M(i3);
    }
}
