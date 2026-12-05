package I1;

/* JADX INFO: loaded from: classes.dex */
public final class S0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۸۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۵۸۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۵۸۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۵۸۵i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۵۸۴h = obj;
        this.f۳۵۸۶j |= Integer.MIN_VALUE;
        Object objK = this.f۳۵۸۵i.k(this);
        return objK == p۰۱۱d2.a.f۸۰۵۰h ? objK : new Y1.j(objK);
    }
}
