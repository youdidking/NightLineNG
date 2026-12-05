package p۰۴۲m;

import B.C۰۰۲۶x;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.X;
import X.k;
import Y1.e;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f۹۱۳۹a = 0;

    static {
        e[] eVarArr = e.f۶۷۶۰h;
        k.D(h0.f۹۱۲۴i);
    }

    public static final a0 a(g0 g0Var, m0 m0Var, String str, C۰۲۰۷q r9, int i3, int i4) {
        Z z3;
        if ((i4 & 2) != 0) {
            str = "DeferredAnimation";
        }
        int i5 = (i3 & 14) ^ 6;
        boolean z4 = true;
        boolean z5 = (i5 > 4 && r9.g(g0Var)) || (i3 & 6) == 4;
        Object objP = r9.P();
        Object obj = C۰۱۹۹m.f۲۷۷۱a;
        if (z5 || objP == obj) {
            objP = new a0(g0Var, m0Var, str);
            r9.j0(objP);
        }
        a0 a0Var = (a0) objP;
        if ((i5 <= 4 || !r9.g(g0Var)) && (i3 & 6) != 4) {
            z4 = false;
        }
        boolean zI = r9.i(a0Var) | z4;
        Object objP2 = r9.P();
        if (zI || objP2 == obj) {
            objP2 = new C۰۰۲۶x(g0Var, 26, a0Var);
            r9.j0(objP2);
        }
        C۰۱۸۱d.d(a0Var, (c) objP2, r9);
        if (g0Var.g() && (z3 = (Z) a0Var.f۹۰۴۹b.getValue()) != null) {
            c cVar = z3.f۹۰۴۱j;
            g0 g0Var2 = a0Var.f۹۰۵۰c;
            z3.f۹۰۳۹h.f(cVar.i(g0Var2.f().b()), z3.f۹۰۴۱j.i(g0Var2.f().c()), (InterfaceC۰۶۳۶z) z3.f۹۰۴۰i.i(g0Var2.f()));
        }
        return a0Var;
    }

    public static final d0 b(g0 g0Var, Object obj, Object obj2, InterfaceC۰۶۳۶z r5, m0 m0Var, C۰۲۰۷q r7, int i3) {
        boolean zG = r7.g(g0Var);
        Object objP = r7.P();
        Object obj3 = C۰۱۹۹m.f۲۷۷۱a;
        if (zG || objP == obj3) {
            r rVar = (r) m0Var.f۹۱۴۹a.i(obj2);
            rVar.d();
            objP = new d0(g0Var, obj, rVar, m0Var);
            r7.j0(objP);
        }
        d0 d0Var = (d0) objP;
        if (g0Var.g()) {
            d0Var.f(obj, obj2, r5);
        } else {
            d0Var.g(obj2, r5);
        }
        boolean zG2 = r7.g(g0Var) | r7.g(d0Var);
        Object objP2 = r7.P();
        if (zG2 || objP2 == obj3) {
            objP2 = new C۰۰۲۶x(g0Var, 27, d0Var);
            r7.j0(objP2);
        }
        C۰۱۸۱d.d(d0Var, (c) objP2, r7);
        return d0Var;
    }

    public static final g0 c(Object obj, String str, C۰۲۰۷q r6, int i3) {
        Object objP = r6.P();
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (objP == x3) {
            objP = new g0(new K(obj), null, str);
            r6.j0(objP);
        }
        g0 g0Var = (g0) objP;
        g0Var.a(obj, r6, (i3 & 8) | 48 | (i3 & 14));
        Object objP2 = r6.P();
        if (objP2 == x3) {
            objP2 = new j0(g0Var, 1);
            r6.j0(objP2);
        }
        C۰۱۸۱d.d(g0Var, (c) objP2, r6);
        return g0Var;
    }
}
