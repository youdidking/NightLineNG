package M1;

import E.N;
import E.h2;
import E.i2;
import E.j2;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class l implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۵۳۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f۴۵۳۶i;

    public /* synthetic */ l(t tVar, int i3) {
        this.f۴۵۳۵h = i3;
        this.f۴۵۳۶i = tVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۴۵۳۵h) {
            case 0:
                C۰۲۰۷q r7 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r7.F()) {
                    r7.U();
                } else {
                    t tVar = this.f۴۵۳۶i;
                    N.a(p۰۶۷t2.i.i(tVar.f۴۵۵۵c, r7, 0), p۰۶۸u.k.l(tVar.f۴۵۵۴b, r7), androidx.compose.foundation.layout.c.i(T.n.f۶۴۶۹b, G1.b.f۲۴۷۳a), 0L, r7, 0, 8);
                }
                break;
            default:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r3.F()) {
                    r3.U();
                } else {
                    h2.b(p۰۶۸u.k.l(this.f۴۵۳۶i.f۴۵۵۴b, r3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((i2) r3.l(j2.f۱۵۳۵a)).f۱۵۲۶n, r3, 0, 3120, 55294);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
