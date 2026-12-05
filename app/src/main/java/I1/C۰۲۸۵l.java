package I1;

/* JADX INFO: renamed from: I1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۸۵l extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۷۴۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۲۹۱n f۳۷۴۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۷۵۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۸۵l(C۰۲۹۱n r3, c2.d dVar) {
        super(dVar);
        this.f۳۷۴۹i = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۷۴۸h = obj;
        this.f۳۷۵۰j |= Integer.MIN_VALUE;
        Object objE = this.f۳۷۴۹i.e(null, null, null, this);
        return objE == p۰۱۱d2.a.f۸۰۵۰h ? objE : new Y1.j(objE);
    }
}
