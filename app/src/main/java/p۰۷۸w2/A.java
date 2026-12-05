package p۰۷۸w2;

import c2.i;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class A extends O implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final A f۱۱۶۷۱q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final long f۱۱۶۷۲r;

    static {
        Long l3;
        A a3 = new A();
        f۱۱۶۷۱q = a3;
        a3.X(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l3 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l3 = 1000L;
        }
        f۱۱۶۷۲r = timeUnit.toNanos(l3.longValue());
    }

    @Override // p۰۷۸w2.P
    public final Thread W() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // p۰۷۸w2.P
    public final void b0(long j3, M m3) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p۰۷۸w2.O, p۰۷۸w2.P
    public final void c0() {
        debugStatus = 4;
        super.c0();
    }

    @Override // p۰۷۸w2.O
    public final void d0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.d0(runnable);
    }

    public final synchronized void h0() {
        int i3 = debugStatus;
        if (i3 == 2 || i3 == 3) {
            debugStatus = 3;
            O.f۱۱۶۸۸n.set(this, null);
            O.f۱۱۶۸۹o.set(this, null);
            notifyAll();
        }
    }

    @Override // p۰۷۸w2.O, p۰۷۸w2.C
    public final H j(long j3, Runnable runnable, i iVar) {
        long j4 = 0;
        if (j3 > 0) {
            j4 = j3 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j3;
        }
        if (j4 >= 4611686018427387903L) {
            return k0.f۱۱۷۳۶h;
        }
        long jNanoTime = System.nanoTime();
        L l3 = new L(j4 + jNanoTime, runnable);
        g0(jNanoTime, l3);
        return l3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p0.f۱۱۷۴۴a.set(this);
        try {
            synchronized (this) {
                int i3 = debugStatus;
                if (i3 == 2 || i3 == 3) {
                    _thread = null;
                    h0();
                    if (f0()) {
                        return;
                    }
                    W();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j3 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jZ = Z();
                    if (jZ == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j3 == Long.MAX_VALUE) {
                            j3 = f۱۱۶۷۲r + jNanoTime;
                        }
                        long j4 = j3 - jNanoTime;
                        if (j4 <= 0) {
                            _thread = null;
                            h0();
                            if (f0()) {
                                return;
                            }
                            W();
                            return;
                        }
                        if (jZ > j4) {
                            jZ = j4;
                        }
                    } else {
                        j3 = Long.MAX_VALUE;
                    }
                    if (jZ > 0) {
                        int i4 = debugStatus;
                        if (i4 == 2 || i4 == 3) {
                            _thread = null;
                            h0();
                            if (f0()) {
                                return;
                            }
                            W();
                            return;
                        }
                        LockSupport.parkNanos(this, jZ);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            h0();
            if (!f0()) {
                W();
            }
            throw th;
        }
    }
}
