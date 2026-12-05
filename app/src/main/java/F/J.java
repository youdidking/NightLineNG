package F;

import H.C۰۱۹۴j0;
import H.InterfaceC۰۱۸۲d0;
import H.M0;
import p۰۴۲m.g0;

/* JADX INFO: loaded from: classes.dex */
public final class J extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۹۱۷i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۱۹۱۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۹۱۹k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(float f3, InterfaceC۰۱۸۲d0 r3) {
        super(1);
        this.f۱۹۱۸j = f3;
        this.f۱۹۱۹k = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۹۱۷i) {
            case 0:
                long j3 = ((Z.f) obj).f۶۸۰۸a;
                float fD = Z.f.d(j3);
                float f3 = this.f۱۹۱۸j;
                float f4 = fD * f3;
                float fB = Z.f.b(j3) * f3;
                InterfaceC۰۱۸۲d0 r3 = (InterfaceC۰۱۸۲d0) this.f۱۹۱۹k;
                if (Z.f.d(((Z.f) r3.getValue()).f۶۸۰۸a) != f4 || Z.f.b(((Z.f) r3.getValue()).f۶۸۰۸a) != fB) {
                    r3.setValue(new Z.f(X.d.h(f4, fB)));
                }
                return Y1.n.f۶۷۷۲a;
            default:
                long jLongValue = ((Number) obj).longValue();
                g0 g0Var = (g0) this.f۱۹۱۹k;
                if (!g0Var.g()) {
                    C۰۱۹۴j0 r4 = g0Var.f۹۱۱۸g;
                    if (((M0) R.n.t(r4.f۲۷۶۷i, r4)).f۲۶۶۵c == Long.MIN_VALUE) {
                        r4.h(jLongValue);
                        g0Var.f۹۱۱۲a.f۸۹۶۱a.setValue(Boolean.TRUE);
                    }
                    long jRound = jLongValue - ((M0) R.n.t(r4.f۲۷۶۷i, r4)).f۲۶۶۵c;
                    float f5 = this.f۱۹۱۸j;
                    if (f5 != 0.0f) {
                        double d3 = jRound / ((double) f5);
                        if (Double.isNaN(d3)) {
                            throw new IllegalArgumentException("Cannot round NaN value.");
                        }
                        jRound = Math.round(d3);
                    }
                    if (g0Var.f۹۱۱۳b == null) {
                        g0Var.f۹۱۱۷f.h(jRound);
                    }
                    g0Var.h(jRound, f5 == 0.0f);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(g0 g0Var, float f3) {
        super(1);
        this.f۱۹۱۹k = g0Var;
        this.f۱۹۱۸j = f3;
    }
}
