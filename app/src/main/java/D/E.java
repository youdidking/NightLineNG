package D;

import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.InterfaceC۰۶۲۳l;
import p۰۴۲m.l0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class E extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ F f۷۲۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۲۳l f۷۲۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(F f3, l0 l0Var, c2.d dVar) {
        super(2, dVar);
        this.f۷۲۵i = f3;
        this.f۷۲۶j = l0Var;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new E(this.f۷۲۵i, (l0) this.f۷۲۶j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۷۲۴h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۶۱۵d r3 = (C۰۶۱۵d) this.f۷۲۵i.f۷۲۹c;
            Float f3 = new Float(0.0f);
            this.f۷۲۴h = 1;
            if (C۰۶۱۵d.c(r3, f3, this.f۷۲۶j, null, this, 12) == aVar) {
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
