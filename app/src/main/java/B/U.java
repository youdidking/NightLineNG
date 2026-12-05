package B;

import B0.C۰۰۳۴f;
import H0.C۰۲۲۶a;
import H0.InterfaceC۰۲۳۴i;
import java.util.List;
import p۰۷۹x.n0;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۳۴f f۲۱۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۲۱۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B0.G f۲۲۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H0.t f۲۲۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f۲۲۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f۲۲۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۰۳۴f f۲۲۴g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H0.A f۲۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n0 f۲۲۶i;

    public U(H0.A a3, H0.t tVar, n0 n0Var, i0 i0Var) {
        C۰۰۳۴f r3 = a3.f۲۹۱۹a;
        B0.G g3 = n0Var != null ? n0Var.f۱۲۰۳۳a : null;
        long j3 = a3.f۲۹۲۰b;
        this.f۲۱۸a = r3;
        this.f۲۱۹b = j3;
        this.f۲۲۰c = g3;
        this.f۲۲۱d = tVar;
        this.f۲۲۲e = i0Var;
        this.f۲۲۳f = j3;
        this.f۲۲۴g = r3;
        this.f۲۲۵h = a3;
        this.f۲۲۶i = n0Var;
    }

    public final List a(p۰۴۱l2.c cVar) {
        if (!B0.I.b(this.f۲۲۳f)) {
            return Z1.o.S(new C۰۲۲۶a("", 0), new H0.z(B0.I.e(this.f۲۲۳f), B0.I.e(this.f۲۲۳f)));
        }
        InterfaceC۰۲۳۴i r6 = (InterfaceC۰۲۳۴i) cVar.i(this);
        if (r6 != null) {
            return X.d.F(r6);
        }
        return null;
    }

    public final Integer b() {
        B0.G g3 = this.f۲۲۰c;
        if (g3 == null) {
            return null;
        }
        int iD = B0.I.d(this.f۲۲۳f);
        H0.t tVar = this.f۲۲۱d;
        return Integer.valueOf(tVar.b(g3.d(g3.e(tVar.c(iD)), true)));
    }

    public final Integer c() {
        B0.G g3 = this.f۲۲۰c;
        if (g3 == null) {
            return null;
        }
        int iE = B0.I.e(this.f۲۲۳f);
        H0.t tVar = this.f۲۲۱d;
        return Integer.valueOf(tVar.b(g3.h(g3.e(tVar.c(iE)))));
    }

    public final Integer d() {
        int length;
        B0.G g3 = this.f۲۲۰c;
        if (g3 == null) {
            return null;
        }
        int iQ = q();
        while (true) {
            C۰۰۳۴f r3 = this.f۲۱۸a;
            if (iQ < r3.f۴۶۳a.length()) {
                int length2 = this.f۲۲۴g.f۴۶۳a.length() - 1;
                if (iQ <= length2) {
                    length2 = iQ;
                }
                long jK = g3.k(length2);
                int i3 = B0.I.f۴۳۷c;
                int i4 = (int) (jK & 4294967295L);
                if (i4 > iQ) {
                    length = this.f۲۲۱d.b(i4);
                    break;
                }
                iQ++;
            } else {
                length = r3.f۴۶۳a.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int iB;
        B0.G g3 = this.f۲۲۰c;
        if (g3 == null) {
            return null;
        }
        for (int iQ = q(); iQ > 0; iQ--) {
            int length = this.f۲۲۴g.f۴۶۳a.length() - 1;
            if (iQ <= length) {
                length = iQ;
            }
            long jK = g3.k(length);
            int i3 = B0.I.f۴۳۷c;
            int i4 = (int) (jK >> 32);
            if (i4 < iQ) {
                iB = this.f۲۲۱d.b(i4);
                return Integer.valueOf(iB);
            }
        }
        iB = 0;
        return Integer.valueOf(iB);
    }

    public final boolean f() {
        B0.G g3 = this.f۲۲۰c;
        return (g3 != null ? g3.i(q()) : null) != M0.h.f۴۴۹۰i;
    }

    public final int g(B0.G g3, int i3) {
        int iQ = q();
        i0 i0Var = this.f۲۲۲e;
        if (i0Var.f۳۱۳a == null) {
            i0Var.f۳۱۳a = Float.valueOf(g3.c(iQ).f۶۷۹۶a);
        }
        int iE = g3.e(iQ) + i3;
        if (iE < 0) {
            return 0;
        }
        B0.n nVar = g3.f۴۲۷b;
        if (iE >= nVar.f۴۹۱f) {
            return this.f۲۲۴g.f۴۶۳a.length();
        }
        float fB = nVar.b(iE) - 1;
        Float f3 = i0Var.f۳۱۳a;
        p۰۴۵m2.j.c(f3);
        float fFloatValue = f3.floatValue();
        if ((f() && fFloatValue >= g3.g(iE)) || (!f() && fFloatValue <= g3.f(iE))) {
            return g3.d(iE, true);
        }
        return this.f۲۲۱d.b(nVar.e(X.d.g(f3.floatValue(), fB)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public final int h(n0 n0Var, int i3) {
        Z.d dVarY;
        p۰۵۶q0.r rVar = n0Var.f۱۲۰۳۴b;
        if (rVar == null) {
            dVarY = Z.d.f۶۷۹۵e;
        } else {
            p۰۵۶q0.r rVar2 = n0Var.f۱۲۰۳۵c;
            dVarY = rVar2 != null ? rVar2.Y(rVar, true) : null;
            if (dVarY == null) {
                dVarY = Z.d.f۶۷۹۵e;
            }
        }
        long j3 = this.f۲۲۵h.f۲۹۲۰b;
        int i4 = B0.I.f۴۳۷c;
        H0.t tVar = this.f۲۲۱d;
        int iC = tVar.c((int) (j3 & 4294967295L));
        B0.G g3 = n0Var.f۱۲۰۳۳a;
        Z.d dVarC = g3.c(iC);
        return tVar.b(g3.f۴۲۷b.e(X.d.g(dVarC.f۶۷۹۶a, (Z.f.b(X.d.h(dVarY.d(), dVarY.c())) * i3) + dVarC.f۶۷۹۷b)));
    }

    public final void i() {
        C۰۰۳۴f r3 = this.f۲۲۴g;
        i0 i0Var = this.f۲۲۲e;
        i0Var.f۳۱۳a = null;
        if (r3.f۴۶۳a.length() > 0) {
            if (f()) {
                i0Var.f۳۱۳a = null;
                if (r3.f۴۶۳a.length() > 0) {
                    String str = r3.f۴۶۳a;
                    long j3 = this.f۲۲۳f;
                    int i3 = B0.I.f۴۳۷c;
                    int iO = p۰۷۹x.L.o((int) (j3 & 4294967295L), str);
                    if (iO != -1) {
                        p(iO, iO);
                        return;
                    }
                    return;
                }
                return;
            }
            i0Var.f۳۱۳a = null;
            if (r3.f۴۶۳a.length() > 0) {
                String str2 = r3.f۴۶۳a;
                long j4 = this.f۲۲۳f;
                int i4 = B0.I.f۴۳۷c;
                int iL = p۰۷۹x.L.l((int) (j4 & 4294967295L), str2);
                if (iL != -1) {
                    p(iL, iL);
                }
            }
        }
    }

    public final void j() {
        this.f۲۲۲e.f۳۱۳a = null;
        C۰۰۳۴f r3 = this.f۲۲۴g;
        if (r3.f۴۶۳a.length() > 0) {
            int iD = B0.I.d(this.f۲۲۳f);
            String str = r3.f۴۶۳a;
            int iM = p۰۷۹x.L.m(str, iD);
            if (iM == B0.I.d(this.f۲۲۳f) && iM != str.length()) {
                iM = p۰۷۹x.L.m(str, iM + 1);
            }
            p(iM, iM);
        }
    }

    public final void k() {
        this.f۲۲۲e.f۳۱۳a = null;
        C۰۰۳۴f r3 = this.f۲۲۴g;
        if (r3.f۴۶۳a.length() > 0) {
            int iE = B0.I.e(this.f۲۲۳f);
            String str = r3.f۴۶۳a;
            int iN = p۰۷۹x.L.n(str, iE);
            if (iN == B0.I.e(this.f۲۲۳f) && iN != 0) {
                iN = p۰۷۹x.L.n(str, iN - 1);
            }
            p(iN, iN);
        }
    }

    public final void l() {
        C۰۰۳۴f r3 = this.f۲۲۴g;
        i0 i0Var = this.f۲۲۲e;
        i0Var.f۳۱۳a = null;
        if (r3.f۴۶۳a.length() > 0) {
            if (f()) {
                i0Var.f۳۱۳a = null;
                if (r3.f۴۶۳a.length() > 0) {
                    String str = r3.f۴۶۳a;
                    long j3 = this.f۲۲۳f;
                    int i3 = B0.I.f۴۳۷c;
                    int iL = p۰۷۹x.L.l((int) (j3 & 4294967295L), str);
                    if (iL != -1) {
                        p(iL, iL);
                        return;
                    }
                    return;
                }
                return;
            }
            i0Var.f۳۱۳a = null;
            if (r3.f۴۶۳a.length() > 0) {
                String str2 = r3.f۴۶۳a;
                long j4 = this.f۲۲۳f;
                int i4 = B0.I.f۴۳۷c;
                int iO = p۰۷۹x.L.o((int) (j4 & 4294967295L), str2);
                if (iO != -1) {
                    p(iO, iO);
                }
            }
        }
    }

    public final void m() {
        Integer numB;
        this.f۲۲۲e.f۳۱۳a = null;
        if (this.f۲۲۴g.f۴۶۳a.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        p(iIntValue, iIntValue);
    }

    public final void n() {
        Integer numC;
        this.f۲۲۲e.f۳۱۳a = null;
        if (this.f۲۲۴g.f۴۶۳a.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        p(iIntValue, iIntValue);
    }

    public final void o() {
        if (this.f۲۲۴g.f۴۶۳a.length() > 0) {
            int i3 = B0.I.f۴۳۷c;
            this.f۲۲۳f = p۰۳۶k0.c.u((int) (this.f۲۱۹b >> 32), (int) (this.f۲۲۳f & 4294967295L));
        }
    }

    public final void p(int i3, int i4) {
        this.f۲۲۳f = p۰۳۶k0.c.u(i3, i4);
    }

    public final int q() {
        long j3 = this.f۲۲۳f;
        int i3 = B0.I.f۴۳۷c;
        return this.f۲۲۱d.c((int) (j3 & 4294967295L));
    }
}
