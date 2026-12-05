package p۰۸۷z;

import Y1.n;
import c2.d;
import java.util.concurrent.atomic.AtomicReference;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;
import p۰۷۸w2.n0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۲۹۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f۱۲۲۹۸i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, d dVar) {
        super(2, dVar);
        this.f۱۲۲۹۸i = mVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        l lVar = new l(this.f۱۲۲۹۸i, dVar);
        lVar.f۱۲۲۹۷h = obj;
        return lVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        Y0.d.T(obj);
        InterfaceC۰۸۸۲y r6 = (InterfaceC۰۸۸۲y) this.f۱۲۲۹۷h;
        m mVar = this.f۱۲۲۹۸i;
        X x3 = (X) mVar.f۱۲۲۹۹a.getAndSet(null);
        AtomicReference atomicReference = mVar.f۱۲۲۹۹a;
        k kVar = new k(x3, mVar, null);
        boolean z3 = false;
        n0 n0VarR = AbstractC۰۸۸۳z.r(r6, null, 0, kVar, 3);
        while (!atomicReference.compareAndSet(null, n0VarR)) {
            if (atomicReference.get() != null) {
                return Boolean.valueOf(z3);
            }
        }
        z3 = true;
        return Boolean.valueOf(z3);
    }
}
