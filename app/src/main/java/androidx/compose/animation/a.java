package androidx.compose.animation;

import A.k;
import B.C۰۰۲۶x;
import E.W0;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import H.Q0;
import H.X;
import T.q;
import Y1.n;
import p۰۳۸l.C۰۶۰۸m;
import p۰۳۸l.C۰۶۰۹n;
import p۰۳۸l.C۰۶۱۱p;
import p۰۳۸l.E;
import p۰۳۸l.F;
import p۰۳۸l.P;
import p۰۳۸l.r;
import p۰۳۸l.v;
import p۰۳۸l.w;
import p۰۳۸l.y;
import p۰۳۸l.z;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۲m.K;
import p۰۴۲m.a0;
import p۰۴۲m.g0;
import p۰۴۲m.k0;
import p۰۴۲m.m0;
import p۰۴۲m.n0;
import p۰۴۵m2.j;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:225:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:229:? A[RETURN, SYNTHETIC] */
    public static final void a(g0 g0Var, c cVar, q qVar, E e3, F f3, e eVar, P.a aVar, C۰۲۰۷q r35, int i3) {
        int i4;
        E eA;
        F fA;
        boolean z3;
        a0 a0Var;
        a0 a0VarA;
        C۰۲۱۵u0 r9;
        r35.b0(-891967166);
        if ((i3 & 6) == 0) {
            i4 = (r35.g(g0Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r35.i(cVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r35.g(qVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r35.g(e3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r35.g(f3) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= r35.i(eVar) ? 131072 : 65536;
        }
        int i5 = i4 | 1572864;
        if ((12582912 & i3) == 0) {
            i5 |= r35.i(aVar) ? 8388608 : 4194304;
        }
        int i6 = i5;
        if ((i6 & 4793491) != 4793490 || !r35.F()) {
            C۰۱۹۸l0 r8 = g0Var.f۹۱۱۵d;
            if (((Boolean) cVar.i(r8.getValue())).booleanValue() || ((Boolean) cVar.i(g0Var.c())).booleanValue() || g0Var.g() || g0Var.d()) {
                r35.Z(1787977937);
                int i7 = i6 & 14;
                int i8 = i7 | 48;
                int i9 = i8 & 14;
                boolean z4 = ((i9 ^ 6) > 4 && r35.g(g0Var)) || (i8 & 6) == 4;
                Object objP = r35.P();
                X x3 = C۰۱۹۹m.f۲۷۷۱a;
                if (z4 || objP == x3) {
                    objP = g0Var.c();
                    r35.j0(objP);
                }
                if (g0Var.g()) {
                    objP = g0Var.c();
                }
                r35.Z(-466616829);
                v vVarB = b(g0Var, cVar, objP, r35);
                r35.r(false);
                Object value = r8.getValue();
                r35.Z(-466616829);
                v vVarB2 = b(g0Var, cVar, value, r35);
                r35.r(false);
                int i10 = i9 | 3072;
                int i11 = k0.f۹۱۳۹a;
                int i12 = (i10 & 14) ^ 6;
                boolean z5 = (i12 > 4 && r35.g(g0Var)) || (i10 & 6) == 4;
                Object objP2 = r35.P();
                if (z5 || objP2 == x3) {
                    objP2 = new g0(new K(vVarB), g0Var, k.k(new StringBuilder(), g0Var.f۹۱۱۴c, " > EnterExitTransition"));
                    r35.j0(objP2);
                }
                g0 g0Var2 = (g0) objP2;
                boolean zG = ((i12 > 4 && r35.g(g0Var)) || (i10 & 6) == 4) | r35.g(g0Var2);
                Object objP3 = r35.P();
                if (zG || objP3 == x3) {
                    objP3 = new C۰۰۲۶x(g0Var, 25, g0Var2);
                    r35.j0(objP3);
                }
                C۰۱۸۱d.d(g0Var2, (c) objP3, r35);
                if (g0Var.g()) {
                    g0Var2.k(vVarB, vVarB2);
                } else {
                    g0Var2.l(vVarB2);
                    g0Var2.f۹۱۲۲k.setValue(Boolean.FALSE);
                }
                InterfaceC۰۱۸۲d0 r3 = C۰۱۸۱d.R(eVar, r35);
                Object objC = g0Var2.c();
                C۰۱۹۸l0 r10 = g0Var2.f۹۱۱۵d;
                Object objInvoke = eVar.invoke(objC, r10.getValue());
                boolean zG2 = r35.g(g0Var2) | r35.g(r3);
                Object objP4 = r35.P();
                if (zG2 || objP4 == x3) {
                    objP4 = new C۰۶۱۱p(g0Var2, r3, null);
                    r35.j0(objP4);
                }
                e eVar2 = (e) objP4;
                Object objP5 = r35.P();
                X x4 = X.f۲۷۲۶m;
                if (objP5 == x3) {
                    objP5 = C۰۱۸۱d.O(objInvoke, x4);
                    r35.j0(objP5);
                }
                InterfaceC۰۱۸۲d0 r4 = (InterfaceC۰۱۸۲d0) objP5;
                n nVar = n.f۶۷۷۲a;
                boolean zI = r35.i(eVar2);
                Object objP6 = r35.P();
                if (zI || objP6 == x3) {
                    objP6 = new Q0(eVar2, r4, null);
                    r35.j0(objP6);
                }
                C۰۱۸۱d.e(r35, nVar, (e) objP6);
                Object objC2 = g0Var2.c();
                v vVar = v.f۸۸۳۲j;
                if (objC2 == vVar && r10.getValue() == vVar && ((Boolean) r4.getValue()).booleanValue()) {
                    r35.Z(1790256282);
                    r35.r(false);
                    z3 = false;
                } else {
                    r35.Z(1788869559);
                    boolean z6 = i7 == 4;
                    Object objP7 = r35.P();
                    if (z6 || objP7 == x3) {
                        objP7 = new r();
                        r35.j0(objP7);
                    }
                    r rVar = (r) objP7;
                    m0 m0Var = z.f۸۸۴۴a;
                    y yVar = y.f۸۸۴۳i;
                    boolean zG3 = r35.g(g0Var2);
                    Object objP8 = r35.P();
                    if (zG3 || objP8 == x3) {
                        objP8 = C۰۱۸۱d.O(e3, x4);
                        r35.j0(objP8);
                    }
                    InterfaceC۰۱۸۲d0 r12 = (InterfaceC۰۱۸۲d0) objP8;
                    Object objC3 = g0Var2.c();
                    Object value2 = r10.getValue();
                    v vVar2 = v.f۸۸۳۱i;
                    if (objC3 == value2 && g0Var2.c() == vVar2) {
                        if (g0Var2.g()) {
                            r12.setValue(e3);
                        } else {
                            eA = E.f۸۷۵۱b;
                            r12.setValue(eA);
                        }
                    } else if (r10.getValue() == vVar2) {
                        eA = ((E) r12.getValue()).a(e3);
                        r12.setValue(eA);
                    }
                    E e4 = (E) r12.getValue();
                    boolean zG4 = r35.g(g0Var2);
                    Object objP9 = r35.P();
                    if (zG4 || objP9 == x3) {
                        objP9 = C۰۱۸۱d.O(f3, x4);
                        r35.j0(objP9);
                    }
                    InterfaceC۰۱۸۲d0 r13 = (InterfaceC۰۱۸۲d0) objP9;
                    if (g0Var2.c() == r10.getValue() && g0Var2.c() == vVar2) {
                        if (g0Var2.g()) {
                            r13.setValue(f3);
                        } else {
                            fA = F.f۸۷۵۳b;
                            r13.setValue(fA);
                        }
                    } else if (r10.getValue() != vVar2) {
                        fA = ((F) r13.getValue()).a(f3);
                        r13.setValue(fA);
                    }
                    F f4 = (F) r13.getValue();
                    boolean z7 = (e4.f۸۷۵۲a.f۸۷۷۰b == null && f4.f۸۷۵۵a.f۸۷۷۰b == null) ? false : true;
                    f4.f۸۷۵۵a.getClass();
                    if (z7) {
                        r35.Z(-821375963);
                        m0 m0Var2 = n0.f۹۱۵۸g;
                        Object objP10 = r35.P();
                        if (objP10 == x3) {
                            objP10 = "Built-in slide";
                            r35.j0("Built-in slide");
                        }
                        z3 = false;
                        a0 a0VarA2 = k0.a(g0Var2, m0Var2, (String) objP10, r35, 384, 0);
                        r35.r(false);
                        a0Var = a0VarA2;
                    } else {
                        z3 = false;
                        r35.Z(-821278096);
                        r35.r(false);
                        a0Var = null;
                    }
                    r35.Z(-821099041);
                    r35.r(z3);
                    r35.Z(-820883777);
                    r35.r(z3);
                    P p3 = e4.f۸۷۵۲a;
                    p3.getClass();
                    P p4 = f4.f۸۷۵۵a;
                    p4.getClass();
                    boolean z8 = (p3.f۸۷۶۹a == null && p4.f۸۷۶۹a == null) ? z3 : true;
                    p3.getClass();
                    p4.getClass();
                    if (z8) {
                        r35.Z(-675389204);
                        m0 m0Var3 = n0.f۹۱۵۲a;
                        Object objP11 = r35.P();
                        if (objP11 == x3) {
                            objP11 = "Built-in alpha";
                            r35.j0("Built-in alpha");
                        }
                        a0VarA = k0.a(g0Var2, m0Var3, (String) objP11, r35, 384, 0);
                        r35.r(z3);
                    } else {
                        r35.Z(-675252433);
                        r35.r(z3);
                        a0VarA = null;
                    }
                    r35.Z(-675057009);
                    r35.r(z3);
                    r35.Z(-674835793);
                    r35.r(z3);
                    boolean zI2 = r35.i(a0VarA) | r35.g(e4) | r35.g(f4) | r35.i(null) | r35.g(g0Var2) | r35.i(null);
                    Object objP12 = r35.P();
                    if (zI2 || objP12 == x3) {
                        objP12 = new w(a0VarA, null, g0Var2, e4, f4, null);
                        r35.j0(objP12);
                    }
                    w wVar = (w) objP12;
                    T.n nVar2 = T.n.f۶۴۶۹b;
                    boolean zG5 = r35.g(yVar) | r35.h(true);
                    Object objP13 = r35.P();
                    if (zG5 || objP13 == x3) {
                        objP13 = new W0(true, yVar, 1);
                        r35.j0(objP13);
                    }
                    q qVarJ = androidx.compose.ui.graphics.a.a(nVar2, (c) objP13).j(new EnterExitTransitionElement(g0Var2, a0Var, e4, f4, yVar, wVar));
                    r35.Z(1581766416);
                    r35.r(z3);
                    q qVarJ2 = qVar.j(qVarJ.j(nVar2));
                    Object objP14 = r35.P();
                    if (objP14 == x3) {
                        objP14 = new C۰۶۰۸m(rVar);
                        r35.j0(objP14);
                    }
                    C۰۶۰۸m r11 = (C۰۶۰۸m) objP14;
                    int i13 = r35.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r14 = r35.n();
                    q qVarD = T.a.d(r35, qVarJ2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    p۰۴۱l2.a aVar2 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r35.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r35.d0();
                    if (r35.f۲۸۰۹O) {
                        r35.m(aVar2);
                    } else {
                        r35.m0();
                    }
                    C۰۱۸۱d.V(r35, r11, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r35, r14, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r15 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r35.f۲۸۰۹O || !j.a(r35.P(), Integer.valueOf(i13))) {
                        k.p(i13, r35, i13, r15);
                    }
                    C۰۱۸۱d.V(r35, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    aVar.f(rVar, r35, Integer.valueOf((i6 >> 18) & 112));
                    r35.r(true);
                    r35.r(z3);
                }
                r35.r(z3);
            } else {
                r35.Z(1790262234);
                r35.r(false);
            }
            r9 = r35.v();
            if (r9 != null) {
                r9.f۲۸۶۳d = new C۰۶۰۹n(g0Var, cVar, qVar, e3, f3, eVar, aVar, i3);
            }
        }
        r35.U();
        r9 = r35.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new C۰۶۰۹n(g0Var, cVar, qVar, e3, f3, eVar, aVar, i3);
        }
    }

    public static final v b(g0 g0Var, c cVar, Object obj, C۰۲۰۷q r9) {
        r9.V(-902048200, 0, g0Var, null);
        boolean zG = g0Var.g();
        v vVar = v.f۸۸۳۰h;
        v vVar2 = v.f۸۸۳۲j;
        v vVar3 = v.f۸۸۳۱i;
        if (zG) {
            r9.Z(2101296683);
            r9.r(false);
            if (((Boolean) cVar.i(obj)).booleanValue()) {
                vVar = vVar3;
            } else if (((Boolean) cVar.i(g0Var.c())).booleanValue()) {
                vVar = vVar2;
            }
        } else {
            r9.Z(2101530516);
            Object objP = r9.P();
            if (objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = C۰۱۸۱d.O(Boolean.FALSE, X.f۲۷۲۶m);
                r9.j0(objP);
            }
            InterfaceC۰۱۸۲d0 r3 = (InterfaceC۰۱۸۲d0) objP;
            if (((Boolean) cVar.i(g0Var.c())).booleanValue()) {
                r3.setValue(Boolean.TRUE);
            }
            if (((Boolean) cVar.i(obj)).booleanValue()) {
                vVar = vVar3;
            } else if (((Boolean) r3.getValue()).booleanValue()) {
                vVar = vVar2;
            }
            r9.r(false);
        }
        r9.r(false);
        return vVar;
    }
}
