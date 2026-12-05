package F;

/* JADX INFO: renamed from: F.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۵۱n extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۰۲۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۰۲۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.g f۲۰۲۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۱۵۵s f۲۰۲۶k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۵۱n(C۰۱۴۱d r3, C۰۱۵۵s r4, c2.d dVar) {
        super(2, dVar);
        this.f۲۰۲۵j = r3;
        this.f۲۰۲۶k = r4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۱۵۱n r3 = new C۰۱۵۱n((C۰۱۴۱d) this.f۲۰۲۵j, this.f۲۰۲۶k, dVar);
        r3.f۲۰۲۴i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۱۵۱n) create((Y1.g) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۰۲۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            Y1.g gVar = (Y1.g) this.f۲۰۲۴i;
            B b3 = (B) gVar.f۶۷۶۱h;
            C۰۱۵۳p r3 = this.f۲۰۲۶k.f۲۰۴۸m;
            this.f۲۰۲۳h = 1;
            if (this.f۲۰۲۵j.e(r3, b3, gVar.f۶۷۶۲i, this) == aVar) {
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
