package B;

import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۷۹x.X f۲۶۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(p۰۷۹x.X x3, c2.d dVar) {
        super(2, dVar);
        this.f۲۶۷j = x3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        b0 b0Var = new b0(this.f۲۶۷j, dVar);
        b0Var.f۲۶۶i = obj;
        return b0Var;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b0) create((p۰۴۳m0.C) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۶۵h;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            p۰۴۳m0.C c3 = (p۰۴۳m0.C) this.f۲۶۶i;
            this.f۲۶۵h = 1;
            Object objE = AbstractC۰۸۸۳z.e(new p۰۷۹x.S(c3, this.f۲۶۷j, null), this);
            if (objE != aVar) {
                objE = nVar;
            }
            if (objE == aVar) {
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
