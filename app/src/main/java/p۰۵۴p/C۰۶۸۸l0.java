package p۰۵۴p;

import N0.o;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۶n.g0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: p.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۸۸l0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۹۰۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۷۰۱s0 f۹۹۰۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۹۹۰۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۸۸l0(C۰۷۰۱s0 r3, long j3, d dVar) {
        super(2, dVar);
        this.f۹۹۰۳i = r3;
        this.f۹۹۰۴j = j3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۸۸l0(this.f۹۹۰۳i, this.f۹۹۰۴j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۸۸l0) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objInvokeSuspend;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۹۰۲h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            A0 a1 = this.f۹۹۰۳i.f۹۹۴۶J;
            this.f۹۹۰۲h = 1;
            X x3 = a1.f۹۶۳۰d;
            X x4 = X.f۹۷۹۶i;
            long j3 = this.f۹۹۰۴j;
            long jA = x3 == x4 ? o.a(0.0f, 0.0f, 1, j3) : o.a(0.0f, 0.0f, 2, j3);
            C۰۷۱۳y0 r3 = new C۰۷۱۳y0(a1, null);
            g0 g0Var = a1.f۹۶۲۸b;
            if (g0Var == null || !(a1.f۹۶۲۷a.a() || a1.f۹۶۲۷a.c())) {
                C۰۷۱۳y0 r9 = new C۰۷۱۳y0(r3.f۹۹۸۶k, this);
                r9.f۹۹۸۵j = jA;
                objInvokeSuspend = r9.invokeSuspend(nVar);
                if (objInvokeSuspend != aVar) {
                    objInvokeSuspend = nVar;
                }
            } else {
                objInvokeSuspend = g0Var.d(jA, r3, this);
                if (objInvokeSuspend != aVar) {
                    objInvokeSuspend = nVar;
                }
            }
            if (objInvokeSuspend == aVar) {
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
