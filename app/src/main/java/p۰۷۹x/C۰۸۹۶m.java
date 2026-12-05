package p۰۷۹x;

import B0.F;
import B0.G;
import B0.n;
import B0.p;
import H0.A;
import H0.t;
import N0.a;
import N0.b;
import N0.e;
import N0.k;
import R.g;
import R.s;
import Z1.D;
import java.util.List;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۵۶q0.AbstractC۰۷۱۸c;
import p۰۵۶q0.H;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;

/* JADX INFO: renamed from: x.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۹۶m implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O f۱۲۰۱۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f۱۲۰۱۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f۱۲۰۱۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f۱۲۰۱۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f۱۲۰۱۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۰۱۷f;

    public C۰۸۹۶m(O o3, c cVar, A a3, t tVar, b bVar, int i3) {
        this.f۱۲۰۱۲a = o3;
        this.f۱۲۰۱۳b = cVar;
        this.f۱۲۰۱۴c = a3;
        this.f۱۲۰۱۵d = tVar;
        this.f۱۲۰۱۶e = bVar;
        this.f۱۲۰۱۷f = i3;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:73:0x0167  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:76:0x016f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0171  */
    /* JADX WARN: Code duplicated, block: B:81:0x017a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0275  */
    /* JADX WARN: Code duplicated, block: B:99:0x027d  */
    @Override // p۰۵۶q0.H
    public final I c(J j3, List list, long j4) {
        boolean z3;
        n0 n0Var;
        int iJ;
        int iH;
        int i3;
        p pVar;
        int iMin;
        int iMin2;
        int i4;
        G g3;
        p pVar2;
        C۰۸۹۶m r6;
        O o3;
        O o4 = this.f۱۲۰۱۲a;
        g gVarC = s.c();
        c cVarF = gVarC != null ? gVarC.f() : null;
        g gVarD = s.d(gVarC);
        try {
            n0 n0VarD = o4.d();
            s.f(gVarC, gVarD, cVarF);
            G g4 = n0VarD != null ? n0VarD.f۱۲۰۳۳a : null;
            W w3 = o4.f۱۱۸۱۶a;
            k layoutDirection = j3.getLayoutDirection();
            int i5 = w3.f۱۱۸۸۵f;
            boolean z4 = w3.f۱۱۸۸۴e;
            int i6 = w3.f۱۱۸۸۲c;
            if (g4 != null) {
                n nVar = g4.f۴۲۷b;
                if (nVar.f۴۸۶a.b()) {
                    z3 = z4;
                    n0Var = n0VarD;
                    w3.a(layoutDirection);
                    iJ = a.j(j4);
                    iH = ((!z3 || p۰۵۳o2.a.Q(i5, 2)) && a.d(j4)) ? a.h(j4) : Integer.MAX_VALUE;
                    if (z3 && p۰۵۳o2.a.Q(i5, 2)) {
                        i3 = 1;
                    } else {
                        i3 = i6;
                    }
                    if (iJ != iH) {
                        pVar2 = w3.f۱۱۸۸۹j;
                        if (pVar2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iH = X.k.s(L.k(pVar2.c()), iJ, iH);
                    }
                    pVar = w3.f۱۱۸۸۹j;
                    if (pVar == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    int iG = a.g(j4);
                    iMin = Math.min(0, 262142);
                    if (iH == Integer.MAX_VALUE) {
                        iMin2 = Integer.MAX_VALUE;
                    } else {
                        iMin2 = Math.min(iH, 262142);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        i4 = iMin;
                    } else {
                        i4 = iMin2;
                    }
                    int iB = p۰۳۶k0.c.B(i4);
                    n nVar2 = new n(pVar, p۰۳۶k0.c.c(iMin, iMin2, Math.min(iB, 0), iG != Integer.MAX_VALUE ? Math.min(iB, iG) : Integer.MAX_VALUE), i3, p۰۵۳o2.a.Q(i5, 2));
                    g3 = new G(new F(w3.f۱۱۸۸۰a, w3.f۱۱۸۸۱b, w3.f۱۱۸۸۸i, w3.f۱۱۸۸۲c, w3.f۱۱۸۸۴e, w3.f۱۱۸۸۵f, w3.f۱۱۸۸۶g, layoutDirection, w3.f۱۱۸۸۷h, j4), nVar2, p۰۳۶k0.c.O(j4, p۰۰۰a.a.m(L.k(nVar2.f۴۸۹d), L.k(nVar2.f۴۹۰e))));
                } else {
                    F f3 = g4.f۴۲۶a;
                    if (j.a(f3.f۴۱۶a, w3.f۱۱۸۸۰a) && f3.f۴۱۷b.c(w3.f۱۱۸۸۱b) && j.a(f3.f۴۱۸c, w3.f۱۱۸۸۸i) && f3.f۴۱۹d == i6 && f3.f۴۲۰e == z4 && p۰۵۳o2.a.Q(f3.f۴۲۱f, i5) && j.a(f3.f۴۲۲g, w3.f۱۱۸۸۶g) && f3.f۴۲۳h == layoutDirection && j.a(f3.f۴۲۴i, w3.f۱۱۸۸۷h)) {
                        int iJ2 = a.j(j4);
                        z3 = z4;
                        long j5 = f3.f۴۲۵j;
                        if (iJ2 == a.j(j5) && ((!z3 && !p۰۵۳o2.a.Q(i5, 2)) || (a.h(j4) == a.h(j5) && a.g(j4) == a.g(j5)))) {
                            o4 = o4;
                            n0Var = n0VarD;
                            g3 = new G(new F(f3.f۴۱۶a, w3.f۱۱۸۸۱b, f3.f۴۱۸c, f3.f۴۱۹d, f3.f۴۲۰e, f3.f۴۲۱f, f3.f۴۲۲g, f3.f۴۲۳h, f3.f۴۲۴i, j4), nVar, p۰۳۶k0.c.O(j4, p۰۰۰a.a.m(L.k(nVar.f۴۸۹d), L.k(nVar.f۴۹۰e))));
                        }
                    } else {
                        z3 = z4;
                    }
                    n0Var = n0VarD;
                    w3.a(layoutDirection);
                    iJ = a.j(j4);
                    if (z3) {
                    }
                    if (z3) {
                        i3 = i6;
                    } else {
                        i3 = i6;
                    }
                    if (iJ != iH) {
                        pVar2 = w3.f۱۱۸۸۹j;
                        if (pVar2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iH = X.k.s(L.k(pVar2.c()), iJ, iH);
                    }
                    pVar = w3.f۱۱۸۸۹j;
                    if (pVar == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    int iG2 = a.g(j4);
                    iMin = Math.min(0, 262142);
                    if (iH == Integer.MAX_VALUE) {
                        iMin2 = Integer.MAX_VALUE;
                    } else {
                        iMin2 = Math.min(iH, 262142);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        i4 = iMin;
                    } else {
                        i4 = iMin2;
                    }
                    int iB2 = p۰۳۶k0.c.B(i4);
                    n nVar3 = new n(pVar, p۰۳۶k0.c.c(iMin, iMin2, Math.min(iB2, 0), iG2 != Integer.MAX_VALUE ? Math.min(iB2, iG2) : Integer.MAX_VALUE), i3, p۰۵۳o2.a.Q(i5, 2));
                    g3 = new G(new F(w3.f۱۱۸۸۰a, w3.f۱۱۸۸۱b, w3.f۱۱۸۸۸i, w3.f۱۱۸۸۲c, w3.f۱۱۸۸۴e, w3.f۱۱۸۸۵f, w3.f۱۱۸۸۶g, layoutDirection, w3.f۱۱۸۸۷h, j4), nVar3, p۰۳۶k0.c.O(j4, p۰۰۰a.a.m(L.k(nVar3.f۴۸۹d), L.k(nVar3.f۴۹۰e))));
                }
            } else {
                z3 = z4;
                n0Var = n0VarD;
                w3.a(layoutDirection);
                iJ = a.j(j4);
                if (z3) {
                }
                if (z3) {
                    i3 = i6;
                } else {
                    i3 = i6;
                }
                if (iJ != iH) {
                    pVar2 = w3.f۱۱۸۸۹j;
                    if (pVar2 == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iH = X.k.s(L.k(pVar2.c()), iJ, iH);
                }
                pVar = w3.f۱۱۸۸۹j;
                if (pVar == null) {
                    throw new IllegalStateException("layoutIntrinsics must be called first");
                }
                int iG3 = a.g(j4);
                iMin = Math.min(0, 262142);
                if (iH == Integer.MAX_VALUE) {
                    iMin2 = Integer.MAX_VALUE;
                } else {
                    iMin2 = Math.min(iH, 262142);
                }
                if (iMin2 == Integer.MAX_VALUE) {
                    i4 = iMin;
                } else {
                    i4 = iMin2;
                }
                int iB3 = p۰۳۶k0.c.B(i4);
                n nVar4 = new n(pVar, p۰۳۶k0.c.c(iMin, iMin2, Math.min(iB3, 0), iG3 != Integer.MAX_VALUE ? Math.min(iB3, iG3) : Integer.MAX_VALUE), i3, p۰۵۳o2.a.Q(i5, 2));
                g3 = new G(new F(w3.f۱۱۸۸۰a, w3.f۱۱۸۸۱b, w3.f۱۱۸۸۸i, w3.f۱۱۸۸۲c, w3.f۱۱۸۸۴e, w3.f۱۱۸۸۵f, w3.f۱۱۸۸۶g, layoutDirection, w3.f۱۱۸۸۷h, j4), nVar4, p۰۳۶k0.c.O(j4, p۰۰۰a.a.m(L.k(nVar4.f۴۸۹d), L.k(nVar4.f۴۹۰e))));
            }
            long j6 = g3.f۴۲۸c;
            Integer numValueOf = Integer.valueOf((int) (j6 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j6 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            if (j.a(g4, g3)) {
                r6 = this;
                o3 = o4;
            } else {
                n0 n0Var2 = n0Var;
                n0 n0Var3 = new n0(g3, n0Var2 != null ? n0Var2.f۱۲۰۳۵c : null);
                o3 = o4;
                o3.f۱۱۸۲۴i.setValue(n0Var3);
                o3.f۱۱۸۳۱p = false;
                r6 = this;
                r6.f۱۲۰۱۳b.i(g3);
                L.p(o3, r6.f۱۲۰۱۴c, r6.f۱۲۰۱۵d);
            }
            o3.f۱۱۸۲۲g.setValue(new e(r6.f۱۲۰۱۶e.l0(r6.f۱۲۰۱۷f == 1 ? L.k(g3.f۴۲۷b.b(0)) : 0)));
            return j3.v0(iIntValue, iIntValue2, D.S(new Y1.g(AbstractC۰۷۱۸c.f۱۰۰۶۸a, Integer.valueOf(Math.round(g3.f۴۲۹d))), new Y1.g(AbstractC۰۷۱۸c.f۱۰۰۶۹b, Integer.valueOf(Math.round(g3.f۴۳۰e)))), C۰۸۸۸e.f۱۱۹۳۰k);
        } catch (Throwable th) {
            s.f(gVarC, gVarD, cVarF);
            throw th;
        }
    }

    @Override // p۰۵۶q0.H
    public final int i(InterfaceC۰۷۳۰o r3, List list, int i3) {
        O o3 = this.f۱۲۰۱۲a;
        o3.f۱۱۸۱۶a.a(r3.getLayoutDirection());
        p pVar = o3.f۱۱۸۱۶a.f۱۱۸۸۹j;
        if (pVar != null) {
            return L.k(pVar.c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}
