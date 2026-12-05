package H;

/* JADX INFO: renamed from: H.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۹۱i extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۱۹۱i f۲۷۶۲j = new C۰۱۹۱i(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۱۹۱i f۲۷۶۳k = new C۰۱۹۱i(2, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۷۶۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۱۹۱i(int i3, int i4) {
        super(i3);
        this.f۲۷۶۴i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۲۷۶۴i;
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
