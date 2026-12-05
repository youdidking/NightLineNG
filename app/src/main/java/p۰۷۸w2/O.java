package p۰۷۸w2;

import B2.C;
import B2.o;
import B2.x;
import Z1.l;
import c2.i;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class O extends P implements C {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۱۶۸۸n = AtomicReferenceFieldUpdater.newUpdater(O.class, Object.class, "_queue");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۱۶۸۹o = AtomicReferenceFieldUpdater.newUpdater(O.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۱۱۶۹۰p = AtomicIntegerFieldUpdater.newUpdater(O.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void R(i iVar, Runnable runnable) {
        d0(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8 A[Catch: all -> 0x00fc, TRY_LEAVE, TryCatch #0 {, blocks: (B:85:0x00e4, B:87:0x00e8), top: B:102:0x00e4 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fa  */
    @Override // p۰۷۸w2.P
    public final long Z() {
        Runnable runnable;
        N n3;
        M m3;
        long jNanoTime;
        M mB;
        if (a0()) {
            return 0L;
        }
        N n4 = (N) f۱۱۶۸۹o.get(this);
        if (n4 != null && C.f۵۸۲b.get(n4) != 0) {
            long jNanoTime2 = System.nanoTime();
            do {
                synchronized (n4) {
                    try {
                        M[] mArr = n4.f۵۸۳a;
                        M m4 = mArr != null ? mArr[0] : null;
                        if (m4 == null) {
                            mB = null;
                        } else {
                            mB = ((jNanoTime2 - m4.f۱۱۶۸۵h) > 0L ? 1 : ((jNanoTime2 - m4.f۱۱۶۸۵h) == 0L ? 0 : -1)) >= 0 ? e0(m4) : false ? n4.b(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (mB != null);
        }
        loop1: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۶۸۸n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (obj instanceof o) {
                    o oVar = (o) obj;
                    Object objD = oVar.d();
                    if (objD != o.f۶۲۳g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    o oVarC = oVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else if (obj != AbstractC۰۸۸۳z.f۱۱۷۶۹c) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            runnable = (Runnable) obj;
                            break loop1;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            runnable = null;
            break;
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        l lVar = this.f۱۱۶۹۴l;
        if (((lVar == null || lVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = f۱۱۶۸۸n.get(this);
        if (obj2 == null) {
            n3 = (N) f۱۱۶۸۹o.get(this);
            if (n3 != null) {
                synchronized (n3) {
                    M[] mArr2 = n3.f۵۸۳a;
                    m3 = mArr2 != null ? mArr2[0] : null;
                }
                if (m3 != null) {
                    jNanoTime = m3.f۱۱۶۸۵h - System.nanoTime();
                    if (jNanoTime < 0) {
                        return 0L;
                    }
                    return jNanoTime;
                }
            }
        } else if (obj2 instanceof o) {
            long j3 = o.f۶۲۲f.get((o) obj2);
            if (!(((int) (1073741823 & j3)) == ((int) ((j3 & 1152921503533105152L) >> 30)))) {
                return 0L;
            }
            n3 = (N) f۱۱۶۸۹o.get(this);
            if (n3 != null) {
                synchronized (n3) {
                    M[] mArr3 = n3.f۵۸۳a;
                    if (mArr3 != null) {
                    }
                    if (m3 != null) {
                        jNanoTime = m3.f۱۱۶۸۵h - System.nanoTime();
                        if (jNanoTime < 0) {
                            return 0L;
                        }
                        return jNanoTime;
                    }
                }
            }
        } else if (obj2 != AbstractC۰۸۸۳z.f۱۱۷۶۹c) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    @Override // p۰۷۸w2.P
    public void c0() {
        M mB;
        ThreadLocal threadLocal = p0.f۱۱۷۴۴a;
        p0.f۱۱۷۴۴a.set(null);
        f۱۱۶۹۰p.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۶۸۸n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            x xVar = AbstractC۰۸۸۳z.f۱۱۷۶۹c;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, xVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof o) {
                ((o) obj).b();
                break;
            } else {
                if (obj == xVar) {
                    break;
                }
                o oVar = new o(8, true);
                oVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (Z() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            N n3 = (N) f۱۱۶۸۹o.get(this);
            if (n3 == null) {
                return;
            }
            synchronized (n3) {
                mB = C.f۵۸۲b.get(n3) > 0 ? n3.b(0) : null;
            }
            if (mB == null) {
                return;
            } else {
                b0(jNanoTime, mB);
            }
        }
    }

    public void d0(Runnable runnable) {
        if (!e0(runnable)) {
            A.f۱۱۶۷۱q.d0(runnable);
            return;
        }
        Thread threadW = W();
        if (Thread.currentThread() != threadW) {
            LockSupport.unpark(threadW);
        }
    }

    public final boolean e0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۶۸۸n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f۱۱۶۹۰p.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof o)) {
                if (obj == AbstractC۰۸۸۳z.f۱۱۷۶۹c) {
                    return false;
                }
                o oVar = new o(8, true);
                oVar.a((Runnable) obj);
                oVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            o oVar2 = (o) obj;
            int iA = oVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                o oVarC = oVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    @Override // p۰۷۸w2.C
    public final void f(long j3, C۰۸۶۵g r6) {
        long j4 = 0;
        if (j3 > 0) {
            j4 = j3 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j3;
        }
        if (j4 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            K k2 = new K(this, j4 + jNanoTime, r6);
            g0(jNanoTime, k2);
            r6.v(new C۰۸۶۳e(1, k2));
        }
    }

    public final boolean f0() {
        l lVar = this.f۱۱۶۹۴l;
        if (!(lVar != null ? lVar.isEmpty() : true)) {
            return false;
        }
        N n3 = (N) f۱۱۶۸۹o.get(this);
        if (n3 != null && C.f۵۸۲b.get(n3) != 0) {
            return false;
        }
        Object obj = f۱۱۶۸۸n.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof o) {
            long j3 = o.f۶۲۲f.get((o) obj);
            if (((int) (1073741823 & j3)) == ((int) ((j3 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC۰۸۸۳z.f۱۱۷۶۹c) {
            return true;
        }
        return false;
    }

    public final void g0(long j3, M m3) {
        int iD;
        Thread threadW;
        boolean z3 = f۱۱۶۹۰p.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۶۸۹o;
        M m4 = null;
        if (z3) {
            iD = 1;
        } else {
            N n3 = (N) atomicReferenceFieldUpdater.get(this);
            if (n3 == null) {
                N n4 = new N();
                n4.f۱۱۶۸۷c = j3;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, n4) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                j.c(obj);
                n3 = (N) obj;
            }
            iD = m3.d(j3, n3, this);
        }
        if (iD != 0) {
            if (iD == 1) {
                b0(j3, m3);
                return;
            } else {
                if (iD != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        N n5 = (N) atomicReferenceFieldUpdater.get(this);
        if (n5 != null) {
            synchronized (n5) {
                M[] mArr = n5.f۵۸۳a;
                m4 = mArr != null ? mArr[0] : null;
            }
        }
        if (m4 != m3 || Thread.currentThread() == (threadW = W())) {
            return;
        }
        LockSupport.unpark(threadW);
    }

    public H j(long j3, Runnable runnable, i iVar) {
        return B.f۱۱۶۷۳a.j(j3, runnable, iVar);
    }
}
