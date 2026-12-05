package E;

import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.InterfaceC۰۶۲۳l;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class J1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۹۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۹۹۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۹۹۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۲۳l f۱۰۰۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J1(C۰۶۱۵d r3, boolean z3, p۰۴۲m.l0 l0Var, c2.d dVar) {
        super(2, dVar);
        this.f۹۹۸i = r3;
        this.f۹۹۹j = z3;
        this.f۱۰۰۰k = l0Var;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new J1(this.f۹۹۸i, this.f۹۹۹j, (p۰۴۲m.l0) this.f۱۰۰۰k, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((J1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۹۹۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            Float f3 = new Float(this.f۹۹۹j ? 1.0f : 0.8f);
            this.f۹۹۷h = 1;
            if (C۰۶۱۵d.c(this.f۹۹۸i, f3, this.f۱۰۰۰k, null, this, 12) == aVar) {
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
