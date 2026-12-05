package p۰۶۲s0;

import A.h;
import B.T;
import B.e0;
import C0.u;
import H.C۰۱۹۸l0;
import H.C۰۲۱۴u;
import H.C۰۲۱۸w;
import H.InterfaceC۰۱۹۵k;
import H.InterfaceC۰۲۲۰x;
import J.d;
import N0.a;
import N0.b;
import N0.k;
import T.n;
import T.o;
import T.p;
import T.q;
import android.os.Trace;
import java.util.List;
import p۰۰۱a0.M;
import p۰۰۱a0.r;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۵۶q0.D;
import p۰۵۶q0.H;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۶۵t0.T0;
import p۰۸۷z.s;
import p۰۸۸z0.j;
import p۰۸۸z0.l;

/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC۰۱۹۵k, i0, InterfaceC۰۷۷۶k {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final B f۱۰۴۶۵N = new B("Undefined intrinsics block and it is required");

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final A f۱۰۴۶۶O = new A();

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final u f۱۰۴۶۷P = new u(3);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public InterfaceC۰۲۲۰x f۱۰۴۶۸A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f۱۰۴۶۹B;
    public final C۰۲۱۴u C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final N f۱۰۴۷۰D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public D f۱۰۴۷۱E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public b0 f۱۰۴۷۲F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f۱۰۴۷۳G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public q f۱۰۴۷۴H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public q f۱۰۴۷۵I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f۱۰۴۷۶J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f۱۰۴۷۷K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f۱۰۴۷۸L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f۱۰۴۷۹M;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۱۰۴۸۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۰۴۸۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public E f۱۰۴۸۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۱۰۴۸۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f۱۰۴۸۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f۱۰۴۸۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۱۰۴۸۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public E f۱۰۴۸۷o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h0 f۱۰۴۸۸p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f۱۰۴۸۹q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f۱۰۴۹۰r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j f۱۰۴۹۱s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f۱۰۴۹۲t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f۱۰۴۹۳u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public H f۱۰۴۹۴v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public s f۱۰۴۹۵w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public b f۱۰۴۹۶x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public k f۱۰۴۹۷y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public T0 f۱۰۴۹۸z;

    public E(int i3, int i4, boolean z3) {
        this(l.f۱۲۳۹۲a.addAndGet(1), (i3 & 1) != 0 ? false : z3);
    }

    public static boolean M(E e3) {
        K k2 = e3.f۱۰۴۷۰D.f۱۰۵۸۳r;
        return e3.L(k2.f۱۰۵۵۱p ? new a(k2.f۱۰۰۴۷k) : null);
    }

    public static void S(E e3, boolean z3, int i3) {
        E eS;
        if ((i3 & 1) != 0) {
            z3 = false;
        }
        boolean z4 = (i3 & 2) != 0;
        boolean z5 = (i3 & 4) != 0;
        if (e3.f۱۰۴۸۲j == null) {
            Y0.d.R("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        h0 h0Var = e3.f۱۰۴۸۸p;
        if (h0Var == null || e3.f۱۰۴۹۰r || e3.f۱۰۴۸۰h) {
            return;
        }
        ((C۰۸۴۵t) h0Var).z(e3, true, z3, z4);
        if (z5) {
            J j3 = e3.f۱۰۴۷۰D.f۱۰۵۸۴s;
            p۰۴۵m2.j.c(j3);
            N n3 = j3.f۱۰۵۱۹F;
            E eS2 = n3.f۱۰۵۶۶a.s();
            int i4 = n3.f۱۰۵۶۶a.f۱۰۴۷۸L;
            if (eS2 == null || i4 == 3) {
                return;
            }
            while (eS2.f۱۰۴۷۸L == i4 && (eS = eS2.s()) != null) {
                eS2 = eS;
            }
            int iC = AbstractC۰۶۲۱j.c(i4);
            if (iC == 0) {
                if (eS2.f۱۰۴۸۲j != null) {
                    S(eS2, z3, 6);
                    return;
                } else {
                    U(eS2, z3, 6);
                    return;
                }
            }
            if (iC != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
            if (eS2.f۱۰۴۸۲j != null) {
                eS2.Q(z3);
            } else {
                eS2.T(z3);
            }
        }
    }

    public static void U(E e3, boolean z3, int i3) {
        h0 h0Var;
        E eS;
        if ((i3 & 1) != 0) {
            z3 = false;
        }
        boolean z4 = (i3 & 2) != 0;
        boolean z5 = (i3 & 4) != 0;
        if (e3.f۱۰۴۹۰r || e3.f۱۰۴۸۰h || (h0Var = e3.f۱۰۴۸۸p) == null) {
            return;
        }
        ((C۰۸۴۵t) h0Var).z(e3, false, z3, z4);
        if (z5) {
            N n3 = e3.f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۴۷O;
            E eS2 = n3.f۱۰۵۶۶a.s();
            int i4 = n3.f۱۰۵۶۶a.f۱۰۴۷۸L;
            if (eS2 == null || i4 == 3) {
                return;
            }
            while (eS2.f۱۰۴۷۸L == i4 && (eS = eS2.s()) != null) {
                eS2 = eS;
            }
            int iC = AbstractC۰۶۲۱j.c(i4);
            if (iC == 0) {
                U(eS2, z3, 6);
            } else {
                if (iC != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
                }
                eS2.T(z3);
            }
        }
    }

    public static void V(E e3) {
        int i3 = D.f۱۰۴۶۴a[AbstractC۰۶۲۱j.c(e3.f۱۰۴۷۰D.f۱۰۵۶۸c)];
        N n3 = e3.f۱۰۴۷۰D;
        if (i3 != 1) {
            throw new IllegalStateException("Unexpected state ".concat(p۰۳۸l.H.i(n3.f۱۰۵۶۸c)));
        }
        if (n3.f۱۰۵۷۲g) {
            S(e3, true, 6);
            return;
        }
        if (n3.f۱۰۵۷۳h) {
            e3.Q(true);
        }
        if (n3.f۱۰۵۶۹d) {
            U(e3, true, 6);
        } else if (n3.f۱۰۵۷۰e) {
            e3.T(true);
        }
    }

    public final void A() {
        if (this.f۱۰۴۸۲j != null) {
            S(this, false, 7);
        } else {
            U(this, false, 7);
        }
    }

    public final void B() {
        this.f۱۰۴۹۱s = null;
        ((C۰۸۴۵t) H.a(this)).B();
    }

    public final void C() {
        E e3;
        if (this.f۱۰۴۸۳k > 0) {
            this.f۱۰۴۸۶n = true;
        }
        if (!this.f۱۰۴۸۰h || (e3 = this.f۱۰۴۸۷o) == null) {
            return;
        }
        e3.C();
    }

    public final boolean D() {
        return this.f۱۰۴۸۸p != null;
    }

    public final boolean E() {
        return this.f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۶۱z;
    }

    public final Boolean F() {
        J j3 = this.f۱۰۴۷۰D.f۱۰۵۸۴s;
        if (j3 != null) {
            return Boolean.valueOf(j3.f۱۰۵۳۱x);
        }
        return null;
    }

    public final void G() {
        E eS;
        if (this.f۱۰۴۷۸L == 3) {
            g();
        }
        J j3 = this.f۱۰۴۷۰D.f۱۰۵۸۴s;
        p۰۴۵m2.j.c(j3);
        try {
            j3.f۱۰۵۲۰m = true;
            if (!j3.f۱۰۵۲۵r) {
                Y0.d.R("replace() called on item that was not placed");
                throw null;
            }
            j3.f۱۰۵۱۸E = false;
            boolean z3 = j3.f۱۰۵۳۱x;
            j3.y0(j3.f۱۰۵۲۸u, j3.f۱۰۵۲۹v, j3.f۱۰۵۳۰w);
            if (z3 && !j3.f۱۰۵۱۸E && (eS = j3.f۱۰۵۱۹F.f۱۰۵۶۶a.s()) != null) {
                eS.Q(false);
            }
            j3.f۱۰۵۲۰m = false;
        } catch (Throwable th) {
            j3.f۱۰۵۲۰m = false;
            throw th;
        }
    }

    public final void H(int i3, int i4, int i5) {
        if (i3 == i4) {
            return;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = i3 > i4 ? i3 + i6 : i3;
            int i8 = i3 > i4 ? i4 + i6 : (i4 + i5) - 2;
            s sVar = this.f۱۰۴۸۴l;
            Object objO = ((d) sVar.f۱۲۳۰۵i).o(i7);
            p۰۴۱l2.a aVar = (p۰۴۱l2.a) sVar.f۱۲۳۰۶j;
            aVar.invoke();
            ((d) sVar.f۱۲۳۰۵i).a(i8, (E) objO);
            aVar.invoke();
        }
        K();
        C();
        A();
    }

    public final void I(E e3) {
        if (e3.f۱۰۴۷۰D.f۱۰۵۷۹n > 0) {
            N n3 = this.f۱۰۴۷۰D;
            n3.b(n3.f۱۰۵۷۹n - 1);
        }
        if (this.f۱۰۴۸۸p != null) {
            e3.i();
        }
        e3.f۱۰۴۸۷o = null;
        ((b0) e3.C.f۲۸۵۴d).f۱۰۶۵۷v = null;
        if (e3.f۱۰۴۸۰h) {
            this.f۱۰۴۸۳k--;
            d dVar = (d) e3.f۱۰۴۸۴l.f۱۲۳۰۵i;
            int i3 = dVar.f۴۰۱۵j;
            if (i3 > 0) {
                Object[] objArr = dVar.f۴۰۱۳h;
                int i4 = 0;
                do {
                    ((b0) ((E) objArr[i4]).C.f۲۸۵۴d).f۱۰۶۵۷v = null;
                    i4++;
                } while (i4 < i3);
            }
        }
        C();
        K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2, types: [T.p] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [T.p] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public final void J() {
        p pVar;
        C۰۲۱۴u r3 = this.C;
        C۰۷۸۵u r4 = (C۰۷۸۵u) r3.f۲۸۵۳c;
        boolean zH = c0.h(128);
        if (zH) {
            pVar = r4.f۱۰۷۳۳S;
        } else {
            pVar = r4.f۱۰۷۳۳S.f۶۴۷۴l;
            if (pVar == null) {
                return;
            }
        }
        M m3 = b0.f۱۰۶۳۷N;
        for (p pVarS0 = r4.S0(zH); pVarS0 != null && (pVarS0.f۶۴۷۳k & 128) != 0; pVarS0 = pVarS0.f۶۴۷۵m) {
            if ((pVarS0.f۶۴۷۲j & 128) != 0) {
                ?? F3 = pVarS0;
                ?? dVar = 0;
                while (F3 != 0) {
                    if (F3 instanceof InterfaceC۰۷۸۷w) {
                        ((InterfaceC۰۷۸۷w) F3).w((C۰۷۸۵u) r3.f۲۸۵۳c);
                    } else if ((F3.f۶۴۷۲j & 128) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                        p pVar2 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                        int i3 = 0;
                        F3 = F3;
                        dVar = dVar;
                        while (pVar2 != null) {
                            if ((pVar2.f۶۴۷۲j & 128) != 0) {
                                i3++;
                                dVar = dVar;
                                if (i3 == 1) {
                                    F3 = pVar2;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new d(new p[16]);
                                    }
                                    if (F3 != 0) {
                                        dVar.b(F3);
                                        F3 = 0;
                                    }
                                    dVar.b(pVar2);
                                }
                            }
                            pVar2 = pVar2.f۶۴۷۵m;
                            F3 = F3;
                            dVar = dVar;
                        }
                        if (i3 == 1) {
                        }
                    }
                    F3 = AbstractC۰۷۷۲g.f(dVar);
                }
            }
            if (pVarS0 == pVar) {
                return;
            }
        }
    }

    public final void K() {
        if (!this.f۱۰۴۸۰h) {
            this.f۱۰۴۹۳u = true;
            return;
        }
        E eS = s();
        if (eS != null) {
            eS.K();
        }
    }

    public final boolean L(a aVar) {
        if (aVar == null) {
            return false;
        }
        if (this.f۱۰۴۷۸L == 3) {
            f();
        }
        return this.f۱۰۴۷۰D.f۱۰۵۸۳r.B0(aVar.f۴۵۹۱a);
    }

    public final void N() {
        s sVar = this.f۱۰۴۸۴l;
        int i3 = ((d) sVar.f۱۲۳۰۵i).f۴۰۱۵j;
        while (true) {
            i3--;
            d dVar = (d) sVar.f۱۲۳۰۵i;
            if (-1 >= i3) {
                dVar.h();
                ((p۰۴۱l2.a) sVar.f۱۲۳۰۶j).invoke();
                return;
            }
            I((E) dVar.f۴۰۱۳h[i3]);
        }
    }

    public final void O(int i3, int i4) {
        if (i4 < 0) {
            Y0.d.Q("count (" + i4 + ") must be greater than 0");
            throw null;
        }
        int i5 = (i4 + i3) - 1;
        if (i3 > i5) {
            return;
        }
        while (true) {
            s sVar = this.f۱۰۴۸۴l;
            I((E) ((d) sVar.f۱۲۳۰۵i).f۴۰۱۳h[i5]);
            Object objO = ((d) sVar.f۱۲۳۰۵i).o(i5);
            ((p۰۴۱l2.a) sVar.f۱۲۳۰۶j).invoke();
            if (i5 == i3) {
                return;
            } else {
                i5--;
            }
        }
    }

    public final void P() {
        E eS;
        if (this.f۱۰۴۷۸L == 3) {
            g();
        }
        K k2 = this.f۱۰۴۷۰D.f۱۰۵۸۳r;
        k2.getClass();
        try {
            k2.f۱۰۵۴۸m = true;
            if (!k2.f۱۰۵۵۲q) {
                Y0.d.R("replace called on unplaced item");
                throw null;
            }
            boolean z3 = k2.f۱۰۵۶۱z;
            k2.z0(k2.f۱۰۵۵۵t, k2.f۱۰۵۵۸w, k2.f۱۰۵۵۶u, k2.f۱۰۵۵۷v);
            if (z3 && !k2.f۱۰۵۴۰H && (eS = k2.f۱۰۵۴۷O.f۱۰۵۶۶a.s()) != null) {
                eS.T(false);
            }
            k2.f۱۰۵۴۸m = false;
        } catch (Throwable th) {
            k2.f۱۰۵۴۸m = false;
            throw th;
        }
    }

    public final void Q(boolean z3) {
        h0 h0Var;
        if (this.f۱۰۴۸۰h || (h0Var = this.f۱۰۴۸۸p) == null) {
            return;
        }
        ((C۰۸۴۵t) h0Var).A(this, true, z3);
    }

    @Override // p۰۶۲s0.i0
    public final boolean R() {
        return D();
    }

    public final void T(boolean z3) {
        h0 h0Var;
        if (this.f۱۰۴۸۰h || (h0Var = this.f۱۰۴۸۸p) == null) {
            return;
        }
        ((C۰۸۴۵t) h0Var).A(this, false, z3);
    }

    public final void W() {
        d dVarV = v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e3 = (E) objArr[i4];
                int i5 = e3.f۱۰۴۷۹M;
                e3.f۱۰۴۷۸L = i5;
                if (i5 != 3) {
                    e3.W();
                }
                i4++;
            } while (i4 < i3);
        }
    }

    public final void X(b bVar) {
        if (p۰۴۵m2.j.a(this.f۱۰۴۹۶x, bVar)) {
            return;
        }
        this.f۱۰۴۹۶x = bVar;
        A();
        E eS = s();
        if (eS != null) {
            eS.y();
        }
        z();
        for (p pVar = (p) this.C.f۲۸۵۶f; pVar != null; pVar = pVar.f۶۴۷۵m) {
            if ((pVar.f۶۴۷۲j & 16) != 0) {
                ((m0) pVar).n();
            } else if (pVar instanceof X.b) {
                ((X.b) pVar).I0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [T.p] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final void Y(k kVar) {
        if (this.f۱۰۴۹۷y != kVar) {
            this.f۱۰۴۹۷y = kVar;
            A();
            E eS = s();
            if (eS != null) {
                eS.y();
            }
            z();
            p pVar = (p) this.C.f۲۸۵۶f;
            if ((pVar.f۶۴۷۳k & 4) != 0) {
                while (pVar != null) {
                    if ((pVar.f۶۴۷۲j & 4) != 0) {
                        ?? F3 = pVar;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof InterfaceC۰۷۸۱p) {
                                InterfaceC۰۷۸۱p r3 = (InterfaceC۰۷۸۱p) F3;
                                if (r3 instanceof X.b) {
                                    ((X.b) r3).I0();
                                }
                            } else if ((F3.f۶۴۷۲j & 4) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                p pVar2 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                int i3 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar2 != null) {
                                    if ((pVar2.f۶۴۷۲j & 4) != 0) {
                                        i3++;
                                        dVar = dVar;
                                        if (i3 == 1) {
                                            F3 = pVar2;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new d(new p[16]);
                                            }
                                            if (F3 != 0) {
                                                dVar.b(F3);
                                                F3 = 0;
                                            }
                                            dVar.b(pVar2);
                                        }
                                    }
                                    pVar2 = pVar2.f۶۴۷۵m;
                                    F3 = F3;
                                    dVar = dVar;
                                }
                                if (i3 == 1) {
                                }
                            }
                            F3 = AbstractC۰۷۷۲g.f(dVar);
                        }
                    }
                    if ((pVar.f۶۴۷۳k & 4) == 0) {
                        return;
                    } else {
                        pVar = pVar.f۶۴۷۵m;
                    }
                }
            }
        }
    }

    public final void Z(E e3) {
        if (p۰۴۵m2.j.a(e3, this.f۱۰۴۸۲j)) {
            return;
        }
        this.f۱۰۴۸۲j = e3;
        if (e3 != null) {
            N n3 = this.f۱۰۴۷۰D;
            if (n3.f۱۰۵۸۴s == null) {
                n3.f۱۰۵۸۴s = new J(n3);
            }
            C۰۲۱۴u r3 = this.C;
            b0 b0Var = ((C۰۷۸۵u) r3.f۲۸۵۳c).f۱۰۶۵۶u;
            for (b0 b0Var2 = (b0) r3.f۲۸۵۴d; !p۰۴۵m2.j.a(b0Var2, b0Var) && b0Var2 != null; b0Var2 = b0Var2.f۱۰۶۵۶u) {
                b0Var2.L0();
            }
        }
        A();
    }

    @Override // H.InterfaceC۰۱۹۵k
    public final void a() {
        D d3 = this.f۱۰۴۷۱E;
        if (d3 != null) {
            d3.f(true);
        }
        this.f۱۰۴۷۷K = true;
        C۰۲۱۴u r3 = this.C;
        for (p pVar = (p0) r3.f۲۸۵۵e; pVar != null; pVar = pVar.f۶۴۷۴l) {
            if (pVar.f۶۴۸۲t) {
                pVar.D0();
            }
        }
        p pVar2 = (p0) r3.f۲۸۵۵e;
        for (p pVar3 = pVar2; pVar3 != null; pVar3 = pVar3.f۶۴۷۴l) {
            if (pVar3.f۶۴۸۲t) {
                pVar3.F0();
            }
        }
        while (pVar2 != null) {
            if (pVar2.f۶۴۸۲t) {
                pVar2.z0();
            }
            pVar2 = pVar2.f۶۴۷۴l;
        }
        if (D()) {
            B();
        }
    }

    public final void a0(H h3) {
        if (p۰۴۵m2.j.a(this.f۱۰۴۹۴v, h3)) {
            return;
        }
        this.f۱۰۴۹۴v = h3;
        s sVar = this.f۱۰۴۹۵w;
        if (sVar != null) {
            ((C۰۱۹۸l0) sVar.f۱۲۳۰۶j).setValue(h3);
        }
        A();
    }

    @Override // H.InterfaceC۰۱۹۵k
    public final void b() {
        if (!D()) {
            Y0.d.Q("onReuse is only expected on attached node");
            throw null;
        }
        D d3 = this.f۱۰۴۷۱E;
        if (d3 != null) {
            d3.f(false);
        }
        boolean z3 = this.f۱۰۴۷۷K;
        C۰۲۱۴u r3 = this.C;
        if (z3) {
            this.f۱۰۴۷۷K = false;
            B();
        } else {
            for (p pVar = (p0) r3.f۲۸۵۵e; pVar != null; pVar = pVar.f۶۴۷۴l) {
                if (pVar.f۶۴۸۲t) {
                    pVar.D0();
                }
            }
            p pVar2 = (p0) r3.f۲۸۵۵e;
            for (p pVar3 = pVar2; pVar3 != null; pVar3 = pVar3.f۶۴۷۴l) {
                if (pVar3.f۶۴۸۲t) {
                    pVar3.F0();
                }
            }
            while (pVar2 != null) {
                if (pVar2.f۶۴۸۲t) {
                    pVar2.z0();
                }
                pVar2 = pVar2.f۶۴۷۴l;
            }
        }
        this.f۱۰۴۸۱i = l.f۱۲۳۹۲a.addAndGet(1);
        for (p pVar4 = (p) r3.f۲۸۵۶f; pVar4 != null; pVar4 = pVar4.f۶۴۷۵m) {
            pVar4.y0();
        }
        r3.i();
        V(this);
    }

    public final void b0(q qVar) {
        if (!(!this.f۱۰۴۸۰h || this.f۱۰۴۷۴H == n.f۶۴۶۹b)) {
            Y0.d.Q("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (!(!this.f۱۰۴۷۷K)) {
            Y0.d.Q("modifier is updated when deactivated");
            throw null;
        }
        if (D()) {
            d(qVar);
        } else {
            this.f۱۰۴۷۵I = qVar;
        }
    }

    @Override // H.InterfaceC۰۱۹۵k
    public final void c() {
        D d3 = this.f۱۰۴۷۱E;
        if (d3 != null) {
            d3.c();
        }
        C۰۲۱۴u r3 = this.C;
        b0 b0Var = ((C۰۷۸۵u) r3.f۲۸۵۳c).f۱۰۶۵۶u;
        for (b0 b0Var2 = (b0) r3.f۲۸۵۴d; !p۰۴۵m2.j.a(b0Var2, b0Var) && b0Var2 != null; b0Var2 = b0Var2.f۱۰۶۵۶u) {
            b0Var2.f۱۰۶۵۸w = true;
            b0Var2.f۱۰۶۵۰J.invoke();
            if (b0Var2.f۱۰۶۵۲L != null) {
                if (b0Var2.f۱۰۶۵۳M != null) {
                    b0Var2.f۱۰۶۵۳M = null;
                }
                b0Var2.m1(null, false);
                b0Var2.f۱۰۶۵۴s.T(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final void c0(T0 t3) {
        if (p۰۴۵m2.j.a(this.f۱۰۴۹۸z, t3)) {
            return;
        }
        this.f۱۰۴۹۸z = t3;
        p pVar = (p) this.C.f۲۸۵۶f;
        if ((pVar.f۶۴۷۳k & 16) != 0) {
            while (pVar != null) {
                if ((pVar.f۶۴۷۲j & 16) != 0) {
                    ?? F3 = pVar;
                    ?? dVar = 0;
                    while (F3 != 0) {
                        if (F3 instanceof m0) {
                            ((m0) F3).M();
                        } else if ((F3.f۶۴۷۲j & 16) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                            p pVar2 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                            int i3 = 0;
                            F3 = F3;
                            dVar = dVar;
                            while (pVar2 != null) {
                                if ((pVar2.f۶۴۷۲j & 16) != 0) {
                                    i3++;
                                    dVar = dVar;
                                    if (i3 == 1) {
                                        F3 = pVar2;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new d(new p[16]);
                                        }
                                        if (F3 != 0) {
                                            dVar.b(F3);
                                            F3 = 0;
                                        }
                                        dVar.b(pVar2);
                                    }
                                }
                                pVar2 = pVar2.f۶۴۷۵m;
                                F3 = F3;
                                dVar = dVar;
                            }
                            if (i3 == 1) {
                            }
                        }
                        F3 = AbstractC۰۷۷۲g.f(dVar);
                    }
                }
                if ((pVar.f۶۴۷۳k & 16) == 0) {
                    return;
                } else {
                    pVar = pVar.f۶۴۷۵m;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(q qVar) {
        int i3;
        boolean z3;
        this.f۱۰۴۷۴H = qVar;
        C۰۲۱۴u r6 = this.C;
        p pVar = (p) r6.f۲۸۵۶f;
        p pVarB = Y.f۱۰۶۱۸a;
        if (pVar == pVarB) {
            Y0.d.R("padChain called on already padded chain");
            throw null;
        }
        pVar.f۶۴۷۴l = pVarB;
        pVarB.f۶۴۷۵m = pVar;
        d dVar = (d) r6.f۲۸۵۷g;
        int i4 = 0;
        int i5 = dVar != null ? dVar.f۴۰۱۵j : 0;
        d dVar2 = (d) r6.f۲۸۵۸h;
        if (dVar2 == null) {
            dVar2 = new d(new o[16]);
        }
        d dVar3 = dVar2;
        int i6 = dVar3.f۴۰۱۵j;
        if (i6 < 16) {
            i6 = 16;
        }
        d dVar4 = new d(new q[i6]);
        dVar4.b(qVar);
        C۰۷۶۶a r15 = null;
        while (dVar4.m()) {
            q qVar2 = (q) dVar4.o(dVar4.f۴۰۱۵j - 1);
            if (qVar2 instanceof T.k) {
                T.k kVar = (T.k) qVar2;
                dVar4.b(kVar.f۶۴۶۶c);
                dVar4.b(kVar.f۶۴۶۵b);
            } else if (qVar2 instanceof o) {
                dVar3.b(qVar2);
            } else {
                if (r15 == null) {
                    r15 = new C۰۷۶۶a(1, dVar3);
                }
                qVar2.a(r15);
                r15 = r15;
            }
        }
        int i7 = dVar3.f۴۰۱۵j;
        p pVar2 = (p0) r6.f۲۸۵۵e;
        E e3 = (E) r6.f۲۸۵۲b;
        if (i7 == i5) {
            p pVar3 = pVarB.f۶۴۷۵m;
            int i8 = 0;
            while (pVar3 != null && i8 < i5) {
                if (dVar == null) {
                    Y0.d.S("expected prior modifier list to be non-empty");
                    throw null;
                }
                o oVar = (o) dVar.f۴۰۱۳h[i8];
                o oVar2 = (o) dVar3.f۴۰۱۳h[i8];
                char c3 = p۰۴۵m2.j.a(oVar, oVar2) ? (char) 2 : T.a.a(oVar, oVar2) ? (char) 1 : (char) 0;
                if (c3 == 0) {
                    pVar3 = pVar3.f۶۴۷۴l;
                    break;
                }
                if (c3 == 1) {
                    C۰۲۱۴u.l(oVar, oVar2, pVar3);
                }
                pVar3 = pVar3.f۶۴۷۵m;
                i8++;
            }
            pVarB = pVar3;
            if (i8 < i5) {
                if (dVar == null) {
                    Y0.d.S("expected prior modifier list to be non-empty");
                    throw null;
                }
                if (pVarB == null) {
                    Y0.d.S("structuralUpdate requires a non-null tail");
                    throw null;
                }
                i3 = i8;
                z3 = (e3.f۱۰۴۷۵I != null ? 1 : 0) ^ 1;
                r6.j(i3, dVar, dVar3, pVarB, z3);
                i4 = 1;
            }
        } else {
            q qVar3 = e3.f۱۰۴۷۵I;
            if (qVar3 != null && i5 == 0) {
                for (int i9 = 0; i9 < dVar3.f۴۰۱۵j; i9++) {
                    pVarB = C۰۲۱۴u.b((o) dVar3.f۴۰۱۳h[i9], pVarB);
                }
                for (p pVar4 = pVar2.f۶۴۷۴l; pVar4 != null && pVar4 != Y.f۱۰۶۱۸a; pVar4 = pVar4.f۶۴۷۴l) {
                    i4 |= pVar4.f۶۴۷۲j;
                    pVar4.f۶۴۷۳k = i4;
                }
                i4 = 1;
            } else if (i7 != 0) {
                if (dVar == null) {
                    dVar = new d(new o[16]);
                }
                i3 = 0;
                z3 = (qVar3 != null ? 1 : 0) ^ 1;
                r6.j(i3, dVar, dVar3, pVarB, z3);
                i4 = 1;
            } else {
                if (dVar == null) {
                    Y0.d.S("expected prior modifier list to be non-empty");
                    throw null;
                }
                p pVar5 = pVarB.f۶۴۷۵m;
                for (int i10 = 0; pVar5 != null && i10 < dVar.f۴۰۱۵j; i10++) {
                    pVar5 = C۰۲۱۴u.c(pVar5).f۶۴۷۵m;
                }
                E eS = e3.s();
                C۰۷۸۵u r16 = eS != null ? (C۰۷۸۵u) eS.C.f۲۸۵۳c : null;
                C۰۷۸۵u r3 = (C۰۷۸۵u) r6.f۲۸۵۳c;
                r3.f۱۰۶۵۷v = r16;
                r6.f۲۸۵۴d = r3;
            }
        }
        r6.f۲۸۵۷g = dVar3;
        if (dVar != null) {
            dVar.h();
        } else {
            dVar = null;
        }
        r6.f۲۸۵۸h = dVar;
        X x3 = Y.f۱۰۶۱۸a;
        p pVar6 = x3.f۶۴۷۵m;
        if (pVar6 != null) {
            pVar2 = pVar6;
        }
        pVar2.f۶۴۷۴l = null;
        x3.f۶۴۷۵m = null;
        x3.f۶۴۷۳k = -1;
        x3.f۶۴۷۷o = null;
        if (pVar2 == x3) {
            Y0.d.R("trimChain did not update the head");
            throw null;
        }
        r6.f۲۸۵۶f = pVar2;
        if (i4 != 0) {
            r6.k();
        }
        this.f۱۰۴۷۰D.h();
        if (this.f۱۰۴۸۲j == null && r6.f(512)) {
            Z(this);
        }
    }

    public final void d0() {
        if (this.f۱۰۴۸۳k <= 0 || !this.f۱۰۴۸۶n) {
            return;
        }
        int i3 = 0;
        this.f۱۰۴۸۶n = false;
        d dVar = this.f۱۰۴۸۵m;
        if (dVar == null) {
            dVar = new d(new E[16]);
            this.f۱۰۴۸۵m = dVar;
        }
        dVar.h();
        d dVar2 = (d) this.f۱۰۴۸۴l.f۱۲۳۰۵i;
        int i4 = dVar2.f۴۰۱۵j;
        if (i4 > 0) {
            Object[] objArr = dVar2.f۴۰۱۳h;
            do {
                E e3 = (E) objArr[i3];
                if (e3.f۱۰۴۸۰h) {
                    dVar.c(dVar.f۴۰۱۵j, e3.v());
                } else {
                    dVar.b(e3);
                }
                i3++;
            } while (i3 < i4);
        }
        N n3 = this.f۱۰۴۷۰D;
        n3.f۱۰۵۸۳r.f۱۰۵۳۶D = true;
        J j3 = n3.f۱۰۵۸۴s;
        if (j3 != null) {
            j3.f۱۰۵۱۵A = true;
        }
    }

    public final void e(h0 h0Var) {
        E e3;
        if (!(this.f۱۰۴۸۸p == null)) {
            Y0.d.R("Cannot attach " + this + " as it already is attached.  Tree: " + h(0));
            throw null;
        }
        E e4 = this.f۱۰۴۸۷o;
        if (e4 != null && !p۰۴۵m2.j.a(e4.f۱۰۴۸۸p, h0Var)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(h0Var);
            sb.append(") than the parent's owner(");
            E eS = s();
            sb.append(eS != null ? eS.f۱۰۴۸۸p : null);
            sb.append("). This tree: ");
            sb.append(h(0));
            sb.append(" Parent tree: ");
            E e5 = this.f۱۰۴۸۷o;
            sb.append(e5 != null ? e5.h(0) : null);
            Y0.d.R(sb.toString());
            throw null;
        }
        E eS2 = s();
        N n3 = this.f۱۰۴۷۰D;
        if (eS2 == null) {
            n3.f۱۰۵۸۳r.f۱۰۵۶۱z = true;
            J j3 = n3.f۱۰۵۸۴s;
            if (j3 != null) {
                j3.f۱۰۵۳۱x = true;
            }
        }
        C۰۲۱۴u r5 = this.C;
        ((b0) r5.f۲۸۵۴d).f۱۰۶۵۷v = eS2 != null ? (C۰۷۸۵u) eS2.C.f۲۸۵۳c : null;
        this.f۱۰۴۸۸p = h0Var;
        this.f۱۰۴۸۹q = (eS2 != null ? eS2.f۱۰۴۸۹q : -1) + 1;
        q qVar = this.f۱۰۴۷۵I;
        if (qVar != null) {
            d(qVar);
        }
        this.f۱۰۴۷۵I = null;
        if (r5.f(8)) {
            B();
        }
        h0Var.getClass();
        E e6 = this.f۱۰۴۸۷o;
        if (e6 == null || (e3 = e6.f۱۰۴۸۲j) == null) {
            e3 = this.f۱۰۴۸۲j;
        }
        Z(e3);
        if (this.f۱۰۴۸۲j == null && r5.f(512)) {
            Z(this);
        }
        if (!this.f۱۰۴۷۷K) {
            for (p pVar = (p) r5.f۲۸۵۶f; pVar != null; pVar = pVar.f۶۴۷۵m) {
                pVar.y0();
            }
        }
        d dVar = (d) this.f۱۰۴۸۴l.f۱۲۳۰۵i;
        int i3 = dVar.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVar.f۴۰۱۳h;
            int i4 = 0;
            do {
                ((E) objArr[i4]).e(h0Var);
                i4++;
            } while (i4 < i3);
        }
        if (!this.f۱۰۴۷۷K) {
            r5.i();
        }
        A();
        if (eS2 != null) {
            eS2.A();
        }
        b0 b0Var = ((C۰۷۸۵u) r5.f۲۸۵۳c).f۱۰۶۵۶u;
        for (b0 b0Var2 = (b0) r5.f۲۸۵۴d; !p۰۴۵m2.j.a(b0Var2, b0Var) && b0Var2 != null; b0Var2 = b0Var2.f۱۰۶۵۶u) {
            b0Var2.m1(b0Var2.f۱۰۶۶۰y, true);
            g0 g0Var = b0Var2.f۱۰۶۵۲L;
            if (g0Var != null) {
                g0Var.invalidate();
            }
        }
        n3.h();
        if (this.f۱۰۴۷۷K) {
            return;
        }
        p pVar2 = (p) r5.f۲۸۵۶f;
        if ((pVar2.f۶۴۷۳k & 7168) != 0) {
            while (pVar2 != null) {
                int i5 = pVar2.f۶۴۷۲j;
                if (((i5 & 4096) != 0) | ((i5 & 1024) != 0) | ((i5 & 2048) != 0)) {
                    c0.a(pVar2);
                }
                pVar2 = pVar2.f۶۴۷۵m;
            }
        }
    }

    public final void f() {
        this.f۱۰۴۷۹M = this.f۱۰۴۷۸L;
        this.f۱۰۴۷۸L = 3;
        d dVarV = v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e3 = (E) objArr[i4];
                if (e3.f۱۰۴۷۸L != 3) {
                    e3.f();
                }
                i4++;
            } while (i4 < i3);
        }
    }

    public final void g() {
        this.f۱۰۴۷۹M = this.f۱۰۴۷۸L;
        this.f۱۰۴۷۸L = 3;
        d dVarV = v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e3 = (E) objArr[i4];
                if (e3.f۱۰۴۷۸L == 2) {
                    e3.g();
                }
                i4++;
            } while (i4 < i3);
        }
    }

    public final String h(int i3) {
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        d dVarV = v();
        int i5 = dVarV.f۴۰۱۵j;
        if (i5 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i6 = 0;
            do {
                sb.append(((E) objArr[i6]).h(i3 + 1));
                i6++;
            } while (i6 < i5);
        }
        String string = sb.toString();
        if (i3 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        p۰۴۵m2.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void i() {
        F f3;
        h0 h0Var = this.f۱۰۴۸۸p;
        if (h0Var == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            E eS = s();
            sb.append(eS != null ? eS.h(0) : null);
            Y0.d.S(sb.toString());
            throw null;
        }
        E eS2 = s();
        N n3 = this.f۱۰۴۷۰D;
        if (eS2 != null) {
            eS2.y();
            eS2.A();
            n3.f۱۰۵۸۳r.f۱۰۵۵۳r = 3;
            J j3 = n3.f۱۰۵۸۴s;
            if (j3 != null) {
                j3.f۱۰۵۲۳p = 3;
            }
        }
        F f4 = n3.f۱۰۵۸۳r.f۱۰۵۳۵B;
        f4.f۱۰۵۰۰b = true;
        f4.f۱۰۵۰۱c = false;
        f4.f۱۰۵۰۳e = false;
        f4.f۱۰۵۰۲d = false;
        f4.f۱۰۵۰۴f = false;
        f4.f۱۰۵۰۵g = false;
        f4.f۱۰۵۰۶h = null;
        J j4 = n3.f۱۰۵۸۴s;
        if (j4 != null && (f3 = j4.f۱۰۵۳۲y) != null) {
            f3.f۱۰۵۰۰b = true;
            f3.f۱۰۵۰۱c = false;
            f3.f۱۰۵۰۳e = false;
            f3.f۱۰۵۰۲d = false;
            f3.f۱۰۵۰۴f = false;
            f3.f۱۰۵۰۵g = false;
            f3.f۱۰۵۰۶h = null;
        }
        C۰۲۱۴u r6 = this.C;
        if (r6.f(8)) {
            B();
        }
        p pVar = (p0) r6.f۲۸۵۵e;
        for (p pVar2 = pVar; pVar2 != null; pVar2 = pVar2.f۶۴۷۴l) {
            if (pVar2.f۶۴۸۲t) {
                pVar2.F0();
            }
        }
        this.f۱۰۴۹۰r = true;
        d dVar = (d) this.f۱۰۴۸۴l.f۱۲۳۰۵i;
        int i3 = dVar.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVar.f۴۰۱۳h;
            int i4 = 0;
            do {
                ((E) objArr[i4]).i();
                i4++;
            } while (i4 < i3);
        }
        this.f۱۰۴۹۰r = false;
        while (pVar != null) {
            if (pVar.f۶۴۸۲t) {
                pVar.z0();
            }
            pVar = pVar.f۶۴۷۴l;
        }
        C۰۸۴۵t r3 = (C۰۸۴۵t) h0Var;
        T t3 = r3.f۱۱۳۵۳N;
        s sVar = t3.f۱۰۶۰۴b;
        ((T) sVar.f۱۲۳۰۵i).i(this);
        ((T) sVar.f۱۲۳۰۶j).i(this);
        ((d) t3.f۱۰۶۰۷e.f۱۲۳۰۵i).n(this);
        r3.f۱۱۳۴۵F = true;
        this.f۱۰۴۸۸p = null;
        Z(null);
        this.f۱۰۴۸۹q = 0;
        K k2 = n3.f۱۰۵۸۳r;
        k2.f۱۰۵۵۰o = Integer.MAX_VALUE;
        k2.f۱۰۵۴۹n = Integer.MAX_VALUE;
        k2.f۱۰۵۶۱z = false;
        J j5 = n3.f۱۰۵۸۴s;
        if (j5 != null) {
            j5.f۱۰۵۲۲o = Integer.MAX_VALUE;
            j5.f۱۰۵۲۱n = Integer.MAX_VALUE;
            j5.f۱۰۵۳۱x = false;
        }
    }

    public final void j(r rVar, p۰۰۹d0.b bVar) {
        ((b0) this.C.f۲۸۵۴d).I0(rVar, bVar);
    }

    public final void k() {
        if (this.f۱۰۴۸۲j != null) {
            S(this, false, 5);
        } else {
            U(this, false, 5);
        }
        K k2 = this.f۱۰۴۷۰D.f۱۰۵۸۳r;
        a aVar = k2.f۱۰۵۵۱p ? new a(k2.f۱۰۰۴۷k) : null;
        h0 h0Var = this.f۱۰۴۸۸p;
        if (aVar != null) {
            if (h0Var != null) {
                ((C۰۸۴۵t) h0Var).u(this, aVar.f۴۵۹۱a);
            }
        } else if (h0Var != null) {
            ((C۰۸۴۵t) h0Var).t(true);
        }
    }

    public final List l() {
        J j3 = this.f۱۰۴۷۰D.f۱۰۵۸۴s;
        p۰۴۵m2.j.c(j3);
        N n3 = j3.f۱۰۵۱۹F;
        n3.f۱۰۵۶۶a.n();
        boolean z3 = j3.f۱۰۵۱۵A;
        d dVar = j3.f۱۰۵۳۳z;
        if (z3) {
            E e3 = n3.f۱۰۵۶۶a;
            d dVarV = e3.v();
            int i3 = dVarV.f۴۰۱۵j;
            if (i3 > 0) {
                Object[] objArr = dVarV.f۴۰۱۳h;
                int i4 = 0;
                do {
                    E e4 = (E) objArr[i4];
                    if (dVar.f۴۰۱۵j <= i4) {
                        J j4 = e4.f۱۰۴۷۰D.f۱۰۵۸۴s;
                        p۰۴۵m2.j.c(j4);
                        dVar.b(j4);
                    } else {
                        J j5 = e4.f۱۰۴۷۰D.f۱۰۵۸۴s;
                        p۰۴۵m2.j.c(j5);
                        Object[] objArr2 = dVar.f۴۰۱۳h;
                        Object obj = objArr2[i4];
                        objArr2[i4] = j5;
                    }
                    i4++;
                } while (i4 < i3);
            }
            dVar.p(e3.n().size(), dVar.f۴۰۱۵j);
            j3.f۱۰۵۱۵A = false;
        }
        return dVar.g();
    }

    public final List m() {
        return this.f۱۰۴۷۰D.f۱۰۵۸۳r.m0();
    }

    public final List n() {
        return v().g();
    }

    public final j o() {
        Trace.beginSection("collapseSemantics");
        try {
            if (this.C.f(8) && this.f۱۰۴۹۱s == null) {
                p۰۴۵m2.u uVar = new p۰۴۵m2.u();
                uVar.f۹۳۱۲h = new j();
                j0 snapshotObserver = ((C۰۸۴۵t) H.a(this)).getSnapshotObserver();
                snapshotObserver.a(this, snapshotObserver.f۱۰۷۰۳d, new e0(this, 9, uVar));
                Object obj = uVar.f۹۳۱۲h;
                this.f۱۰۴۹۱s = (j) obj;
                return (j) obj;
            }
            return this.f۱۰۴۹۱s;
        } finally {
            Trace.endSection();
        }
    }

    public final List p() {
        return ((d) this.f۱۰۴۸۴l.f۱۲۳۰۵i).g();
    }

    public final int q() {
        int i3;
        J j3 = this.f۱۰۴۷۰D.f۱۰۵۸۴s;
        if (j3 == null || (i3 = j3.f۱۰۵۲۳p) == 0) {
            return 3;
        }
        return i3;
    }

    public final s r() {
        s sVar = this.f۱۰۴۹۵w;
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s(this, this.f۱۰۴۹۴v);
        this.f۱۰۴۹۵w = sVar2;
        return sVar2;
    }

    public final E s() {
        E e3 = this.f۱۰۴۸۷o;
        while (e3 != null && e3.f۱۰۴۸۰h) {
            e3 = e3.f۱۰۴۸۷o;
        }
        return e3;
    }

    public final int t() {
        return this.f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۵۰o;
    }

    public final String toString() {
        return p۰۶۵t0.M.A(this) + " children: " + n().size() + " measurePolicy: " + this.f۱۰۴۹۴v;
    }

    public final d u() {
        boolean z3 = this.f۱۰۴۹۳u;
        d dVar = this.f۱۰۴۹۲t;
        if (z3) {
            dVar.h();
            dVar.c(dVar.f۴۰۱۵j, v());
            dVar.q(f۱۰۴۶۷P);
            this.f۱۰۴۹۳u = false;
        }
        return dVar;
    }

    public final d v() {
        d0();
        if (this.f۱۰۴۸۳k == 0) {
            return (d) this.f۱۰۴۸۴l.f۱۲۳۰۵i;
        }
        d dVar = this.f۱۰۴۸۵m;
        p۰۴۵m2.j.c(dVar);
        return dVar;
    }

    public final void w(long j3, C۰۷۸۳s r13, boolean z3, boolean z4) {
        C۰۲۱۴u r3 = this.C;
        b0 b0Var = (b0) r3.f۲۸۵۴d;
        M m3 = b0.f۱۰۶۳۷N;
        ((b0) r3.f۲۸۵۴d).U0(b0.f۱۰۶۴۰Q, b0Var.N0(j3, true), r13, z3, z4);
    }

    public final void x(int i3, E e3) {
        if (!(e3.f۱۰۴۸۷o == null)) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(e3);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(h(0));
            sb.append(" Other tree: ");
            E e4 = e3.f۱۰۴۸۷o;
            sb.append(e4 != null ? e4.h(0) : null);
            Y0.d.R(sb.toString());
            throw null;
        }
        if (e3.f۱۰۴۸۸p != null) {
            Y0.d.R("Cannot insert " + e3 + " because it already has an owner. This tree: " + h(0) + " Other tree: " + e3.h(0));
            throw null;
        }
        e3.f۱۰۴۸۷o = this;
        s sVar = this.f۱۰۴۸۴l;
        ((d) sVar.f۱۲۳۰۵i).a(i3, e3);
        ((p۰۴۱l2.a) sVar.f۱۲۳۰۶j).invoke();
        K();
        if (e3.f۱۰۴۸۰h) {
            this.f۱۰۴۸۳k++;
        }
        C();
        h0 h0Var = this.f۱۰۴۸۸p;
        if (h0Var != null) {
            e3.e(h0Var);
        }
        if (e3.f۱۰۴۷۰D.f۱۰۵۷۹n > 0) {
            N n3 = this.f۱۰۴۷۰D;
            n3.b(n3.f۱۰۵۷۹n + 1);
        }
    }

    public final void y() {
        if (this.f۱۰۴۷۳G) {
            C۰۲۱۴u r3 = this.C;
            b0 b0Var = (C۰۷۸۵u) r3.f۲۸۵۳c;
            b0 b0Var2 = ((b0) r3.f۲۸۵۴d).f۱۰۶۵۷v;
            this.f۱۰۴۷۲F = null;
            while (!p۰۴۵m2.j.a(b0Var, b0Var2)) {
                if ((b0Var != null ? b0Var.f۱۰۶۵۲L : null) != null) {
                    this.f۱۰۴۷۲F = b0Var;
                    break;
                }
                b0Var = b0Var != null ? b0Var.f۱۰۶۵۷v : null;
            }
        }
        b0 b0Var3 = this.f۱۰۴۷۲F;
        if (b0Var3 != null && b0Var3.f۱۰۶۵۲L == null) {
            Y0.d.S("layer was not set");
            throw null;
        }
        if (b0Var3 != null) {
            b0Var3.W0();
            return;
        }
        E eS = s();
        if (eS != null) {
            eS.y();
        }
    }

    public final void z() {
        C۰۲۱۴u r3 = this.C;
        b0 b0Var = (b0) r3.f۲۸۵۴d;
        C۰۷۸۵u r4 = (C۰۷۸۵u) r3.f۲۸۵۳c;
        while (b0Var != r4) {
            p۰۴۵m2.j.d(b0Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C۰۷۹۰z r5 = (C۰۷۹۰z) b0Var;
            g0 g0Var = r5.f۱۰۶۵۲L;
            if (g0Var != null) {
                g0Var.invalidate();
            }
            b0Var = r5.f۱۰۶۵۶u;
        }
        g0 g0Var2 = ((C۰۷۸۵u) r3.f۲۸۵۳c).f۱۰۶۵۲L;
        if (g0Var2 != null) {
            g0Var2.invalidate();
        }
    }

    public E(int i3, boolean z3) {
        this.f۱۰۴۸۰h = z3;
        this.f۱۰۴۸۱i = i3;
        this.f۱۰۴۸۴l = new s(new d(new E[16]), 23, new h(28, this));
        this.f۱۰۴۹۲t = new d(new E[16]);
        this.f۱۰۴۹۳u = true;
        this.f۱۰۴۹۴v = f۱۰۴۶۵N;
        this.f۱۰۴۹۶x = H.f۱۰۵۱۱a;
        this.f۱۰۴۹۷y = k.f۴۶۰۷h;
        this.f۱۰۴۹۸z = f۱۰۴۶۶O;
        InterfaceC۰۲۲۰x.f۲۸۹۷a.getClass();
        this.f۱۰۴۶۸A = C۰۲۱۸w.f۲۸۹۵b;
        this.f۱۰۴۷۸L = 3;
        this.f۱۰۴۷۹M = 3;
        this.C = new C۰۲۱۴u(this);
        this.f۱۰۴۷۰D = new N(this);
        this.f۱۰۴۷۳G = true;
        this.f۱۰۴۷۴H = n.f۶۴۶۹b;
    }
}
