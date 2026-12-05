package E;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: E.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۲۴v0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۷۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D1 f۱۷۵۸i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۲۴v0(D1 d3, c2.d dVar) {
        super(2, dVar);
        this.f۱۷۵۸i = d3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۱۲۴v0(this.f۱۷۵۸i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۱۲۴v0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۷۵۷h;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۱۷۵۷h = 1;
            D1 d3 = this.f۱۷۵۸i;
            F.B bD = d3.f۹۲۲c.d();
            E1 e3 = E1.f۹۲۹j;
            if (!bD.f۱۹۰۳a.containsKey(e3)) {
                e3 = E1.f۹۲۸i;
            }
            Object objA = D1.a(d3, e3, this);
            if (objA != aVar) {
                objA = nVar;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
