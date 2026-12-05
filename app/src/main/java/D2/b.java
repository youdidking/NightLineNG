package D2;

import B2.t;
import B2.x;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p۰۳۸l.H;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor, Closeable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f۸۵۵o = AtomicLongFieldUpdater.newUpdater(b.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f۸۵۶p = AtomicLongFieldUpdater.newUpdater(b.class, "controlState");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۸۵۷q = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isTerminated");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x f۸۵۸r = new x("NOT_IN_STACK", 0);
    private volatile int _isTerminated;
    private volatile long controlState;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۸۵۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۸۶۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f۸۶۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f۸۶۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f۸۶۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f۸۶۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t f۸۶۵n;
    private volatile long parkedWorkersStack;

    public b(int i3, int i4, long j3, String str) {
        this.f۸۵۹h = i3;
        this.f۸۶۰i = i4;
        this.f۸۶۱j = j3;
        this.f۸۶۲k = str;
        if (i3 < 1) {
            throw new IllegalArgumentException(A.k.e(i3, "Core pool size ", " should be at least 1").toString());
        }
        if (i4 < i3) {
            throw new IllegalArgumentException(H.d(i4, "Max pool size ", " should be greater than or equals to core pool size ", i3).toString());
        }
        if (i4 > 2097150) {
            throw new IllegalArgumentException(A.k.e(i4, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j3 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j3 + " must be positive").toString());
        }
        this.f۸۶۳l = new e();
        this.f۸۶۴m = new e();
        this.f۸۶۵n = new t((i3 + 1) * 2);
        this.controlState = ((long) i3) << 42;
        this._isTerminated = 0;
    }

    public static /* synthetic */ void e(b bVar, Runnable runnable, boolean z3, int i3) {
        i iVar = k.f۸۸۱g;
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        bVar.b(runnable, iVar, z3);
    }

    public final int a() {
        synchronized (this.f۸۶۵n) {
            try {
                if (f۸۵۷q.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f۸۵۶p;
                long j3 = atomicLongFieldUpdater.get(this);
                int i3 = (int) (j3 & 2097151);
                int i4 = i3 - ((int) ((j3 & 4398044413952L) >> 21));
                if (i4 < 0) {
                    i4 = 0;
                }
                if (i4 >= this.f۸۵۹h) {
                    return 0;
                }
                if (i3 >= this.f۸۶۰i) {
                    return 0;
                }
                int i5 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i5 <= 0 || this.f۸۶۵n.b(i5) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                a aVar = new a(this, i5);
                this.f۸۶۵n.c(i5, aVar);
                if (i5 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i6 = i4 + 1;
                aVar.start();
                return i6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, i iVar, boolean z3) {
        h jVar;
        int i3;
        k.f۸۸۰f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof h) {
            jVar = (h) runnable;
            jVar.f۸۷۱h = jNanoTime;
            jVar.f۸۷۲i = iVar;
        } else {
            jVar = new j(runnable, jNanoTime, iVar);
        }
        boolean z4 = false;
        boolean z5 = jVar.f۸۷۲i.f۸۷۳a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f۸۵۶p;
        long jAddAndGet = z5 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !p۰۴۵m2.j.a(aVar.f۸۵۴o, this)) {
            aVar = null;
        }
        if (aVar != null && (i3 = aVar.f۸۴۹j) != 5 && (jVar.f۸۷۲i.f۸۷۳a != 0 || i3 != 2)) {
            aVar.f۸۵۳n = true;
            m mVar = aVar.f۸۴۷h;
            if (z3) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                h hVar = (h) m.f۸۸۴b.getAndSet(mVar, jVar);
                jVar = hVar == null ? null : mVar.a(hVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.f۸۷۲i.f۸۷۳a == 1 ? this.f۸۶۴m : this.f۸۶۳l).a(jVar)) {
                throw new RejectedExecutionException(A.k.k(new StringBuilder(), this.f۸۶۲k, " was terminated"));
            }
        }
        if (z3 && aVar != null) {
            z4 = true;
        }
        if (z5) {
            if (z4 || i() || g(jAddAndGet)) {
                return;
            }
            i();
            return;
        }
        if (z4 || i() || g(atomicLongFieldUpdater.get(this))) {
            return;
        }
        i();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i3;
        h hVarA;
        if (f۸۵۷q.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
            if (aVar == null || !p۰۴۵m2.j.a(aVar.f۸۵۴o, this)) {
                aVar = null;
            }
            synchronized (this.f۸۶۵n) {
                i3 = (int) (f۸۵۶p.get(this) & 2097151);
            }
            if (1 <= i3) {
                int i4 = 1;
                while (true) {
                    Object objB = this.f۸۶۵n.b(i4);
                    p۰۴۵m2.j.c(objB);
                    a aVar2 = (a) objB;
                    if (aVar2 != aVar) {
                        while (aVar2.isAlive()) {
                            LockSupport.unpark(aVar2);
                            aVar2.join(10000L);
                        }
                        m mVar = aVar2.f۸۴۷h;
                        e eVar = this.f۸۶۴m;
                        mVar.getClass();
                        h hVar = (h) m.f۸۸۴b.getAndSet(mVar, null);
                        if (hVar != null) {
                            eVar.a(hVar);
                        }
                        while (true) {
                            h hVarB = mVar.b();
                            if (hVarB == null) {
                                break;
                            } else {
                                eVar.a(hVarB);
                            }
                        }
                    }
                    if (i4 == i3) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            this.f۸۶۴m.b();
            this.f۸۶۳l.b();
            while (true) {
                if (aVar != null) {
                    hVarA = aVar.a(true);
                    if (hVarA == null) {
                        hVarA = (h) this.f۸۶۳l.d();
                        if (hVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    hVarA = (h) this.f۸۶۳l.d();
                    if (hVarA == null && (hVarA = (h) this.f۸۶۴m.d()) == null) {
                        break;
                    }
                }
                try {
                    hVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (aVar != null) {
                aVar.h(5);
            }
            f۸۵۵o.set(this, 0L);
            f۸۵۶p.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        e(this, runnable, false, 6);
    }

    public final void f(a aVar, int i3, int i4) {
        while (true) {
            long j3 = f۸۵۵o.get(this);
            int i5 = (int) (2097151 & j3);
            long j4 = (2097152 + j3) & (-2097152);
            if (i5 == i3) {
                if (i4 == 0) {
                    Object objC = aVar.c();
                    while (true) {
                        if (objC == f۸۵۸r) {
                            i5 = -1;
                            break;
                        }
                        if (objC == null) {
                            i5 = 0;
                            break;
                        }
                        a aVar2 = (a) objC;
                        int iB = aVar2.b();
                        if (iB != 0) {
                            i5 = iB;
                            break;
                        }
                        objC = aVar2.c();
                    }
                } else {
                    i5 = i4;
                }
            }
            if (i5 >= 0) {
                if (f۸۵۵o.compareAndSet(this, j3, ((long) i5) | j4)) {
                    return;
                }
            }
        }
    }

    public final boolean g(long j3) {
        int i3 = ((int) (2097151 & j3)) - ((int) ((j3 & 4398044413952L) >> 21));
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = this.f۸۵۹h;
        if (i3 < i4) {
            int iA = a();
            if (iA == 1 && i4 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean i() {
        x xVar;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f۸۵۵o;
            long j3 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f۸۶۵n.b((int) (2097151 & j3));
            if (aVar == null) {
                aVar = null;
            } else {
                long j4 = (2097152 + j3) & (-2097152);
                Object objC = aVar.c();
                while (true) {
                    xVar = f۸۵۸r;
                    if (objC == xVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a aVar2 = (a) objC;
                    iB = aVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = aVar2.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j3, j4 | ((long) iB))) {
                    aVar.g(xVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f۸۴۶p.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public final String toString() {
        StringBuilder sb;
        char c3;
        ArrayList arrayList = new ArrayList();
        t tVar = this.f۸۶۵n;
        int iA = tVar.a();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 1; i8 < iA; i8++) {
            a aVar = (a) tVar.b(i8);
            if (aVar != null) {
                m mVar = aVar.f۸۴۷h;
                mVar.getClass();
                int i9 = m.f۸۸۴b.get(mVar) != null ? (m.f۸۸۵c.get(mVar) - m.f۸۸۶d.get(mVar)) + 1 : m.f۸۸۵c.get(mVar) - m.f۸۸۶d.get(mVar);
                int iC = AbstractC۰۶۲۱j.c(aVar.f۸۴۹j);
                if (iC == 0) {
                    i3++;
                    sb = new StringBuilder();
                    sb.append(i9);
                    c3 = 'c';
                } else if (iC == 1) {
                    i4++;
                    sb = new StringBuilder();
                    sb.append(i9);
                    c3 = 'b';
                } else if (iC == 2) {
                    i5++;
                } else if (iC == 3) {
                    i6++;
                    if (i9 > 0) {
                        sb = new StringBuilder();
                        sb.append(i9);
                        c3 = 'd';
                    }
                } else if (iC == 4) {
                    i7++;
                }
                sb.append(c3);
                arrayList.add(sb.toString());
            }
        }
        long j3 = f۸۵۶p.get(this);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f۸۶۲k);
        sb2.append('@');
        sb2.append(AbstractC۰۸۸۳z.j(this));
        sb2.append("[Pool Size {core = ");
        int i10 = this.f۸۵۹h;
        sb2.append(i10);
        sb2.append(", max = ");
        sb2.append(this.f۸۶۰i);
        sb2.append("}, Worker States {CPU = ");
        sb2.append(i3);
        sb2.append(", blocking = ");
        sb2.append(i4);
        sb2.append(", parked = ");
        sb2.append(i5);
        sb2.append(", dormant = ");
        sb2.append(i6);
        sb2.append(", terminated = ");
        sb2.append(i7);
        sb2.append("}, running workers queues = ");
        sb2.append(arrayList);
        sb2.append(", global CPU queue size = ");
        sb2.append(this.f۸۶۳l.c());
        sb2.append(", global blocking queue size = ");
        sb2.append(this.f۸۶۴m.c());
        sb2.append(", Control State {created workers= ");
        sb2.append((int) (2097151 & j3));
        sb2.append(", blocking tasks = ");
        sb2.append((int) ((4398044413952L & j3) >> 21));
        sb2.append(", CPUs acquired = ");
        sb2.append(i10 - ((int) ((j3 & 9223367638808264704L) >> 42)));
        sb2.append("}]");
        return sb2.toString();
    }
}
