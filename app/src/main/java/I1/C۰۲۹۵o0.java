package I1;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۹۵o0 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۳۲۴z0 f۳۸۶۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۳۸۶۹i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۹۵o0(AbstractC۰۳۲۴z0 r3, String str, c2.d dVar) {
        super(2, dVar);
        this.f۳۸۶۸h = r3;
        this.f۳۸۶۹i = str;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۲۹۵o0(this.f۳۸۶۸h, this.f۳۸۶۹i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۲۹۵o0 r3 = (C۰۲۹۵o0) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        AbstractC۰۳۲۴z0.s(this.f۳۸۶۸h, true, 4);
        p۰۴۱l2.c cVar = E.f۳۴۳۵a;
        E.m(new C(this.f۳۸۶۹i));
        return Y1.n.f۶۷۷۲a;
    }
}
