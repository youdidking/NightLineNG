package E;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class U1 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۴۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ K1 f۱۱۴۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U1(K1 k2, int i3) {
        super(2);
        this.f۱۱۴۲i = i3;
        this.f۱۱۴۳j = k2;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۱۱۴۲i) {
            case 0:
                C۰۲۰۷q r23 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r23.F()) {
                    r23.U();
                } else {
                    h2.b(this.f۱۱۴۳j.f۱۰۱۲a.f۱۰۲۲a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, r23, 0, 0, 131070);
                }
                break;
            default:
                C۰۲۰۷q r8 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r8.F()) {
                    r8.U();
                } else {
                    K1 k2 = this.f۱۱۴۳j;
                    boolean zG = r8.g(k2);
                    Object objP = r8.P();
                    if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                        objP = new F1(k2, 2);
                        r8.j0(objP);
                    }
                    AbstractC۰۰۷۱d0.d((p۰۴۱l2.a) objP, null, false, null, null, AbstractC۰۱۳۵z.f۱۸۰۰a, r8, 196608);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
