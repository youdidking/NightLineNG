package I1;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۷۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۵۷۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۵۷۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۵۷۵i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۵۷۴h = obj;
        this.f۳۵۷۶j |= Integer.MIN_VALUE;
        Object objJ = this.f۳۵۷۵i.j(null, this);
        return objJ == p۰۱۱d2.a.f۸۰۵۰h ? objJ : new Y1.j(objJ);
    }
}
