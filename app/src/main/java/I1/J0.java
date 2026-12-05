package I1;

/* JADX INFO: loaded from: classes.dex */
public final class J0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۰۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۵۰۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۵۱۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۵۰۹i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۵۰۸h = obj;
        this.f۳۵۱۰j |= Integer.MIN_VALUE;
        Object objF = this.f۳۵۰۹i.f(null, false, this);
        return objF == p۰۱۱d2.a.f۸۰۵۰h ? objF : new Y1.j(objF);
    }
}
