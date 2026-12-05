package p۰۴۳m0;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class B extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۲۰۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C f۹۲۰۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C c3, d dVar) {
        super(2, dVar);
        this.f۹۲۰۴i = c3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new B(this.f۹۲۰۴i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۲۰۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C c3 = this.f۹۲۰۴i;
            e eVar = c3.f۹۲۱۱x;
            this.f۹۲۰۳h = 1;
            if (eVar.invoke(c3, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return n.f۶۷۷۲a;
    }
}
