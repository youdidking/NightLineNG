package H;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: H.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۲۱x0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۸۹۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۸۹۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.f f۲۹۰۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Y f۲۹۰۱k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۲۱x0(A0 a1, Y y3, c2.d dVar) {
        super(2, dVar);
        this.f۲۹۰۰j = a1;
        this.f۲۹۰۱k = y3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۲۲۱x0 r3 = new C۰۲۲۱x0((A0) this.f۲۹۰۰j, this.f۲۹۰۱k, dVar);
        r3.f۲۸۹۹i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۲۱x0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۸۹۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r4 = (InterfaceC۰۸۸۲y) this.f۲۸۹۹i;
            this.f۲۸۹۸h = 1;
            if (this.f۲۹۰۰j.f(r4, this.f۲۹۰۱k, this) == aVar) {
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
