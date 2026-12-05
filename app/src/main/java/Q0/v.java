package Q0;

/* JADX INFO: loaded from: classes.dex */
public final class v extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۵m2.t f۶۲۳۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f۶۲۳۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ N0.i f۶۲۳۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f۶۲۳۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f۶۲۳۹m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(p۰۴۵m2.t tVar, w wVar, N0.i iVar, long j3, long j4) {
        super(0);
        this.f۶۲۳۵i = tVar;
        this.f۶۲۳۶j = wVar;
        this.f۶۲۳۷k = iVar;
        this.f۶۲۳۸l = j3;
        this.f۶۲۳۹m = j4;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        w wVar = this.f۶۲۳۶j;
        z positionProvider = wVar.getPositionProvider();
        N0.k parentLayoutDirection = wVar.getParentLayoutDirection();
        this.f۶۲۳۵i.f۹۳۱۱h = positionProvider.a(this.f۶۲۳۷k, this.f۶۲۳۸l, parentLayoutDirection, this.f۶۲۳۹m);
        return Y1.n.f۶۷۷۲a;
    }
}
