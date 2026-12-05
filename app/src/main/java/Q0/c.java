package Q0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f۶۱۸۰j = new c(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f۶۱۸۱k = new c(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f۶۱۸۲l = new c(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f۶۱۸۳m = new c(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f۶۱۸۴n = new c(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f۶۱۸۵o = new c(1, 5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۸۶i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i3, int i4) {
        super(i3);
        this.f۶۱۸۶i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        switch (this.f۶۱۸۶i) {
            case 0:
                p۰۶۳s2.e[] eVarArr = p۰۸۸z0.s.f۱۲۴۴۹a;
                ((p۰۸۸z0.j) obj).c(p۰۸۸z0.q.f۱۲۴۳۹r, nVar);
                break;
            case 1:
                ((Number) obj).longValue();
                break;
            case 2:
                break;
            case 3:
                p۰۶۳s2.e[] eVarArr2 = p۰۸۸z0.s.f۱۲۴۴۹a;
                ((p۰۸۸z0.j) obj).c(p۰۸۸z0.q.f۱۲۴۳۸q, nVar);
                break;
            case 4:
                break;
            default:
                w wVar = (w) obj;
                if (wVar.isAttachedToWindow()) {
                    wVar.n();
                }
                break;
        }
        return nVar;
    }
}
