package p۰۶۲s0;

import H.AbstractC۰۲۰۹r0;
import H.C۰۱۸۱d;
import H.C۰۲۱۴u;
import J.d;
import P.e;
import T.a;
import T.p;
import android.view.View;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: renamed from: s0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۷۷۲g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۷۷۰e f۱۰۶۸۵a = new C۰۷۷۰e(0);

    public static final long a(float f3, boolean z3) {
        return ((z3 ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f3)) << 32);
    }

    public static final void b(d dVar, p pVar) {
        d dVarV = t(pVar).v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            int i4 = i3 - 1;
            Object[] objArr = dVarV.f۴۰۱۳h;
            do {
                dVar.b((p) ((E) objArr[i4]).C.f۲۸۵۶f);
                i4--;
            } while (i4 >= 0);
        }
    }

    public static final int c(P p3, C۰۷۲۹n r5) {
        P pQ0 = p3.q0();
        if (pQ0 == null) {
            Y0.d.R("Child of " + p3 + " cannot be null when calculating alignment line");
            throw null;
        }
        if (p3.z0().i().containsKey(r5)) {
            Integer num = (Integer) p3.z0().i().get(r5);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iZ = pQ0.Z(r5);
        if (iZ == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        pQ0.f۱۰۵۸۹n = true;
        p3.f۱۰۵۹۰o = true;
        p3.D0();
        pQ0.f۱۰۵۸۹n = false;
        p3.f۱۰۵۹۰o = false;
        return iZ + ((int) (r5 instanceof C۰۷۲۹n ? pQ0.B0() & 4294967295L : pQ0.B0() >> 32));
    }

    public static final boolean d(C۰۷۶۹d r3) {
        p0 p0Var = (p0) t(r3).C.f۲۸۵۵e;
        j.d(p0Var, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return p0Var.f۱۰۷۱۶u;
    }

    public static final p e(InterfaceC۰۷۷۸m r3, int i3) {
        p pVar = ((p) r3).f۶۴۷۰h.f۶۴۷۵m;
        if (pVar == null || (pVar.f۶۴۷۳k & i3) == 0) {
            return null;
        }
        while (pVar != null) {
            int i4 = pVar.f۶۴۷۲j;
            if ((i4 & 2) != 0) {
                return null;
            }
            if ((i4 & i3) != 0) {
                return pVar;
            }
            pVar = pVar.f۶۴۷۵m;
        }
        return null;
    }

    public static final p f(d dVar) {
        if (dVar == null || dVar.l()) {
            return null;
        }
        return (p) dVar.o(dVar.f۴۰۱۵j - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static final InterfaceC۰۷۸۸x g(p pVar) {
        if ((pVar.f۶۴۷۲j & 2) != 0) {
            if (!(pVar instanceof InterfaceC۰۷۸۸x)) {
                if (pVar instanceof AbstractC۰۷۷۹n) {
                    loop0: while (true) {
                        pVar = ((AbstractC۰۷۷۹n) pVar).f۱۰۷۱۲v;
                        while (pVar != 0) {
                            if (pVar instanceof InterfaceC۰۷۸۸x) {
                                return (InterfaceC۰۷۸۸x) pVar;
                            }
                            if (!(pVar instanceof AbstractC۰۷۷۹n) || (pVar.f۶۴۷۲j & 2) == 0) {
                                pVar = pVar.f۶۴۷۵m;
                            }
                        }
                        break loop0;
                    }
                }
            } else {
                return (InterfaceC۰۷۸۸x) pVar;
            }
        }
        return null;
    }

    public static final int h(long j3, long j4) {
        boolean z3 = ((int) (j3 & 4294967295L)) != 0;
        if (z3 != (((int) (4294967295L & j4)) != 0)) {
            return z3 ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j3 >> 32)) - Float.intBitsToFloat((int) (j4 >> 32)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object i(InterfaceC۰۷۷۷l r3, AbstractC۰۲۰۹r0 r4) {
        if (!((p) r3).f۶۴۷۰h.f۶۴۸۲t) {
            Y0.d.R("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        e eVar = (e) t(r3).f۱۰۴۶۸A;
        eVar.getClass();
        return C۰۱۸۱d.P(eVar, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [T.p] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final r0 j(InterfaceC۰۷۷۸m r9, Object obj) {
        C۰۲۱۴u r3;
        p pVar = ((p) r9).f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        p pVar2 = pVar.f۶۴۷۴l;
        E eT = t(r9);
        while (eT != null) {
            if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 262144) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 262144) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof r0) {
                                r0 r0Var = (r0) F3;
                                if (obj.equals(r0Var.x())) {
                                    return r0Var;
                                }
                            } else if ((F3.f۶۴۷۲j & 262144) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                int i3 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar3 != null) {
                                    if ((pVar3.f۶۴۷۲j & 262144) != 0) {
                                        i3++;
                                        dVar = dVar;
                                        if (i3 == 1) {
                                            F3 = pVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new d(new p[16]);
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
                            F3 = f(dVar);
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, s0.m, s0.r0] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [T.p] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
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
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final r0 k(r0 r0Var) {
        C۰۲۱۴u r3;
        p pVar = ((p) r0Var).f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        p pVar2 = pVar.f۶۴۷۴l;
        E eT = t(r0Var);
        while (eT != null) {
            if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 262144) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 262144) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof r0) {
                                r0 r0Var2 = (r0) F3;
                                if (j.a(r0Var.x(), r0Var2.x()) && a.a(r0Var, r0Var2)) {
                                    return r0Var2;
                                }
                            } else if ((F3.f۶۴۷۲j & 262144) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                int i3 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar3 != null) {
                                    if ((pVar3.f۶۴۷۲j & 262144) != 0) {
                                        i3++;
                                        dVar = dVar;
                                        if (i3 == 1) {
                                            F3 = pVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new d(new p[16]);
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
                            F3 = f(dVar);
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
        }
        return null;
    }

    public static final int l(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(InterfaceC۰۷۸۱p r3) {
        if (((p) r3).f۶۴۷۰h.f۶۴۸۲t) {
            r(r3, 1).W0();
        }
    }

    public static final void n(InterfaceC۰۷۸۸x r3) {
        t(r3).A();
    }

    public static final void o(o0 o0Var) {
        t(o0Var).B();
    }

    public static final boolean p(E e3) {
        if (e3.f۱۰۴۸۲j != null) {
            E eS = e3.s();
            if ((eS != null ? eS.f۱۰۴۸۲j : null) == null || e3.f۱۰۴۷۰D.f۱۰۵۶۷b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(p pVar, p۰۴۱l2.a aVar) {
        e0 e0Var = pVar.f۶۴۷۶n;
        if (e0Var == null) {
            e0Var = new e0((d0) pVar);
            pVar.f۶۴۷۶n = e0Var;
        }
        ((C۰۸۴۵t) u(pVar)).getSnapshotObserver().a(e0Var, C۰۷۷۱f.f۱۰۶۷۴n, aVar);
    }

    public static final b0 r(InterfaceC۰۷۷۸m r3, int i3) {
        b0 b0Var = ((p) r3).f۶۴۷۰h.f۶۴۷۷o;
        j.c(b0Var);
        if (b0Var.Q0() != r3 || !c0.h(i3)) {
            return b0Var;
        }
        b0 b0Var2 = b0Var.f۱۰۶۵۶u;
        j.c(b0Var2);
        return b0Var2;
    }

    public static final b0 s(InterfaceC۰۷۷۸m r3) {
        if (!((p) r3).f۶۴۷۰h.f۶۴۸۲t) {
            Y0.d.R("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        b0 b0VarR = r(r3, 2);
        if (b0VarR.Q0().f۶۴۸۲t) {
            return b0VarR;
        }
        Y0.d.R("LayoutCoordinates is not attached.");
        throw null;
    }

    public static final E t(InterfaceC۰۷۷۸m r3) {
        b0 b0Var = ((p) r3).f۶۴۷۰h.f۶۴۷۷o;
        if (b0Var != null) {
            return b0Var.f۱۰۶۵۴s;
        }
        Y0.d.S("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    public static final h0 u(InterfaceC۰۷۷۸m r3) {
        h0 h0Var = t(r3).f۱۰۴۸۸p;
        if (h0Var != null) {
            return h0Var;
        }
        Y0.d.S("This node does not have an owner.");
        throw null;
    }

    public static final View v(InterfaceC۰۷۷۸m r3) {
        if (((p) r3).f۶۴۷۰h.f۶۴۸۲t) {
            return (View) H.a(t(r3));
        }
        Y0.d.R("Cannot get View because the Modifier node is not currently attached.");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, s0.m, s0.r0] */
    /* JADX WARN: Type inference failed for: r12v0, types: [l2.c] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [T.p] */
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
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void w(r0 r0Var, c cVar) {
        C۰۲۱۴u r3;
        p pVar = ((p) r0Var).f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        p pVar2 = pVar.f۶۴۷۴l;
        E eT = t(r0Var);
        while (eT != null) {
            if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 262144) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 262144) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            boolean zBooleanValue = true;
                            if (F3 instanceof r0) {
                                r0 r0Var2 = (r0) F3;
                                if (j.a(r0Var.x(), r0Var2.x()) && a.a(r0Var, r0Var2)) {
                                    zBooleanValue = ((Boolean) cVar.i(r0Var2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((F3.f۶۴۷۲j & 262144) != 0) && (F3 instanceof AbstractC۰۷۷۹n)) {
                                    p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                    int i3 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f۶۴۷۲j & 262144) != 0) {
                                            i3++;
                                            dVar = dVar;
                                            if (i3 == 1) {
                                                F3 = pVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new d(new p[16]);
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
                            }
                            F3 = f(dVar);
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:58:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[LOOP:0: B:8:0x001e->B:61:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00a2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, s0.r0] */
    /* JADX WARN: Type inference failed for: r13v0, types: [l2.c] */
    /* JADX WARN: Type inference failed for: r7v10, types: [T.p] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [T.p] */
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
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0033 -> B:6:0x0017). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0036 -> B:6:0x0017). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final void x(p۰۶۲s0.r0 r12, p۰۴۱l2.c r13) {
        /*
            r0 = r12
            T.p r0 = (T.p) r0
            T.p r0 = r0.f۶۴۷۰h
            boolean r1 = r0.f۶۴۸۲t
            r2 = 0
            if (r1 == 0) goto Lab
            J.d r1 = new J.d
            r3 = 16
            T.p[] r4 = new T.p[r3]
            r1.<init>(r4)
            T.p r4 = r0.f۶۴۷۵m
            if (r4 != 0) goto L1b
        L17:
            b(r1, r0)
            goto L1e
        L1b:
            r1.b(r4)
        L1e:
            boolean r0 = r1.m()
            if (r0 == 0) goto Laa
            int r0 = r1.f۴۰۱۵j
            r4 = 1
            int r0 = r0 - r4
            java.lang.Object r0 = r1.o(r0)
            T.p r0 = (T.p) r0
            int r5 = r0.f۶۴۷۳k
            r6 = 262144(0x40000, float:3.67342E-40)
            r5 = r5 & r6
            if (r5 == 0) goto L17
            r5 = r0
        L36:
            if (r5 == 0) goto L17
            int r7 = r5.f۶۴۷۲j
            r7 = r7 & r6
            if (r7 == 0) goto La7
            r8 = r2
            r7 = r5
        L3f:
            if (r7 == 0) goto La7
            boolean r9 = r7 instanceof p۰۶۲s0.r0
            if (r9 == 0) goto L6e
            s0.r0 r7 = (p۰۶۲s0.r0) r7
            java.lang.Object r9 = r12.x()
            java.lang.Object r10 = r7.x()
            boolean r9 = p۰۴۵m2.j.a(r9, r10)
            if (r9 == 0) goto L62
            boolean r9 = T.a.a(r12, r7)
            if (r9 == 0) goto L62
            java.lang.Object r7 = r13.i(r7)
            s0.q0 r7 = (p۰۶۲s0.q0) r7
            goto L64
        L62:
            s0.q0 r7 = p۰۶۲s0.q0.f۱۰۷۱۷h
        L64:
            s0.q0 r9 = p۰۶۲s0.q0.f۱۰۷۱۹j
            if (r7 != r9) goto L69
            return
        L69:
            s0.q0 r9 = p۰۶۲s0.q0.f۱۰۷۱۸i
            if (r7 == r9) goto L1e
            goto La2
        L6e:
            int r9 = r7.f۶۴۷۲j
            r9 = r9 & r6
            if (r9 == 0) goto La2
            boolean r9 = r7 instanceof p۰۶۲s0.AbstractC۰۷۷۹n
            if (r9 == 0) goto La2
            r9 = r7
            s0.n r9 = (p۰۶۲s0.AbstractC۰۷۷۹n) r9
            T.p r9 = r9.f۱۰۷۱۲v
            r10 = 0
        L7d:
            if (r9 == 0) goto L9f
            int r11 = r9.f۶۴۷۲j
            r11 = r11 & r6
            if (r11 == 0) goto L9c
            int r10 = r10 + 1
            if (r10 != r4) goto L8a
            r7 = r9
            goto L9c
        L8a:
            if (r8 != 0) goto L93
            J.d r8 = new J.d
            T.p[] r11 = new T.p[r3]
            r8.<init>(r11)
        L93:
            if (r7 == 0) goto L99
            r8.b(r7)
            r7 = r2
        L99:
            r8.b(r9)
        L9c:
            T.p r9 = r9.f۶۴۷۵m
            goto L7d
        L9f:
            if (r10 != r4) goto La2
            goto L3f
        La2:
            T.p r7 = f(r8)
            goto L3f
        La7:
            T.p r5 = r5.f۶۴۷۵m
            goto L36
        Laa:
            return
        Lab:
            java.lang.String r12 = "visitSubtreeIf called on an unattached node"
            Y0.d.R(r12)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۶۲s0.AbstractC۰۷۷۲g.x(s0.r0, l2.c):void");
    }
}
