package p۰۵۸r;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import T.b;
import T.h;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f۱۰۱۶۹a = new T(AbstractC۰۷۵۲l.f۱۰۲۴۴a, b.f۶۴۵۰q);

    public static final T a(InterfaceC۰۷۴۸h r5, h hVar, C۰۲۰۷q r7, int i3) {
        if (j.a(r5, AbstractC۰۷۵۲l.f۱۰۲۴۴a) && j.a(hVar, b.f۶۴۵۰q)) {
            r7.Z(-849160037);
            r7.r(false);
            return f۱۰۱۶۹a;
        }
        r7.Z(-849109166);
        boolean z3 = true;
        boolean z4 = (((i3 & 14) ^ 6) > 4 && r7.g(r5)) || (i3 & 6) == 4;
        if ((((i3 & 112) ^ 48) <= 32 || !r7.g(hVar)) && (i3 & 48) != 32) {
            z3 = false;
        }
        boolean z5 = z4 | z3;
        Object objP = r7.P();
        if (z5 || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new T(r5, hVar);
            r7.j0(objP);
        }
        T t3 = (T) objP;
        r7.r(false);
        return t3;
    }
}
