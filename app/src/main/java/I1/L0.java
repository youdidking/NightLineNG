package I1;

/* JADX INFO: loaded from: classes.dex */
public final class L0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۳۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۵۳۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۵۳۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۵۳۲i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۵۳۱h = obj;
        this.f۳۵۳۳j |= Integer.MIN_VALUE;
        Object objG = this.f۳۵۳۲i.g(null, this);
        return objG == p۰۱۱d2.a.f۸۰۵۰h ? objG : new Y1.j(objG);
    }
}
