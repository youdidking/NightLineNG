package H1;

/* JADX INFO: loaded from: classes.dex */
public final class p extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۲۶۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f۳۲۶۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۲۶۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar, c2.d dVar) {
        super(dVar);
        this.f۳۲۶۵i = tVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۲۶۴h = obj;
        this.f۳۲۶۶j |= Integer.MIN_VALUE;
        return this.f۳۲۶۵i.a(this);
    }
}
