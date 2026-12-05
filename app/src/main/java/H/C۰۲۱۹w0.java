package H;

/* JADX INFO: renamed from: H.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۱۹w0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۲۸۹۶h;

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۲۱۹w0 r3 = new C۰۲۱۹w0(2, dVar);
        r3.f۲۸۹۶h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۱۹w0) create((EnumC۰۲۱۷v0) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        return Boolean.valueOf(((EnumC۰۲۱۷v0) this.f۲۸۹۶h) == EnumC۰۲۱۷v0.f۲۸۸۷h);
    }
}
