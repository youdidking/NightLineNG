package B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p۰۷۸w2.AbstractC۰۸۷۸u;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.H;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractC۰۸۷۸u implements p۰۷۸w2.C {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۶۰۹o = AtomicIntegerFieldUpdater.newUpdater(j.class, "runningWorkers");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractC۰۸۷۸u f۶۱۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f۶۱۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۷۸w2.C f۶۱۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m f۶۱۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f۶۱۴n;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public j(AbstractC۰۸۷۸u r3, int i3) {
        this.f۶۱۰j = r3;
        this.f۶۱۱k = i3;
        p۰۷۸w2.C c3 = r3 instanceof p۰۷۸w2.C ? (p۰۷۸w2.C) r3 : null;
        this.f۶۱۲l = c3 == null ? p۰۷۸w2.B.f۱۱۶۷۳a : c3;
        this.f۶۱۳m = new m();
        this.f۶۱۴n = new Object();
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void R(c2.i iVar, Runnable runnable) {
        Runnable runnableU;
        this.f۶۱۳m.a(runnable);
        if (f۶۰۹o.get(this) >= this.f۶۱۱k || !V() || (runnableU = U()) == null) {
            return;
        }
        this.f۶۱۰j.R(this, new i(this, runnableU));
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void S(c2.i iVar, Runnable runnable) {
        Runnable runnableU;
        this.f۶۱۳m.a(runnable);
        if (f۶۰۹o.get(this) >= this.f۶۱۱k || !V() || (runnableU = U()) == null) {
            return;
        }
        this.f۶۱۰j.S(this, new i(this, runnableU));
    }

    public final Runnable U() {
        while (true) {
            Runnable runnable = (Runnable) this.f۶۱۳m.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f۶۱۴n) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f۶۰۹o;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f۶۱۳m.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean V() {
        synchronized (this.f۶۱۴n) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f۶۰۹o;
            if (atomicIntegerFieldUpdater.get(this) >= this.f۶۱۱k) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // p۰۷۸w2.C
    public final void f(long j3, C۰۸۶۵g r4) {
        this.f۶۱۲l.f(j3, r4);
    }

    @Override // p۰۷۸w2.C
    public final H j(long j3, Runnable runnable, c2.i iVar) {
        return this.f۶۱۲l.j(j3, runnable, iVar);
    }
}
