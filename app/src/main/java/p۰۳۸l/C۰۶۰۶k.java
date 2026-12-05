package p۰۳۸l;

import B.C۰۰۲۶x;
import E.C0;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import N0.j;
import Z1.x;
import p۰۰۰a.a;
import p۰۴۲m.a0;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.InterfaceC۰۷۳۴t;
import p۰۵۶q0.J;
import p۰۵۶q0.P;

/* JADX INFO: renamed from: l.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۰۶k implements InterfaceC۰۷۳۴t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f۸۷۹۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y0 f۸۷۹۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C۰۶۰۷l f۸۷۹۷d;

    public C۰۶۰۶k(C۰۶۰۷l r3, a0 a0Var, InterfaceC۰۱۸۲d0 r4) {
        this.f۸۷۹۷d = r3;
        this.f۸۷۹۵b = a0Var;
        this.f۸۷۹۶c = r4;
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۴t
    public final int d(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return g3.M(i3);
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۴t
    public final int e(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return g3.c(i3);
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۴t
    public final int g(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return g3.V(i3);
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۴t
    public final I h(J j3, G g3, long j4) {
        P pA = g3.a(j4);
        C۰۶۰۷l r8 = this.f۸۷۹۷d;
        long jM = j3.H() ? a.m(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i) : ((j) this.f۸۷۹۵b.a(new C۰۰۲۶x(r8, 21, this), new C0(20, r8)).getValue()).f۴۶۰۶a;
        return j3.v0((int) (jM >> 32), (int) (4294967295L & jM), x.f۶۸۷۸h, new C۰۶۰۵j(r8, pA, jM));
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۴t
    public final int i(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return g3.A(i3);
    }
}
