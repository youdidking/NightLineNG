package H;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class V implements C0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p۰۴۱l2.e f۲۷۰۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B2.e f۲۷۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p۰۷۸w2.n0 f۲۷۰۹j;

    public V(c2.i iVar, p۰۴۱l2.e eVar) {
        this.f۲۷۰۷h = eVar;
        this.f۲۷۰۸i = AbstractC۰۸۸۳z.a(iVar);
    }

    @Override // H.C0
    public final void b() throws IllegalAccessException, InvocationTargetException {
        p۰۷۸w2.n0 n0Var = this.f۲۷۰۹j;
        if (n0Var != null) {
            n0Var.v(new A2.p());
        }
        this.f۲۷۰۹j = null;
    }

    @Override // H.C0
    public final void c() throws IllegalAccessException, InvocationTargetException {
        p۰۷۸w2.n0 n0Var = this.f۲۷۰۹j;
        if (n0Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            n0Var.b(cancellationException);
        }
        this.f۲۷۰۹j = AbstractC۰۸۸۳z.r(this.f۲۷۰۸i, null, 0, this.f۲۷۰۷h, 3);
    }

    @Override // H.C0
    public final void d() throws IllegalAccessException, InvocationTargetException {
        p۰۷۸w2.n0 n0Var = this.f۲۷۰۹j;
        if (n0Var != null) {
            n0Var.v(new A2.p());
        }
        this.f۲۷۰۹j = null;
    }
}
