package D;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۷۸۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f۷۸۲i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, c2.d dVar) {
        super(2, dVar);
        this.f۷۸۲i = pVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        o oVar = new o(this.f۷۸۲i, dVar);
        oVar.f۷۸۱h = obj;
        return oVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        return AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) this.f۷۸۱h, null, 0, new n(this.f۷۸۲i, null), 3);
    }
}
