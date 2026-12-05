package Q0;

import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final o f۶۲۱۹j = new o(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o f۶۲۲۰k = new o(2, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۲۲۱i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i3, int i4) {
        super(i3);
        this.f۶۲۲۱i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۶۲۲۱i;
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        int iIntValue = ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                if ((iIntValue & 3) == 2 && r3.F()) {
                    r3.U();
                }
                break;
            default:
                if ((iIntValue & 3) == 2 && r3.F()) {
                    r3.U();
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
