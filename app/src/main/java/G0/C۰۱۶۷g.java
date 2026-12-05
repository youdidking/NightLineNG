package G0;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: G0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۶۷g extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۴۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۱۶۸h f۲۴۲۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ F f۲۴۲۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۶۷g(C۰۱۶۸h r3, F f3, c2.d dVar) {
        super(2, dVar);
        this.f۲۴۲۳i = r3;
        this.f۲۴۲۴j = f3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۱۶۷g(this.f۲۴۲۳i, this.f۲۴۲۴j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۱۶۷g) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۴۲۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۱۶۲b r4 = this.f۲۴۲۳i.f۲۴۲۹l;
            this.f۲۴۲۲h = 1;
            obj = r4.b(this.f۲۴۲۴j, this);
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
