package p۰۷۸w2;

import B2.AbstractC۰۰۴۳c;
import c2.i;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class S extends Q implements C {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Executor f۱۱۶۹۵j;

    public S(Executor executor) {
        Method method;
        this.f۱۱۶۹۵j = executor;
        Method method2 = AbstractC۰۰۴۳c.f۵۹۵a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = AbstractC۰۰۴۳c.f۵۹۵a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void R(i iVar, Runnable runnable) {
        try {
            this.f۱۱۶۹۵j.execute(runnable);
        } catch (RejectedExecutionException e3) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e3);
            X x3 = (X) iVar.O(C۰۸۷۹v.f۱۱۷۶۲i);
            if (x3 != null) {
                x3.b(cancellationException);
            }
            F.f۱۱۶۷۷b.R(iVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f۱۱۶۹۵j;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof S) && ((S) obj).f۱۱۶۹۵j == this.f۱۱۶۹۵j;
    }

    @Override // p۰۷۸w2.C
    public final void f(long j3, C۰۸۶۵g r7) {
        Executor executor = this.f۱۱۶۹۵j;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(new B2.i(this, 4, r7), j3, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e3) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e3);
                X x3 = (X) r7.f۱۱۷۲۸l.O(C۰۸۷۹v.f۱۱۷۶۲i);
                if (x3 != null) {
                    x3.b(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            r7.v(new C۰۸۶۳e(0, scheduledFutureSchedule));
        } else {
            A.f۱۱۶۷۱q.f(j3, r7);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f۱۱۶۹۵j);
    }

    @Override // p۰۷۸w2.C
    public final H j(long j3, Runnable runnable, i iVar) {
        Executor executor = this.f۱۱۶۹۵j;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j3, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e3) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e3);
                X x3 = (X) iVar.O(C۰۸۷۹v.f۱۱۷۶۲i);
                if (x3 != null) {
                    x3.b(cancellationException);
                }
            }
        }
        return scheduledFutureSchedule != null ? new G(scheduledFutureSchedule) : A.f۱۱۶۷۱q.j(j3, runnable, iVar);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final String toString() {
        return this.f۱۱۶۹۵j.toString();
    }
}
