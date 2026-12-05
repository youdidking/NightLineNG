package p۰۵۸r;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import T.b;
import T.g;

/* JADX INFO: renamed from: r.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۷۵۸s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۷۶۰u f۱۰۲۶۸a;

    static {
        C۰۷۴۴d r3 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
        f۱۰۲۶۸a = new C۰۷۶۰u(b.f۶۴۵۳t);
    }

    public static final C۰۷۶۰u a(g gVar, C۰۲۰۷q r6, int i3) {
        C۰۷۴۶f r3 = AbstractC۰۷۵۲l.f۱۰۲۴۵b;
        if (r3.equals(r3) && gVar.equals(b.f۶۴۵۳t)) {
            r6.Z(345884104);
            r6.r(false);
            return f۱۰۲۶۸a;
        }
        r6.Z(345937951);
        boolean zG = r6.g(r3);
        boolean z3 = true;
        if ((((i3 & 112) ^ 48) <= 32 || !r6.g(gVar)) && (i3 & 48) != 32) {
            z3 = false;
        }
        boolean z4 = zG | z3;
        Object objP = r6.P();
        if (z4 || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new C۰۷۶۰u(gVar);
            r6.j0(objP);
        }
        C۰۷۶۰u r5 = (C۰۷۶۰u) objP;
        r6.r(false);
        return r5;
    }
}
