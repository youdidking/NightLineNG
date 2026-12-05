package H1;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public H f۳۰۲۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۰۲۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H f۳۰۲۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۳۰۲۶k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(H h3, c2.d dVar) {
        super(dVar);
        this.f۳۰۲۵j = h3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۰۲۴i = obj;
        this.f۳۰۲۶k |= Integer.MIN_VALUE;
        return this.f۳۰۲۵j.c(null, this);
    }
}
