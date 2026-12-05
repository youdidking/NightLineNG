package E;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۰۰۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۰۱۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۱۰۱۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(p۰۴۱l2.a aVar, c2.d dVar) {
        super(2, dVar);
        this.f۱۰۱۱j = aVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        K0 k2 = new K0(this.f۱۰۱۱j, dVar);
        k2.f۱۰۱۰i = obj;
        return k2;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((K0) create((p۰۴۳m0.C) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۰۰۹h;
        if (i3 == 0) {
            Y0.d.T(obj);
            p۰۴۳m0.C c3 = (p۰۴۳m0.C) this.f۱۰۱۰i;
            B.f0 f0Var = new B.f0(this.f۱۰۱۱j, 2);
            this.f۱۰۰۹h = 1;
            if (p۰۵۴p.Z0.d(c3, f0Var, this) == aVar) {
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
