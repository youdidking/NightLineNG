package p۰۸۶y2;

import c2.d;
import c2.i;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import p۰۷۸w2.AbstractC۰۸۵۹a;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۴p;
import p۰۷۸w2.Y;
import p۰۷۸w2.e0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AbstractC۰۸۵۹a implements o, f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f۱۲۲۵۶k;

    public n(i iVar, b bVar) {
        super(iVar, true);
        this.f۱۲۲۵۶k = bVar;
    }

    @Override // p۰۷۸w2.g0, p۰۷۸w2.X
    public final void b(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        Object objM = M();
        if (objM instanceof C۰۸۷۴p) {
            return;
        }
        if ((objM instanceof e0) && ((e0) objM).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new Y(x(), null, this);
        }
        v(cancellationException);
    }

    @Override // p۰۸۶y2.q
    public final Object c(d dVar, Object obj) {
        return this.f۱۲۲۵۶k.c(dVar, obj);
    }

    @Override // p۰۸۶y2.p
    public final Object d() {
        return this.f۱۲۲۵۶k.d();
    }

    @Override // p۰۸۶y2.q
    public final boolean f(Throwable th) {
        return this.f۱۲۲۵۶k.f(th);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۵۹a
    public final void f0(Throwable th, boolean z3) throws IllegalAccessException, InvocationTargetException {
        if (this.f۱۲۲۵۶k.f(th) || z3) {
            return;
        }
        AbstractC۰۸۸۳z.m(this.f۱۱۷۰۲j, th);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۵۹a
    public final void g0(Object obj) {
        this.f۱۲۲۵۶k.f(null);
    }

    @Override // p۰۸۶y2.p
    public final a iterator() {
        return this.f۱۲۲۵۶k.iterator();
    }

    @Override // p۰۸۶y2.q
    public final Object j(Object obj) {
        return this.f۱۲۲۵۶k.j(obj);
    }

    @Override // p۰۸۶y2.p
    public final Object o(d dVar) {
        return this.f۱۲۲۵۶k.o(dVar);
    }

    @Override // p۰۷۸w2.g0
    public final void v(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        this.f۱۲۲۵۶k.b(cancellationException);
        u(cancellationException);
    }
}
