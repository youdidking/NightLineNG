package F;

/* JADX INFO: renamed from: F.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۵۲o extends p۰۱۵e2.i implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۰۲۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۱۵۵s f۲۰۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۲۰۲۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.g f۲۰۳۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۵۲o(C۰۱۵۵s r3, Object obj, C۰۱۴۱d r4, c2.d dVar) {
        super(1, dVar);
        this.f۲۰۲۸i = r3;
        this.f۲۰۲۹j = obj;
        this.f۲۰۳۰k = r4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(c2.d dVar) {
        return new C۰۱۵۲o(this.f۲۰۲۸i, this.f۲۰۲۹j, (C۰۱۴۱d) this.f۲۰۳۰k, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((C۰۱۵۲o) create((c2.d) obj)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۰۲۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            Object obj2 = this.f۲۰۲۹j;
            C۰۱۵۵s r3 = this.f۲۰۲۸i;
            r3.i(obj2);
            C۰۱۴۷j r7 = new C۰۱۴۷j(r3, 1);
            C۰۱۵۱n r4 = new C۰۱۵۱n((C۰۱۴۱d) this.f۲۰۳۰k, r3, null);
            this.f۲۰۲۷h = 1;
            if (androidx.compose.material3.internal.a.a(r7, r4, this) == aVar) {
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
