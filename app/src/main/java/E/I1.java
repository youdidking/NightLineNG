package E;

import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.InterfaceC۰۶۲۳l;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class I1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۸۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۹۸۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۹۸۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۲۳l f۹۸۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۹۸۸l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I1(C۰۶۱۵d r3, boolean z3, p۰۴۲m.l0 l0Var, p۰۴۱l2.a aVar, c2.d dVar) {
        super(2, dVar);
        this.f۹۸۵i = r3;
        this.f۹۸۶j = z3;
        this.f۹۸۷k = l0Var;
        this.f۹۸۸l = aVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new I1(this.f۹۸۵i, this.f۹۸۶j, (p۰۴۲m.l0) this.f۹۸۷k, this.f۹۸۸l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۹۸۴h;
        if (i3 == 0) {
            Y0.d.T(obj);
            Float f3 = new Float(this.f۹۸۶j ? 1.0f : 0.0f);
            this.f۹۸۴h = 1;
            if (C۰۶۱۵d.c(this.f۹۸۵i, f3, this.f۹۸۷k, null, this, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        this.f۹۸۸l.invoke();
        return Y1.n.f۶۷۷۲a;
    }
}
