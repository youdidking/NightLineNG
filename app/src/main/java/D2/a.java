package D2;

import B2.x;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p۰۴۵m2.u;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۸۴۶p = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f۸۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f۸۴۸i;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۸۴۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f۸۵۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f۸۵۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۸۵۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۸۵۳n;
    private volatile Object nextParkedWorker;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ b f۸۵۴o;
    private volatile int workerCtl;

    public a(b bVar, int i3) {
        this.f۸۵۴o = bVar;
        setDaemon(true);
        this.f۸۴۷h = new m();
        this.f۸۴۸i = new u();
        this.f۸۴۹j = 4;
        this.nextParkedWorker = b.f۸۵۸r;
        p2.d.f۹۹۹۵h.getClass();
        this.f۸۵۲m = p2.d.f۹۹۹۶i.b();
        f(i3);
    }

    public final h a(boolean z3) {
        h hVarE;
        h hVarE2;
        b bVar;
        long j3;
        int i3 = this.f۸۴۹j;
        h hVar = null;
        m mVar = this.f۸۴۷h;
        b bVar2 = this.f۸۵۴o;
        if (i3 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f۸۵۶p;
            do {
                bVar = this.f۸۵۴o;
                j3 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j3) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f۸۸۴b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar2 == null || hVar2.f۸۷۲i.f۸۷۳a != 1) {
                            int i4 = m.f۸۸۶d.get(mVar);
                            int i5 = m.f۸۸۵c.get(mVar);
                            while (i4 != i5 && m.f۸۸۷e.get(mVar) != 0) {
                                i5--;
                                h hVarC = mVar.c(i5, true);
                                if (hVarC != null) {
                                    hVar = hVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, hVar2, null)) {
                                hVar = hVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == hVar2);
                    }
                    if (hVar != null) {
                        return hVar;
                    }
                    h hVar3 = (h) bVar2.f۸۶۴m.d();
                    return hVar3 == null ? i(1) : hVar3;
                }
            } while (!b.f۸۵۶p.compareAndSet(bVar, j3, j3 - 4398046511104L));
            this.f۸۴۹j = 1;
        }
        if (z3) {
            boolean z4 = d(bVar2.f۸۵۹h * 2) == 0;
            if (z4 && (hVarE2 = e()) != null) {
                return hVarE2;
            }
            mVar.getClass();
            h hVarB = (h) m.f۸۸۴b.getAndSet(mVar, null);
            if (hVarB == null) {
                hVarB = mVar.b();
            }
            if (hVarB != null) {
                return hVarB;
            }
            if (!z4 && (hVarE = e()) != null) {
                return hVarE;
            }
        } else {
            h hVarE3 = e();
            if (hVarE3 != null) {
                return hVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i3) {
        int i4 = this.f۸۵۲m;
        int i5 = i4 ^ (i4 << 13);
        int i6 = i5 ^ (i5 >> 17);
        int i7 = i6 ^ (i6 << 5);
        this.f۸۵۲m = i7;
        int i8 = i3 - 1;
        return (i8 & i3) == 0 ? i7 & i8 : (i7 & Integer.MAX_VALUE) % i3;
    }

    public final h e() {
        e eVar;
        int iD = d(2);
        b bVar = this.f۸۵۴o;
        if (iD == 0) {
            h hVar = (h) bVar.f۸۶۳l.d();
            if (hVar != null) {
                return hVar;
            }
            eVar = bVar.f۸۶۴m;
        } else {
            h hVar2 = (h) bVar.f۸۶۴m.d();
            if (hVar2 != null) {
                return hVar2;
            }
            eVar = bVar.f۸۶۳l;
        }
        return (h) eVar.d();
    }

    public final void f(int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f۸۵۴o.f۸۶۲k);
        sb.append("-worker-");
        sb.append(i3 == 0 ? "TERMINATED" : String.valueOf(i3));
        setName(sb.toString());
        this.indexInArray = i3;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i3) {
        int i4 = this.f۸۴۹j;
        boolean z3 = i4 == 1;
        if (z3) {
            b.f۸۵۶p.addAndGet(this.f۸۵۴o, 4398046511104L);
        }
        if (i4 != i3) {
            this.f۸۴۹j = i3;
        }
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00df A[SYNTHETIC] */
    public final h i(int i3) {
        int i4;
        h hVarC;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f۸۵۶p;
        b bVar = this.f۸۵۴o;
        int i5 = (int) (atomicLongFieldUpdater.get(bVar) & 2097151);
        h hVar = null;
        if (i5 < 2) {
            return null;
        }
        int iD = d(i5);
        int i6 = 0;
        long jMin = Long.MAX_VALUE;
        while (i6 < i5) {
            int i7 = iD + 1;
            if (i7 > i5) {
                i7 = 1;
            }
            a aVar = (a) bVar.f۸۶۵n.b(i7);
            if (aVar == null || aVar == this) {
                i4 = i7;
            } else {
                m mVar = aVar.f۸۴۷h;
                if (i3 != 3) {
                    mVar.getClass();
                    int i8 = m.f۸۸۶d.get(mVar);
                    int i9 = m.f۸۸۵c.get(mVar);
                    boolean z3 = i3 == 1;
                    while (true) {
                        if (i8 != i9 && (!z3 || m.f۸۸۷e.get(mVar) != 0)) {
                            int i10 = i8 + 1;
                            hVarC = mVar.c(i8, z3);
                            if (hVarC != null) {
                                break;
                            }
                            i8 = i10;
                        } else {
                            hVarC = hVar;
                            break;
                        }
                    }
                } else {
                    hVarC = mVar.b();
                }
                u uVar = this.f۸۴۸i;
                if (hVarC != null) {
                    uVar.f۹۳۱۲h = hVarC;
                    i4 = i7;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f۸۸۴b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar2 != null) {
                            if (((hVar2.f۸۷۲i.f۸۷۳a == 1 ? 1 : 2) & i3) != 0) {
                                k.f۸۸۰f.getClass();
                                i4 = i7;
                                long jNanoTime = System.nanoTime() - hVar2.f۸۷۱h;
                                long j4 = k.f۸۷۶b;
                                if (jNanoTime < j4) {
                                    j3 = j4 - jNanoTime;
                                    hVar = null;
                                    break;
                                }
                                while (true) {
                                    hVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(mVar, hVar2, null)) {
                                        uVar.f۹۳۱۲h = hVar2;
                                    } else if (atomicReferenceFieldUpdater.get(mVar) != hVar2) {
                                        i7 = i4;
                                        hVar = null;
                                    }
                                }
                            }
                        }
                        i4 = i7;
                        j3 = -2;
                        break;
                    }
                    if (j3 == -1) {
                        h hVar3 = (h) uVar.f۹۳۱۲h;
                        uVar.f۹۳۱۲h = hVar;
                        return hVar3;
                    }
                    if (j3 > 0) {
                        jMin = Math.min(jMin, j3);
                    }
                }
                j3 = -1;
                if (j3 == -1) {
                    h hVar4 = (h) uVar.f۹۳۱۲h;
                    uVar.f۹۳۱۲h = hVar;
                    return hVar4;
                }
                if (j3 > 0) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i6++;
            iD = i4;
            hVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f۸۵۱l = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        int i3;
        loop0: while (true) {
            boolean z3 = false;
            while (true) {
                b bVar = this.f۸۵۴o;
                bVar.getClass();
                int i4 = 5;
                if (b.f۸۵۷q.get(bVar) != 0 || this.f۸۴۹j == 5) {
                    break loop0;
                }
                h hVarA = a(this.f۸۵۳n);
                int i5 = 3;
                if (hVarA == null) {
                    this.f۸۵۳n = false;
                    if (this.f۸۵۱l == 0) {
                        Object obj = this.nextParkedWorker;
                        x xVar = b.f۸۵۸r;
                        if (obj != xVar) {
                            f۸۴۶p.set(this, -1);
                            while (this.nextParkedWorker != b.f۸۵۸r) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f۸۴۶p;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                b bVar2 = this.f۸۵۴o;
                                bVar2.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = b.f۸۵۷q;
                                if (atomicIntegerFieldUpdater2.get(bVar2) != 0 || this.f۸۴۹j == i4) {
                                    break;
                                }
                                h(i5);
                                Thread.interrupted();
                                if (this.f۸۵۰k == 0) {
                                    this.f۸۵۰k = System.nanoTime() + this.f۸۵۴o.f۸۶۱j;
                                }
                                LockSupport.parkNanos(this.f۸۵۴o.f۸۶۱j);
                                if (System.nanoTime() - this.f۸۵۰k >= 0) {
                                    this.f۸۵۰k = 0L;
                                    b bVar3 = this.f۸۵۴o;
                                    synchronized (bVar3.f۸۶۵n) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(bVar3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = b.f۸۵۶p;
                                                if (((int) (atomicLongFieldUpdater2.get(bVar3) & 2097151)) > bVar3.f۸۵۹h && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i6 = this.indexInArray;
                                                    f(0);
                                                    bVar3.f(this, i6, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(bVar3) & 2097151);
                                                    if (andDecrement != i6) {
                                                        Object objB = bVar3.f۸۶۵n.b(andDecrement);
                                                        p۰۴۵m2.j.c(objB);
                                                        a aVar = (a) objB;
                                                        bVar3.f۸۶۵n.c(i6, aVar);
                                                        aVar.f(i6);
                                                        bVar3.f(aVar, andDecrement, i6);
                                                    }
                                                    bVar3.f۸۶۵n.c(andDecrement, null);
                                                    this.f۸۴۹j = 5;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                i4 = 5;
                                i5 = 3;
                            }
                        } else {
                            b bVar4 = this.f۸۵۴o;
                            bVar4.getClass();
                            if (this.nextParkedWorker == xVar) {
                                do {
                                    atomicLongFieldUpdater = b.f۸۵۵o;
                                    j3 = atomicLongFieldUpdater.get(bVar4);
                                    i3 = this.indexInArray;
                                    this.nextParkedWorker = bVar4.f۸۶۵n.b((int) (j3 & 2097151));
                                } while (!atomicLongFieldUpdater.compareAndSet(bVar4, j3, ((j3 + 2097152) & (-2097152)) | ((long) i3)));
                            }
                        }
                    } else {
                        if (z3) {
                            h(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f۸۵۱l);
                            this.f۸۵۱l = 0L;
                            break;
                        }
                        z3 = true;
                    }
                } else {
                    this.f۸۵۱l = 0L;
                    int i7 = hVarA.f۸۷۲i.f۸۷۳a;
                    this.f۸۵۰k = 0L;
                    if (this.f۸۴۹j == 3) {
                        this.f۸۴۹j = 2;
                    }
                    b bVar5 = this.f۸۵۴o;
                    if (i7 != 0 && h(2) && !bVar5.i() && !bVar5.g(b.f۸۵۶p.get(bVar5))) {
                        bVar5.i();
                    }
                    bVar5.getClass();
                    try {
                        hVarA.run();
                    } catch (Throwable th2) {
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                    }
                    if (i7 != 0) {
                        b.f۸۵۶p.addAndGet(bVar5, -2097152L);
                        if (this.f۸۴۹j == 5) {
                            break;
                        }
                        this.f۸۴۹j = 4;
                        break;
                    }
                    break;
                }
            }
        }
        h(5);
    }
}
