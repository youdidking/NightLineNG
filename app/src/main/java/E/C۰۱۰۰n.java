package E;

/* JADX INFO: renamed from: E.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۰۰n extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۱۰۰n f۱۵۷۵j = new C۰۱۰۰n(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۱۰۰n f۱۵۷۶k = new C۰۱۰۰n(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C۰۱۰۰n f۱۵۷۷l = new C۰۱۰۰n(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C۰۱۰۰n f۱۵۷۸m = new C۰۱۰۰n(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C۰۱۰۰n f۱۵۷۹n = new C۰۱۰۰n(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C۰۱۰۰n f۱۵۸۰o = new C۰۱۰۰n(1, 5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C۰۱۰۰n f۱۵۸۱p = new C۰۱۰۰n(1, 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۸۲i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۱۰۰n(int i3, int i4) {
        super(i3);
        this.f۱۵۸۲i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        switch (this.f۱۵۸۲i) {
            case 0:
                p۰۸۸z0.s.e((p۰۸۸z0.j) obj, 0);
                return nVar;
            case 1:
                p۰۸۸z0.s.f((p۰۸۸z0.j) obj);
                return nVar;
            case 2:
                return Boolean.TRUE;
            case 3:
                p۰۶۳s2.e[] eVarArr = p۰۸۸z0.s.f۱۲۴۴۹a;
                ((p۰۸۸z0.j) obj).c(p۰۸۸z0.q.f۱۲۴۳۹r, nVar);
                return nVar;
            case 4:
                return nVar;
            case 5:
                return nVar;
            default:
                p۰۶۳s2.e[] eVarArr2 = p۰۸۸z0.s.f۱۲۴۴۹a;
                p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۳۳l;
                p۰۶۳s2.e eVar = p۰۸۸z0.s.f۱۲۴۴۹a[5];
                tVar.a((p۰۸۸z0.j) obj, Boolean.TRUE);
                return nVar;
        }
    }
}
