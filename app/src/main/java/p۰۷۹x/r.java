package p۰۷۹x;

import B0.G;
import B0.I;
import H0.A;
import H0.t;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۶۸u.c;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class r extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۰۸۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f۱۲۰۸۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A f۱۲۰۸۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O f۱۲۰۸۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ n0 f۱۲۰۹۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t f۱۲۰۹۱m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(c cVar, A a3, O o3, n0 n0Var, t tVar, d dVar) {
        super(2, dVar);
        this.f۱۲۰۸۷i = cVar;
        this.f۱۲۰۸۸j = a3;
        this.f۱۲۰۸۹k = o3;
        this.f۱۲۰۹۰l = n0Var;
        this.f۱۲۰۹۱m = tVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new r(this.f۱۲۰۸۷i, this.f۱۲۰۸۸j, this.f۱۲۰۸۹k, this.f۱۲۰۹۰l, this.f۱۲۰۹۱m, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Z.d dVar;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۰۸۶h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            W w3 = this.f۱۲۰۸۹k.f۱۱۸۱۶a;
            G g3 = this.f۱۲۰۹۰l.f۱۲۰۳۳a;
            this.f۱۲۰۸۶h = 1;
            int iC = this.f۱۲۰۹۱m.c(I.d(this.f۱۲۰۸۸j.f۲۹۲۰b));
            if (iC < g3.f۴۲۶a.f۴۱۶a.f۴۶۳a.length()) {
                dVar = g3.b(iC);
            } else if (iC != 0) {
                iC--;
                dVar = g3.b(iC);
            } else {
                dVar = new Z.d(0.0f, 0.0f, 1.0f, (int) (a0.a(w3.f۱۱۸۸۱b, w3.f۱۱۸۸۶g, w3.f۱۱۸۸۷h, a0.f۱۱۸۹۷a, 1) & 4294967295L));
            }
            Object objA = this.f۱۲۰۸۷i.a(dVar, this);
            if (objA != aVar) {
                objA = nVar;
            }
            if (objA == aVar) {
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
