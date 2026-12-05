package H1;

/* JADX INFO: loaded from: classes.dex */
public final class u extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۲۸۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x f۳۲۸۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۲۸۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, c2.d dVar) {
        super(dVar);
        this.f۳۲۸۷i = xVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۲۸۶h = obj;
        this.f۳۲۸۸j |= Integer.MIN_VALUE;
        return this.f۳۲۸۷i.a(this);
    }
}
