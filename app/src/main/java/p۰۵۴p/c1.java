package p۰۵۴p;

import B.X;
import G0.C۰۱۷۲l;
import Y1.n;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.r;
import p۰۰۷c0.g;
import p۰۴۱l2.c;
import p۰۴۲m.C۰۶۲۵n;
import p۰۴۵m2.k;
import p۰۶۲s0.G;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۸۳۷i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۹۸۳۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۹۸۳۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۹۸۴۰l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(float f3, C۰۴۵۰g r3, C۰۴۵۶m r4) {
        super(1);
        this.f۹۸۳۸j = f3;
        this.f۹۸۳۹k = r3;
        this.f۹۸۴۰l = r4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        long jRound;
        switch (this.f۹۸۳۷i) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                d1 d1Var = (d1) this.f۹۸۳۹k;
                if (d1Var.f۹۸۴۴b == Long.MIN_VALUE) {
                    d1Var.f۹۸۴۴b = jLongValue;
                }
                float f3 = d1Var.f۹۸۴۷e;
                C۰۶۲۵n r3 = new C۰۶۲۵n(f3);
                float f4 = this.f۹۸۳۸j;
                C۰۶۲۵n r9 = d1.f۹۸۴۲f;
                if (f4 == 0.0f) {
                    jRound = d1Var.f۹۸۴۳a.i(new C۰۶۲۵n(f3), r9, d1Var.f۹۸۴۵c);
                } else {
                    double d3 = (jLongValue - d1Var.f۹۸۴۴b) / f4;
                    if (Double.isNaN(d3)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    jRound = Math.round(d3);
                }
                long j3 = jRound;
                float f5 = ((C۰۶۲۵n) d1Var.f۹۸۴۳a.g(j3, r3, r9, d1Var.f۹۸۴۵c)).f۹۱۵۱a;
                d1Var.f۹۸۴۵c = (C۰۶۲۵n) d1Var.f۹۸۴۳a.e(j3, r3, r9, d1Var.f۹۸۴۵c);
                d1Var.f۹۸۴۴b = jLongValue;
                float f6 = d1Var.f۹۸۴۷e - f5;
                d1Var.f۹۸۴۷e = f5;
                ((c) this.f۹۸۴۰l).i(Float.valueOf(f6));
                return n.f۶۷۷۲a;
            default:
                G g3 = (G) obj;
                g3.a();
                float f7 = this.f۹۸۳۸j;
                C۰۴۵۰g r4 = (C۰۴۵۰g) this.f۹۸۳۹k;
                C۰۴۵۶m r5 = (C۰۴۵۶m) this.f۹۸۴۰l;
                C۰۱۷۲l r6 = g3.f۱۰۵۰۹h.f۷۸۸۲i;
                long jN = r6.n();
                r6.h().f();
                try {
                    X x3 = (X) r6.f۲۴۴۱b;
                    x3.t(f7, 0.0f);
                    r rVarH = ((C۰۱۷۲l) x3.f۲۳۱h).h();
                    rVarH.t(Z.c.d(0L), Z.c.e(0L));
                    rVarH.u();
                    rVarH.t(-Z.c.d(0L), -Z.c.e(0L));
                    g3.E(r4, 0L, 1.0f, g.f۷۸۸۶a, r5, 3);
                    return n.f۶۷۷۲a;
                } finally {
                    r6.h().b();
                    r6.A(jN);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(d1 d1Var, float f3, c cVar) {
        super(1);
        this.f۹۸۳۹k = d1Var;
        this.f۹۸۳۸j = f3;
        this.f۹۸۴۰l = cVar;
    }
}
