package p۰۳۸l;

import A2.D;
import H.C۰۱۸۱d;
import H.C۰۲۰۸q0;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۲m.g0;
import p۰۴۲m.q0;

/* JADX INFO: renamed from: l.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۱۱p extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۸۱۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۸۸۱۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g0 f۸۸۱۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Y0 f۸۸۱۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۱۱p(g0 g0Var, InterfaceC۰۱۸۲d0 r3, d dVar) {
        super(2, dVar);
        this.f۸۸۱۶j = g0Var;
        this.f۸۸۱۷k = r3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۱۱p r3 = new C۰۶۱۱p(this.f۸۸۱۶j, (InterfaceC۰۱۸۲d0) this.f۸۸۱۷k, dVar);
        r3.f۸۸۱۵i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۱۱p) create((C۰۲۰۸q0) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۸۱۴h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۲۰۸q0 r8 = (C۰۲۰۸q0) this.f۸۸۱۵i;
            g0 g0Var = this.f۸۸۱۶j;
            q0 q0VarW = C۰۱۸۱d.W(new C۰۶۱۰o(g0Var, 0));
            D d3 = new D(r8, g0Var, (InterfaceC۰۱۸۲d0) this.f۸۸۱۷k, 2);
            this.f۸۸۱۴h = 1;
            if (q0VarW.k(d3, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return n.f۶۷۷۲a;
    }
}
