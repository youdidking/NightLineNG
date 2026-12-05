package O1;

import H.InterfaceC۰۱۸۲d0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class H1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۹۰۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۰۱i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H1(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, c2.d dVar) {
        super(2, dVar);
        this.f۴۹۰۰h = r3;
        this.f۴۹۰۱i = r4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new H1((InterfaceC۰۱۸۲d0) this.f۴۹۰۰h, this.f۴۹۰۱i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        H1 h1 = (H1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        h1.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        if (((Boolean) this.f۴۹۰۰h.getValue()).booleanValue()) {
            p۰۳۶k0.c.q(this.f۴۹۰۱i, true);
            p۰۹۰z2.V v3 = I1.E.f۳۴۴۹o;
            Boolean bool = Boolean.FALSE;
            v3.getClass();
            v3.l(null, bool);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
