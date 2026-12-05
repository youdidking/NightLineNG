package p۰۴۲m;

import F.J;
import H.C۰۱۸۱d;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f۹۰۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۰۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۰۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g0 f۹۰۹۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var, d dVar) {
        super(2, dVar);
        this.f۹۰۹۸k = g0Var;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        e0 e0Var = new e0(this.f۹۰۹۸k, dVar);
        e0Var.f۹۰۹۷j = obj;
        return e0Var;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        float fG;
        InterfaceC۰۸۸۲y r3;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۰۹۶i;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r6 = (InterfaceC۰۸۸۲y) this.f۹۰۹۷j;
            fG = AbstractC۰۶۱۶e.g(r6.l());
            r3 = r6;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fG = this.f۹۰۹۵h;
            r3 = (InterfaceC۰۸۸۲y) this.f۹۰۹۷j;
            Y0.d.T(obj);
        }
        while (AbstractC۰۸۸۳z.p(r3)) {
            J j3 = new J(this.f۹۰۹۸k, fG);
            this.f۹۰۹۷j = r3;
            this.f۹۰۹۵h = fG;
            this.f۹۰۹۶i = 1;
            if (C۰۱۸۱d.I(getContext()).i(j3, this) == aVar) {
                return aVar;
            }
        }
        return n.f۶۷۷۲a;
    }
}
