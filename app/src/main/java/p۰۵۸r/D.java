package p۰۵۸r;

import E.C۰۰۶۵b0;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import Z1.x;
import p۰۴۵m2.j;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۴t;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۵۹r0.c;
import p۰۵۹r0.f;
import p۰۵۹r0.g;
import p۰۵۹r0.h;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC۰۷۳۴t, c, f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f۱۰۱۳۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۱۳۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۱۳۸d;

    public D(Z z3) {
        this.f۱۰۱۳۶b = z3;
        X x3 = X.f۲۷۲۶m;
        this.f۱۰۱۳۷c = C۰۱۸۱d.O(z3, x3);
        this.f۱۰۱۳۸d = C۰۱۸۱d.O(z3, x3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D) {
            return j.a(((D) obj).f۱۰۱۳۶b, this.f۱۰۱۳۶b);
        }
        return false;
    }

    @Override // p۰۵۹r0.c
    public final void f(g gVar) {
        Z z3 = (Z) gVar.a(c0.f۱۰۲۲۱a);
        Z z4 = this.f۱۰۱۳۶b;
        this.f۱۰۱۳۷c.setValue(new C۰۷۶۴y(z4, z3));
        this.f۱۰۱۳۸d.setValue(new W(z3, z4));
    }

    @Override // p۰۵۹r0.f
    public final h getKey() {
        return c0.f۱۰۲۲۱a;
    }

    @Override // p۰۵۹r0.f
    public final Object getValue() {
        return (Z) this.f۱۰۱۳۸d.getValue();
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۴t
    public final I h(J j3, G g3, long j4) {
        C۰۱۹۸l0 r3 = this.f۱۰۱۳۷c;
        int iB = ((Z) r3.getValue()).b(j3, j3.getLayoutDirection());
        int iA = ((Z) r3.getValue()).a(j3);
        int iC = ((Z) r3.getValue()).c(j3, j3.getLayoutDirection()) + iB;
        int iD = ((Z) r3.getValue()).d(j3) + iA;
        P pA = g3.a(p۰۳۶k0.c.o0(-iC, -iD, j4));
        return j3.v0(p۰۳۶k0.c.R(pA.f۱۰۰۴۴h + iC, j4), p۰۳۶k0.c.Q(pA.f۱۰۰۴۵i + iD, j4), x.f۶۸۷۸h, new C۰۰۶۵b0(pA, iB, iA, 2));
    }

    public final int hashCode() {
        return this.f۱۰۱۳۶b.hashCode();
    }
}
