package F;

/* JADX INFO: renamed from: F.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۴۸k extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۰۱۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۰۱۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.f f۲۰۱۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۱۵۵s f۲۰۱۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۴۸k(C۰۱۵۴q r3, C۰۱۵۵s r4, c2.d dVar) {
        super(2, dVar);
        this.f۲۰۱۴j = r3;
        this.f۲۰۱۵k = r4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۱۴۸k r3 = new C۰۱۴۸k((C۰۱۵۴q) this.f۲۰۱۴j, this.f۲۰۱۵k, dVar);
        r3.f۲۰۱۳i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۱۴۸k) create((B) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۰۱۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            B b3 = (B) this.f۲۰۱۳i;
            C۰۱۵۳p r3 = this.f۲۰۱۵k.f۲۰۴۸m;
            this.f۲۰۱۲h = 1;
            if (this.f۲۰۱۴j.f(r3, b3, this) == aVar) {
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
