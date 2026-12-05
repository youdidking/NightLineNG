package E;

/* JADX INFO: loaded from: classes.dex */
public final class B0 extends p۰۱۵e2.i implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ float f۹۰۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۹۰۱i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(p۰۴۱l2.c cVar, c2.d dVar) {
        super(3, dVar);
        this.f۹۰۱i = cVar;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) throws Throwable {
        float fFloatValue = ((Number) obj2).floatValue();
        B0 b3 = new B0(this.f۹۰۱i, (c2.d) obj3);
        b3.f۹۰۰h = fFloatValue;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        b3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        this.f۹۰۱i.i(new Float(this.f۹۰۰h));
        return Y1.n.f۶۷۷۲a;
    }
}
