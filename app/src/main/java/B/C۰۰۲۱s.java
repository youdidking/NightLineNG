package B;

/* JADX INFO: renamed from: B.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۲۱s implements InterfaceC۰۰۱۴k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C۰۰۲۱s f۳۳۹b = new C۰۰۲۱s(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۰۲۱s f۳۴۰c = new C۰۰۲۱s(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f۳۴۱d = new r(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f۳۴۲e = new r(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f۳۴۳f = new r(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f۳۴۴g = new r(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۳۴۵a;

    public /* synthetic */ C۰۰۲۱s(int i3) {
        this.f۳۴۵a = i3;
    }

    @Override // B.InterfaceC۰۰۱۴k
    public long a(C۰۰۱۸o r3, int i3) {
        switch (this.f۳۴۵a) {
            case 0:
                String str = ((B0.G) r3.f۳۳۰e).f۴۲۶a.f۴۱۶a.f۴۶۳a;
                return p۰۳۶k0.c.u(p۰۷۹x.L.n(str, i3), p۰۷۹x.L.m(str, i3));
            default:
                return ((B0.G) r3.f۳۳۰e).k(i3);
        }
    }
}
