package I1;

/* JADX INFO: loaded from: classes.dex */
public final class M1 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۳۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۳۱۱u f۳۵۴۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۵۴۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M1(C۰۳۱۱u r3, c2.d dVar) {
        super(dVar);
        this.f۳۵۴۰i = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۵۳۹h = obj;
        this.f۳۵۴۱j |= Integer.MIN_VALUE;
        Object objF = this.f۳۵۴۰i.f(null, null, null, this);
        return objF == p۰۱۱d2.a.f۸۰۵۰h ? objF : new Y1.j(objF);
    }
}
