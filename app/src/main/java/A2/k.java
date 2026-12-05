package A2;

import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f۱۲۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۷f f۱۲۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۲۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, InterfaceC۰۹۱۷f r3, Object obj, c2.d dVar) {
        super(2, dVar);
        this.f۱۲۶i = oVar;
        this.f۱۲۷j = r3;
        this.f۱۲۸k = obj;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new k(this.f۱۲۶i, this.f۱۲۷j, this.f۱۲۸k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۲۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            p۰۴۱l2.f fVar = this.f۱۲۶i.f۱۴۳l;
            this.f۱۲۵h = 1;
            if (fVar.f(this.f۱۲۷j, this.f۱۲۸k, this) == aVar) {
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
