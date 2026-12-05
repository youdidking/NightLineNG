package I1;

/* JADX INFO: loaded from: classes.dex */
public final class H0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۴۸۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۴۸۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۴۸۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۴۸۷i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۴۸۶h = obj;
        this.f۳۴۸۸j |= Integer.MIN_VALUE;
        Object objE = this.f۳۴۸۷i.e(null, this);
        return objE == p۰۱۱d2.a.f۸۰۵۰h ? objE : new Y1.j(objE);
    }
}
