package E;

import F.AbstractC۰۱۵۶t;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;

/* JADX INFO: renamed from: E.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۰۶p extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۹۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۱۵۹۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۵۹۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۵۹۸l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۱۰۶p(long j3, Object obj, Object obj2, int i3) {
        super(2);
        this.f۱۵۹۵i = i3;
        this.f۱۵۹۶j = j3;
        this.f۱۵۹۷k = obj;
        this.f۱۵۹۸l = obj2;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = 1;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj3 = this.f۱۵۹۸l;
        Object obj4 = this.f۱۵۹۷k;
        switch (this.f۱۵۹۵i) {
            case 0:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r11.F()) {
                    r11.U();
                } else {
                    AbstractC۰۱۵۶t.a(this.f۱۵۹۶j, ((i2) r11.l(j2.f۱۵۳۵a)).f۱۵۲۵m, P.b.c(1327513942, new C۰۱۰۳o((p۰۵۸r.M) obj4, 0, (P.a) ((p۰۴۱l2.f) obj3)), r11), r11, 384);
                }
                break;
            case 1:
                C۰۲۰۷q r6 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r6.F()) {
                    r6.U();
                } else {
                    p۰۵۸r.N n3 = AbstractC۰۰۸۸j.f۱۵۲۸a;
                    long j3 = p۰۰۱a0.u.f۶۹۸۲g;
                    r rVar = (r) r6.l(AbstractC۰۱۱۷t.f۱۷۱۰a);
                    C۰۰۸۵i r9 = rVar.f۱۶۳۶K;
                    if (r9 == null) {
                        long j4 = p۰۰۱a0.u.f۶۹۸۱f;
                        r9 = new C۰۰۸۵i(j4, AbstractC۰۱۱۷t.c(rVar, 26), j4, p۰۰۱a0.u.b(0.38f, AbstractC۰۱۱۷t.c(rVar, 18)));
                        rVar.f۱۶۳۶K = r9;
                    }
                    long j5 = j3 != 16 ? j3 : r9.f۱۴۹۱a;
                    long j6 = this.f۱۵۹۶j;
                    long j7 = j6 != 16 ? j6 : r9.f۱۴۹۲b;
                    long j8 = j3 != 16 ? j3 : r9.f۱۴۹۳c;
                    if (j3 == 16) {
                        j3 = r9.f۱۴۹۴d;
                    }
                    C۰۰۸۵i r5 = new C۰۰۸۵i(j5, j7, j8, j3);
                    K1 k2 = (K1) obj4;
                    boolean zG = r6.g(k2);
                    Object objP = r6.P();
                    if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                        objP = new F1(k2, 1);
                        r6.j0(objP);
                    }
                    AbstractC۰۰۷۱d0.g((p۰۴۱l2.a) objP, null, false, null, r5, null, null, null, null, P.b.c(521110564, new B.h0(i3, (String) obj3), r6), r6, 805306368);
                }
                break;
            default:
                C۰۲۰۷q r12 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r12.F()) {
                    r12.U();
                } else {
                    F.U.b(this.f۱۵۹۶j, (B0.J) obj4, (p۰۴۱l2.e) obj3, r12, 0);
                }
                break;
        }
        return nVar;
    }
}
