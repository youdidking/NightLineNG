package H1;

import p۰۲۲g1.InterfaceC۰۵۶۹i;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۱۷۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۱۷۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۵۶۹i f۳۱۷۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۳۱۸۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(InterfaceC۰۵۶۹i r3, p۰۴۱l2.c cVar, c2.d dVar) {
        super(2, dVar);
        this.f۳۱۷۹j = r3;
        this.f۳۱۸۰k = cVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        l lVar = new l(this.f۳۱۷۹j, this.f۳۱۸۰k, dVar);
        lVar.f۳۱۷۸i = obj;
        return lVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۳۱۷۷h;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                InterfaceC۰۵۶۹i r6 = this.f۳۱۷۹j;
                k kVar = new k(this.f۳۱۸۰k, null);
                this.f۳۱۷۷h = 1;
                obj = r6.b(new p۰۳۷k1.f(kVar, null), this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
        } catch (Throwable th) {
            Y0.d.s(th);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
