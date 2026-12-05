package F;

/* JADX INFO: renamed from: F.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۵۴q extends p۰۱۵e2.i implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۰۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۸۷z.s f۲۰۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۲۰۳۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۵۴q(p۰۸۷z.s sVar, p۰۵۴p.Q q3, c2.d dVar) {
        super(3, dVar);
        this.f۲۰۳۳i = sVar;
        this.f۲۰۳۴j = q3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        p۰۵۴p.Q q3 = (p۰۵۴p.Q) this.f۲۰۳۴j;
        return new C۰۱۵۴q(this.f۲۰۳۳i, q3, (c2.d) obj3).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۰۳۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            r rVar = (r) this.f۲۰۳۳i.f۱۲۳۰۵i;
            this.f۲۰۳۲h = 1;
            if (this.f۲۰۳۴j.invoke(rVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
