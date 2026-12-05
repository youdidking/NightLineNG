package M1;

import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class h implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۵۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۵۲۵i;

    public h(boolean z3, boolean z4) {
        this.f۴۵۲۴h = z3;
        this.f۴۵۲۵i = z4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r4.F()) {
            r4.U();
        } else {
            P.a aVar = c.f۴۵۱۱a;
            G1.k.a(this.f۴۵۲۴h, this.f۴۵۲۵i, aVar, r4, 384);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
