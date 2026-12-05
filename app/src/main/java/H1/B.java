package H1;

/* JADX INFO: loaded from: classes.dex */
public final class B extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۰۲۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H f۳۰۲۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۰۲۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(H h3, c2.d dVar) {
        super(dVar);
        this.f۳۰۲۱i = h3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۰۲۰h = obj;
        this.f۳۰۲۲j |= Integer.MIN_VALUE;
        return this.f۳۰۲۱i.b(null, this);
    }
}
