package I1;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۰۹t0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۹۲۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۳۲۴z0 f۳۹۲۲i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۰۹t0(AbstractC۰۳۲۴z0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۳۹۲۲i = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۰۹t0(this.f۳۹۲۲i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۰۹t0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۹۲۱h;
        if (i3 == 0) {
            Y0.d.T(obj);
            this.f۳۹۲۱h = 1;
            if (AbstractC۰۸۸۳z.f(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        AbstractC۰۳۲۴z0 r5 = this.f۳۹۲۲i;
        K k2 = r5.f۳۹۹۴s;
        if (k2 != null && !p۰۷۱u2.g.H(r5.f۳۹۹۶u)) {
            AbstractC۰۸۸۳z.r(r5.f۳۹۸۳h, null, 0, new C۰۳۰۶s0(r5, k2, null), 3);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
