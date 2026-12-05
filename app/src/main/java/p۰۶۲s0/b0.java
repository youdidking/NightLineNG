package p۰۶۲s0;

import A2.y;
import H.C۰۲۱۴u;
import N0.h;
import N0.k;
import R.g;
import R.s;
import T.p;
import X.d;
import Z.b;
import Z.f;
import Z1.m;
import Z1.o;
import java.util.LinkedHashMap;
import p۰۰۱a0.C;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.E;
import p۰۰۱a0.K;
import p۰۰۱a0.M;
import p۰۰۱a0.S;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۵۳o2.a;
import p۰۵۶q0.F;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.V;
import p۰۵۶q0.r;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends P implements G, r, i0 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final M f۱۰۶۳۷N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final C۰۷۸۶v f۱۰۶۳۸O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final float[] f۱۰۶۳۹P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final C۰۷۷۰e f۱۰۶۴۰Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final C۰۷۷۰e f۱۰۶۴۱R;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public k f۱۰۶۴۲A;
    public I C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public LinkedHashMap f۱۰۶۴۴D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f۱۰۶۴۶F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public b f۱۰۶۴۷G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public C۰۷۸۶v f۱۰۶۴۸H;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f۱۰۶۵۱K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public g0 f۱۰۶۵۲L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p۰۰۹d0.b f۱۰۶۵۳M;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final E f۱۰۶۵۴s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f۱۰۶۵۵t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b0 f۱۰۶۵۶u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public b0 f۱۰۶۵۷v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۱۰۶۵۸w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f۱۰۶۵۹x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public c f۱۰۶۶۰y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public N0.b f۱۰۶۶۱z;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f۱۰۶۴۳B = 0.8f;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f۱۰۶۴۵E = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final y f۱۰۶۴۹I = new y(15, this);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final M f۱۰۶۵۰J = new M(1, this);

    static {
        M m3 = new M();
        m3.f۶۹۰۴i = 1.0f;
        m3.f۶۹۰۵j = 1.0f;
        m3.f۶۹۰۶k = 1.0f;
        long j3 = C.f۶۸۹۰a;
        m3.f۶۹۱۰o = j3;
        m3.f۶۹۱۱p = j3;
        m3.f۶۹۱۵t = 8.0f;
        m3.f۶۹۱۶u = S.f۶۹۴۳b;
        m3.f۶۹۱۷v = K.f۶۸۹۷a;
        m3.f۶۹۱۹x = 0;
        m3.f۶۹۲۰y = 9205357640488583168L;
        m3.f۶۹۲۱z = a.e();
        m3.f۶۹۰۱A = k.f۴۶۰۷h;
        f۱۰۶۳۷N = m3;
        f۱۰۶۳۸O = new C۰۷۸۶v();
        f۱۰۶۳۹P = E.a();
        f۱۰۶۴۰Q = new C۰۷۷۰e(1);
        f۱۰۶۴۱R = new C۰۷۷۰e(2);
    }

    public b0(E e3) {
        this.f۱۰۶۵۴s = e3;
        this.f۱۰۶۶۱z = e3.f۱۰۴۹۶x;
        this.f۱۰۶۴۲A = e3.f۱۰۴۹۷y;
    }

    public static b0 i1(r rVar) {
        b0 b0Var;
        F f3 = rVar instanceof F ? (F) rVar : null;
        if (f3 != null && (b0Var = f3.f۱۰۰۳۶h.f۱۰۵۹۴s) != null) {
            return b0Var;
        }
        j.d(rVar, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (b0) rVar;
    }

    @Override // p۰۶۲s0.P
    public final P A0() {
        return this.f۱۰۶۵۷v;
    }

    @Override // p۰۵۶q0.r
    public final long B(r rVar, long j3) {
        return Y0(rVar, j3);
    }

    @Override // p۰۶۲s0.P
    public final long B0() {
        return this.f۱۰۶۴۵E;
    }

    @Override // p۰۶۲s0.P
    public final void D0() {
        p۰۰۹d0.b bVar = this.f۱۰۶۵۳M;
        if (bVar != null) {
            d1(this.f۱۰۶۴۵E, this.f۱۰۶۴۶F, bVar);
        } else {
            e0(this.f۱۰۶۴۵E, this.f۱۰۶۴۶F, this.f۱۰۶۶۰y);
        }
    }

    public final void E0(b0 b0Var, b bVar, boolean z3) {
        if (b0Var == this) {
            return;
        }
        b0 b0Var2 = this.f۱۰۶۵۷v;
        if (b0Var2 != null) {
            b0Var2.E0(b0Var, bVar, z3);
        }
        long j3 = this.f۱۰۶۴۵E;
        float f3 = (int) (j3 >> 32);
        bVar.f۶۷۹۰a -= f3;
        bVar.f۶۷۹۲c -= f3;
        float f4 = (int) (j3 & 4294967295L);
        bVar.f۶۷۹۱b -= f4;
        bVar.f۶۷۹۳d -= f4;
        g0 g0Var = this.f۱۰۶۵۲L;
        if (g0Var != null) {
            g0Var.k(bVar, true);
            if (this.f۱۰۶۵۹x && z3) {
                long j4 = this.f۱۰۰۴۶j;
                bVar.a(0.0f, 0.0f, (int) (j4 >> 32), (int) (j4 & 4294967295L));
            }
        }
    }

    public final long F0(b0 b0Var, long j3) {
        if (b0Var == this) {
            return j3;
        }
        b0 b0Var2 = this.f۱۰۶۵۷v;
        return (b0Var2 == null || j.a(b0Var, b0Var2)) ? N0(j3, true) : N0(b0Var2.F0(b0Var, j3), true);
    }

    public final long G0(long j3) {
        return d.h(Math.max(0.0f, (f.d(j3) - c0()) / 2.0f), Math.max(0.0f, (f.b(j3) - ((int) (this.f۱۰۰۴۶j & 4294967295L))) / 2.0f));
    }

    public final float H0(long j3, long j4) {
        if (c0() >= f.d(j4) && ((int) (this.f۱۰۰۴۶j & 4294967295L)) >= f.b(j4)) {
            return Float.POSITIVE_INFINITY;
        }
        long jG0 = G0(j4);
        float fD = f.d(jG0);
        float fB = f.b(jG0);
        float fD2 = Z.c.d(j3);
        float fMax = Math.max(0.0f, fD2 < 0.0f ? -fD2 : fD2 - c0());
        float fE = Z.c.e(j3);
        long jG = d.g(fMax, Math.max(0.0f, fE < 0.0f ? -fE : fE - ((int) (this.f۱۰۰۴۶j & 4294967295L))));
        if ((fD <= 0.0f && fB <= 0.0f) || Z.c.d(jG) > fD || Z.c.e(jG) > fB) {
            return Float.POSITIVE_INFINITY;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jG >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jG & 4294967295L));
        return (fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat);
    }

    public final void I0(p۰۰۱a0.r rVar, p۰۰۹d0.b bVar) {
        g0 g0Var = this.f۱۰۶۵۲L;
        if (g0Var != null) {
            g0Var.l(rVar, bVar);
            return;
        }
        long j3 = this.f۱۰۶۴۵E;
        float f3 = (int) (j3 >> 32);
        float f4 = (int) (j3 & 4294967295L);
        rVar.t(f3, f4);
        K0(rVar, bVar);
        rVar.t(-f3, -f4);
    }

    public final void J0(p۰۰۱a0.r rVar, C۰۴۵۱h r12) {
        long j3 = this.f۱۰۰۴۶j;
        rVar.getClass();
        rVar.k(0.5f, 0.5f, ((int) (j3 >> 32)) - 0.5f, ((int) (j3 & 4294967295L)) - 0.5f, r12);
    }

    public final void K0(p۰۰۱a0.r rVar, p۰۰۹d0.b bVar) {
        p pVarR0 = R0(4);
        if (pVarR0 == null) {
            c1(rVar, bVar);
            return;
        }
        E e3 = this.f۱۰۶۵۴s;
        e3.getClass();
        G sharedDrawScope = ((C۰۸۴۵t) H.a(e3)).getSharedDrawScope();
        long jL0 = p۰۰۰a.a.l0(this.f۱۰۰۴۶j);
        sharedDrawScope.getClass();
        J.d dVar = null;
        while (pVarR0 != null) {
            if (pVarR0 instanceof InterfaceC۰۷۸۱p) {
                sharedDrawScope.c(rVar, jL0, this, (InterfaceC۰۷۸۱p) pVarR0, bVar);
            } else if ((pVarR0.f۶۴۷۲j & 4) != 0 && (pVarR0 instanceof AbstractC۰۷۷۹n)) {
                int i3 = 0;
                for (p pVar = ((AbstractC۰۷۷۹n) pVarR0).f۱۰۷۱۲v; pVar != null; pVar = pVar.f۶۴۷۵m) {
                    if ((pVar.f۶۴۷۲j & 4) != 0) {
                        i3++;
                        if (i3 == 1) {
                            pVarR0 = pVar;
                        } else {
                            if (dVar == null) {
                                dVar = new J.d(new p[16]);
                            }
                            if (pVarR0 != null) {
                                dVar.b(pVarR0);
                                pVarR0 = null;
                            }
                            dVar.b(pVar);
                        }
                    }
                }
                if (i3 == 1) {
                }
            }
            pVarR0 = AbstractC۰۷۷۲g.f(dVar);
        }
    }

    public abstract void L0();

    public final b0 M0(b0 b0Var) {
        E eS = b0Var.f۱۰۶۵۴s;
        E e3 = this.f۱۰۶۵۴s;
        if (eS == e3) {
            p pVarQ0 = b0Var.Q0();
            p pVar = Q0().f۶۴۷۰h;
            if (!pVar.f۶۴۸۲t) {
                Y0.d.R("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (p pVar2 = pVar.f۶۴۷۴l; pVar2 != null; pVar2 = pVar2.f۶۴۷۴l) {
                if ((pVar2.f۶۴۷۲j & 2) != 0 && pVar2 == pVarQ0) {
                    return b0Var;
                }
            }
            return this;
        }
        while (eS.f۱۰۴۸۹q > e3.f۱۰۴۸۹q) {
            eS = eS.s();
            j.c(eS);
        }
        E eS2 = e3;
        while (eS2.f۱۰۴۸۹q > eS.f۱۰۴۸۹q) {
            eS2 = eS2.s();
            j.c(eS2);
        }
        while (eS != eS2) {
            eS = eS.s();
            eS2 = eS2.s();
            if (eS == null || eS2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (eS2 == e3) {
            return this;
        }
        return eS == b0Var.f۱۰۶۵۴s ? b0Var : (C۰۷۸۵u) eS.C.f۲۸۵۳c;
    }

    public final long N0(long j3, boolean z3) {
        if (z3 || !this.f۱۰۵۸۸m) {
            long j4 = this.f۱۰۶۴۵E;
            j3 = d.g(Z.c.d(j3) - ((int) (j4 >> 32)), Z.c.e(j3) - ((int) (j4 & 4294967295L)));
        }
        g0 g0Var = this.f۱۰۶۵۲L;
        return g0Var != null ? g0Var.d(j3, true) : j3;
    }

    public abstract Q O0();

    public final long P0() {
        return this.f۱۰۶۶۱z.I(this.f۱۰۶۵۴s.f۱۰۴۹۸z.g());
    }

    public abstract p Q0();

    @Override // p۰۶۲s0.i0
    public final boolean R() {
        return (this.f۱۰۶۵۲L == null || this.f۱۰۶۵۸w || !this.f۱۰۶۵۴s.D()) ? false : true;
    }

    public final p R0(int i3) {
        boolean zH = c0.h(i3);
        p pVarQ0 = Q0();
        if (!zH && (pVarQ0 = pVarQ0.f۶۴۷۴l) == null) {
            return null;
        }
        for (p pVarS0 = S0(zH); pVarS0 != null && (pVarS0.f۶۴۷۳k & i3) != 0; pVarS0 = pVarS0.f۶۴۷۵m) {
            if ((pVarS0.f۶۴۷۲j & i3) != 0) {
                return pVarS0;
            }
            if (pVarS0 == pVarQ0) {
                return null;
            }
        }
        return null;
    }

    public final p S0(boolean z3) {
        p pVarQ0;
        C۰۲۱۴u r3 = this.f۱۰۶۵۴s.C;
        if (((b0) r3.f۲۸۵۴d) == this) {
            return (p) r3.f۲۸۵۶f;
        }
        if (z3) {
            b0 b0Var = this.f۱۰۶۵۷v;
            if (b0Var != null && (pVarQ0 = b0Var.Q0()) != null) {
                return pVarQ0.f۶۴۷۵m;
            }
        } else {
            b0 b0Var2 = this.f۱۰۶۵۷v;
            if (b0Var2 != null) {
                return b0Var2.Q0();
            }
        }
        return null;
    }

    @Override // p۰۵۶q0.r
    public final void T(r rVar, float[] fArr) {
        b0 b0VarI1 = i1(rVar);
        b0VarI1.Z0();
        b0 b0VarM0 = M0(b0VarI1);
        E.d(fArr);
        b0VarI1.l1(b0VarM0, fArr);
        k1(b0VarM0, fArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [T.p] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [T.p] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void T0(p pVar, C۰۷۷۰e r14, long j3, C۰۷۸۳s r17, boolean z3, boolean z4) {
        if (pVar == null) {
            V0(r14, j3, r17, z3, z4);
            return;
        }
        r17.c(pVar, -1.0f, z4, new Z(this, pVar, r14, j3, r17, z3, z4));
        b0 b0Var = pVar.f۶۴۷۷o;
        if (b0Var != null) {
            p pVarS0 = b0Var.S0(c0.h(16));
            if (pVarS0 != null && pVarS0.f۶۴۸۲t) {
                p pVar2 = pVarS0.f۶۴۷۰h;
                if (!pVar2.f۶۴۸۲t) {
                    Y0.d.R("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((pVar2.f۶۴۷۳k & 16) != 0) {
                    while (pVar2 != null) {
                        if ((pVar2.f۶۴۷۲j & 16) != 0) {
                            ?? F3 = pVar2;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof m0) {
                                    if (((m0) F3).B()) {
                                        return;
                                    }
                                } else if ((F3.f۶۴۷۲j & 16) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                    p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                    int i3 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f۶۴۷۲j & 16) != 0) {
                                            i3++;
                                            dVar = dVar;
                                            if (i3 == 1) {
                                                F3 = pVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new J.d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar.b(F3);
                                                    F3 = 0;
                                                }
                                                dVar.b(pVar3);
                                            }
                                        }
                                        pVar3 = pVar3.f۶۴۷۵m;
                                        F3 = F3;
                                        dVar = dVar;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                F3 = AbstractC۰۷۷۲g.f(dVar);
                            }
                        }
                        pVar2 = pVar2.f۶۴۷۵m;
                    }
                }
            }
            r17.f۱۰۷۲۸l = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e9, code lost:
    
        if (p۰۶۲s0.AbstractC۰۷۷۲g.h(r21.b(), p۰۶۲s0.AbstractC۰۷۷۲g.a(r15, r23)) > 0) goto L۴۳;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U0(p۰۶۲s0.C۰۷۷۰e r18, long r19, p۰۶۲s0.C۰۷۸۳s r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۶۲s0.b0.U0(s0.e, long, s0.s, boolean, boolean):void");
    }

    public void V0(C۰۷۷۰e r8, long j3, C۰۷۸۳s r11, boolean z3, boolean z4) {
        b0 b0Var = this.f۱۰۶۵۶u;
        if (b0Var != null) {
            b0Var.U0(r8, b0Var.N0(j3, true), r11, z3, z4);
        }
    }

    public final void W0() {
        g0 g0Var = this.f۱۰۶۵۲L;
        if (g0Var != null) {
            g0Var.invalidate();
            return;
        }
        b0 b0Var = this.f۱۰۶۵۷v;
        if (b0Var != null) {
            b0Var.W0();
        }
    }

    public final boolean X0() {
        if (this.f۱۰۶۵۲L != null && this.f۱۰۶۴۳B <= 0.0f) {
            return true;
        }
        b0 b0Var = this.f۱۰۶۵۷v;
        if (b0Var != null) {
            return b0Var.X0();
        }
        return false;
    }

    @Override // p۰۵۶q0.r
    public final Z.d Y(r rVar, boolean z3) {
        if (!Q0().f۶۴۸۲t) {
            Y0.d.R("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!rVar.p()) {
            Y0.d.R("LayoutCoordinates " + rVar + " is not attached!");
            throw null;
        }
        b0 b0VarI1 = i1(rVar);
        b0VarI1.Z0();
        b0 b0VarM0 = M0(b0VarI1);
        b bVar = this.f۱۰۶۴۷G;
        if (bVar == null) {
            bVar = new b();
            bVar.f۶۷۹۰a = 0.0f;
            bVar.f۶۷۹۱b = 0.0f;
            bVar.f۶۷۹۲c = 0.0f;
            bVar.f۶۷۹۳d = 0.0f;
            this.f۱۰۶۴۷G = bVar;
        }
        bVar.f۶۷۹۰a = 0.0f;
        bVar.f۶۷۹۱b = 0.0f;
        bVar.f۶۷۹۲c = (int) (rVar.x() >> 32);
        bVar.f۶۷۹۳d = (int) (rVar.x() & 4294967295L);
        while (b0VarI1 != b0VarM0) {
            b0VarI1.f1(bVar, z3, false);
            if (bVar.b()) {
                return Z.d.f۶۷۹۵e;
            }
            b0VarI1 = b0VarI1.f۱۰۶۵۷v;
            j.c(b0VarI1);
        }
        E0(b0VarM0, bVar, z3);
        return new Z.d(bVar.f۶۷۹۰a, bVar.f۶۷۹۱b, bVar.f۶۷۹۲c, bVar.f۶۷۹۳d);
    }

    public final long Y0(r rVar, long j3) {
        if (rVar instanceof F) {
            ((F) rVar).f۱۰۰۳۶h.f۱۰۵۹۴s.Z0();
            return ((F) rVar).b(this, j3 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        b0 b0VarI1 = i1(rVar);
        b0VarI1.Z0();
        b0 b0VarM0 = M0(b0VarI1);
        while (b0VarI1 != b0VarM0) {
            j3 = b0VarI1.j1(j3, true);
            b0VarI1 = b0VarI1.f۱۰۶۵۷v;
            j.c(b0VarI1);
        }
        return F0(b0VarM0, j3);
    }

    public final void Z0() {
        N n3 = this.f۱۰۶۵۴s.f۱۰۴۷۰D;
        int i3 = n3.f۱۰۵۶۶a.f۱۰۴۷۰D.f۱۰۵۶۸c;
        if (i3 == 3 || i3 == 4) {
            if (n3.f۱۰۵۸۳r.f۱۰۵۳۷E) {
                n3.e(true);
            } else {
                n3.d(true);
            }
        }
        if (i3 == 4) {
            J j3 = n3.f۱۰۵۸۴s;
            if (j3 == null || !j3.f۱۰۵۱۶B) {
                n3.f(true);
            } else {
                n3.g(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v7, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void a1() {
        p pVarQ0;
        p pVarS0 = S0(c0.h(128));
        if (pVarS0 == null || (pVarS0.f۶۴۷۰h.f۶۴۷۳k & 128) == 0) {
            return;
        }
        g gVarC = s.c();
        c cVarF = gVarC != null ? gVarC.f() : null;
        g gVarD = s.d(gVarC);
        try {
            boolean zH = c0.h(128);
            if (!zH) {
                pVarQ0 = Q0().f۶۴۷۴l;
                if (pVarQ0 == null) {
                }
            }
            pVarQ0 = Q0();
            for (p pVarS1 = S0(zH); pVarS1 != null && (pVarS1.f۶۴۷۳k & 128) != 0; pVarS1 = pVarS1.f۶۴۷۵m) {
                if ((pVarS1.f۶۴۷۲j & 128) != 0) {
                    ?? dVar = 0;
                    ?? F3 = pVarS1;
                    while (F3 != 0) {
                        if (F3 instanceof InterfaceC۰۷۸۷w) {
                            ((InterfaceC۰۷۸۷w) F3).G(this.f۱۰۰۴۶j);
                        } else if ((F3.f۶۴۷۲j & 128) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                            p pVar = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                            int i3 = 0;
                            F3 = F3;
                            dVar = dVar;
                            while (pVar != null) {
                                if ((pVar.f۶۴۷۲j & 128) != 0) {
                                    i3++;
                                    dVar = dVar;
                                    if (i3 == 1) {
                                        F3 = pVar;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new J.d(new p[16]);
                                        }
                                        if (F3 != 0) {
                                            dVar.b(F3);
                                            F3 = 0;
                                        }
                                        dVar.b(pVar);
                                    }
                                }
                                pVar = pVar.f۶۴۷۵m;
                                F3 = F3;
                                dVar = dVar;
                            }
                            if (i3 == 1) {
                            }
                        }
                        F3 = AbstractC۰۷۷۲g.f(dVar);
                    }
                }
                if (pVarS1 != pVarQ0) {
                }
            }
        } finally {
            s.f(gVarC, gVarD, cVarF);
        }
    }

    @Override // N0.b
    public final float b() {
        return this.f۱۰۶۵۴s.f۱۰۴۹۶x.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [T.p] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b1() {
        boolean zH = c0.h(128);
        p pVarQ0 = Q0();
        if (!zH && (pVarQ0 = pVarQ0.f۶۴۷۴l) == null) {
            return;
        }
        for (p pVarS0 = S0(zH); pVarS0 != null && (pVarS0.f۶۴۷۳k & 128) != 0; pVarS0 = pVarS0.f۶۴۷۵m) {
            if ((pVarS0.f۶۴۷۲j & 128) != 0) {
                ?? F3 = pVarS0;
                ?? dVar = 0;
                while (F3 != 0) {
                    if (F3 instanceof InterfaceC۰۷۸۷w) {
                        ((InterfaceC۰۷۸۷w) F3).w(this);
                    } else if ((F3.f۶۴۷۲j & 128) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                        p pVar = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                        int i3 = 0;
                        F3 = F3;
                        dVar = dVar;
                        while (pVar != null) {
                            if ((pVar.f۶۴۷۲j & 128) != 0) {
                                i3++;
                                dVar = dVar;
                                if (i3 == 1) {
                                    F3 = pVar;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new J.d(new p[16]);
                                    }
                                    if (F3 != 0) {
                                        dVar.b(F3);
                                        F3 = 0;
                                    }
                                    dVar.b(pVar);
                                }
                            }
                            pVar = pVar.f۶۴۷۵m;
                            F3 = F3;
                            dVar = dVar;
                        }
                        if (i3 == 1) {
                        }
                    }
                    F3 = AbstractC۰۷۷۲g.f(dVar);
                }
            }
            if (pVarS0 == pVarQ0) {
                return;
            }
        }
    }

    public abstract void c1(p۰۰۱a0.r rVar, p۰۰۹d0.b bVar);

    @Override // p۰۵۶q0.r
    public final long d(long j3) {
        if (!Q0().f۶۴۸۲t) {
            Y0.d.R("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        r rVarG = V.g(this);
        C۰۸۴۵t r3 = (C۰۸۴۵t) H.a(this.f۱۰۶۵۴s);
        r3.C();
        return Y0(rVarG, Z.c.g(E.b(j3, r3.f۱۱۳۵۹T), rVarG.z(0L)));
    }

    public abstract void d1(long j3, float f3, p۰۰۹d0.b bVar);

    public final void e1(long j3, float f3, c cVar, p۰۰۹d0.b bVar) {
        E e3 = this.f۱۰۶۵۴s;
        if (bVar == null) {
            if (this.f۱۰۶۵۳M != null) {
                this.f۱۰۶۵۳M = null;
                m1(null, false);
            }
            m1(cVar, false);
        } else {
            if (cVar != null) {
                Y0.d.Q("both ways to create layers shouldn't be used together");
                throw null;
            }
            if (this.f۱۰۶۵۳M != bVar) {
                this.f۱۰۶۵۳M = null;
                m1(null, false);
                this.f۱۰۶۵۳M = bVar;
            }
            if (this.f۱۰۶۵۲L == null) {
                C۰۸۴۵t r9 = (C۰۸۴۵t) H.a(e3);
                y yVar = this.f۱۰۶۴۹I;
                M m3 = this.f۱۰۶۵۰J;
                g0 g0VarK = r9.k(yVar, m3, bVar);
                g0VarK.h(this.f۱۰۰۴۶j);
                g0VarK.f(j3);
                this.f۱۰۶۵۲L = g0VarK;
                e3.f۱۰۴۷۳G = true;
                m3.invoke();
            }
        }
        if (!h.a(this.f۱۰۶۴۵E, j3)) {
            this.f۱۰۶۴۵E = j3;
            e3.f۱۰۴۷۰D.f۱۰۵۸۳r.w0();
            g0 g0Var = this.f۱۰۶۵۲L;
            if (g0Var != null) {
                g0Var.f(j3);
            } else {
                b0 b0Var = this.f۱۰۶۵۷v;
                if (b0Var != null) {
                    b0Var.W0();
                }
            }
            P.C0(this);
            h0 h0Var = e3.f۱۰۴۸۸p;
            if (h0Var != null) {
                ((C۰۸۴۵t) h0Var).y(e3);
            }
        }
        this.f۱۰۶۴۶F = f3;
        if (this.f۱۰۵۹۰o) {
            return;
        }
        p0(new l0(z0(), this));
    }

    public final void f1(b bVar, boolean z3, boolean z4) {
        g0 g0Var = this.f۱۰۶۵۲L;
        if (g0Var != null) {
            if (this.f۱۰۶۵۹x) {
                if (z4) {
                    long jP0 = P0();
                    float fD = f.d(jP0) / 2.0f;
                    float fB = f.b(jP0) / 2.0f;
                    long j3 = this.f۱۰۰۴۶j;
                    bVar.a(-fD, -fB, ((int) (j3 >> 32)) + fD, ((int) (j3 & 4294967295L)) + fB);
                } else if (z3) {
                    long j4 = this.f۱۰۰۴۶j;
                    bVar.a(0.0f, 0.0f, (int) (j4 >> 32), (int) (j4 & 4294967295L));
                }
                if (bVar.b()) {
                    return;
                }
            }
            g0Var.k(bVar, false);
        }
        long j5 = this.f۱۰۶۴۵E;
        float f3 = (int) (j5 >> 32);
        bVar.f۶۷۹۰a += f3;
        bVar.f۶۷۹۲c += f3;
        float f4 = (int) (j5 & 4294967295L);
        bVar.f۶۷۹۱b += f4;
        bVar.f۶۷۹۳d += f4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public final void g1(I i3) {
        b0 b0Var;
        I i4 = this.C;
        if (i3 != i4) {
            this.C = i3;
            E e3 = this.f۱۰۶۵۴s;
            if (i4 == null || i3.f() != i4.f() || i3.h() != i4.h()) {
                int iF = i3.f();
                int iH = i3.h();
                g0 g0Var = this.f۱۰۶۵۲L;
                if (g0Var != null) {
                    g0Var.h(p۰۰۰a.a.m(iF, iH));
                } else if (e3.E() && (b0Var = this.f۱۰۶۵۷v) != null) {
                    b0Var.W0();
                }
                f0(p۰۰۰a.a.m(iF, iH));
                if (this.f۱۰۶۶۰y != null) {
                    n1(false);
                }
                boolean zH = c0.h(4);
                p pVarQ0 = Q0();
                if (zH || (pVarQ0 = pVarQ0.f۶۴۷۴l) != null) {
                    for (p pVarS0 = S0(zH); pVarS0 != null && (pVarS0.f۶۴۷۳k & 4) != 0; pVarS0 = pVarS0.f۶۴۷۵m) {
                        if ((pVarS0.f۶۴۷۲j & 4) != 0) {
                            ?? F3 = pVarS0;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof InterfaceC۰۷۸۱p) {
                                    ((InterfaceC۰۷۸۱p) F3).e0();
                                } else if ((F3.f۶۴۷۲j & 4) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                    p pVar = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                    int i5 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar != null) {
                                        if ((pVar.f۶۴۷۲j & 4) != 0) {
                                            i5++;
                                            dVar = dVar;
                                            if (i5 == 1) {
                                                F3 = pVar;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new J.d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar.b(F3);
                                                    F3 = 0;
                                                }
                                                dVar.b(pVar);
                                            }
                                        }
                                        pVar = pVar.f۶۴۷۵m;
                                        F3 = F3;
                                        dVar = dVar;
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                F3 = AbstractC۰۷۷۲g.f(dVar);
                            }
                        }
                        if (pVarS0 == pVarQ0) {
                            break;
                        }
                    }
                }
                h0 h0Var = e3.f۱۰۴۸۸p;
                if (h0Var != null) {
                    ((C۰۸۴۵t) h0Var).y(e3);
                }
            }
            LinkedHashMap linkedHashMap = this.f۱۰۶۴۴D;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && !(!i3.i().isEmpty())) || j.a(i3.i(), this.f۱۰۶۴۴D)) {
                return;
            }
            e3.f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۳۵B.g();
            LinkedHashMap linkedHashMap2 = this.f۱۰۶۴۴D;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.f۱۰۶۴۴D = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i3.i());
        }
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final k getLayoutDirection() {
        return this.f۱۰۶۵۴s.f۱۰۴۹۷y;
    }

    public final void h1(p pVar, C۰۷۷۰e r18, long j3, C۰۷۸۳s r21, boolean z3, boolean z4, float f3) {
        if (pVar == null) {
            V0(r18, j3, r21, z3, z4);
            return;
        }
        if (!r18.d(pVar)) {
            h1(AbstractC۰۷۷۲g.e(pVar, r18.c()), r18, j3, r21, z3, z4, f3);
            return;
        }
        a0 a0Var = new a0(this, pVar, r18, j3, r21, z3, z4, f3, 1);
        if (r21.f۱۰۷۲۶j == o.R(r21)) {
            r21.c(pVar, f3, z4, a0Var);
            if (r21.f۱۰۷۲۶j + 1 == o.R(r21)) {
                r21.g();
                return;
            }
            return;
        }
        long jB = r21.b();
        int i3 = r21.f۱۰۷۲۶j;
        r21.f۱۰۷۲۶j = o.R(r21);
        r21.c(pVar, f3, z4, a0Var);
        if (r21.f۱۰۷۲۶j + 1 < o.R(r21) && AbstractC۰۷۷۲g.h(jB, r21.b()) > 0) {
            int i4 = r21.f۱۰۷۲۶j + 1;
            int i5 = i3 + 1;
            Object[] objArr = r21.f۱۰۷۲۴h;
            m.a0(objArr, objArr, i5, i4, r21.f۱۰۷۲۷k);
            long[] jArr = r21.f۱۰۷۲۵i;
            int i6 = r21.f۱۰۷۲۷k;
            j.f(jArr, "<this>");
            System.arraycopy(jArr, i4, jArr, i5, i6 - i4);
            r21.f۱۰۷۲۶j = ((r21.f۱۰۷۲۷k + i3) - r21.f۱۰۷۲۶j) - 1;
        }
        r21.g();
        r21.f۱۰۷۲۶j = i3;
    }

    public final long j1(long j3, boolean z3) {
        g0 g0Var = this.f۱۰۶۵۲L;
        if (g0Var != null) {
            j3 = g0Var.d(j3, false);
        }
        if (!z3 && this.f۱۰۵۸۸m) {
            return j3;
        }
        long j4 = this.f۱۰۶۴۵E;
        return d.g(Z.c.d(j3) + ((int) (j4 >> 32)), Z.c.e(j3) + ((int) (j4 & 4294967295L)));
    }

    @Override // p۰۵۶q0.r
    public final long k(long j3) {
        long jZ = z(j3);
        C۰۸۴۵t r3 = (C۰۸۴۵t) H.a(this.f۱۰۶۵۴s);
        r3.C();
        return E.b(jZ, r3.f۱۱۳۵۸S);
    }

    public final void k1(b0 b0Var, float[] fArr) {
        if (j.a(b0Var, this)) {
            return;
        }
        b0 b0Var2 = this.f۱۰۶۵۷v;
        j.c(b0Var2);
        b0Var2.k1(b0Var, fArr);
        if (!h.a(this.f۱۰۶۴۵E, 0L)) {
            float[] fArr2 = f۱۰۶۳۹P;
            E.d(fArr2);
            long j3 = this.f۱۰۶۴۵E;
            E.h(fArr2, -((int) (j3 >> 32)), -((int) (j3 & 4294967295L)), 0.0f);
            E.g(fArr, fArr2);
        }
        g0 g0Var = this.f۱۰۶۵۲L;
        if (g0Var != null) {
            g0Var.a(fArr);
        }
    }

    public final void l1(b0 b0Var, float[] fArr) {
        b0 b0Var2 = this;
        while (!b0Var2.equals(b0Var)) {
            g0 g0Var = b0Var2.f۱۰۶۵۲L;
            if (g0Var != null) {
                g0Var.i(fArr);
            }
            long j3 = b0Var2.f۱۰۶۴۵E;
            if (!h.a(j3, 0L)) {
                float[] fArr2 = f۱۰۶۳۹P;
                E.d(fArr2);
                E.h(fArr2, (int) (j3 >> 32), (int) (j3 & 4294967295L), 0.0f);
                E.g(fArr, fArr2);
            }
            b0Var2 = b0Var2.f۱۰۶۵۷v;
            j.c(b0Var2);
        }
    }

    @Override // p۰۵۶q0.r
    public final long m(long j3) {
        if (Q0().f۶۴۸۲t) {
            return Y0(V.g(this), ((C۰۸۴۵t) H.a(this.f۱۰۶۵۴s)).F(j3));
        }
        Y0.d.R("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    public final void m1(c cVar, boolean z3) {
        h0 h0Var;
        if (!(cVar == null || this.f۱۰۶۵۳M == null)) {
            Y0.d.Q("layerBlock can't be provided when explicitLayer is provided");
            throw null;
        }
        E e3 = this.f۱۰۶۵۴s;
        boolean z4 = (!z3 && this.f۱۰۶۶۰y == cVar && j.a(this.f۱۰۶۶۱z, e3.f۱۰۴۹۶x) && this.f۱۰۶۴۲A == e3.f۱۰۴۹۷y) ? false : true;
        this.f۱۰۶۶۱z = e3.f۱۰۴۹۶x;
        this.f۱۰۶۴۲A = e3.f۱۰۴۹۷y;
        boolean zD = e3.D();
        M m3 = this.f۱۰۶۵۰J;
        if (!zD || cVar == null) {
            this.f۱۰۶۶۰y = null;
            g0 g0Var = this.f۱۰۶۵۲L;
            if (g0Var != null) {
                g0Var.c();
                e3.f۱۰۴۷۳G = true;
                m3.invoke();
                if (Q0().f۶۴۸۲t && (h0Var = e3.f۱۰۴۸۸p) != null) {
                    ((C۰۸۴۵t) h0Var).y(e3);
                }
            }
            this.f۱۰۶۵۲L = null;
            this.f۱۰۶۵۱K = false;
            return;
        }
        this.f۱۰۶۶۰y = cVar;
        if (this.f۱۰۶۵۲L != null) {
            if (z4) {
                n1(true);
                return;
            }
            return;
        }
        g0 g0VarK = ((C۰۸۴۵t) H.a(e3)).k(this.f۱۰۶۴۹I, m3, null);
        g0VarK.h(this.f۱۰۰۴۶j);
        g0VarK.f(this.f۱۰۶۴۵E);
        this.f۱۰۶۵۲L = g0VarK;
        n1(true);
        e3.f۱۰۴۷۳G = true;
        m3.invoke();
    }

    public final void n1(boolean z3) {
        h0 h0Var;
        if (this.f۱۰۶۵۳M != null) {
            return;
        }
        g0 g0Var = this.f۱۰۶۵۲L;
        if (g0Var == null) {
            if (this.f۱۰۶۶۰y == null) {
                return;
            }
            Y0.d.R("null layer with a non-null layerBlock");
            throw null;
        }
        c cVar = this.f۱۰۶۶۰y;
        if (cVar == null) {
            Y0.d.S("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        M m3 = f۱۰۶۳۷N;
        m3.e(1.0f);
        m3.g(1.0f);
        m3.a(1.0f);
        if (m3.f۶۹۰۷l != 0.0f) {
            m3.f۶۹۰۳h |= 8;
            m3.f۶۹۰۷l = 0.0f;
        }
        if (m3.f۶۹۰۸m != 0.0f) {
            m3.f۶۹۰۳h |= 16;
            m3.f۶۹۰۸m = 0.0f;
        }
        m3.h(0.0f);
        long j3 = C.f۶۸۹۰a;
        m3.c(j3);
        m3.k(j3);
        if (m3.f۶۹۱۲q != 0.0f) {
            m3.f۶۹۰۳h |= 256;
            m3.f۶۹۱۲q = 0.0f;
        }
        if (m3.f۶۹۱۳r != 0.0f) {
            m3.f۶۹۰۳h |= 512;
            m3.f۶۹۱۳r = 0.0f;
        }
        if (m3.f۶۹۱۴s != 0.0f) {
            m3.f۶۹۰۳h |= 1024;
            m3.f۶۹۱۴s = 0.0f;
        }
        if (m3.f۶۹۱۵t != 8.0f) {
            m3.f۶۹۰۳h |= 2048;
            m3.f۶۹۱۵t = 8.0f;
        }
        m3.m(S.f۶۹۴۳b);
        m3.i(K.f۶۸۹۷a);
        m3.d(false);
        if (!j.a(null, null)) {
            m3.f۶۹۰۳h |= 131072;
        }
        if (!K.p(m3.f۶۹۱۹x, 0)) {
            m3.f۶۹۰۳h |= 32768;
            m3.f۶۹۱۹x = 0;
        }
        m3.f۶۹۲۰y = 9205357640488583168L;
        m3.f۶۹۰۲B = null;
        m3.f۶۹۰۳h = 0;
        E e3 = this.f۱۰۶۵۴s;
        m3.f۶۹۲۱z = e3.f۱۰۴۹۶x;
        m3.f۶۹۰۱A = e3.f۱۰۴۹۷y;
        m3.f۶۹۲۰y = p۰۰۰a.a.l0(this.f۱۰۰۴۶j);
        ((C۰۸۴۵t) H.a(e3)).getSnapshotObserver().a(this, C۰۷۷۱f.f۱۰۶۷۳m, new M(2, cVar));
        C۰۷۸۶v r3 = this.f۱۰۶۴۸H;
        if (r3 == null) {
            r3 = new C۰۷۸۶v();
            this.f۱۰۶۴۸H = r3;
        }
        r3.f۱۰۷۳۵a = m3.f۶۹۰۴i;
        r3.f۱۰۷۳۶b = m3.f۶۹۰۵j;
        r3.f۱۰۷۳۷c = m3.f۶۹۰۷l;
        r3.f۱۰۷۳۸d = m3.f۶۹۰۸m;
        r3.f۱۰۷۳۹e = m3.f۶۹۱۲q;
        r3.f۱۰۷۴۰f = m3.f۶۹۱۳r;
        r3.f۱۰۷۴۱g = m3.f۶۹۱۴s;
        r3.f۱۰۷۴۲h = m3.f۶۹۱۵t;
        r3.f۱۰۷۴۳i = m3.f۶۹۱۶u;
        g0Var.e(m3);
        this.f۱۰۶۵۹x = m3.f۶۹۱۸w;
        this.f۱۰۶۴۳B = m3.f۶۹۰۶k;
        if (!z3 || (h0Var = e3.f۱۰۴۸۸p) == null) {
            return;
        }
        ((C۰۸۴۵t) h0Var).y(e3);
    }

    public final boolean o1(long j3) {
        long j4 = 9187343241974906880L ^ (j3 & 9187343241974906880L);
        if (((~j4) & (j4 - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        g0 g0Var = this.f۱۰۶۵۲L;
        return g0Var == null || !this.f۱۰۶۵۹x || g0Var.j(j3);
    }

    @Override // p۰۵۶q0.r
    public final boolean p() {
        return Q0().f۶۴۸۲t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [T.p] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [T.p] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // p۰۵۶q0.P, p۰۵۶q0.G
    public final Object q() {
        E e3 = this.f۱۰۶۵۴s;
        if (!e3.C.f(64)) {
            return null;
        }
        Q0();
        Object objD0 = null;
        for (p pVar = (p0) e3.C.f۲۸۵۵e; pVar != null; pVar = pVar.f۶۴۷۴l) {
            if ((pVar.f۶۴۷۲j & 64) != 0) {
                ?? F3 = pVar;
                ?? dVar = 0;
                while (F3 != 0) {
                    if (F3 instanceof k0) {
                        objD0 = ((k0) F3).d0(objD0);
                    } else if ((F3.f۶۴۷۲j & 64) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                        p pVar2 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                        int i3 = 0;
                        F3 = F3;
                        dVar = dVar;
                        while (pVar2 != null) {
                            if ((pVar2.f۶۴۷۲j & 64) != 0) {
                                i3++;
                                dVar = dVar;
                                if (i3 == 1) {
                                    F3 = pVar2;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new J.d(new p[16]);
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
        }
        return objD0;
    }

    @Override // p۰۶۲s0.P
    public final P q0() {
        return this.f۱۰۶۵۶u;
    }

    @Override // N0.b
    public final float r() {
        return this.f۱۰۶۵۴s.f۱۰۴۹۶x.r();
    }

    @Override // p۰۵۶q0.r
    public final void t(float[] fArr) {
        h0 h0VarA = H.a(this.f۱۰۶۵۴s);
        l1(i1(V.g(this)), fArr);
        C۰۸۴۵t r3 = (C۰۸۴۵t) h0VarA;
        r3.C();
        E.g(fArr, r3.f۱۱۳۵۸S);
        float fD = Z.c.d(r3.f۱۱۳۶۲W);
        float fE = Z.c.e(r3.f۱۱۳۶۲W);
        float[] fArr2 = r3.f۱۱۳۵۷R;
        E.d(fArr2);
        E.h(fArr2, fD, fE, 0.0f);
        p۰۶۵t0.M.y(fArr, fArr2);
    }

    @Override // p۰۵۶q0.r
    public final r v() {
        if (Q0().f۶۴۸۲t) {
            Z0();
            return ((b0) this.f۱۰۶۵۴s.C.f۲۸۵۴d).f۱۰۶۵۷v;
        }
        Y0.d.R("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // p۰۵۶q0.r
    public final long x() {
        return this.f۱۰۰۴۶j;
    }

    @Override // p۰۶۲s0.P
    public final boolean x0() {
        return this.C != null;
    }

    @Override // p۰۶۲s0.P
    public final E y0() {
        return this.f۱۰۶۵۴s;
    }

    @Override // p۰۵۶q0.r
    public final long z(long j3) {
        if (!Q0().f۶۴۸۲t) {
            Y0.d.R("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        Z0();
        for (b0 b0Var = this; b0Var != null; b0Var = b0Var.f۱۰۶۵۷v) {
            j3 = b0Var.j1(j3, true);
        }
        return j3;
    }

    @Override // p۰۶۲s0.P
    public final I z0() {
        I i3 = this.C;
        if (i3 != null) {
            return i3;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }

    @Override // p۰۶۲s0.P
    public final r w0() {
        return this;
    }
}
