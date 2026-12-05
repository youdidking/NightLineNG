package H;

import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public final class T0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۶۹۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۶e f۲۶۹۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۲۰۸q0 f۲۶۹۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T0(InterfaceC۰۹۱۶e r3, C۰۲۰۸q0 r4, c2.d dVar) {
        super(2, dVar);
        this.f۲۶۹۷i = r3;
        this.f۲۶۹۸j = r4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new T0(this.f۲۶۹۷i, this.f۲۶۹۸j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((T0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۶۹۶h;
        if (i3 == 0) {
            Y0.d.T(obj);
            S0 s3 = new S0(this.f۲۶۹۸j, 1);
            this.f۲۶۹۶h = 1;
            if (this.f۲۶۹۷i.k(s3, this) == aVar) {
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
