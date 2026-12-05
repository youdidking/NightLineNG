package A2;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g f۱۱۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, c2.d dVar) {
        super(2, dVar);
        this.f۱۱۷j = gVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        f fVar = new f(this.f۱۱۷j, dVar);
        fVar.f۱۱۶i = obj;
        return fVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((p۰۸۶y2.o) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۱۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            p۰۸۶y2.o oVar = (p۰۸۶y2.o) this.f۱۱۶i;
            this.f۱۱۵h = 1;
            if (this.f۱۱۷j.a(oVar, this) == aVar) {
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
