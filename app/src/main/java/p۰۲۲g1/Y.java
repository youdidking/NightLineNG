package p۰۲۲g1;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends i implements e {
    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new Y(2, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Y y3 = (Y) create((InterfaceC۰۹۱۷f) obj, (d) obj2);
        n nVar = n.f۶۷۷۲a;
        y3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        return n.f۶۷۷۲a;
    }
}
