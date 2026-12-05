package H1;

/* JADX INFO: renamed from: H1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۴۰e extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۱۵۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ J1.p f۳۱۶۰i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۴۰e(J1.p pVar, c2.d dVar) {
        super(2, dVar);
        this.f۳۱۶۰i = pVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۲۴۰e r3 = new C۰۲۴۰e(this.f۳۱۶۰i, dVar);
        r3.f۳۱۵۹h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۲۴۰e r3 = (C۰۲۴۰e) create((p۰۳۷k1.b) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        p۰۳۷k1.b bVar = (p۰۳۷k1.b) this.f۳۱۵۹h;
        B2.e eVar = AbstractC۰۲۴۲g.f۳۱۶۵a;
        p۰۳۷k1.d dVar = AbstractC۰۲۳۶a.f۳۱۰۱a;
        J1.p pVar = this.f۳۱۶۰i;
        bVar.d(dVar, pVar.f۴۱۸۴a.name());
        bVar.d(AbstractC۰۲۳۶a.f۳۱۰۳b, pVar.f۴۱۸۵b);
        bVar.d(AbstractC۰۲۳۶a.f۳۱۰۵c, pVar.f۴۱۸۶c);
        bVar.d(AbstractC۰۲۳۶a.f۳۱۰۷d, pVar.f۴۱۸۷d);
        bVar.d(AbstractC۰۲۳۶a.f۳۱۰۹e, Boolean.valueOf(pVar.f۴۱۸۸e));
        bVar.d(AbstractC۰۲۳۶a.f۳۱۱۱f, pVar.f۴۱۸۹f);
        bVar.d(AbstractC۰۲۳۶a.f۳۱۱۳g, pVar.f۴۱۹۰g);
        bVar.d(AbstractC۰۲۳۶a.f۳۱۱۵h, Boolean.valueOf(pVar.f۴۱۹۱h));
        bVar.d(AbstractC۰۲۳۶a.f۳۱۱۷i, pVar.f۴۱۹۲i);
        bVar.d(AbstractC۰۲۳۶a.f۳۱۱۹j, pVar.f۴۱۹۳j);
        bVar.d(AbstractC۰۲۳۶a.f۳۱۲۱k, pVar.f۴۱۹۴k.f۴۱۳۰h);
        bVar.d(AbstractC۰۲۳۶a.f۳۱۲۳l, pVar.f۴۱۹۵l);
        bVar.d(AbstractC۰۲۳۶a.f۳۱۲۵m, pVar.f۴۱۹۶m);
        return Y1.n.f۶۷۷۲a;
    }
}
