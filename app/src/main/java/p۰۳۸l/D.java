package p۰۳۸l;

import B2.q;
import N0.h;
import N0.j;
import N0.k;
import T.b;
import T.d;
import T.i;
import T.p;
import Z1.x;
import p۰۳۶k0.c;
import p۰۴۱l2.a;
import p۰۴۲m.Z;
import p۰۴۲m.a0;
import p۰۴۲m.g0;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public a f۸۷۴۰A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public w f۸۷۴۱B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public i f۸۷۴۲D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final C f۸۷۴۳E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final C f۸۷۴۴F;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public g0 f۸۷۴۵u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public a0 f۸۷۴۸x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public E f۸۷۴۹y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public F f۸۷۵۰z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a0 f۸۷۴۶v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a0 f۸۷۴۷w = null;
    public long C = s.f۸۸۱۹a;

    public D(g0 g0Var, a0 a0Var, E e3, F f3, a aVar, w wVar) {
        this.f۸۷۴۵u = g0Var;
        this.f۸۷۴۸x = a0Var;
        this.f۸۷۴۹y = e3;
        this.f۸۷۵۰z = f3;
        this.f۸۷۴۰A = aVar;
        this.f۸۷۴۱B = wVar;
        c.d(0, 0, 15);
        this.f۸۷۴۳E = new C(this, 1);
        this.f۸۷۴۴F = new C(this, 2);
    }

    @Override // T.p
    public final void A0() {
        this.C = s.f۸۸۱۹a;
    }

    public final d I0() {
        P p3;
        if (this.f۸۷۴۵u.f().a(v.f۸۸۳۰h, v.f۸۸۳۱i)) {
            this.f۸۷۴۹y.f۸۷۵۲a.getClass();
            p3 = this.f۸۷۵۰z.f۸۷۵۵a;
        } else {
            this.f۸۷۵۰z.f۸۷۵۵a.getClass();
            p3 = this.f۸۷۴۹y.f۸۷۵۲a;
        }
        p3.getClass();
        return null;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int d(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return g3.M(i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int e(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return g3.c(i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int g(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return g3.V(i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        P p3;
        Z zA;
        long j5;
        long jA;
        Object obj = null;
        if (this.f۸۷۴۵u.c() == this.f۸۷۴۵u.f۹۱۱۵d.getValue()) {
            this.f۸۷۴۲D = null;
        } else if (this.f۸۷۴۲D == null) {
            I0();
            this.f۸۷۴۲D = b.f۶۴۴۱h;
        }
        boolean zH = j3.H();
        x xVar = x.f۶۸۷۸h;
        if (zH) {
            P pA = g3.a(j4);
            long jM = p۰۰۰a.a.m(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i);
            this.C = jM;
            return j3.v0((int) (jM >> 32), (int) (4294967295L & jM), xVar, new A.i(pA, 4));
        }
        if (!((Boolean) this.f۸۷۴۰A.invoke()).booleanValue()) {
            P pA2 = g3.a(j4);
            return j3.v0(pA2.f۱۰۰۴۴h, pA2.f۱۰۰۴۵i, xVar, new A.i(pA2, 5));
        }
        w wVar = this.f۸۷۴۱B;
        a0 a0Var = wVar.f۸۸۳۴a;
        E e3 = wVar.f۸۸۳۷d;
        F f3 = wVar.f۸۸۳۸e;
        Z zA2 = a0Var != null ? a0Var.a(new x(e3, f3, 0), new x(e3, f3, 1)) : null;
        a0 a0Var2 = wVar.f۸۸۳۵b;
        Z zA3 = a0Var2 != null ? a0Var2.a(new x(e3, f3, 2), new x(e3, f3, 3)) : null;
        if (wVar.f۸۸۳۶c.c() == v.f۸۸۳۰h) {
            e3.f۸۷۵۲a.getClass();
            p3 = f3.f۸۷۵۵a;
        } else {
            f3.f۸۷۵۵a.getClass();
            p3 = e3.f۸۷۵۲a;
        }
        p3.getClass();
        a0 a0Var3 = wVar.f۸۸۳۹f;
        q qVar = new q(zA2, zA3, a0Var3 != null ? a0Var3.a(t.f۸۸۲۳m, new q(obj, e3, f3, 10)) : null, 9);
        P pA3 = g3.a(j4);
        long jM2 = p۰۰۰a.a.m(pA3.f۱۰۰۴۴h, pA3.f۱۰۰۴۵i);
        long j6 = j.a(this.C, s.f۸۸۱۹a) ^ true ? this.C : jM2;
        a0 a0Var4 = this.f۸۷۴۶v;
        if (a0Var4 != null) {
            zA = a0Var4.a(this.f۸۷۴۳E, new B(this, j6, 0));
        } else {
            zA = null;
        }
        if (zA != null) {
            jM2 = ((j) zA.getValue()).f۴۶۰۶a;
        }
        long jO = c.O(j4, jM2);
        a0 a0Var5 = this.f۸۷۴۷w;
        long j7 = a0Var5 != null ? ((h) a0Var5.a(t.f۸۸۲۴n, new C(this, j6)).getValue()).f۴۶۰۰a : 0L;
        a0 a0Var6 = this.f۸۷۴۸x;
        if (a0Var6 != null) {
            j5 = ((h) a0Var6.a(this.f۸۷۴۴F, new B(this, j6, 1)).getValue()).f۴۶۰۰a;
        } else {
            j5 = 0;
        }
        i iVar = this.f۸۷۴۲D;
        if (iVar != null) {
            jA = iVar.a(j6, jO, k.f۴۶۰۷h);
        } else {
            jA = 0;
        }
        return j3.v0((int) (jO >> 32), (int) (4294967295L & jO), xVar, new A(pA3, h.c(jA, j5), j7, qVar, 0));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int i(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return g3.A(i3);
    }
}
