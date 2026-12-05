package p۰۶۲s0;

import B1.c;
import J.d;
import N0.a;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۵۶q0.O;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۶۵t0.r;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f۱۰۶۰۳a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f۱۰۶۰۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۱۰۶۰۶d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f۱۰۶۱۱i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f۱۰۶۰۴b = new s(21);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f۱۰۶۰۷e = new s(24);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f۱۰۶۰۸f = new d(new E[16]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f۱۰۶۰۹g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f۱۰۶۱۰h = new d(new S[16]);

    public T(E e3) {
        this.f۱۰۶۰۳a = e3;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public static boolean b(E e3, a aVar) {
        boolean zZ0;
        E e4 = e3.f۱۰۴۸۲j;
        if (e4 == null) {
            return false;
        }
        N n3 = e3.f۱۰۴۷۰D;
        if (aVar == null) {
            J j3 = n3.f۱۰۵۸۴s;
            a aVar2 = j3 != null ? j3.f۱۰۵۲۷t : null;
            if (aVar2 == null || e4 == null) {
                zZ0 = false;
            } else {
                j.c(j3);
                zZ0 = j3.z0(aVar2.f۴۵۹۱a);
            }
        } else if (e4 != null) {
            J j4 = n3.f۱۰۵۸۴s;
            j.c(j4);
            zZ0 = j4.z0(aVar.f۴۵۹۱a);
        } else {
            zZ0 = false;
        }
        E eS = e3.s();
        if (zZ0 && eS != null) {
            if (eS.f۱۰۴۸۲j == null) {
                E.U(eS, false, 3);
            } else if (e3.q() == 1) {
                E.S(eS, false, 3);
            } else if (e3.q() == 2) {
                eS.Q(false);
            }
        }
        return zZ0;
    }

    public static boolean c(E e3, a aVar) {
        boolean zL = aVar != null ? e3.L(aVar) : E.M(e3);
        E eS = e3.s();
        if (zL && eS != null) {
            int i3 = e3.f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۵۳r;
            if (i3 == 1) {
                E.U(eS, false, 3);
            } else if (i3 == 2) {
                eS.T(false);
            }
        }
        return zL;
    }

    public static boolean h(E e3) {
        return e3.f۱۰۴۷۰D.f۱۰۵۶۹d && i(e3);
    }

    public static boolean i(E e3) {
        K k2 = e3.f۱۰۴۷۰D.f۱۰۵۸۳r;
        return k2.f۱۰۵۵۳r == 1 || k2.f۱۰۵۳۵B.f();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z3) {
        Object[] objArr;
        s sVar = this.f۱۰۶۰۷e;
        if (z3) {
            d dVar = (d) sVar.f۱۲۳۰۵i;
            dVar.h();
            E e3 = this.f۱۰۶۰۳a;
            dVar.b(e3);
            e3.f۱۰۴۷۶J = true;
        }
        f0 f0Var = f0.f۱۰۶۸۳b;
        d dVar2 = (d) sVar.f۱۲۳۰۵i;
        dVar2.q(f0Var);
        int i3 = dVar2.f۴۰۱۵j;
        E[] eArr = (E[]) sVar.f۱۲۳۰۶j;
        if (eArr != null) {
            int length = eArr.length;
            objArr = eArr;
            if (length < i3) {
                objArr = new E[Math.max(16, i3)];
            }
        } else {
            objArr = new E[Math.max(16, i3)];
        }
        sVar.f۱۲۳۰۶j = null;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = dVar2.f۴۰۱۳h[i4];
        }
        dVar2.h();
        for (int i5 = i3 - 1; -1 < i5; i5--) {
            E e4 = objArr[i5];
            j.c(e4);
            if (e4.f۱۰۴۷۶J) {
                s.w(e4);
            }
        }
        sVar.f۱۲۳۰۶j = objArr;
    }

    public final void d() {
        d dVar = this.f۱۰۶۱۰h;
        if (dVar.m()) {
            int i3 = dVar.f۴۰۱۵j;
            if (i3 > 0) {
                Object[] objArr = dVar.f۴۰۱۳h;
                int i4 = 0;
                do {
                    S s3 = (S) objArr[i4];
                    if (s3.f۱۰۶۰۰a.D()) {
                        boolean z3 = s3.f۱۰۶۰۱b;
                        boolean z4 = s3.f۱۰۶۰۲c;
                        E e3 = s3.f۱۰۶۰۰a;
                        if (z3) {
                            E.S(e3, z4, 2);
                        } else {
                            E.U(e3, z4, 2);
                        }
                    }
                    i4++;
                } while (i4 < i3);
            }
            dVar.h();
        }
    }

    public final void e(E e3) {
        d dVarV = e3.v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e4 = (E) objArr[i4];
                if (j.a(e4.F(), Boolean.TRUE) && !e4.f۱۰۴۷۷K) {
                    if (this.f۱۰۶۰۴b.u(e4, true)) {
                        e4.G();
                    }
                    e(e4);
                }
                i4++;
            } while (i4 < i3);
        }
    }

    public final void f(E e3, boolean z3) {
        s sVar = this.f۱۰۶۰۴b;
        if (((s0) ((B.T) (z3 ? sVar.f۱۲۳۰۵i : sVar.f۱۲۳۰۶j)).f۲۱۷d).isEmpty()) {
            return;
        }
        if (!this.f۱۰۶۰۵c) {
            Y0.d.R("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        if (!(z3 ? e3.f۱۰۴۷۰D.f۱۰۵۷۲g : e3.f۱۰۴۷۰D.f۱۰۵۶۹d)) {
            g(e3, z3);
        } else {
            Y0.d.Q("node not yet measured");
            throw null;
        }
    }

    public final void g(E e3, boolean z3) {
        J j3;
        F f3;
        d dVarV = e3.v();
        int i3 = dVarV.f۴۰۱۵j;
        s sVar = this.f۱۰۶۰۴b;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e4 = (E) objArr[i4];
                if ((!z3 && i(e4)) || (z3 && (e4.q() == 1 || ((j3 = e4.f۱۰۴۷۰D.f۱۰۵۸۴s) != null && (f3 = j3.f۱۰۵۳۲y) != null && f3.f())))) {
                    boolean zP = AbstractC۰۷۷۲g.p(e4);
                    N n3 = e4.f۱۰۴۷۰D;
                    if (zP && !z3) {
                        if (n3.f۱۰۵۷۲g && sVar.u(e4, true)) {
                            m(e4, true, false);
                        } else {
                            f(e4, true);
                        }
                    }
                    if ((z3 ? n3.f۱۰۵۷۲g : n3.f۱۰۵۶۹d) && sVar.u(e4, z3)) {
                        m(e4, z3, false);
                    }
                    if (!(z3 ? n3.f۱۰۵۷۲g : n3.f۱۰۵۶۹d)) {
                        g(e4, z3);
                    }
                }
                i4++;
            } while (i4 < i3);
        }
        N n4 = e3.f۱۰۴۷۰D;
        if ((z3 ? n4.f۱۰۵۷۲g : n4.f۱۰۵۶۹d) && sVar.u(e3, z3)) {
            m(e3, z3, false);
        }
    }

    public final boolean j(r rVar) {
        boolean z3;
        E e3;
        s sVar = this.f۱۰۶۰۴b;
        E e4 = this.f۱۰۶۰۳a;
        if (!e4.D()) {
            Y0.d.Q("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!e4.E()) {
            Y0.d.Q("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.f۱۰۶۰۵c)) {
            Y0.d.Q("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i3 = 0;
        if (this.f۱۰۶۱۱i != null) {
            this.f۱۰۶۰۵c = true;
            this.f۱۰۶۰۶d = true;
            try {
                if (sVar.E()) {
                    z3 = false;
                    while (true) {
                        boolean zE = sVar.E();
                        B.T t3 = (B.T) sVar.f۱۲۳۰۵i;
                        if (!zE) {
                            break;
                        }
                        boolean z4 = !((s0) t3.f۲۱۷d).isEmpty();
                        if (z4) {
                            e3 = (E) ((s0) t3.f۲۱۷d).first();
                        } else {
                            t3 = (B.T) sVar.f۱۲۳۰۶j;
                            e3 = (E) ((s0) t3.f۲۱۷d).first();
                        }
                        t3.i(e3);
                        boolean zM = m(e3, z4, true);
                        if (e3 == e4 && zM) {
                            z3 = true;
                        }
                    }
                    if (rVar != null) {
                        rVar.invoke();
                    }
                } else {
                    z3 = false;
                }
                this.f۱۰۶۰۵c = false;
                this.f۱۰۶۰۶d = false;
            } catch (Throwable th) {
                this.f۱۰۶۰۵c = false;
                this.f۱۰۶۰۶d = false;
                throw th;
            }
        } else {
            z3 = false;
        }
        d dVar = this.f۱۰۶۰۸f;
        int i4 = dVar.f۴۰۱۵j;
        if (i4 > 0) {
            Object[] objArr = dVar.f۴۰۱۳h;
            do {
                ((E) objArr[i3]).J();
                i3++;
            } while (i3 < i4);
        }
        dVar.h();
        return z3;
    }

    public final void k(E e3, long j3) {
        if (e3.f۱۰۴۷۷K) {
            return;
        }
        E e4 = this.f۱۰۶۰۳a;
        if (!(!e3.equals(e4))) {
            Y0.d.Q("measureAndLayout called on root");
            throw null;
        }
        if (!e4.D()) {
            Y0.d.Q("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!e4.E()) {
            Y0.d.Q("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.f۱۰۶۰۵c)) {
            Y0.d.Q("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i3 = 0;
        if (this.f۱۰۶۱۱i != null) {
            this.f۱۰۶۰۵c = true;
            this.f۱۰۶۰۶d = false;
            try {
                s sVar = this.f۱۰۶۰۴b;
                ((B.T) sVar.f۱۲۳۰۵i).i(e3);
                ((B.T) sVar.f۱۲۳۰۶j).i(e3);
                boolean zB = b(e3, new a(j3));
                N n3 = e3.f۱۰۴۷۰D;
                if ((zB || n3.f۱۰۵۷۳h) && j.a(e3.F(), Boolean.TRUE)) {
                    e3.G();
                }
                e(e3);
                c(e3, new a(j3));
                if (n3.f۱۰۵۷۰e && e3.E()) {
                    e3.P();
                    ((d) this.f۱۰۶۰۷e.f۱۲۳۰۵i).b(e3);
                    e3.f۱۰۴۷۶J = true;
                }
                d();
                this.f۱۰۶۰۵c = false;
                this.f۱۰۶۰۶d = false;
            } catch (Throwable th) {
                this.f۱۰۶۰۵c = false;
                this.f۱۰۶۰۶d = false;
                throw th;
            }
        }
        d dVar = this.f۱۰۶۰۸f;
        int i4 = dVar.f۴۰۱۵j;
        if (i4 > 0) {
            Object[] objArr = dVar.f۴۰۱۳h;
            do {
                ((E) objArr[i3]).J();
                i3++;
            } while (i3 < i4);
        }
        dVar.h();
    }

    public final void l() {
        s sVar = this.f۱۰۶۰۴b;
        if (sVar.E()) {
            E e3 = this.f۱۰۶۰۳a;
            if (!e3.D()) {
                Y0.d.Q("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!e3.E()) {
                Y0.d.Q("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (!(!this.f۱۰۶۰۵c)) {
                Y0.d.Q("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.f۱۰۶۱۱i != null) {
                this.f۱۰۶۰۵c = true;
                this.f۱۰۶۰۶d = false;
                try {
                    if (!((s0) ((B.T) sVar.f۱۲۳۰۵i).f۲۱۷d).isEmpty()) {
                        if (e3.f۱۰۴۸۲j != null) {
                            o(e3, true);
                        } else {
                            n(e3);
                        }
                    }
                    o(e3, false);
                } finally {
                    this.f۱۰۶۰۵c = false;
                    this.f۱۰۶۰۶d = false;
                }
            }
        }
    }

    public final boolean m(E e3, boolean z3, boolean z4) {
        a aVar;
        O placementScope;
        C۰۷۸۵u r8;
        E eS;
        J j3;
        F f3;
        J j4;
        F f4;
        boolean zB = false;
        if (e3.f۱۰۴۷۷K) {
            return false;
        }
        boolean zE = e3.E();
        N n3 = e3.f۱۰۴۷۰D;
        if (zE || n3.f۱۰۵۸۳r.f۱۰۵۳۴A || h(e3) || j.a(e3.F(), Boolean.TRUE) || ((n3.f۱۰۵۷۲g && (e3.q() == 1 || ((j4 = n3.f۱۰۵۸۴s) != null && (f4 = j4.f۱۰۵۳۲y) != null && f4.f()))) || n3.f۱۰۵۸۳r.f۱۰۵۳۵B.f() || ((j3 = n3.f۱۰۵۸۴s) != null && (f3 = j3.f۱۰۵۳۲y) != null && f3.f()))) {
            E e4 = this.f۱۰۶۰۳a;
            if (e3 == e4) {
                aVar = this.f۱۰۶۱۱i;
                j.c(aVar);
            } else {
                aVar = null;
            }
            if (z3) {
                zB = n3.f۱۰۵۷۲g ? b(e3, aVar) : false;
                if (z4 && ((zB || n3.f۱۰۵۷۳h) && j.a(e3.F(), Boolean.TRUE))) {
                    e3.G();
                }
            } else {
                boolean zC = n3.f۱۰۵۶۹d ? c(e3, aVar) : false;
                if (z4 && n3.f۱۰۵۷۰e && (e3 == e4 || ((eS = e3.s()) != null && eS.E() && n3.f۱۰۵۸۳r.f۱۰۵۳۴A))) {
                    if (e3 == e4) {
                        if (e3.f۱۰۴۷۸L == 3) {
                            e3.g();
                        }
                        E eS2 = e3.s();
                        if (eS2 == null || (r8 = (C۰۷۸۵u) eS2.C.f۲۸۵۳c) == null || (placementScope = r8.f۱۰۵۹۱p) == null) {
                            placementScope = ((C۰۸۴۵t) H.a(e3)).getPlacementScope();
                        }
                        O.f(placementScope, n3.f۱۰۵۸۳r, 0, 0);
                    } else {
                        e3.P();
                    }
                    ((d) this.f۱۰۶۰۷e.f۱۲۳۰۵i).b(e3);
                    e3.f۱۰۴۷۶J = true;
                }
                zB = zC;
            }
            d();
        }
        return zB;
    }

    public final void n(E e3) {
        d dVarV = e3.v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e4 = (E) objArr[i4];
                if (i(e4)) {
                    if (AbstractC۰۷۷۲g.p(e4)) {
                        o(e4, true);
                    } else {
                        n(e4);
                    }
                }
                i4++;
            } while (i4 < i3);
        }
    }

    public final void o(E e3, boolean z3) {
        a aVar;
        if (e3.f۱۰۴۷۷K) {
            return;
        }
        if (e3 == this.f۱۰۶۰۳a) {
            aVar = this.f۱۰۶۱۱i;
            j.c(aVar);
        } else {
            aVar = null;
        }
        if (z3) {
            b(e3, aVar);
        } else {
            c(e3, aVar);
        }
    }

    public final boolean p(E e3, boolean z3) {
        int iC = AbstractC۰۶۲۱j.c(e3.f۱۰۴۷۰D.f۱۰۵۶۸c);
        if (iC == 0 || iC == 1) {
            return false;
        }
        if (iC == 2 || iC == 3) {
            this.f۱۰۶۱۰h.b(new S(e3, false, z3));
            return false;
        }
        if (iC != 4) {
            throw new c();
        }
        N n3 = e3.f۱۰۴۷۰D;
        if (n3.f۱۰۵۶۹d && !z3) {
            return false;
        }
        n3.f۱۰۵۶۹d = true;
        if (e3.f۱۰۴۷۷K) {
            return false;
        }
        if (!e3.E() && !h(e3)) {
            return false;
        }
        E eS = e3.s();
        if (eS == null || !eS.f۱۰۴۷۰D.f۱۰۵۶۹d) {
            this.f۱۰۶۰۴b.p(e3, false);
        }
        return !this.f۱۰۶۰۶d;
    }

    public final void q(long j3) {
        a aVar = this.f۱۰۶۱۱i;
        if (aVar == null ? false : a.b(aVar.f۴۵۹۱a, j3)) {
            return;
        }
        if (!(!this.f۱۰۶۰۵c)) {
            Y0.d.Q("updateRootConstraints called while measuring");
            throw null;
        }
        this.f۱۰۶۱۱i = new a(j3);
        E e3 = this.f۱۰۶۰۳a;
        E e4 = e3.f۱۰۴۸۲j;
        N n3 = e3.f۱۰۴۷۰D;
        if (e4 != null) {
            n3.f۱۰۵۷۲g = true;
        }
        n3.f۱۰۵۶۹d = true;
        this.f۱۰۶۰۴b.p(e3, e4 != null);
    }
}
