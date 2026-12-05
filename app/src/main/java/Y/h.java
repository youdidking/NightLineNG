package Y;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f۶۷۲۲j = new h(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h f۶۷۲۳k = new h(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final h f۶۷۲۴l = new h(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h f۶۷۲۵m = new h(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h f۶۷۲۶n = new h(1, 4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۷۲۷i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i3, int i4) {
        super(i3);
        this.f۶۷۲۷i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۶۷۲۷i) {
            case 0:
                ((j) obj).b(false);
                return Y1.n.f۶۷۷۲a;
            case 1:
                int i3 = ((b) obj).f۶۷۱۱a;
                return o.f۶۷۴۳b;
            case 2:
                int i4 = ((b) obj).f۶۷۱۱a;
                return o.f۶۷۴۳b;
            case 3:
                return Boolean.valueOf(d.B((s) obj));
            default:
                return Boolean.valueOf(d.B((s) obj));
        }
    }
}
