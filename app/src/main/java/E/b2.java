package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import androidx.compose.foundation.BorderModifierNodeElement;
import p۰۴۶n.C۰۶۵۸t;

/* JADX INFO: loaded from: classes.dex */
public abstract class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H.A f۱۲۹۵a = new H.A(H.X.f۲۷۲۶m, C۰۱۱۴s.f۱۶۹۰t);

    public static final void a(T.q qVar, p۰۰۱a0.O o3, long j3, long j4, float f3, float f4, C۰۶۵۸t r20, P.a aVar, C۰۲۰۷q r22, int i3, int i4) {
        p۰۰۱a0.O o4 = (i4 & 2) != 0 ? p۰۰۱a0.K.f۶۸۹۷a : o3;
        long jB = (i4 & 8) != 0 ? AbstractC۰۱۱۷t.b(j3, r22) : j4;
        float f5 = (i4 & 16) != 0 ? 0 : f3;
        float f6 = (i4 & 32) != 0 ? 0 : f4;
        C۰۶۵۸t r8 = (i4 & 64) != 0 ? null : r20;
        H.A a3 = f۱۲۹۵a;
        float f7 = ((N0.e) r22.l(a3)).f۴۵۹۷h + f5;
        C۰۱۸۱d.b(new C۰۲۱۱s0[]{A.f۸۸۹a.a(new p۰۰۱a0.u(jB)), a3.a(new N0.e(f7))}, P.b.c(-70914509, new Z1(qVar, o4, j3, f7, r8, f6, aVar), r22), r22, 56);
    }

    public static final T.q b(T.q qVar, p۰۰۱a0.O o3, long j3, C۰۶۵۸t r14, float f3) {
        T.q borderModifierNodeElement = T.n.f۶۴۶۹b;
        T.q qVarJ = qVar.j(f3 > 0.0f ? androidx.compose.ui.graphics.a.b(borderModifierNodeElement, 0.0f, 0.0f, 0.0f, f3, o3, false, 124895) : borderModifierNodeElement);
        if (r14 != null) {
            borderModifierNodeElement = new BorderModifierNodeElement(r14.f۹۵۰۷a, r14.f۹۵۰۸b, o3);
        }
        return X.d.o(androidx.compose.foundation.a.a(qVarJ.j(borderModifierNodeElement), j3, o3), o3);
    }

    public static final long c(long j3, float f3, C۰۲۰۷q r12) {
        float f4;
        float f5;
        r rVar = (r) r12.l(AbstractC۰۱۱۷t.f۱۷۱۰a);
        boolean zBooleanValue = ((Boolean) r12.l(AbstractC۰۱۱۷t.f۱۷۱۱b)).booleanValue();
        if (!p۰۰۱a0.u.c(j3, rVar.f۱۶۵۶p) || !zBooleanValue) {
            return j3;
        }
        boolean zA = N0.e.a(f3, 0);
        long j4 = rVar.f۱۶۵۶p;
        if (zA) {
            return j4;
        }
        long jA = p۰۰۱a0.u.a(p۰۰۱a0.u.b(((((float) Math.log(f3 + 1)) * 4.5f) + 2.0f) / 100.0f, rVar.f۱۶۶۰t), p۰۰۱a0.u.f(j4));
        float fD = p۰۰۱a0.u.d(j4);
        float fD2 = p۰۰۱a0.u.d(jA);
        float f6 = 1.0f - fD2;
        float f7 = (fD * f6) + fD2;
        float fH = p۰۰۱a0.u.h(jA);
        float fH2 = p۰۰۱a0.u.h(j4);
        float f8 = 0.0f;
        if (f7 == 0.0f) {
            f4 = 0.0f;
        } else {
            f4 = (((fH2 * fD) * f6) + (fH * fD2)) / f7;
        }
        float fG = p۰۰۱a0.u.g(jA);
        float fG2 = p۰۰۱a0.u.g(j4);
        if (f7 == 0.0f) {
            f5 = 0.0f;
        } else {
            f5 = (((fG2 * fD) * f6) + (fG * fD2)) / f7;
        }
        float fE = p۰۰۱a0.u.e(jA);
        float fE2 = p۰۰۱a0.u.e(j4);
        if (f7 != 0.0f) {
            f8 = (((fE2 * fD) * f6) + (fE * fD2)) / f7;
        }
        return p۰۰۱a0.K.j(f4, f5, f8, f7, p۰۰۱a0.u.f(j4));
    }
}
