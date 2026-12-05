package I1;

/* JADX INFO: loaded from: classes.dex */
public final class W0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۳۶۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public X0 f۳۶۲۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۳۶۲۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۶۲۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۳۶۲۸l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۶۲۷k = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۶۲۶j = obj;
        this.f۳۶۲۸l |= Integer.MIN_VALUE;
        return this.f۳۶۲۷k.t(this);
    }
}
