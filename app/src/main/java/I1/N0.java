package I1;

/* JADX INFO: loaded from: classes.dex */
public final class N0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۴۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X0 f۳۵۴۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۵۴۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(X0 x3, c2.d dVar) {
        super(dVar);
        this.f۳۵۴۶i = x3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۵۴۵h = obj;
        this.f۳۵۴۷j |= Integer.MIN_VALUE;
        Object objH = this.f۳۵۴۶i.h(null, this);
        return objH == p۰۱۱d2.a.f۸۰۵۰h ? objH : new Y1.j(objH);
    }
}
