package I1;

import E.C۰۰۹۱k;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class D1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۴۳۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ F1 f۳۴۳۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D1(F1 f3, c2.d dVar) {
        super(2, dVar);
        this.f۳۴۳۴i = f3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new D1(this.f۳۴۳۴i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((D1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
        return p۰۱۱d2.a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۴۳۳h;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            throw new B1.c();
        }
        Y0.d.T(obj);
        p۰۹۰z2.V v3 = E.f۳۴۴۱g;
        C۰۰۹۱k r3 = new C۰۰۹۱k(2, this.f۳۴۳۴i);
        this.f۳۴۳۳h = 1;
        v3.k(r3, this);
        return aVar;
    }
}
