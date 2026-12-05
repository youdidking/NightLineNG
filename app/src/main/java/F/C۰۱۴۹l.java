package F;

/* JADX INFO: renamed from: F.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۴۹l extends p۰۱۵e2.i implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۰۱۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۱۵۵s f۲۰۱۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.f f۲۰۱۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۴۹l(C۰۱۵۴q r3, C۰۱۵۵s r4, c2.d dVar) {
        super(1, dVar);
        this.f۲۰۱۷i = r4;
        this.f۲۰۱۸j = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(c2.d dVar) {
        return new C۰۱۴۹l((C۰۱۵۴q) this.f۲۰۱۸j, this.f۲۰۱۷i, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((C۰۱۴۹l) create((c2.d) obj)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۰۱۶h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۱۵۵s r3 = this.f۲۰۱۷i;
            C۰۱۴۷j r7 = new C۰۱۴۷j(r3, 0);
            C۰۱۴۸k r4 = new C۰۱۴۸k((C۰۱۵۴q) this.f۲۰۱۸j, r3, null);
            this.f۲۰۱۶h = 1;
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
