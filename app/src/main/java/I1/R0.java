package I1;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class R0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۵۷۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۳۵۷۹i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(String str, c2.d dVar) {
        super(2, dVar);
        this.f۳۵۷۹i = str;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        R0 r3 = new R0(this.f۳۵۷۹i, dVar);
        r3.f۳۵۷۸h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((R0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        String str = this.f۳۵۷۹i;
        try {
            long jNanoTime = System.nanoTime();
            X0 x3 = X0.f۳۶۳۵a;
            objS = new Y1.g(new Integer(X0.a(str + "/health").getResponseCode()), new Long((System.nanoTime() - jNanoTime) / ((long) 1000000)));
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return new Y1.j(objS);
    }
}
