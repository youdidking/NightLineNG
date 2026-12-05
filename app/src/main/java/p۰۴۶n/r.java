package p۰۴۶n;

import B.X;
import G0.C۰۱۷۲l;
import Y1.n;
import Z.a;
import Z.f;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۷c0.b;
import p۰۰۷c0.d;
import p۰۰۷c0.h;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۶۲s0.G;

/* JADX INFO: loaded from: classes.dex */
public final class r extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۹۴۸۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۴۵۹p f۹۴۸۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۹۴۸۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f۹۴۸۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f۹۴۸۷m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f۹۴۸۸n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f۹۴۸۹o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h f۹۴۹۰p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(boolean z3, AbstractC۰۴۵۹p r3, long j3, float f3, float f4, long j4, long j5, h hVar) {
        super(1);
        this.f۹۴۸۳i = z3;
        this.f۹۴۸۴j = r3;
        this.f۹۴۸۵k = j3;
        this.f۹۴۸۶l = f3;
        this.f۹۴۸۷m = f4;
        this.f۹۴۸۸n = j4;
        this.f۹۴۸۹o = j5;
        this.f۹۴۹۰p = hVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        G g3 = (G) obj;
        g3.a();
        if (this.f۹۴۸۳i) {
            d.k0(g3, this.f۹۴۸۴j, 0L, 0L, this.f۹۴۸۵k, null, 246);
        } else {
            long j3 = this.f۹۴۸۵k;
            float fB = a.b(j3);
            float f3 = this.f۹۴۸۶l;
            if (fB < f3) {
                float f4 = this.f۹۴۸۷m;
                b bVar = g3.f۱۰۵۰۹h;
                float fD = f.d(bVar.f());
                float f5 = this.f۹۴۸۷m;
                float f6 = fD - f5;
                float fB2 = f.b(bVar.f()) - f5;
                AbstractC۰۴۵۹p r3 = this.f۹۴۸۴j;
                long j4 = this.f۹۴۸۵k;
                C۰۱۷۲l r15 = bVar.f۷۸۸۲i;
                long jN = r15.n();
                r15.h().f();
                try {
                    ((C۰۱۷۲l) ((X) r15.f۲۴۴۱b).f۲۳۱h).h().s(f4, f4, f6, fB2, 0);
                    d.k0(g3, r3, 0L, 0L, j4, null, 246);
                } finally {
                    r15.h().b();
                    r15.A(jN);
                }
            } else {
                d.k0(g3, this.f۹۴۸۴j, this.f۹۴۸۸n, this.f۹۴۸۹o, X.d.M(f3, j3), this.f۹۴۹۰p, 208);
            }
        }
        return n.f۶۷۷۲a;
    }
}
