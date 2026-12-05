package p۰۶۲s0;

import E.C۰۱۳۶z0;
import J.d;
import N0.a;
import N0.h;
import p۰۰۹d0.b;
import p۰۳۸l.H;
import p۰۴۱l2.c;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۶q0.G;
import p۰۵۶q0.P;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class J extends P implements G, InterfaceC۰۷۶۷b, V {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f۱۰۵۱۶B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Object f۱۰۵۱۷D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f۱۰۵۱۸E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final /* synthetic */ N f۱۰۵۱۹F;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۱۰۵۲۰m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f۱۰۵۲۴q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f۱۰۵۲۵r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f۱۰۵۲۶s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a f۱۰۵۲۷t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f۱۰۵۲۹v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b f۱۰۵۳۰w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f۱۰۵۳۱x;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۱۰۵۲۱n = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۱۰۵۲۲o = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f۱۰۵۲۳p = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f۱۰۵۲۸u = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final F f۱۰۵۳۲y = new F(this, 1);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final d f۱۰۵۳۳z = new d(new J[16]);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f۱۰۵۱۵A = true;
    public boolean C = true;

    public J(N n3) {
        this.f۱۰۵۱۹F = n3;
        this.f۱۰۵۱۷D = n3.f۱۰۵۸۳r.f۱۰۵۶۰y;
    }

    @Override // p۰۵۶q0.G
    public final int A(int i3) {
        w0();
        Q qO0 = this.f۱۰۵۱۹F.a().O0();
        j.c(qO0);
        return qO0.A(i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۶۷b
    public final C۰۷۸۵u G() {
        return (C۰۷۸۵u) this.f۱۰۵۱۹F.f۱۰۵۶۶a.C.f۲۸۵۳c;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۶۷b
    public final void K() {
        E.S(this.f۱۰۵۱۹F.f۱۰۵۶۶a, false, 7);
    }

    @Override // p۰۵۶q0.G
    public final int M(int i3) {
        w0();
        Q qO0 = this.f۱۰۵۱۹F.a().O0();
        j.c(qO0);
        return qO0.M(i3);
    }

    @Override // p۰۵۶q0.G
    public final int V(int i3) {
        w0();
        Q qO0 = this.f۱۰۵۱۹F.a().O0();
        j.c(qO0);
        return qO0.V(i3);
    }

    @Override // p۰۵۶q0.P
    public final int Z(C۰۷۲۹n r7) {
        N n3 = this.f۱۰۵۱۹F;
        E eS = n3.f۱۰۵۶۶a.s();
        int i3 = eS != null ? eS.f۱۰۴۷۰D.f۱۰۵۶۸c : 0;
        F f3 = this.f۱۰۵۳۲y;
        if (i3 == 2) {
            f3.f۱۰۵۰۱c = true;
        } else {
            E eS2 = n3.f۱۰۵۶۶a.s();
            if ((eS2 != null ? eS2.f۱۰۴۷۰D.f۱۰۵۶۸c : 0) == 4) {
                f3.f۱۰۵۰۲d = true;
            }
        }
        this.f۱۰۵۲۴q = true;
        Q qO0 = n3.a().O0();
        j.c(qO0);
        int iZ = qO0.Z(r7);
        this.f۱۰۵۲۴q = false;
        return iZ;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // p۰۵۶q0.G
    public final P a(long j3) {
        N n3 = this.f۱۰۵۱۹F;
        E eS = n3.f۱۰۵۶۶a.s();
        int i3 = eS != null ? eS.f۱۰۴۷۰D.f۱۰۵۶۸c : 0;
        int i4 = 2;
        E e3 = n3.f۱۰۵۶۶a;
        if (i3 == 2) {
            n3.f۱۰۵۶۷b = false;
        } else {
            E eS2 = e3.s();
            if ((eS2 != null ? eS2.f۱۰۴۷۰D.f۱۰۵۶۸c : 0) == 4) {
                n3.f۱۰۵۶۷b = false;
            }
        }
        E eS3 = e3.s();
        if (eS3 == null) {
            this.f۱۰۵۲۳p = 3;
        } else {
            if (this.f۱۰۵۲۳p != 3 && !e3.f۱۰۴۶۹B) {
                Y0.d.R("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            N n4 = eS3.f۱۰۴۷۰D;
            int iC = AbstractC۰۶۲۱j.c(n4.f۱۰۵۶۸c);
            if (iC == 0 || iC == 1) {
                i4 = 1;
            } else if (iC != 2 && iC != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(H.i(n4.f۱۰۵۶۸c)));
            }
            this.f۱۰۵۲۳p = i4;
        }
        if (e3.f۱۰۴۷۸L == 3) {
            e3.f();
        }
        z0(j3);
        return this;
    }

    @Override // p۰۵۶q0.G
    public final int c(int i3) {
        w0();
        Q qO0 = this.f۱۰۵۱۹F.a().O0();
        j.c(qO0);
        return qO0.c(i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۶۷b
    public final InterfaceC۰۷۶۷b e() {
        N n3;
        E eS = this.f۱۰۵۱۹F.f۱۰۵۶۶a.s();
        if (eS == null || (n3 = eS.f۱۰۴۷۰D) == null) {
            return null;
        }
        return n3.f۱۰۵۸۴s;
    }

    @Override // p۰۵۶q0.P
    public final void e0(long j3, float f3, c cVar) {
        y0(j3, cVar, null);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۶۷b
    public final void g() {
        d dVarV;
        int i3;
        this.f۱۰۵۱۶B = true;
        F f3 = this.f۱۰۵۳۲y;
        f3.i();
        N n3 = this.f۱۰۵۱۹F;
        boolean z3 = n3.f۱۰۵۷۳h;
        E e3 = n3.f۱۰۵۶۶a;
        if (z3 && (i3 = (dVarV = e3.v()).f۴۰۱۵j) > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e4 = (E) objArr[i4];
                if (e4.f۱۰۴۷۰D.f۱۰۵۷۲g && e4.q() == 1) {
                    N n4 = e4.f۱۰۴۷۰D;
                    J j3 = n4.f۱۰۵۸۴s;
                    j.c(j3);
                    J j4 = n4.f۱۰۵۸۴s;
                    a aVar = j4 != null ? j4.f۱۰۵۲۷t : null;
                    j.c(aVar);
                    if (j3.z0(aVar.f۴۵۹۱a)) {
                        E.S(e3, false, 7);
                    }
                }
                i4++;
            } while (i4 < i3);
        }
        Q q3 = G().f۱۰۷۳۴T;
        j.c(q3);
        if (n3.f۱۰۵۷۴i || (!this.f۱۰۵۲۴q && !q3.f۱۰۵۹۰o && n3.f۱۰۵۷۳h)) {
            n3.f۱۰۵۷۳h = false;
            int i5 = n3.f۱۰۵۶۸c;
            n3.f۱۰۵۶۸c = 4;
            h0 h0VarA = H.a(e3);
            n3.g(false);
            j0 snapshotObserver = ((C۰۸۴۵t) h0VarA).getSnapshotObserver();
            C۰۱۳۶z0 r8 = new C۰۱۳۶z0(this, (C۰۷۸۴t) q3, n3, 6);
            snapshotObserver.getClass();
            snapshotObserver.a(e3, e3.f۱۰۴۸۲j != null ? snapshotObserver.f۱۰۷۰۷h : snapshotObserver.f۱۰۷۰۴e, r8);
            n3.f۱۰۵۶۸c = i5;
            if (n3.f۱۰۵۸۰o && q3.f۱۰۵۹۰o) {
                requestLayout();
            }
            n3.f۱۰۵۷۴i = false;
        }
        if (f3.f۱۰۵۰۲d) {
            f3.f۱۰۵۰۳e = true;
        }
        if (f3.f۱۰۵۰۰b && f3.f()) {
            f3.h();
        }
        this.f۱۰۵۱۶B = false;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۶۷b
    public final boolean h() {
        return this.f۱۰۵۳۱x;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۶۷b
    public final F i() {
        return this.f۱۰۵۳۲y;
    }

    public final void m0() {
        boolean z3 = this.f۱۰۵۳۱x;
        this.f۱۰۵۳۱x = true;
        N n3 = this.f۱۰۵۱۹F;
        if (!z3 && n3.f۱۰۵۷۲g) {
            E.S(n3.f۱۰۵۶۶a, true, 6);
        }
        d dVarV = n3.f۱۰۵۶۶a.v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e3 = (E) objArr[i4];
                if (e3.t() != Integer.MAX_VALUE) {
                    J j3 = e3.f۱۰۴۷۰D.f۱۰۵۸۴s;
                    j.c(j3);
                    j3.m0();
                    E.V(e3);
                }
                i4++;
            } while (i4 < i3);
        }
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۶۷b
    public final void n(C۰۷۶۶a r5) {
        d dVarV = this.f۱۰۵۱۹F.f۱۰۵۶۶a.v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                J j3 = ((E) objArr[i4]).f۱۰۴۷۰D.f۱۰۵۸۴s;
                j.c(j3);
                r5.i(j3);
                i4++;
            } while (i4 < i3);
        }
    }

    public final void p0() {
        if (this.f۱۰۵۳۱x) {
            int i3 = 0;
            this.f۱۰۵۳۱x = false;
            d dVarV = this.f۱۰۵۱۹F.f۱۰۵۶۶a.v();
            int i4 = dVarV.f۴۰۱۵j;
            if (i4 > 0) {
                Object[] objArr = dVarV.f۴۰۱۳h;
                do {
                    J j3 = ((E) objArr[i3]).f۱۰۴۷۰D.f۱۰۵۸۴s;
                    j.c(j3);
                    j3.p0();
                    i3++;
                } while (i3 < i4);
            }
        }
    }

    @Override // p۰۵۶q0.P, p۰۵۶q0.G
    public final Object q() {
        return this.f۱۰۵۱۷D;
    }

    public final void q0() {
        d dVarV;
        int i3;
        N n3 = this.f۱۰۵۱۹F;
        if (n3.f۱۰۵۸۲q <= 0 || (i3 = (dVarV = n3.f۱۰۵۶۶a.v()).f۴۰۱۵j) <= 0) {
            return;
        }
        Object[] objArr = dVarV.f۴۰۱۳h;
        int i4 = 0;
        do {
            E e3 = (E) objArr[i4];
            N n4 = e3.f۱۰۴۷۰D;
            if ((n4.f۱۰۵۸۰o || n4.f۱۰۵۸۱p) && !n4.f۱۰۵۷۳h) {
                e3.Q(false);
            }
            J j3 = n4.f۱۰۵۸۴s;
            if (j3 != null) {
                j3.q0();
            }
            i4++;
        } while (i4 < i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۶۷b
    public final void requestLayout() {
        this.f۱۰۵۱۹F.f۱۰۵۶۶a.Q(false);
    }

    @Override // p۰۶۲s0.V
    public final void w(boolean z3) {
        Q qO0;
        N n3 = this.f۱۰۵۱۹F;
        Q qO1 = n3.a().O0();
        if (Boolean.valueOf(z3).equals(qO1 != null ? Boolean.valueOf(qO1.f۱۰۵۸۸m) : null) || (qO0 = n3.a().O0()) == null) {
            return;
        }
        qO0.f۱۰۵۸۸m = z3;
    }

    public final void w0() {
        int i3;
        N n3 = this.f۱۰۵۱۹F;
        E.S(n3.f۱۰۵۶۶a, false, 7);
        E e3 = n3.f۱۰۵۶۶a;
        E eS = e3.s();
        if (eS == null || e3.f۱۰۴۷۸L != 3) {
            return;
        }
        int iC = AbstractC۰۶۲۱j.c(eS.f۱۰۴۷۰D.f۱۰۵۶۸c);
        if (iC != 0) {
            i3 = 2;
            if (iC != 2) {
                i3 = eS.f۱۰۴۷۸L;
            }
        } else {
            i3 = 1;
        }
        e3.f۱۰۴۷۸L = i3;
    }

    public final void x0() {
        N n3;
        int i3;
        this.f۱۰۵۱۸E = true;
        E eS = this.f۱۰۵۱۹F.f۱۰۵۶۶a.s();
        if (!this.f۱۰۵۳۱x) {
            m0();
            if (this.f۱۰۵۲۰m && eS != null) {
                eS.Q(false);
            }
        }
        if (eS == null) {
            this.f۱۰۵۲۲o = 0;
        } else if (!this.f۱۰۵۲۰m && ((i3 = (n3 = eS.f۱۰۴۷۰D).f۱۰۵۶۸c) == 3 || i3 == 4)) {
            if (this.f۱۰۵۲۲o != Integer.MAX_VALUE) {
                Y0.d.R("Place was called on a node which was placed already");
                throw null;
            }
            int i4 = n3.f۱۰۵۷۵j;
            this.f۱۰۵۲۲o = i4;
            n3.f۱۰۵۷۵j = i4 + 1;
        }
        g();
    }

    public final void y0(long j3, c cVar, b bVar) {
        N n3 = this.f۱۰۵۱۹F;
        if (!(!n3.f۱۰۵۶۶a.f۱۰۴۷۷K)) {
            Y0.d.Q("place is called on a deactivated node");
            throw null;
        }
        n3.f۱۰۵۶۸c = 4;
        this.f۱۰۵۲۵r = true;
        this.f۱۰۵۱۸E = false;
        if (!h.a(j3, this.f۱۰۵۲۸u)) {
            if (n3.f۱۰۵۸۱p || n3.f۱۰۵۸۰o) {
                n3.f۱۰۵۷۳h = true;
            }
            q0();
        }
        E e3 = n3.f۱۰۵۶۶a;
        h0 h0VarA = H.a(e3);
        if (n3.f۱۰۵۷۳h || !this.f۱۰۵۳۱x) {
            n3.f(false);
            this.f۱۰۵۳۲y.f۱۰۵۰۵g = false;
            j0 snapshotObserver = ((C۰۸۴۵t) h0VarA).getSnapshotObserver();
            I i3 = new I(n3, h0VarA, j3);
            snapshotObserver.getClass();
            snapshotObserver.a(e3, e3.f۱۰۴۸۲j != null ? snapshotObserver.f۱۰۷۰۶g : snapshotObserver.f۱۰۷۰۵f, i3);
        } else {
            Q qO0 = n3.a().O0();
            j.c(qO0);
            qO0.G0(h.c(j3, qO0.f۱۰۰۴۸l));
            x0();
        }
        this.f۱۰۵۲۸u = j3;
        this.f۱۰۵۲۹v = cVar;
        this.f۱۰۵۳۰w = bVar;
        n3.f۱۰۵۶۸c = 5;
    }

    public final boolean z0(long j3) {
        N n3 = this.f۱۰۵۱۹F;
        E e3 = n3.f۱۰۵۶۶a;
        if (!(!e3.f۱۰۴۷۷K)) {
            Y0.d.Q("measure is called on a deactivated node");
            throw null;
        }
        E eS = e3.s();
        E e4 = n3.f۱۰۵۶۶a;
        e4.f۱۰۴۶۹B = e4.f۱۰۴۶۹B || (eS != null && eS.f۱۰۴۶۹B);
        if (!e4.f۱۰۴۷۰D.f۱۰۵۷۲g) {
            a aVar = this.f۱۰۵۲۷t;
            if (aVar == null ? false : a.b(aVar.f۴۵۹۱a, j3)) {
                h0 h0Var = e4.f۱۰۴۸۸p;
                if (h0Var != null) {
                    ((C۰۸۴۵t) h0Var).f۱۱۳۵۳N.f(e4, true);
                }
                e4.W();
                return false;
            }
        }
        this.f۱۰۵۲۷t = new a(j3);
        i0(j3);
        this.f۱۰۵۳۲y.f۱۰۵۰۴f = false;
        d dVarV = e4.v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                J j4 = ((E) objArr[i4]).f۱۰۴۷۰D.f۱۰۵۸۴s;
                j.c(j4);
                j4.f۱۰۵۳۲y.f۱۰۵۰۱c = false;
                i4++;
            } while (i4 < i3);
        }
        long jM = this.f۱۰۵۲۶s ? this.f۱۰۰۴۶j : p۰۰۰a.a.m(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f۱۰۵۲۶s = true;
        Q qO0 = n3.a().O0();
        if (!(qO0 != null)) {
            Y0.d.R("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        n3.f۱۰۵۶۸c = 2;
        n3.f۱۰۵۷۲g = false;
        j0 snapshotObserver = ((C۰۸۴۵t) H.a(e4)).getSnapshotObserver();
        L l3 = new L(n3, j3);
        snapshotObserver.getClass();
        snapshotObserver.a(e4, e4.f۱۰۴۸۲j != null ? snapshotObserver.f۱۰۷۰۱b : snapshotObserver.f۱۰۷۰۲c, l3);
        n3.f۱۰۵۷۳h = true;
        n3.f۱۰۵۷۴i = true;
        if (AbstractC۰۷۷۲g.p(e4)) {
            n3.f۱۰۵۷۰e = true;
            n3.f۱۰۵۷۱f = true;
        } else {
            n3.f۱۰۵۶۹d = true;
        }
        n3.f۱۰۵۶۸c = 5;
        f0(p۰۰۰a.a.m(qO0.f۱۰۰۴۴h, qO0.f۱۰۰۴۵i));
        return (((int) (jM >> 32)) == qO0.f۱۰۰۴۴h && ((int) (4294967295L & jM)) == qO0.f۱۰۰۴۵i) ? false : true;
    }
}
