package B;

import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۵t0.T0;

/* JADX INFO: renamed from: B.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۲۸z extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۶۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۶۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f۳۷۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۷۹x.X f۳۷۱k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۲۸z(X x3, p۰۷۹x.X x4, c2.d dVar) {
        super(2, dVar);
        this.f۳۷۰j = x3;
        this.f۳۷۱k = x4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۰۲۸z r3 = new C۰۰۲۸z(this.f۳۷۰j, this.f۳۷۱k, dVar);
        r3.f۳۶۹i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۰۲۸z) create((p۰۴۳m0.C) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۶۸h;
        if (i3 == 0) {
            Y0.d.T(obj);
            p۰۴۳m0.C c3 = (p۰۴۳m0.C) this.f۳۶۹i;
            c3.getClass();
            T0 t3 = AbstractC۰۷۷۲g.t(c3).f۱۰۴۹۸z;
            C۰۰۱۵l r3 = new C۰۰۱۵l();
            r3.f۳۲۱b = t3;
            C۰۰۲۷y r4 = new C۰۰۲۷y(this.f۳۷۰j, r3, this.f۳۷۱k, null);
            this.f۳۶۸h = 1;
            if (X.k.m(c3, r4, this) == aVar) {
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
