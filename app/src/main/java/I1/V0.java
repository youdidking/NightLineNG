package I1;

/* JADX INFO: loaded from: classes.dex */
public final class V0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۶۰۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۶۰۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۶۱۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۶۰۹i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۶۰۸h = obj;
        this.f۳۶۱۰j |= Integer.MIN_VALUE;
        return this.f۳۶۰۹i.m(this);
    }
}
