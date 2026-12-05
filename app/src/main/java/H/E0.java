package H;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۵۹۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۲۵۹۱i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(p۰۴۱l2.c cVar, c2.d dVar) {
        super(2, dVar);
        this.f۲۵۹۱i = cVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new E0(this.f۲۵۹۱i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۵۹۰h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۲۵۹۰h = 1;
            if (AbstractC۰۸۸۳z.f(16L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return this.f۲۵۹۱i.i(new Long(System.nanoTime()));
    }
}
