package G1;

import H.C۰۲۰۷q;
import Y1.n;

/* JADX INFO: loaded from: classes.dex */
public final class i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۲۵۰۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Y1.c f۲۵۰۳i;

    public /* synthetic */ i(P.a aVar, int i3) {
        this.f۲۵۰۲h = i3;
        this.f۲۵۰۳i = aVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۲۵۰۲h) {
            case 0:
                C۰۲۰۷q r8 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r8.F()) {
                    r8.U();
                } else {
                    ((p۰۴۱l2.e) this.f۲۵۰۳i).invoke(r8, 0);
                }
                break;
            default:
                C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r4.F()) {
                    r4.U();
                } else {
                    p۰۰۰a.a.t(null, true, (P.a) ((p۰۴۱l2.f) this.f۲۵۰۳i), r4, 48, 1);
                }
                break;
        }
        return n.f۶۷۷۲a;
    }
}
