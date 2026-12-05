package M1;

import E.AbstractC۰۰۶۳a1;
import E.AbstractC۰۱۱۷t;
import H.C۰۲۰۷q;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public final class n implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۵۴۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۴۵۴۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ z f۴۵۴۲j;

    public n(boolean z3, String str, z zVar) {
        this.f۴۵۴۰h = z3;
        this.f۴۵۴۱i = str;
        this.f۴۵۴۲j = zVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r8 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r8.F()) {
            r8.U();
        } else if (this.f۴۵۴۰h) {
            AbstractC۰۰۶۳a1.a(null, ((E.r) r8.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۶p, 0L, 0.0f, null, P.b.c(1365925122, new m(this.f۴۵۴۱i, 0, this.f۴۵۴۲j), r8), r8, 196608);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
