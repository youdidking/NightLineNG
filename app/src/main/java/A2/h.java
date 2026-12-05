package A2;

import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i f۱۲۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, c2.d dVar) {
        super(2, dVar);
        this.f۱۲۳j = iVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        h hVar = new h(this.f۱۲۳j, dVar);
        hVar.f۱۲۲i = obj;
        return hVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC۰۹۱۷f) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۲۱h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۹۱۷f r4 = (InterfaceC۰۹۱۷f) this.f۱۲۲i;
            this.f۱۲۱h = 1;
            if (this.f۱۲۳j.f(r4, this) == aVar) {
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
