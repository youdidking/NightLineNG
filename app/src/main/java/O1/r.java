package O1;

import H.InterfaceC۰۱۸۲d0;
import H1.AbstractC۰۲۴۲g;
import H1.C۰۲۴۱f;
import p۰۲۲g1.InterfaceC۰۵۶۹i;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۸۱۴h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(InterfaceC۰۱۸۲d0 r3, c2.d dVar) {
        super(2, dVar);
        this.f۵۸۱۴h = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new r(this.f۵۸۱۴h, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        r rVar = (r) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        rVar.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        B2.e eVar = AbstractC۰۲۴۲g.f۳۱۶۵a;
        J1.p pVar = (J1.p) this.f۵۸۱۴h.getValue();
        p۰۴۵m2.j.f(pVar, "settings");
        p۰۹۰z2.V v3 = AbstractC۰۲۴۲g.f۳۱۶۸d;
        v3.getClass();
        v3.l(null, pVar);
        InterfaceC۰۵۶۹i r3 = AbstractC۰۲۴۲g.f۳۱۶۷c;
        if (r3 != null) {
            AbstractC۰۸۸۳z.r(AbstractC۰۲۴۲g.f۳۱۶۶b, null, 0, new C۰۲۴۱f(r3, pVar, null), 3);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
