package I1;

/* JADX INFO: loaded from: classes.dex */
public final class U0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۶۰۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۶۰۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۶۰۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۶۰۳i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۶۰۲h = obj;
        this.f۳۶۰۴j |= Integer.MIN_VALUE;
        Object objL = this.f۳۶۰۳i.l(0, null, this);
        return objL == p۰۱۱d2.a.f۸۰۵۰h ? objL : new Y1.j(objL);
    }
}
