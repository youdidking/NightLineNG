package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۲۹i1.c;
import p۰۴۱l2.f;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends i implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۳۸۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ c f۸۳۸۸i;

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).getClass();
        c0 c0Var = new c0(3, (d) obj3);
        c0Var.f۸۳۸۸i = (c) obj;
        return c0Var.invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۸۷h;
        if (i3 == 0) {
            Y0.d.T(obj);
            c cVar = this.f۸۳۸۸i;
            this.f۸۳۸۷h = 1;
            cVar.getClass();
            obj = c.a(cVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return obj;
    }
}
