package I1;

/* JADX INFO: loaded from: classes.dex */
public final class D0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۴۳۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۴۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۴۳۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۴۳۱i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۴۳۰h = obj;
        this.f۳۴۳۲j |= Integer.MIN_VALUE;
        Object objC = this.f۳۴۳۱i.c(this);
        return objC == p۰۱۱d2.a.f۸۰۵۰h ? objC : new Y1.j(objC);
    }
}
