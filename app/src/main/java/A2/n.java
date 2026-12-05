package A2;

import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.InterfaceC۰۹۱۶e;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class n extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۳۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۴۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ o f۱۴۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۷f f۱۴۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, InterfaceC۰۹۱۷f r3, c2.d dVar) {
        super(2, dVar);
        this.f۱۴۱j = oVar;
        this.f۱۴۲k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        n nVar = new n(this.f۱۴۱j, this.f۱۴۲k, dVar);
        nVar.f۱۴۰i = obj;
        return nVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۳۹h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r5 = (InterfaceC۰۸۸۲y) this.f۱۴۰i;
            p۰۴۵m2.u uVar = new p۰۴۵m2.u();
            o oVar = this.f۱۴۱j;
            InterfaceC۰۹۱۶e r10 = oVar.f۱۲۴k;
            m mVar = new m(uVar, r5, oVar, this.f۱۴۲k, 0);
            this.f۱۳۹h = 1;
            if (r10.k(mVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
