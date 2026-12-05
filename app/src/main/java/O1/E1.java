package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۹۰m1;

/* JADX INFO: loaded from: classes.dex */
public final class E1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۴۸۰۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۴۸۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۲۹۰m1 f۴۸۰۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۰۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۱۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۱۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p۰۶۱s.v f۴۸۱۲n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E1(C۰۲۹۰m1 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, p۰۶۱s.v vVar, c2.d dVar) {
        super(2, dVar);
        this.f۴۸۰۸j = r3;
        this.f۴۸۰۹k = r4;
        this.f۴۸۱۰l = r5;
        this.f۴۸۱۱m = r6;
        this.f۴۸۱۲n = vVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        E1 e3 = new E1(this.f۴۸۰۸j, this.f۴۸۰۹k, this.f۴۸۱۰l, this.f۴۸۱۱m, this.f۴۸۱۲n, dVar);
        e3.f۴۸۰۷i = obj;
        return e3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E1) create((p۰۴۳m0.C) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۴۸۰۶h;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            p۰۴۳m0.C c3 = (p۰۴۳m0.C) this.f۴۸۰۷i;
            C۰۲۹۰m1 r3 = this.f۴۸۰۸j;
            InterfaceC۰۱۸۲d0 r5 = this.f۴۸۰۹k;
            InterfaceC۰۱۸۲d0 r7 = this.f۴۸۱۰l;
            A1 a1 = new A1(r3, r5, r7);
            InterfaceC۰۱۸۲d0 r9 = this.f۴۸۱۱m;
            B1 b3 = new B1(r9, r5, r7, 0);
            C1 c4 = new C1(r5, r7, 0);
            D1 d3 = new D1(this.f۴۸۱۲n, r7, r9, r3);
            this.f۴۸۰۶h = 1;
            float f3 = p۰۵۴p.E.f۹۶۶۱a;
            Object objM = X.k.m(c3, new p۰۵۴p.C(a1, b3, c4, d3, null), this);
            if (objM != aVar) {
                objM = nVar;
            }
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
