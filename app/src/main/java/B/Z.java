package B;

import B0.C۰۰۲۹a;
import B0.C۰۰۳۱c;
import B0.C۰۰۳۴f;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import android.content.ClipDescription;
import android.view.ActionMode;
import java.util.ArrayList;
import p۰۶۵t0.C۰۸۲۲h;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;
import p۰۶۵t0.Q0;
import p۰۶۵t0.R0;
import p۰۷۹x.n0;
import p۰۷۹x.o0;
import p۰۷۹x.p0;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f۲۳۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public H0.t f۲۳۵b = p0.f۱۲۰۷۹a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p۰۴۱l2.c f۲۳۶c = G.f۱۸۲l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p۰۷۹x.O f۲۳۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۳۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public H0.J f۲۳۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC۰۸۱۹f0 f۲۴۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q0 f۲۴۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p۰۲۸i0.a f۲۴۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Y.o f۲۴۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۴۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۴۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f۲۴۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f۲۴۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f۲۴۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۴۹p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C۰۱۹۸l0 f۲۵۰q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f۲۵۱r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public H0.A f۲۵۲s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public T f۲۵۳t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final V f۲۵۴u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final X f۲۵۵v;

    public Z(o0 o0Var) {
        this.f۲۳۴a = o0Var;
        H0.A a3 = new H0.A((String) null, 0L, 7);
        H.X x3 = H.X.f۲۷۲۶m;
        this.f۲۳۸e = C۰۱۸۱d.O(a3, x3);
        this.f۲۳۹f = H0.I.f۲۹۵۰h;
        Boolean bool = Boolean.TRUE;
        this.f۲۴۴k = C۰۱۸۱d.O(bool, x3);
        this.f۲۴۵l = C۰۱۸۱d.O(bool, x3);
        this.f۲۴۶m = 0L;
        this.f۲۴۸o = 0L;
        this.f۲۴۹p = C۰۱۸۱d.O(null, x3);
        this.f۲۵۰q = C۰۱۸۱d.O(null, x3);
        this.f۲۵۱r = -1;
        this.f۲۵۲s = new H0.A((String) null, 0L, 7);
        this.f۲۵۴u = new V(this, 1);
        this.f۲۵۵v = new X(this);
    }

    public static final void a(Z z3, Z.c cVar) {
        z3.f۲۵۰q.setValue(cVar);
    }

    public static final void b(Z z3, p۰۷۹x.D d3) {
        z3.f۲۴۹p.setValue(d3);
    }

    public static final long c(Z z3, H0.A a3, long j3, boolean z4, boolean z5, r rVar, boolean z6) {
        n0 n0VarD;
        C۰۰۲۰q r4;
        boolean z7;
        boolean z8;
        p۰۲۸i0.a aVar;
        int i3;
        p۰۷۹x.O o3 = z3.f۲۳۷d;
        if (o3 == null || (n0VarD = o3.d()) == null) {
            return B0.I.f۴۳۶b;
        }
        H0.t tVar = z3.f۲۳۵b;
        long j4 = a3.f۲۹۲۰b;
        int i4 = B0.I.f۴۳۷c;
        int iC = tVar.c((int) (j4 >> 32));
        H0.t tVar2 = z3.f۲۳۵b;
        long j5 = a3.f۲۹۲۰b;
        long jU = p۰۳۶k0.c.u(iC, tVar2.c((int) (j5 & 4294967295L)));
        int iB = n0VarD.b(j3, false);
        int i5 = (z5 || z4) ? iB : (int) (jU >> 32);
        int i6 = (!z5 || z4) ? iB : (int) (jU & 4294967295L);
        T t3 = z3.f۲۵۳t;
        int i7 = -1;
        if (!z4 && t3 != null && (i3 = z3.f۲۵۱r) != -1) {
            i7 = i3;
        }
        B0.G g3 = n0VarD.f۱۲۰۳۳a;
        if (z4) {
            r4 = null;
        } else {
            int i8 = (int) (jU >> 32);
            int i9 = (int) (jU & 4294967295L);
            r4 = new C۰۰۲۰q(new C۰۰۱۹p(p۰۰۰a.a.Z(g3, i8), i8, 1L), new C۰۰۱۹p(p۰۰۰a.a.Z(g3, i9), i9, 1L), B0.I.f(jU));
        }
        T t4 = new T(z5, r4, new C۰۰۱۸o(i5, i6, i7, g3));
        if (r4 != null && t3 != null && z5 == t3.f۲۱۵b) {
            C۰۰۱۸o r3 = (C۰۰۱۸o) t3.f۲۱۷d;
            r3.getClass();
            if (i5 == r3.f۳۲۷b && i6 == r3.f۳۲۸c) {
                return j5;
            }
        }
        z3.f۲۵۳t = t4;
        z3.f۲۵۱r = iB;
        C۰۰۲۰q r5 = rVar.e(t4);
        long jU2 = p۰۳۶k0.c.u(z3.f۲۳۵b.b(r5.f۳۳۴a.f۳۳۲b), z3.f۲۳۵b.b(r5.f۳۳۵b.f۳۳۲b));
        if (B0.I.a(jU2, j5)) {
            return j5;
        }
        boolean z9 = B0.I.f(jU2) != B0.I.f(j5) && B0.I.a(p۰۳۶k0.c.u((int) (4294967295L & jU2), (int) (jU2 >> 32)), j5);
        boolean z10 = B0.I.b(jU2) && B0.I.b(j5);
        C۰۰۳۴f r6 = a3.f۲۹۱۹a;
        if (z6 && r6.f۴۶۳a.length() > 0 && !z9 && !z10 && (aVar = z3.f۲۴۲i) != null) {
            ((p۰۲۸i0.b) aVar).a();
        }
        z3.f۲۳۶c.i(e(r6, jU2));
        if (!z6) {
            z3.t(!B0.I.b(jU2));
        }
        p۰۷۹x.O o4 = z3.f۲۳۷d;
        if (o4 != null) {
            o4.f۱۱۸۳۲q.setValue(Boolean.valueOf(z6));
        }
        p۰۷۹x.O o5 = z3.f۲۳۷d;
        if (o5 != null) {
            o5.f۱۱۸۲۸m.setValue(Boolean.valueOf(!B0.I.b(jU2) && p۰۰۰a.a.d0(z3, true)));
        }
        p۰۷۹x.O o6 = z3.f۲۳۷d;
        if (o6 == null) {
            z7 = false;
        } else {
            if (B0.I.b(jU2)) {
                z7 = false;
            } else {
                z7 = false;
                if (p۰۰۰a.a.d0(z3, false)) {
                    z8 = true;
                }
                o6.f۱۱۸۲۹n.setValue(Boolean.valueOf(z8));
            }
            z8 = z7;
            o6.f۱۱۸۲۹n.setValue(Boolean.valueOf(z8));
        }
        p۰۷۹x.O o7 = z3.f۲۳۷d;
        if (o7 != null) {
            o7.f۱۱۸۳۰o.setValue(Boolean.valueOf((B0.I.b(jU2) && p۰۰۰a.a.d0(z3, true)) ? true : z7));
        }
        return jU2;
    }

    public static H0.A e(C۰۰۳۴f r3, long j3) {
        return new H0.A(r3, j3, (B0.I) null);
    }

    public final void d(boolean z3) {
        if (B0.I.b(l().f۲۹۲۰b)) {
            return;
        }
        InterfaceC۰۸۱۹f0 r3 = this.f۲۴۰g;
        if (r3 != null) {
            ((C۰۸۲۲h) r3).b(p۰۵۳o2.a.Y(l()));
        }
        if (z3) {
            int iD = B0.I.d(l().f۲۹۲۰b);
            this.f۲۳۶c.i(e(l().f۲۹۱۹a, p۰۳۶k0.c.u(iD, iD)));
            r(p۰۷۹x.E.f۱۱۷۸۷h);
        }
    }

    public final void f() {
        if (B0.I.b(l().f۲۹۲۰b)) {
            return;
        }
        InterfaceC۰۸۱۹f0 r3 = this.f۲۴۰g;
        if (r3 != null) {
            ((C۰۸۲۲h) r3).b(p۰۵۳o2.a.Y(l()));
        }
        C۰۰۳۴f r4 = p۰۵۳o2.a.b0(l(), l().f۲۹۱۹a.f۴۶۳a.length());
        C۰۰۳۴f r5 = p۰۵۳o2.a.a0(l(), l().f۲۹۱۹a.f۴۶۳a.length());
        C۰۰۳۱c r6 = new C۰۰۳۱c(r4);
        r6.b(r5);
        C۰۰۳۴f r7 = r6.c();
        int iE = B0.I.e(l().f۲۹۲۰b);
        this.f۲۳۶c.i(e(r7, p۰۳۶k0.c.u(iE, iE)));
        r(p۰۷۹x.E.f۱۱۷۸۷h);
        o0 o0Var = this.f۲۳۴a;
        if (o0Var != null) {
            o0Var.f۱۲۰۵۹f = true;
        }
    }

    public final void g(Z.c cVar) {
        if (!B0.I.b(l().f۲۹۲۰b)) {
            p۰۷۹x.O o3 = this.f۲۳۷d;
            n0 n0VarD = o3 != null ? o3.d() : null;
            int iD = (cVar == null || n0VarD == null) ? B0.I.d(l().f۲۹۲۰b) : this.f۲۳۵b.b(n0VarD.b(cVar.f۶۷۹۴a, true));
            this.f۲۳۶c.i(H0.A.a(l(), null, p۰۳۶k0.c.u(iD, iD), 5));
        }
        r((cVar == null || l().f۲۹۱۹a.f۴۶۳a.length() <= 0) ? p۰۷۹x.E.f۱۱۷۸۷h : p۰۷۹x.E.f۱۱۷۸۹j);
        t(false);
    }

    public final void h(boolean z3) {
        Y.o oVar;
        p۰۷۹x.O o3 = this.f۲۳۷d;
        if (o3 != null && !o3.b() && (oVar = this.f۲۴۳j) != null) {
            oVar.a(Y.h.f۶۷۲۵m);
        }
        this.f۲۵۲s = l();
        t(z3);
        r(p۰۷۹x.E.f۱۱۷۸۸i);
    }

    public final Z.c i() {
        return (Z.c) this.f۲۵۰q.getValue();
    }

    public final boolean j() {
        return ((Boolean) this.f۲۴۵l.getValue()).booleanValue();
    }

    public final long k(boolean z3) {
        n0 n0VarD;
        B0.G g3;
        long j3;
        p۰۷۹x.W w3;
        p۰۷۹x.O o3 = this.f۲۳۷d;
        if (o3 == null || (n0VarD = o3.d()) == null || (g3 = n0VarD.f۱۲۰۳۳a) == null) {
            return 9205357640488583168L;
        }
        p۰۷۹x.O o4 = this.f۲۳۷d;
        C۰۰۳۴f r4 = (o4 == null || (w3 = o4.f۱۱۸۱۶a) == null) ? null : w3.f۱۱۸۸۰a;
        if (r4 == null) {
            return 9205357640488583168L;
        }
        if (!p۰۴۵m2.j.a(r4.f۴۶۳a, g3.f۴۲۶a.f۴۱۶a.f۴۶۳a)) {
            return 9205357640488583168L;
        }
        H0.A aL = l();
        if (z3) {
            long j4 = aL.f۲۹۲۰b;
            int i3 = B0.I.f۴۳۷c;
            j3 = j4 >> 32;
        } else {
            long j5 = aL.f۲۹۲۰b;
            int i4 = B0.I.f۴۳۷c;
            j3 = j5 & 4294967295L;
        }
        int iC = this.f۲۳۵b.c((int) j3);
        boolean zF = B0.I.f(l().f۲۹۲۰b);
        int iE = g3.e(iC);
        B0.n nVar = g3.f۴۲۷b;
        if (iE >= nVar.f۴۹۱f) {
            return 9205357640488583168L;
        }
        boolean z4 = g3.a(((!z3 || zF) && (z3 || !zF)) ? Math.max(iC + (-1), 0) : iC) == g3.i(iC);
        nVar.j(iC);
        int length = ((C۰۰۳۴f) nVar.f۴۸۶a.f۴۹۸c).f۴۶۳a.length();
        ArrayList arrayList = nVar.f۴۹۳h;
        B0.q qVar = (B0.q) arrayList.get(iC == length ? Z1.o.R(arrayList) : p۰۵۳o2.a.S(arrayList, iC));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        int iB = qVar.b(iC);
        C0.G g4 = r3.f۴۴۸d;
        float fH = z4 ? g4.h(iB, false) : g4.i(iB, false);
        long j6 = g3.f۴۲۸c;
        return X.d.g(X.k.r(fH, 0.0f, (int) (j6 >> 32)), X.k.r(nVar.b(iE), 0.0f, (int) (j6 & 4294967295L)));
    }

    public final H0.A l() {
        return (H0.A) this.f۲۳۸e.getValue();
    }

    public final void m() {
        Q0 q3 = this.f۲۴۱h;
        if ((q3 != null ? ((p۰۶۵t0.U) q3).f۱۱۱۵۷d : 0) != 1 || q3 == null) {
            return;
        }
        p۰۶۵t0.U u3 = (p۰۶۵t0.U) q3;
        u3.f۱۱۱۵۷d = 2;
        ActionMode actionMode = u3.f۱۱۱۵۵b;
        if (actionMode != null) {
            actionMode.finish();
        }
        u3.f۱۱۱۵۵b = null;
    }

    public final void n() {
        C۰۰۳۴f r3;
        InterfaceC۰۸۱۹f0 r4 = this.f۲۴۰g;
        if (r4 == null || (r3 = ((C۰۸۲۲h) r4).a()) == null) {
            return;
        }
        C۰۰۳۱c r5 = new C۰۰۳۱c(p۰۵۳o2.a.b0(l(), l().f۲۹۱۹a.f۴۶۳a.length()));
        r5.b(r3);
        C۰۰۳۴f r6 = r5.c();
        C۰۰۳۴f r7 = p۰۵۳o2.a.a0(l(), l().f۲۹۱۹a.f۴۶۳a.length());
        C۰۰۳۱c r8 = new C۰۰۳۱c(r6);
        r8.b(r7);
        C۰۰۳۴f r9 = r8.c();
        int length = r3.f۴۶۳a.length() + B0.I.e(l().f۲۹۲۰b);
        this.f۲۳۶c.i(e(r9, p۰۳۶k0.c.u(length, length)));
        r(p۰۷۹x.E.f۱۱۷۸۷h);
        o0 o0Var = this.f۲۳۴a;
        if (o0Var != null) {
            o0Var.f۱۲۰۵۹f = true;
        }
    }

    public final void o() {
        H0.A aE = e(l().f۲۹۱۹a, p۰۳۶k0.c.u(0, l().f۲۹۱۹a.f۴۶۳a.length()));
        this.f۲۳۶c.i(aE);
        this.f۲۵۲s = H0.A.a(this.f۲۵۲s, null, aE.f۲۹۲۰b, 5);
        h(true);
    }

    public final void p(boolean z3) {
        this.f۲۴۴k.setValue(Boolean.valueOf(z3));
    }

    public final void q(boolean z3) {
        this.f۲۴۵l.setValue(Boolean.valueOf(z3));
    }

    public final void r(p۰۷۹x.E e3) {
        p۰۷۹x.O o3 = this.f۲۳۷d;
        if (o3 != null) {
            if (o3.a() == e3) {
                o3 = null;
            }
            if (o3 != null) {
                o3.f۱۱۸۲۶k.setValue(e3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:79:0x0195  */
    public final void s() {
        Y y3;
        Z.d dVar;
        float fE;
        p۰۵۶q0.r rVarC;
        B0.G g3;
        p۰۵۶q0.r rVarC2;
        B0.G g4;
        p۰۵۶q0.r rVarC3;
        p۰۵۶q0.r rVarC4;
        InterfaceC۰۸۱۹f0 r4;
        if (j()) {
            p۰۷۹x.O o3 = this.f۲۳۷d;
            if (o3 == null || ((Boolean) o3.f۱۱۸۳۲q.getValue()).booleanValue()) {
                boolean z3 = this.f۲۳۹f instanceof H0.u;
                Y y4 = (B0.I.b(l().f۲۹۲۰b) || z3) ? null : new Y(this, 0);
                boolean zB = B0.I.b(l().f۲۹۲۰b);
                C۰۱۹۸l0 r5 = this.f۲۴۴k;
                Y y5 = (zB || !((Boolean) r5.getValue()).booleanValue() || z3) ? null : new Y(this, 1);
                if (!((Boolean) r5.getValue()).booleanValue() || (r4 = this.f۲۴۰g) == null) {
                    y3 = null;
                } else {
                    ClipDescription primaryClipDescription = ((C۰۸۲۲h) r4).f۱۱۲۳۶a.getPrimaryClipDescription();
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        y3 = new Y(this, 2);
                    } else {
                        y3 = null;
                    }
                }
                Y y6 = B0.I.c(l().f۲۹۲۰b) != l().f۲۹۱۹a.f۴۶۳a.length() ? new Y(this, 3) : null;
                Q0 q3 = this.f۲۴۱h;
                if (q3 != null) {
                    p۰۷۹x.O o4 = this.f۲۳۷d;
                    if (o4 == null) {
                        y6 = y6;
                        dVar = Z.d.f۶۷۹۵e;
                    } else {
                        p۰۷۹x.O o5 = o4.f۱۱۸۳۱p ^ true ? o4 : null;
                        if (o5 != null) {
                            int iC = this.f۲۳۵b.c((int) (l().f۲۹۲۰b >> 32));
                            int iC2 = this.f۲۳۵b.c((int) (l().f۲۹۲۰b & 4294967295L));
                            p۰۷۹x.O o6 = this.f۲۳۷d;
                            long jZ = 0;
                            long jZ2 = (o6 == null || (rVarC4 = o6.c()) == null) ? 0L : rVarC4.z(k(true));
                            p۰۷۹x.O o7 = this.f۲۳۷d;
                            if (o7 != null && (rVarC3 = o7.c()) != null) {
                                jZ = rVarC3.z(k(false));
                            }
                            p۰۷۹x.O o8 = this.f۲۳۷d;
                            float fE2 = 0.0f;
                            if (o8 == null || (rVarC2 = o8.c()) == null) {
                                y6 = y6;
                                fE = 0.0f;
                            } else {
                                n0 n0VarD = o5.d();
                                fE = Z.c.e(rVarC2.z(X.d.g(0.0f, (n0VarD == null || (g4 = n0VarD.f۱۲۰۳۳a) == null) ? 0.0f : g4.c(iC).f۶۷۹۷b)));
                            }
                            p۰۷۹x.O o9 = this.f۲۳۷d;
                            if (o9 != null && (rVarC = o9.c()) != null) {
                                n0 n0VarD2 = o5.d();
                                fE2 = Z.c.e(rVarC.z(X.d.g(0.0f, (n0VarD2 == null || (g3 = n0VarD2.f۱۲۰۳۳a) == null) ? 0.0f : g3.c(iC2).f۶۷۹۷b)));
                            }
                            dVar = new Z.d(Math.min(Z.c.d(jZ2), Z.c.d(jZ)), Math.min(fE, fE2), Math.max(Z.c.d(jZ2), Z.c.d(jZ)), (o5.f۱۱۸۱۶a.f۱۱۸۸۶g.b() * 25) + Math.max(Z.c.e(jZ2), Z.c.e(jZ)));
                        } else {
                            y6 = y6;
                            dVar = Z.d.f۶۷۹۵e;
                        }
                    }
                    p۰۶۵t0.U u3 = (p۰۶۵t0.U) q3;
                    p۰۷۳v0.b bVar = u3.f۱۱۱۵۶c;
                    bVar.f۱۱۶۲۵b = dVar;
                    bVar.f۱۱۶۲۶c = y4;
                    bVar.f۱۱۶۲۸e = y5;
                    bVar.f۱۱۶۲۷d = y3;
                    bVar.f۱۱۶۲۹f = y6;
                    ActionMode actionMode = u3.f۱۱۱۵۵b;
                    if (actionMode != null) {
                        actionMode.invalidate();
                    } else {
                        u3.f۱۱۱۵۷d = 1;
                        u3.f۱۱۱۵۵b = R0.f۱۱۱۴۶a.b(u3.f۱۱۱۵۴a, new p۰۷۳v0.a(bVar), 1);
                    }
                }
            }
        }
    }

    public final void t(boolean z3) {
        p۰۷۹x.O o3 = this.f۲۳۷d;
        if (o3 != null) {
            o3.f۱۱۸۲۷l.setValue(Boolean.valueOf(z3));
        }
        if (z3) {
            s();
        } else {
            m();
        }
    }
}
