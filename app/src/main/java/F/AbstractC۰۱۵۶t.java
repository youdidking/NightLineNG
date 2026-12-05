package F;

import E.h2;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import H.C۰۲۱۵u0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: renamed from: F.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۱۵۶t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B0.x f۲۰۴۹a = new B0.x(null, new B0.v());

    public static final void a(long j3, B0.J j4, p۰۴۱l2.e eVar, C۰۲۰۷q r12, int i3) {
        int i4;
        r12.b0(-716124955);
        if ((i3 & 6) == 0) {
            i4 = (r12.f(j3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r12.g(j4) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r12.i(eVar) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && r12.F()) {
            r12.U();
        } else {
            H.A a3 = h2.f۱۴۹۰a;
            C۰۱۸۱d.b(new C۰۲۱۱s0[]{E.A.f۸۸۹a.a(new p۰۰۱a0.u(j3)), a3.a(((B0.J) r12.l(a3)).d(j4))}, eVar, r12, ((i4 >> 3) & 112) | 8);
        }
        C۰۲۱۵u0 r13 = r12.v();
        if (r13 != null) {
            r13.f۲۸۶۳d = new I(j3, j4, eVar, i3, 0);
        }
    }

    public static final String b(int i3, C۰۲۰۷q r3) {
        r3.l(AndroidCompositionLocals_androidKt.f۷۲۴۶a);
        return ((Context) r3.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b)).getResources().getString(i3);
    }
}
