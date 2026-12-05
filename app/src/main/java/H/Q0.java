package H;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۶۸۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۶۸۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۲۶۸۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۲۶۸۳k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(p۰۴۱l2.e eVar, InterfaceC۰۱۸۲d0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۲۶۸۲j = eVar;
        this.f۲۶۸۳k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        Q0 q3 = new Q0(this.f۲۶۸۲j, this.f۲۶۸۳k, dVar);
        q3.f۲۶۸۱i = obj;
        return q3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۶۸۰h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۲۰۸q0 r3 = new C۰۲۰۸q0(this.f۲۶۸۳k, ((InterfaceC۰۸۸۲y) this.f۲۶۸۱i).l());
            this.f۲۶۸۰h = 1;
            if (this.f۲۶۸۲j.invoke(r3, this) == aVar) {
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
