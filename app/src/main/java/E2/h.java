package E2;

import B2.AbstractC۰۰۴۱a;
import B2.v;
import B2.x;
import E.C0;
import Y1.n;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۸۸۷c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f۱۸۸۸d = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۸۸۹e = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f۱۸۹۰f = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۱۸۹۱g = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits");
    private volatile int _availablePermits;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۸۹۲a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f۱۸۹۳b;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    public h(int i3) {
        if (i3 < 0 || i3 > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        j jVar = new j(0L, null, 2);
        this.head = jVar;
        this.tail = jVar;
        this._availablePermits = 1 - i3;
        this.f۱۸۹۳b = new C0(4, this);
    }

    public final void a(c cVar) {
        Object objB;
        n nVar;
        C۰۸۶۵g r19;
        f fVar;
        long j3;
        while (true) {
            int andDecrement = f۱۸۹۱g.getAndDecrement(this);
            if (andDecrement <= this.f۱۸۹۲a) {
                n nVar2 = n.f۶۷۷۲a;
                C۰۸۶۵g r4 = cVar.f۱۸۸۰h;
                d dVar = cVar.f۱۸۸۲j;
                Object obj = cVar.f۱۸۸۱i;
                if (andDecrement > 0) {
                    d.f۱۸۸۳h.set(dVar, obj);
                    r4.B(nVar2, new b(dVar, cVar, 0));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۸۸۹e;
                j jVar = (j) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f۱۸۹۰f.getAndIncrement(this);
                f fVar2 = f.f۱۸۸۵p;
                long j4 = andIncrement / ((long) i.f۱۸۹۹f);
                while (true) {
                    objB = AbstractC۰۰۴۱a.b(jVar, j4, fVar2);
                    if (AbstractC۰۰۴۱a.e(objB)) {
                        nVar = nVar2;
                        r19 = r4;
                        break;
                    }
                    v vVarC = AbstractC۰۰۴۱a.c(objB);
                    while (true) {
                        v vVar = (v) atomicReferenceFieldUpdater.get(this);
                        fVar = fVar2;
                        j3 = j4;
                        nVar = nVar2;
                        r19 = r4;
                        if (vVar.f۶۳۶j >= vVarC.f۶۳۶j) {
                            break;
                        }
                        if (!vVarC.i()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarC)) {
                                if (!vVar.e()) {
                                    break;
                                }
                                vVar.d();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == vVar);
                        if (vVarC.e()) {
                            vVarC.d();
                        }
                        nVar2 = nVar;
                        fVar2 = fVar;
                        j4 = j3;
                        r4 = r19;
                    }
                    nVar2 = nVar;
                    fVar2 = fVar;
                    j4 = j3;
                    r4 = r19;
                }
                j jVar2 = (j) AbstractC۰۰۴۱a.c(objB);
                int i3 = (int) (andIncrement % ((long) i.f۱۸۹۹f));
                AtomicReferenceArray atomicReferenceArray = jVar2.f۱۹۰۰l;
                do {
                    if (atomicReferenceArray.compareAndSet(i3, null, cVar)) {
                        cVar.b(jVar2, i3);
                        return;
                    }
                } while (atomicReferenceArray.get(i3) == null);
                x xVar = i.f۱۸۹۵b;
                x xVar2 = i.f۱۸۹۶c;
                while (true) {
                    if (atomicReferenceArray.compareAndSet(i3, xVar, xVar2)) {
                        d.f۱۸۸۳h.set(dVar, obj);
                        r19.B(nVar, new b(dVar, cVar, 0));
                        return;
                    } else {
                        C۰۸۶۵g r9 = r19;
                        if (atomicReferenceArray.get(i3) != xVar) {
                            break;
                        } else {
                            r19 = r9;
                        }
                    }
                }
            }
        }
    }

    public final void b() {
        int i3;
        Object objB;
        boolean z3;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f۱۸۹۱g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i4 = this.f۱۸۹۲a;
            if (andIncrement >= i4) {
                do {
                    i3 = atomicIntegerFieldUpdater.get(this);
                    if (i3 <= i4) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, i4));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i4).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۸۸۷c;
            j jVar = (j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f۱۸۸۸d.getAndIncrement(this);
            long j3 = andIncrement2 / ((long) i.f۱۸۹۹f);
            g gVar = g.f۱۸۸۶p;
            while (true) {
                objB = AbstractC۰۰۴۱a.b(jVar, j3, gVar);
                if (!AbstractC۰۰۴۱a.e(objB)) {
                    v vVarC = AbstractC۰۰۴۱a.c(objB);
                    while (true) {
                        v vVar = (v) atomicReferenceFieldUpdater.get(this);
                        if (vVar.f۶۳۶j >= vVarC.f۶۳۶j) {
                            break;
                        }
                        if (!vVarC.i()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarC)) {
                                if (!vVar.e()) {
                                    break;
                                }
                                vVar.d();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == vVar);
                        if (vVarC.e()) {
                            vVarC.d();
                        }
                    }
                } else {
                    break;
                }
            }
            j jVar2 = (j) AbstractC۰۰۴۱a.c(objB);
            jVar2.a();
            z3 = false;
            if (jVar2.f۶۳۶j <= j3) {
                int i5 = (int) (andIncrement2 % ((long) i.f۱۸۹۹f));
                x xVar = i.f۱۸۹۵b;
                AtomicReferenceArray atomicReferenceArray = jVar2.f۱۹۰۰l;
                Object andSet = atomicReferenceArray.getAndSet(i5, xVar);
                if (andSet == null) {
                    int i6 = i.f۱۸۹۴a;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= i6) {
                            x xVar2 = i.f۱۸۹۵b;
                            x xVar3 = i.f۱۸۹۷d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i5, xVar2, xVar3)) {
                                    z3 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i5) == xVar2);
                            z3 = !z3;
                            break;
                        }
                        if (atomicReferenceArray.get(i5) == i.f۱۸۹۶c) {
                            z3 = true;
                            break;
                        }
                        i7++;
                    }
                } else if (andSet != i.f۱۸۹۸e) {
                    if (!(andSet instanceof InterfaceC۰۸۶۴f)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC۰۸۶۴f r3 = (InterfaceC۰۸۶۴f) andSet;
                    x xVarH = r3.h(n.f۶۷۷۲a, this.f۱۸۹۳b);
                    if (xVarH != null) {
                        r3.p(xVarH);
                        z3 = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z3);
    }
}
