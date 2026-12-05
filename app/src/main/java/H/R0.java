package H;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class R0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۶۸۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۶۸۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۲۶۸۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۲۶۸۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(p۰۴۱l2.e eVar, InterfaceC۰۱۸۲d0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۲۶۸۶j = eVar;
        this.f۲۶۸۷k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        R0 r3 = new R0(this.f۲۶۸۶j, this.f۲۶۸۷k, dVar);
        r3.f۲۶۸۵i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((R0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۶۸۴h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۲۰۸q0 r3 = new C۰۲۰۸q0(this.f۲۶۸۷k, ((InterfaceC۰۸۸۲y) this.f۲۶۸۵i).l());
            this.f۲۶۸۴h = 1;
            if (this.f۲۶۸۶j.invoke(r3, this) == aVar) {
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
