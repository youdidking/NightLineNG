package M1;

import E.AbstractC۰۰۷۱d0;
import E.N1;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;

/* JADX INFO: loaded from: classes.dex */
public final class o implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ N1 f۴۵۴۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۵۴۴i;

    public o(N1 n3, InterfaceC۰۱۸۲d0 r3) {
        this.f۴۵۴۳h = n3;
        this.f۴۵۴۴i = r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r4.F()) {
            r4.U();
        } else {
            AbstractC۰۰۷۱d0.f(this.f۴۵۴۳h, null, P.b.c(1730542862, new m(G1.f.a(r4), 1, this.f۴۵۴۴i), r4), r4, 390);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
