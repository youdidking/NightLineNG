package E;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import H.C۰۲۱۵u0;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q {
    static {
        new H.W(C۰۱۱۴s.f۱۶۸۵o);
    }

    public static final void a(r rVar, C۰۱۳۱x1 r18, i2 i2Var, P.a aVar, C۰۲۰۷q r21, int i3) {
        int i4;
        C۰۱۳۱x1 r3;
        r21.b0(-2127166334);
        if ((i3 & 6) == 0) {
            i4 = (r21.g(rVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r21.g(i2Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r21.i(aVar) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && r21.F()) {
            r21.U();
            r3 = r18;
        } else {
            r21.W();
            if ((i3 & 1) == 0 || r21.D()) {
                r3 = (C۰۱۳۱x1) r21.l(AbstractC۰۱۳۴y1.f۱۷۹۹a);
            } else {
                r21.U();
                r3 = r18;
            }
            r21.s();
            p۰۴۶n.O oA = AbstractC۰۱۰۵o1.a(false, 0.0f, r21, 0, 7);
            long j3 = rVar.f۱۶۴۱a;
            boolean zF = r21.f(j3);
            Object objP = r21.P();
            if (zF || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new B.j0(j3, p۰۰۱a0.u.b(0.4f, j3));
                r21.j0(objP);
            }
            C۰۱۸۱d.b(new C۰۲۱۱s0[]{AbstractC۰۱۱۷t.f۱۷۱۰a.a(rVar), androidx.compose.foundation.d.f۷۰۶۸a.a(oA), D.B.f۷۱۶a.a(C۰۱۲۰u.f۱۷۲۵a), AbstractC۰۱۳۴y1.f۱۷۹۹a.a(r3), B.k0.f۳۱۸a.a((B.j0) objP), j2.f۱۵۳۵a.a(i2Var)}, P.b.c(-1066563262, new C۰۱۰۳o(i2Var, 1, aVar), r21), r21, 56);
        }
        C۰۲۱۵u0 r7 = r21.v();
        if (r7 != null) {
            r7.f۲۸۶۳d = new P(rVar, r3, i2Var, aVar, i3, 0);
        }
    }
}
