package p۰۴۲m;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f۹۰۴۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۰۴۹b = C۰۱۸۱d.O(null, X.f۲۷۲۶m);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f۹۰۵۰c;

    public a0(g0 g0Var, m0 m0Var, String str) {
        this.f۹۰۵۰c = g0Var;
        this.f۹۰۴۸a = m0Var;
    }

    public final Z a(c cVar, c cVar2) {
        C۰۱۹۸l0 r3 = this.f۹۰۴۹b;
        Z z3 = (Z) r3.getValue();
        g0 g0Var = this.f۹۰۵۰c;
        if (z3 == null) {
            Object objI = cVar2.i(g0Var.c());
            Object objI2 = cVar2.i(g0Var.c());
            m0 m0Var = this.f۹۰۴۸a;
            r rVar = (r) m0Var.f۹۱۴۹a.i(objI2);
            rVar.d();
            d0 d0Var = new d0(g0Var, objI, rVar, m0Var);
            z3 = new Z(this, d0Var, cVar, cVar2);
            r3.setValue(z3);
            g0Var.f۹۱۲۰i.add(d0Var);
        }
        z3.f۹۰۴۱j = cVar2;
        z3.f۹۰۴۰i = cVar;
        z3.b(g0Var.f());
        return z3;
    }
}
