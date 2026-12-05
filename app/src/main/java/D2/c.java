package D2;

import B2.AbstractC۰۰۴۱a;
import B2.y;
import java.util.concurrent.Executor;
import p۰۷۸w2.AbstractC۰۸۷۸u;
import p۰۷۸w2.Q;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Q implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f۸۶۶j = new c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AbstractC۰۸۷۸u f۸۶۷k;

    static {
        AbstractC۰۸۷۸u jVar = l.f۸۸۳j;
        int i3 = y.f۶۴۰a;
        if (64 >= i3) {
            i3 = 64;
        }
        int iJ = AbstractC۰۰۴۱a.j("kotlinx.coroutines.io.parallelism", i3, 0, 0, 12);
        jVar.getClass();
        if (iJ < 1) {
            throw new IllegalArgumentException(A.k.d(iJ, "Expected positive parallelism level, but got ").toString());
        }
        if (iJ < k.f۸۷۸d) {
            if (iJ < 1) {
                throw new IllegalArgumentException(A.k.d(iJ, "Expected positive parallelism level, but got ").toString());
            }
            jVar = new B2.j(jVar, iJ);
        }
        f۸۶۷k = jVar;
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void R(c2.i iVar, Runnable runnable) {
        f۸۶۷k.R(iVar, runnable);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void S(c2.i iVar, Runnable runnable) {
        f۸۶۷k.S(iVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        R(c2.j.f۷۹۱۸h, runnable);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final String toString() {
        return "Dispatchers.IO";
    }
}
