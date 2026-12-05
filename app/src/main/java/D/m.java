package D;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۷۷۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f۷۷۸i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, c2.d dVar) {
        super(2, dVar);
        this.f۷۷۸i = pVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        m mVar = new m(this.f۷۷۸i, dVar);
        mVar.f۷۷۷h = obj;
        return mVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        InterfaceC۰۸۸۲y r6 = (InterfaceC۰۸۸۲y) this.f۷۷۷h;
        p pVar = this.f۷۷۸i;
        AbstractC۰۸۸۳z.r(r6, null, 0, new j(pVar, null), 3);
        AbstractC۰۸۸۳z.r(r6, null, 0, new k(pVar, null), 3);
        return AbstractC۰۸۸۳z.r(r6, null, 0, new l(pVar, null), 3);
    }
}
