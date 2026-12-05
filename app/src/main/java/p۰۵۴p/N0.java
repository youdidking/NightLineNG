package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.h;
import p۰۴۱l2.e;
import p۰۴۳m0.A;
import p۰۴۳m0.i;

/* JADX INFO: loaded from: classes.dex */
public final class N0 extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۷۳۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۷۳۶j;

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        N0 n3 = new N0(dVar);
        n3.f۹۷۳۶j = obj;
        return n3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((N0) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۷۳۵i;
        if (i3 == 0) {
            Y0.d.T(obj);
            A a3 = (A) this.f۹۷۳۶j;
            this.f۹۷۳۵i = 1;
            obj = Z0.e(a3, i.f۹۲۳۹i, this);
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
