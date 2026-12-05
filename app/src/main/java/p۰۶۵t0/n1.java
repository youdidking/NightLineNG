package p۰۶۵t0;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۲۹۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p1 f۱۱۲۹۹i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(p1 p1Var, d dVar) {
        super(2, dVar);
        this.f۱۱۲۹۹i = p1Var;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new n1(this.f۱۱۲۹۹i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n1) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۲۹۸h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۸۴۵t r5 = this.f۱۱۲۹۹i.f۱۱۳۱۴h;
            this.f۱۱۲۹۸h = 1;
            Object objA = r5.f۱۱۳۹۵u.a(this);
            if (objA != aVar) {
                objA = nVar;
            }
            if (objA == aVar) {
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
