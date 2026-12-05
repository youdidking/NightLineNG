package p۰۳۸l;

import E.C0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.Y0;
import p۰۰۱a0.u;
import p۰۰۴b0.c;
import p۰۴۲m.AbstractC۰۶۱۹h;
import p۰۴۲m.l0;
import p۰۴۲m.m0;
import p۰۴۲m.n0;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {
    public static final Y0 a(long j3, l0 l0Var, String str, C۰۲۰۷q r13, int i3, int i4) {
        if ((i4 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean zG = r13.g(u.f(j3));
        Object objP = r13.P();
        if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
            c cVarF = u.f(j3);
            t tVar = t.f۸۸۲۰j;
            C0 c3 = new C0(21, cVarF);
            m0 m0Var = n0.f۹۱۵۲a;
            m0 m0Var2 = new m0(tVar, c3);
            r13.j0(m0Var2);
            objP = m0Var2;
        }
        return AbstractC۰۶۱۹h.b(new u(j3), (m0) objP, l0Var, null, str2, null, r13, 384 | ((i3 << 6) & 57344), 8);
    }
}
