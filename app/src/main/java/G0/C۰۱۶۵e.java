package G0;

/* JADX INFO: renamed from: G0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۶۵e extends p۰۱۵e2.i implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۴۱۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۱۶۸h f۲۴۱۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ F f۲۴۱۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۶۵e(C۰۱۶۸h r3, F f3, c2.d dVar) {
        super(1, dVar);
        this.f۲۴۱۶i = r3;
        this.f۲۴۱۷j = f3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(c2.d dVar) {
        return new C۰۱۶۵e(this.f۲۴۱۶i, this.f۲۴۱۷j, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((C۰۱۶۵e) create((c2.d) obj)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۴۱۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۲۴۱۵h = 1;
            obj = this.f۲۴۱۶i.c(this.f۲۴۱۷j, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return obj;
    }
}
