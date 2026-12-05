package I1;

/* JADX INFO: loaded from: classes.dex */
public final class P0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۶۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۵۶۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۵۶۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۵۶۵i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۵۶۴h = obj;
        this.f۳۵۶۶j |= Integer.MIN_VALUE;
        Object objI = this.f۳۵۶۵i.i(0, this);
        return objI == p۰۱۱d2.a.f۸۰۵۰h ? objI : new Y1.j(objI);
    }
}
