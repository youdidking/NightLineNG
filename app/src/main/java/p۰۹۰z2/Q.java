package p۰۹۰z2;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۵۲۰h;

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        Q q3 = new Q(2, dVar);
        q3.f۱۲۵۲۰h = obj;
        return q3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q) create((J) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        return Boolean.valueOf(((J) this.f۱۲۵۲۰h) != J.f۱۲۵۰۳h);
    }
}
