package I1;

/* JADX INFO: loaded from: classes.dex */
public final class F0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۴۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۴۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۴۶۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۴۶۲i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۴۶۱h = obj;
        this.f۳۴۶۳j |= Integer.MIN_VALUE;
        Object objD = this.f۳۴۶۲i.d(null, this);
        return objD == p۰۱۱d2.a.f۸۰۵۰h ? objD : new Y1.j(objD);
    }
}
