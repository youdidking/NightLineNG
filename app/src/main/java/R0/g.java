package R0;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements Future {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f۶۳۸۴d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f۶۳۸۵e = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p۰۵۳o2.a f۶۳۸۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f۶۳۸۷g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f۶۳۸۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c f۶۳۸۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile f f۶۳۹۰c;

    static {
        p۰۵۳o2.a eVar;
        try {
            eVar = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "c"), AtomicReferenceFieldUpdater.newUpdater(g.class, c.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            eVar = new e();
        }
        f۶۳۸۶f = eVar;
        if (th != null) {
            f۶۳۸۵e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f۶۳۸۷g = new Object();
    }

    public static void b(g gVar) {
        f fVar;
        c cVar;
        do {
            fVar = gVar.f۶۳۹۰c;
        } while (!f۶۳۸۶f.H(gVar, fVar, f.f۶۳۸۱c));
        while (fVar != null) {
            Thread thread = fVar.f۶۳۸۲a;
            if (thread != null) {
                fVar.f۶۳۸۲a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f۶۳۸۳b;
        }
        do {
            cVar = gVar.f۶۳۸۹b;
        } while (!f۶۳۸۶f.F(gVar, cVar));
        c cVar2 = null;
        while (cVar != null) {
            c cVar3 = cVar.f۶۳۷۵a;
            cVar.f۶۳۷۵a = cVar2;
            cVar2 = cVar;
            cVar = cVar3;
        }
        while (cVar2 != null) {
            cVar2 = cVar2.f۶۳۷۵a;
            try {
                throw null;
            } catch (RuntimeException e3) {
                f۶۳۸۵e.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e3);
            }
        }
    }

    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof a) {
            Throwable th = ((a) obj).f۶۳۷۳a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof b) {
            ((b) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f۶۳۸۷g) {
            return null;
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        Object obj;
        String str = "]";
        boolean z3 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (CancellationException unused) {
                    str = "CANCELLED";
                    sb.append(str);
                    return;
                } catch (RuntimeException e3) {
                    sb.append("UNKNOWN, cause=[");
                    sb.append(e3.getClass());
                    str = " thrown from get()]";
                    sb.append(str);
                    return;
                } catch (ExecutionException e4) {
                    sb.append("FAILURE, cause=[");
                    sb.append(e4.getCause());
                    sb.append(str);
                    return;
                }
            } catch (InterruptedException unused2) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        a aVar;
        Object obj = this.f۶۳۸۸a;
        if (obj != null) {
            return false;
        }
        if (f۶۳۸۴d) {
            aVar = new a(z3, new CancellationException("Future.cancel() was called."));
        } else {
            aVar = z3 ? a.f۶۳۷۱b : a.f۶۳۷۲c;
        }
        if (!f۶۳۸۶f.G(this, obj, aVar)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void d(f fVar) {
        fVar.f۶۳۸۲a = null;
        while (true) {
            f fVar2 = this.f۶۳۹۰c;
            if (fVar2 == f.f۶۳۸۱c) {
                return;
            }
            f fVar3 = null;
            while (fVar2 != null) {
                f fVar4 = fVar2.f۶۳۸۳b;
                if (fVar2.f۶۳۸۲a != null) {
                    fVar3 = fVar2;
                } else if (fVar3 != null) {
                    fVar3.f۶۳۸۳b = fVar4;
                    if (fVar3.f۶۳۸۲a == null) {
                    }
                } else if (!f۶۳۸۶f.H(this, fVar2, fVar4)) {
                }
                fVar2 = fVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f۶۳۸۸a;
        if (obj2 != null) {
            return c(obj2);
        }
        f fVar = this.f۶۳۹۰c;
        f fVar2 = f.f۶۳۸۱c;
        if (fVar != fVar2) {
            f fVar3 = new f();
            do {
                p۰۵۳o2.a aVar = f۶۳۸۶f;
                aVar.k0(fVar3, fVar);
                if (aVar.H(this, fVar, fVar3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            d(fVar3);
                            throw new InterruptedException();
                        }
                        obj = this.f۶۳۸۸a;
                    } while (obj == null);
                    return c(obj);
                }
                fVar = this.f۶۳۹۰c;
            } while (fVar != fVar2);
        }
        return c(this.f۶۳۸۸a);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f۶۳۸۸a instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f۶۳۸۸a != null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (!(this.f۶۳۸۸a instanceof a)) {
            if (isDone()) {
                a(sb);
            } else {
                try {
                    if (this instanceof ScheduledFuture) {
                        str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                    } else {
                        str = null;
                    }
                } catch (RuntimeException e3) {
                    str = "Exception thrown from implementation: " + e3.getClass();
                }
                if (str != null && !str.isEmpty()) {
                    sb.append("PENDING, info=[");
                    sb.append(str);
                    sb.append("]");
                } else if (isDone()) {
                    a(sb);
                } else {
                    str2 = "PENDING";
                }
            }
            sb.append("]");
            return sb.toString();
        }
        str2 = "CANCELLED";
        sb.append(str2);
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j3);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f۶۳۸۸a;
        if (obj != null) {
            return c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f fVar = this.f۶۳۹۰c;
            f fVar2 = f.f۶۳۸۱c;
            if (fVar != fVar2) {
                f fVar3 = new f();
                while (true) {
                    p۰۵۳o2.a aVar = f۶۳۸۶f;
                    aVar.k0(fVar3, fVar);
                    if (aVar.H(this, fVar, fVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                d(fVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f۶۳۸۸a;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        d(fVar3);
                        break;
                    }
                    fVar = this.f۶۳۹۰c;
                    if (fVar == fVar2) {
                    }
                }
            }
            return c(this.f۶۳۸۸a);
        }
        while (nanos > 0) {
            Object obj3 = this.f۶۳۸۸a;
            if (obj3 != null) {
                return c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j3 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z3 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z3) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z3) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }
}
