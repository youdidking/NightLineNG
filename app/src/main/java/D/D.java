package D;

import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.InterfaceC۰۶۲۳l;
import p۰۴۲m.l0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۲۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ F f۷۲۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۷۲۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۲۳l f۷۲۳k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(F f3, float f4, l0 l0Var, c2.d dVar) {
        super(2, dVar);
        this.f۷۲۱i = f3;
        this.f۷۲۲j = f4;
        this.f۷۲۳k = l0Var;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new D(this.f۷۲۱i, this.f۷۲۲j, (l0) this.f۷۲۳k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((D) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۷۲۰h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۶۱۵d r3 = (C۰۶۱۵d) this.f۷۲۱i.f۷۲۹c;
            Float f3 = new Float(this.f۷۲۲j);
            this.f۷۲۰h = 1;
            if (C۰۶۱۵d.c(r3, f3, this.f۷۲۳k, null, this, 12) == aVar) {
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
