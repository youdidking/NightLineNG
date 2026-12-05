package H1;

/* JADX INFO: loaded from: classes.dex */
public final class F extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۰۴۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H f۳۰۴۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۰۴۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(H h3, c2.d dVar) {
        super(dVar);
        this.f۳۰۴۵i = h3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۰۴۴h = obj;
        this.f۳۰۴۶j |= Integer.MIN_VALUE;
        return this.f۳۰۴۵i.g(this);
    }
}
