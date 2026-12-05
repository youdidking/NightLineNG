package O1;

import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class O extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ R.r f۵۰۳۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۰۳۷i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(R.r rVar, String str, c2.d dVar) {
        super(2, dVar);
        this.f۵۰۳۶h = rVar;
        this.f۵۰۳۷i = str;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new O(this.f۵۰۳۶h, this.f۵۰۳۷i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        O o3 = (O) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        o3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        this.f۵۰۳۶h.add(this.f۵۰۳۷i);
        return Y1.n.f۶۷۷۲a;
    }
}
