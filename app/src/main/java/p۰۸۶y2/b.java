package p۰۸۶y2;

import A.k;
import B2.AbstractC۰۰۴۱a;
import B2.AbstractC۰۰۴۴d;
import B2.q;
import B2.v;
import B2.w;
import B2.x;
import Y0.d;
import Y1.n;
import Z1.o;
import c2.i;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۱۱d2.a;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۷۱u2.g;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.w0;

/* JADX INFO: loaded from: classes.dex */
public class b implements f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f۱۲۲۱۷j = AtomicLongFieldUpdater.newUpdater(b.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f۱۲۲۱۸k = AtomicLongFieldUpdater.newUpdater(b.class, "receivers");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f۱۲۲۱۹l = AtomicLongFieldUpdater.newUpdater(b.class, "bufferEnd");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f۱۲۲۲۰m = AtomicLongFieldUpdater.newUpdater(b.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۲۲۲۱n = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "sendSegment");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۲۲۲۲o = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "receiveSegment");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۲۲۲۳p = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۲۲۲۴q = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۲۲۲۵r = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۲۲۲۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f۱۲۲۲۷i;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public b(int i3, c cVar) {
        this.f۱۲۲۲۶h = i3;
        this.f۱۲۲۲۷i = cVar;
        if (i3 < 0) {
            throw new IllegalArgumentException(k.e(i3, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        j jVar = d.f۱۲۲۲۹a;
        this.bufferEnd = i3 != 0 ? i3 != Integer.MAX_VALUE ? i3 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = f۱۲۲۱۹l.get(this);
        j jVar2 = new j(0L, null, this, 3);
        this.sendSegment = jVar2;
        this.receiveSegment = jVar2;
        if (x()) {
            jVar2 = d.f۱۲۲۲۹a;
            j.d(jVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = jVar2;
        this._closeCause = d.f۱۲۲۴۷s;
    }

    public static boolean C(Object obj) {
        if (obj instanceof InterfaceC۰۸۶۴f) {
            j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return d.a((InterfaceC۰۸۶۴f) obj, n.f۶۷۷۲a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final j a(b bVar, long j3, j jVar) throws IllegalAccessException, InvocationTargetException {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        long j5;
        bVar.getClass();
        j jVar2 = d.f۱۲۲۲۹a;
        c cVar = c.f۱۲۲۲۸p;
        loop0: while (true) {
            objB = AbstractC۰۰۴۱a.b(jVar, j3, cVar);
            if (!AbstractC۰۰۴۱a.e(objB)) {
                v vVarC = AbstractC۰۰۴۱a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۲۲۱n;
                    v vVar = (v) atomicReferenceFieldUpdater.get(bVar);
                    if (vVar.f۶۳۶j >= vVarC.f۶۳۶j) {
                        break loop0;
                    }
                    if (!vVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(bVar, vVar, vVarC)) {
                            if (!vVar.e()) {
                                break loop0;
                            }
                            vVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(bVar) == vVar);
                    if (vVarC.e()) {
                        vVarC.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zE = AbstractC۰۰۴۱a.e(objB);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f۱۲۲۱۸k;
        if (zE) {
            bVar.l();
            if (jVar.f۶۳۶j * ((long) d.f۱۲۲۳۰b) >= atomicLongFieldUpdater2.get(bVar)) {
                return null;
            }
        } else {
            jVar = (j) AbstractC۰۰۴۱a.c(objB);
            long j6 = jVar.f۶۳۶j;
            if (j6 <= j3) {
                return jVar;
            }
            long j7 = ((long) d.f۱۲۲۳۰b) * j6;
            do {
                atomicLongFieldUpdater = f۱۲۲۱۷j;
                j4 = atomicLongFieldUpdater.get(bVar);
                j5 = 1152921504606846975L & j4;
                if (j5 >= j7) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(bVar, j4, j5 + (((long) ((int) (j4 >> 60))) << 60)));
            if (j6 * ((long) d.f۱۲۲۳۰b) >= atomicLongFieldUpdater2.get(bVar)) {
                return null;
            }
        }
        jVar.a();
        return null;
    }

    public static final void e(b bVar, Object obj, C۰۸۶۵g r4) throws IllegalAccessException, InvocationTargetException {
        B1.c cVarA;
        c cVar = bVar.f۱۲۲۲۷i;
        if (cVar != null && (cVarA = AbstractC۰۰۴۱a.a(cVar, obj, null)) != null) {
            AbstractC۰۸۸۳z.m(r4.f۱۱۷۲۸l, cVarA);
        }
        r4.resumeWith(d.s(bVar.s()));
    }

    public static final int g(b bVar, j jVar, int i3, Object obj, long j3, Object obj2, boolean z3) {
        bVar.getClass();
        jVar.m(i3, obj);
        if (!z3) {
            Object objK = jVar.k(i3);
            if (objK == null) {
                if (bVar.h(j3)) {
                    if (jVar.j(null, i3, d.f۱۲۲۳۲d)) {
                        return 1;
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (jVar.j(null, i3, obj2)) {
                        return 2;
                    }
                }
            } else if (objK instanceof w0) {
                jVar.m(i3, null);
                if (bVar.B(objK, obj)) {
                    jVar.n(i3, d.f۱۲۲۳۷i);
                    return 0;
                }
                x xVar = d.f۱۲۲۳۹k;
                if (jVar.f۱۲۲۵۴m.getAndSet((i3 * 2) + 1, xVar) != xVar) {
                    jVar.l(i3, true);
                }
                return 5;
            }
        }
        return bVar.E(jVar, i3, obj, j3, obj2, z3);
    }

    public static void u(b bVar) {
        bVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۲۰m;
        if ((atomicLongFieldUpdater.addAndGet(bVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(bVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final void A(w0 w0Var, boolean z3) {
        if (w0Var instanceof InterfaceC۰۸۶۴f) {
            ((c2.d) w0Var).resumeWith(d.s(z3 ? r() : s()));
            return;
        }
        if (!(w0Var instanceof a)) {
            throw new IllegalStateException(("Unexpected waiter: " + w0Var).toString());
        }
        a aVar = (a) w0Var;
        C۰۸۶۵g r4 = aVar.f۱۲۲۱۵i;
        j.c(r4);
        aVar.f۱۲۲۱۵i = null;
        aVar.f۱۲۲۱۴h = d.f۱۲۲۴۰l;
        Throwable thQ = aVar.f۱۲۲۱۶j.q();
        r4.resumeWith(thQ == null ? Boolean.FALSE : d.s(thQ));
    }

    public final boolean B(Object obj, Object obj2) {
        if (!(obj instanceof a)) {
            if (!(obj instanceof InterfaceC۰۸۶۴f)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC۰۸۶۴f r6 = (InterfaceC۰۸۶۴f) obj;
            c cVar = this.f۱۲۲۲۷i;
            return d.a(r6, obj2, cVar != null ? new q(cVar, obj2, r6.getContext(), 0) : null);
        }
        j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        C۰۸۶۵g r3 = aVar.f۱۲۲۱۵i;
        j.c(r3);
        aVar.f۱۲۲۱۵i = null;
        aVar.f۱۲۲۱۴h = obj2;
        Boolean bool = Boolean.TRUE;
        c cVar2 = aVar.f۱۲۲۱۶j.f۱۲۲۲۷i;
        return d.a(r3, bool, cVar2 != null ? new q(cVar2, obj2, r3.f۱۱۷۲۸l, 0) : null);
    }

    public final Object D(j jVar, int i3, long j3, Object obj) {
        Object objK = jVar.k(i3);
        AtomicReferenceArray atomicReferenceArray = jVar.f۱۲۲۵۴m;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۱۷j;
        if (objK == null) {
            if (j3 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return d.f۱۲۲۴۲n;
                }
                if (jVar.j(objK, i3, obj)) {
                    n();
                    return d.f۱۲۲۴۱m;
                }
            }
        } else if (objK == d.f۱۲۲۳۲d && jVar.j(objK, i3, d.f۱۲۲۳۷i)) {
            n();
            Object obj2 = atomicReferenceArray.get(i3 * 2);
            jVar.m(i3, null);
            return obj2;
        }
        while (true) {
            Object objK2 = jVar.k(i3);
            if (objK2 != null && objK2 != d.f۱۲۲۳۳e) {
                if (objK2 != d.f۱۲۲۳۲d) {
                    x xVar = d.f۱۲۲۳۸j;
                    if (objK2 == xVar || objK2 == d.f۱۲۲۳۶h) {
                        break;
                    }
                    if (objK2 == d.f۱۲۲۴۰l) {
                        n();
                        break;
                    }
                    if (objK2 != d.f۱۲۲۳۵g && jVar.j(objK2, i3, d.f۱۲۲۳۴f)) {
                        boolean z3 = objK2 instanceof r;
                        if (z3) {
                            objK2 = ((r) objK2).f۱۲۲۵۷a;
                        }
                        if (C(objK2)) {
                            jVar.n(i3, d.f۱۲۲۳۷i);
                            n();
                            Object obj3 = atomicReferenceArray.get(i3 * 2);
                            jVar.m(i3, null);
                            return obj3;
                        }
                        jVar.n(i3, xVar);
                        jVar.h();
                        if (z3) {
                            n();
                        }
                        return d.f۱۲۲۴۳o;
                    }
                } else if (jVar.j(objK2, i3, d.f۱۲۲۳۷i)) {
                    n();
                    Object obj4 = atomicReferenceArray.get(i3 * 2);
                    jVar.m(i3, null);
                    return obj4;
                }
            } else if (j3 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (jVar.j(objK2, i3, d.f۱۲۲۳۶h)) {
                    n();
                    break;
                }
            } else {
                if (obj == null) {
                    return d.f۱۲۲۴۲n;
                }
                if (jVar.j(objK2, i3, obj)) {
                    n();
                    return d.f۱۲۲۴۱m;
                }
            }
        }
        return d.f۱۲۲۴۳o;
    }

    public final int E(j jVar, int i3, Object obj, long j3, Object obj2, boolean z3) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            Object objK = jVar.k(i3);
            if (objK == null) {
                if (!h(j3) || z3) {
                    if (z3) {
                        if (jVar.j(null, i3, d.f۱۲۲۳۸j)) {
                            jVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (jVar.j(null, i3, obj2)) {
                            return 2;
                        }
                    }
                } else if (jVar.j(null, i3, d.f۱۲۲۳۲d)) {
                    return 1;
                }
            } else {
                if (objK != d.f۱۲۲۳۳e) {
                    x xVar = d.f۱۲۲۳۹k;
                    if (objK == xVar) {
                        jVar.m(i3, null);
                        return 5;
                    }
                    if (objK == d.f۱۲۲۳۶h) {
                        jVar.m(i3, null);
                        return 5;
                    }
                    if (objK == d.f۱۲۲۴۰l) {
                        jVar.m(i3, null);
                        l();
                        return 4;
                    }
                    jVar.m(i3, null);
                    if (objK instanceof r) {
                        objK = ((r) objK).f۱۲۲۵۷a;
                    }
                    if (B(objK, obj)) {
                        jVar.n(i3, d.f۱۲۲۳۷i);
                        return 0;
                    }
                    if (jVar.f۱۲۲۵۴m.getAndSet((i3 * 2) + 1, xVar) == xVar) {
                        return 5;
                    }
                    jVar.l(i3, true);
                    return 5;
                }
                if (jVar.j(objK, i3, d.f۱۲۲۳۲d)) {
                    return 1;
                }
            }
        }
    }

    public final void F(long j3) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        long j5;
        if (x()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f۱۲۲۱۹l;
        } while (atomicLongFieldUpdater.get(this) <= j3);
        int i3 = d.f۱۲۲۳۱c;
        int i4 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f۱۲۲۲۰m;
            if (i4 >= i3) {
                do {
                    j4 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, 4611686018427387904L + (j4 & 4611686018427387903L)));
                while (true) {
                    long j6 = atomicLongFieldUpdater.get(this);
                    long j7 = atomicLongFieldUpdater2.get(this);
                    long j8 = j7 & 4611686018427387903L;
                    boolean z3 = (j7 & 4611686018427387904L) != 0;
                    if (j6 == j8 && j6 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z3) {
                        atomicLongFieldUpdater2.compareAndSet(this, j7, j8 + 4611686018427387904L);
                    }
                }
                do {
                    j5 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j5, j5 & 4611686018427387903L));
                return;
            }
            long j9 = atomicLongFieldUpdater.get(this);
            if (j9 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j9 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i4++;
            }
        }
    }

    @Override // p۰۸۶y2.p
    public final void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        i(cancellationException, true);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [w2.g] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // p۰۸۶y2.q
    public Object c(c2.d dVar, Object obj) throws Throwable {
        j jVar;
        Object objZ;
        ?? r3;
        C۰۸۶۵g r4;
        a aVar;
        j jVar2;
        C۰۸۶۵g r5;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۲۲۱n;
        j jVar3 = (j) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۱۷j;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i3 = d.f۱۲۲۳۰b;
            long j4 = i3;
            long j5 = j3 / j4;
            int i4 = (int) (j3 % j4);
            long j6 = jVar3.f۶۳۶j;
            n nVar = n.f۶۷۷۲a;
            if (j6 != j5) {
                j jVarA = a(this, j5, jVar3);
                if (jVarA != null) {
                    jVar = jVarA;
                } else if (zV) {
                    objZ = z(dVar, obj);
                    if (objZ == a.f۸۰۵۰h) {
                        break;
                    }
                    return nVar;
                }
            } else {
                jVar = jVar3;
            }
            n nVar2 = nVar;
            j jVar4 = jVar;
            int iG = g(this, jVar, i4, obj, j3, null, zV);
            if (iG == 0) {
                jVar4.a();
                return nVar2;
            }
            if (iG != 1) {
                if (iG == 2) {
                    if (!zV) {
                        return nVar2;
                    }
                    jVar4.h();
                    objZ = z(dVar, obj);
                    if (objZ == a.f۸۰۵۰h) {
                        break;
                    }
                    return nVar2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f۱۲۲۱۸k;
                if (iG == 3) {
                    C۰۸۶۵g r27 = AbstractC۰۸۸۳z.l(X.k.C(dVar));
                    try {
                        int iG2 = g(this, jVar4, i4, obj, j3, r27, false);
                        try {
                            if (iG2 != 0) {
                                if (iG2 == 1) {
                                    r4 = r27;
                                    nVar2 = nVar2;
                                    r4.resumeWith(nVar2);
                                } else if (iG2 == 2) {
                                    r4 = r27;
                                    nVar2 = nVar2;
                                    r4.b(jVar4, i4 + i3);
                                } else {
                                    if (iG2 != 4) {
                                        if (iG2 != 5) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        jVar4.a();
                                        j jVar5 = (j) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j7 = andIncrement2 & 1152921504606846975L;
                                            boolean zV2 = v(andIncrement2, false);
                                            int i5 = d.f۱۲۲۳۰b;
                                            long j8 = i5;
                                            long j9 = j7 / j8;
                                            int i6 = (int) (j7 % j8);
                                            if (jVar5.f۶۳۶j != j9) {
                                                try {
                                                    j jVarA2 = a(this, j9, jVar5);
                                                    if (jVarA2 != null) {
                                                        jVar2 = jVarA2;
                                                    } else if (zV2) {
                                                        r5 = r27;
                                                        try {
                                                            e(this, obj, r5);
                                                            r4 = r5;
                                                            nVar2 = nVar2;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            r3 = r5;
                                                            r3.A();
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    r5 = r27;
                                                }
                                            } else {
                                                jVar2 = jVar5;
                                            }
                                            r27 = r27;
                                            j jVar6 = jVar2;
                                            int iG3 = g(this, jVar2, i6, obj, j7, r27, zV2);
                                            if (iG3 == 0) {
                                                r4 = r27;
                                                jVar6.a();
                                            } else if (iG3 != 1) {
                                                if (iG3 == 2) {
                                                    r4 = r27;
                                                    if (zV2) {
                                                        jVar6.h();
                                                    } else {
                                                        r4.b(jVar6, i6 + i5);
                                                    }
                                                    nVar2 = nVar2;
                                                } else {
                                                    if (iG3 == 3) {
                                                        throw new IllegalStateException("unexpected".toString());
                                                    }
                                                    if (iG3 != 4) {
                                                        if (iG3 == 5) {
                                                            jVar6.a();
                                                        }
                                                        jVar5 = jVar6;
                                                    } else {
                                                        if (j7 < atomicLongFieldUpdater2.get(this)) {
                                                            jVar6.a();
                                                        }
                                                        r4 = r27;
                                                    }
                                                }
                                                e(this, obj, r4);
                                                nVar2 = nVar2;
                                            } else {
                                                r4 = r27;
                                                nVar2 = nVar2;
                                                r4.resumeWith(nVar2);
                                            }
                                        }
                                        r3.A();
                                        throw th;
                                    }
                                    r4 = r27;
                                    nVar2 = nVar2;
                                    if (j3 < atomicLongFieldUpdater2.get(this)) {
                                        jVar4.a();
                                    }
                                    e(this, obj, r4);
                                }
                                objZ = r4.s();
                                aVar = a.f۸۰۵۰h;
                                if (objZ != aVar) {
                                    objZ = nVar2;
                                }
                                if (objZ != aVar) {
                                    break;
                                }
                                return nVar2;
                            }
                            r4 = r27;
                            jVar4.a();
                            r4.resumeWith(nVar2);
                            objZ = r4.s();
                            aVar = a.f۸۰۵۰h;
                            if (objZ != aVar) {
                                objZ = nVar2;
                            }
                            if (objZ != aVar) {
                                break;
                            }
                            return nVar2;
                        } catch (Throwable th3) {
                            th = th3;
                            r3 = iG2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r3 = r27;
                    }
                } else if (iG != 4) {
                    if (iG == 5) {
                        jVar4.a();
                    }
                    jVar3 = jVar4;
                } else {
                    if (j3 < atomicLongFieldUpdater2.get(this)) {
                        jVar4.a();
                    }
                    Object objZ2 = z(dVar, obj);
                    if (objZ2 == a.f۸۰۵۰h) {
                        return objZ2;
                    }
                }
            }
            return nVar2;
        }
        return objZ;
    }

    @Override // p۰۸۶y2.p
    public final Object d() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۱۸k;
        long j3 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f۱۲۲۱۷j;
        long j4 = atomicLongFieldUpdater2.get(this);
        if (v(j4, true)) {
            return new g(q());
        }
        long j5 = j4 & 1152921504606846975L;
        Object obj = i.f۱۲۲۵۲a;
        if (j3 >= j5) {
            return obj;
        }
        Object obj2 = d.f۱۲۲۳۹k;
        j jVar = (j) f۱۲۲۲۲o.get(this);
        while (!v(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j6 = d.f۱۲۲۳۰b;
            long j7 = andIncrement / j6;
            int i3 = (int) (andIncrement % j6);
            if (jVar.f۶۳۶j != j7) {
                j jVarP = p(j7, jVar);
                if (jVarP == null) {
                    continue;
                } else {
                    jVar = jVarP;
                }
            }
            Object objD = D(jVar, i3, andIncrement, obj2);
            if (objD == d.f۱۲۲۴۱m) {
                w0 w0Var = obj2 instanceof w0 ? (w0) obj2 : null;
                if (w0Var != null) {
                    w0Var.b(jVar, i3);
                }
                F(andIncrement);
                jVar.h();
            } else if (objD == d.f۱۲۲۴۳o) {
                if (andIncrement < t()) {
                    jVar.a();
                }
            } else {
                if (objD == d.f۱۲۲۴۲n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                jVar.a();
                obj = objD;
            }
            return obj;
        }
        return new g(q());
    }

    @Override // p۰۸۶y2.q
    public final boolean f(Throwable th) {
        return i(th, false);
    }

    public final boolean h(long j3) {
        return j3 < f۱۲۲۱۹l.get(this) || j3 < f۱۲۲۱۸k.get(this) + ((long) this.f۱۲۲۲۶h);
    }

    public final boolean i(Throwable th, boolean z3) {
        boolean z4;
        long j3;
        long j4;
        long j5;
        Object obj;
        long j6;
        long j7;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۱۷j;
        if (z3) {
            do {
                j7 = atomicLongFieldUpdater.get(this);
                if (((int) (j7 >> 60)) != 0) {
                    break;
                }
                j jVar = d.f۱۲۲۲۹a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j7, (((long) 1) << 60) + (j7 & 1152921504606846975L)));
        }
        x xVar = d.f۱۲۲۴۷s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۲۲۴q;
            if (atomicReferenceFieldUpdater.compareAndSet(this, xVar, th)) {
                z4 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != xVar) {
                z4 = false;
                break;
            }
        }
        if (z3) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (((long) 3) << 60) + (j6 & 1152921504606846975L)));
        } else {
            do {
                j3 = atomicLongFieldUpdater.get(this);
                int i3 = (int) (j3 >> 60);
                if (i3 == 0) {
                    j4 = j3 & 1152921504606846975L;
                    j5 = 2;
                } else {
                    if (i3 != 1) {
                        break;
                    }
                    j4 = j3 & 1152921504606846975L;
                    j5 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j3, (j5 << 60) + j4));
        }
        l();
        if (z4) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f۱۲۲۲۵r;
                obj = atomicReferenceFieldUpdater2.get(this);
                x xVar2 = obj == null ? d.f۱۲۲۴۵q : d.f۱۲۲۴۶r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, xVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                p۰۴۵m2.x.d(1, obj);
                ((c) obj).i(q());
            }
        }
        return z4;
    }

    @Override // p۰۸۶y2.p
    public final a iterator() {
        return new a(this);
    }

    @Override // p۰۸۶y2.q
    public Object j(Object obj) throws IllegalAccessException, InvocationTargetException {
        j jVar;
        j jVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۱۷j;
        long j3 = atomicLongFieldUpdater.get(this);
        boolean z3 = v(j3, false) ? false : !h(j3 & 1152921504606846975L);
        h hVar = i.f۱۲۲۵۲a;
        if (z3) {
            return hVar;
        }
        p۰۴۰l1.n nVar = d.f۱۲۲۳۸j;
        j jVar3 = (j) f۱۲۲۲۱n.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i3 = d.f۱۲۲۳۰b;
            long j5 = i3;
            long j6 = j4 / j5;
            int i4 = (int) (j4 % j5);
            if (jVar3.f۶۳۶j != j6) {
                j jVarA = a(this, j6, jVar3);
                if (jVarA != null) {
                    jVar = jVarA;
                } else if (zV) {
                    return new g(s());
                }
            } else {
                jVar = jVar3;
            }
            j jVar4 = jVar;
            int iG = g(this, jVar, i4, obj, j4, nVar, zV);
            n nVar2 = n.f۶۷۷۲a;
            if (iG == 0) {
                jVar4.a();
            } else if (iG != 1) {
                if (iG == 2) {
                    if (zV) {
                        jVar4.h();
                        return new g(s());
                    }
                    w0 w0Var = nVar instanceof w0 ? (w0) nVar : null;
                    if (w0Var != null) {
                        jVar2 = jVar4;
                        w0Var.b(jVar2, i4 + i3);
                    } else {
                        jVar2 = jVar4;
                    }
                    jVar2.h();
                    return hVar;
                }
                if (iG == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (iG == 4) {
                    if (j4 < f۱۲۲۱۸k.get(this)) {
                        jVar4.a();
                    }
                    return new g(s());
                }
                if (iG == 5) {
                    jVar4.a();
                }
                jVar3 = jVar4;
            }
            return nVar2;
        }
    }

    public final j k(long j3) {
        Object objF;
        long j4;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = f۱۲۲۲۳p.get(this);
        j jVar = (j) f۱۲۲۲۱n.get(this);
        if (jVar.f۶۳۶j > ((j) obj).f۶۳۶j) {
            obj = jVar;
        }
        j jVar2 = (j) f۱۲۲۲۲o.get(this);
        if (jVar2.f۶۳۶j > ((j) obj).f۶۳۶j) {
            obj = jVar2;
        }
        AbstractC۰۰۴۴d r3 = (AbstractC۰۰۴۴d) obj;
        loop0: while (true) {
            r3.getClass();
            Object obj2 = AbstractC۰۰۴۴d.f۵۹۶h.get(r3);
            x xVar = AbstractC۰۰۴۱a.f۵۸۹b;
            objF = null;
            if (obj2 == xVar) {
                break;
            }
            AbstractC۰۰۴۴d r4 = (AbstractC۰۰۴۴d) obj2;
            if (r4 == null) {
                do {
                    atomicReferenceFieldUpdater = AbstractC۰۰۴۴d.f۵۹۶h;
                    if (atomicReferenceFieldUpdater.compareAndSet(r3, null, xVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(r3) == null);
            } else {
                r3 = r4;
            }
        }
        j jVar3 = (j) r3;
        if (w()) {
            j jVar4 = jVar3;
            loop2: while (true) {
                int i3 = d.f۱۲۲۳۰b - 1;
                while (true) {
                    if (-1 < i3) {
                        j4 = (jVar4.f۶۳۶j * ((long) d.f۱۲۲۳۰b)) + ((long) i3);
                        if (j4 >= f۱۲۲۱۸k.get(this)) {
                            while (true) {
                                Object objK = jVar4.k(i3);
                                if (objK != null && objK != d.f۱۲۲۳۳e) {
                                    if (objK != d.f۱۲۲۳۲d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (jVar4.j(objK, i3, d.f۱۲۲۴۰l)) {
                                    jVar4.h();
                                    break;
                                }
                            }
                            i3--;
                        }
                    } else {
                        jVar4 = (j) ((AbstractC۰۰۴۴d) AbstractC۰۰۴۴d.f۵۹۷i.get(jVar4));
                        if (jVar4 == null) {
                        }
                    }
                    j4 = -1;
                    break;
                }
            }
            if (j4 != -1) {
                m(j4);
            }
        }
        loop5: for (j jVar5 = jVar3; jVar5 != null; jVar5 = (j) ((AbstractC۰۰۴۴d) AbstractC۰۰۴۴d.f۵۹۷i.get(jVar5))) {
            for (int i4 = d.f۱۲۲۳۰b - 1; -1 < i4; i4--) {
                if ((jVar5.f۶۳۶j * ((long) d.f۱۲۲۳۰b)) + ((long) i4) < j3) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = jVar5.k(i4);
                    if (objK2 != null && objK2 != d.f۱۲۲۳۳e) {
                        if (!(objK2 instanceof r)) {
                            if (!(objK2 instanceof w0)) {
                                break;
                            }
                            if (jVar5.j(objK2, i4, d.f۱۲۲۴۰l)) {
                                objF = AbstractC۰۰۴۱a.f(objF, objK2);
                                jVar5.l(i4, true);
                                break;
                                break;
                            }
                        } else {
                            if (jVar5.j(objK2, i4, d.f۱۲۲۴۰l)) {
                                objK2 = ((r) objK2).f۱۲۲۵۷a;
                                objF = AbstractC۰۰۴۱a.f(objF, objK2);
                                jVar5.l(i4, true);
                                break;
                            }
                        }
                    } else {
                        if (jVar5.j(objK2, i4, d.f۱۲۲۴۰l)) {
                            jVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objF != null) {
            if (objF instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objF;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    A((w0) arrayList.get(size), true);
                }
            } else {
                A((w0) objF, true);
            }
        }
        return jVar3;
    }

    public final void l() throws IllegalAccessException, InvocationTargetException {
        v(f۱۲۲۱۷j.get(this), false);
    }

    public final void m(long j3) {
        B1.c cVarA;
        j jVar = (j) f۱۲۲۲۲o.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۱۸k;
            long j4 = atomicLongFieldUpdater.get(this);
            if (j3 < Math.max(((long) this.f۱۲۲۲۶h) + j4, f۱۲۲۱۹l.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j4, j4 + 1)) {
                long j5 = d.f۱۲۲۳۰b;
                long j6 = j4 / j5;
                int i3 = (int) (j4 % j5);
                if (jVar.f۶۳۶j != j6) {
                    j jVarP = p(j6, jVar);
                    if (jVarP == null) {
                        continue;
                    } else {
                        jVar = jVarP;
                    }
                }
                Object objD = D(jVar, i3, j4, null);
                if (objD != d.f۱۲۲۴۳o) {
                    jVar.a();
                    c cVar = this.f۱۲۲۲۷i;
                    if (cVar != null && (cVarA = AbstractC۰۰۴۱a.a(cVar, objD, null)) != null) {
                        throw cVarA;
                    }
                } else if (j4 < t()) {
                    jVar.a();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0012 A[SYNTHETIC] */
    public final void n() {
        Object objB;
        if (x()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۲۲۳p;
        j jVar = (j) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f۱۲۲۱۹l.getAndIncrement(this);
            long j3 = andIncrement / ((long) d.f۱۲۲۳۰b);
            if (t() <= andIncrement) {
                if (jVar.f۶۳۶j < j3 && jVar.b() != null) {
                    y(j3, jVar);
                }
                u(this);
                return;
            }
            if (jVar.f۶۳۶j != j3) {
                c cVar = c.f۱۲۲۲۸p;
                while (true) {
                    objB = AbstractC۰۰۴۱a.b(jVar, j3, cVar);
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
                j jVar2 = null;
                if (AbstractC۰۰۴۱a.e(objB)) {
                    l();
                    y(j3, jVar);
                } else {
                    j jVar3 = (j) AbstractC۰۰۴۱a.c(objB);
                    long j4 = jVar3.f۶۳۶j;
                    if (j4 > j3) {
                        long j5 = j4 * ((long) d.f۱۲۲۳۰b);
                        if (f۱۲۲۱۹l.compareAndSet(this, andIncrement + 1, j5)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۲۰m;
                            if ((atomicLongFieldUpdater.addAndGet(this, j5 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        }
                    } else {
                        jVar2 = jVar3;
                    }
                    if (jVar2 == null) {
                        continue;
                    } else {
                        jVar = jVar2;
                    }
                }
                u(this);
                if (jVar2 == null) {
                    continue;
                } else {
                    jVar = jVar2;
                }
            }
            int i3 = (int) (andIncrement % ((long) d.f۱۲۲۳۰b));
            Object objK = jVar.k(i3);
            boolean z3 = objK instanceof w0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f۱۲۲۱۸k;
            if (!z3 || andIncrement < atomicLongFieldUpdater2.get(this) || !jVar.j(objK, i3, d.f۱۲۲۳۵g)) {
                while (true) {
                    Object objK2 = jVar.k(i3);
                    if (objK2 instanceof w0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (jVar.j(objK2, i3, new r((w0) objK2))) {
                                u(this);
                                return;
                            }
                        } else if (jVar.j(objK2, i3, d.f۱۲۲۳۵g)) {
                            if (!C(objK2)) {
                                jVar.n(i3, d.f۱۲۲۳۸j);
                                jVar.h();
                                break;
                            } else {
                                jVar.n(i3, d.f۱۲۲۳۲d);
                                u(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == d.f۱۲۲۳۸j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (jVar.j(objK2, i3, d.f۱۲۲۳۳e)) {
                                u(this);
                                return;
                            }
                        } else if (objK2 == d.f۱۲۲۳۲d || objK2 == d.f۱۲۲۳۶h || objK2 == d.f۱۲۲۳۷i || objK2 == d.f۱۲۲۳۹k || objK2 == d.f۱۲۲۴۰l) {
                            u(this);
                            return;
                        } else if (objK2 != d.f۱۲۲۳۴f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                u(this);
            } else if (C(objK)) {
                jVar.n(i3, d.f۱۲۲۳۲d);
                u(this);
                return;
            } else {
                jVar.n(i3, d.f۱۲۲۳۸j);
                jVar.h();
                u(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e2 A[Catch: all -> 0x008e, TryCatch #1 {all -> 0x008e, blocks: (B:26:0x0075, B:30:0x0082, B:32:0x008a, B:35:0x0091, B:36:0x0097, B:38:0x00a2, B:39:0x00af, B:41:0x00c3, B:45:0x00cd, B:47:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00ee, B:54:0x00f4, B:56:0x00f8, B:58:0x00fd, B:60:0x0106, B:61:0x010a, B:62:0x0113, B:63:0x0114, B:65:0x011b), top: B:81:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e6 A[Catch: all -> 0x008e, TryCatch #1 {all -> 0x008e, blocks: (B:26:0x0075, B:30:0x0082, B:32:0x008a, B:35:0x0091, B:36:0x0097, B:38:0x00a2, B:39:0x00af, B:41:0x00c3, B:45:0x00cd, B:47:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00ee, B:54:0x00f4, B:56:0x00f8, B:58:0x00fd, B:60:0x0106, B:61:0x010a, B:62:0x0113, B:63:0x0114, B:65:0x011b), top: B:81:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee A[Catch: all -> 0x008e, TryCatch #1 {all -> 0x008e, blocks: (B:26:0x0075, B:30:0x0082, B:32:0x008a, B:35:0x0091, B:36:0x0097, B:38:0x00a2, B:39:0x00af, B:41:0x00c3, B:45:0x00cd, B:47:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00ee, B:54:0x00f4, B:56:0x00f8, B:58:0x00fd, B:60:0x0106, B:61:0x010a, B:62:0x0113, B:63:0x0114, B:65:0x011b), top: B:81:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f8 A[Catch: all -> 0x008e, TryCatch #1 {all -> 0x008e, blocks: (B:26:0x0075, B:30:0x0082, B:32:0x008a, B:35:0x0091, B:36:0x0097, B:38:0x00a2, B:39:0x00af, B:41:0x00c3, B:45:0x00cd, B:47:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00ee, B:54:0x00f4, B:56:0x00f8, B:58:0x00fd, B:60:0x0106, B:61:0x010a, B:62:0x0113, B:63:0x0114, B:65:0x011b), top: B:81:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd A[Catch: all -> 0x008e, TryCatch #1 {all -> 0x008e, blocks: (B:26:0x0075, B:30:0x0082, B:32:0x008a, B:35:0x0091, B:36:0x0097, B:38:0x00a2, B:39:0x00af, B:41:0x00c3, B:45:0x00cd, B:47:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00ee, B:54:0x00f4, B:56:0x00f8, B:58:0x00fd, B:60:0x0106, B:61:0x010a, B:62:0x0113, B:63:0x0114, B:65:0x011b), top: B:81:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0105  */
    /* JADX WARN: Code duplicated, block: B:61:0x010a A[Catch: all -> 0x008e, TryCatch #1 {all -> 0x008e, blocks: (B:26:0x0075, B:30:0x0082, B:32:0x008a, B:35:0x0091, B:36:0x0097, B:38:0x00a2, B:39:0x00af, B:41:0x00c3, B:45:0x00cd, B:47:0x00de, B:48:0x00e2, B:50:0x00e6, B:52:0x00ee, B:54:0x00f4, B:56:0x00f8, B:58:0x00fd, B:60:0x0106, B:61:0x010a, B:62:0x0113, B:63:0x0114, B:65:0x011b), top: B:81:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [w2.g] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, y2.b] */
    @Override // p۰۸۶y2.p
    public final Object o(c2.d dVar) throws Throwable {
        j jVar;
        ?? r10;
        C۰۸۶۵g r11;
        q qVar;
        i iVar;
        c cVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۲۲۲o;
        j jVar2 = (j) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۱۷j;
            if (v(atomicLongFieldUpdater.get(this), true)) {
                Throwable thR = r();
                int i3 = w.f۶۳۷a;
                throw thR;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f۱۲۲۱۸k;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j3 = d.f۱۲۲۳۰b;
            long j4 = andIncrement / j3;
            int i4 = (int) (andIncrement % j3);
            if (jVar2.f۶۳۶j != j4) {
                j jVarP = p(j4, jVar2);
                if (jVarP == null) {
                    continue;
                } else {
                    jVar = jVarP;
                }
            } else {
                jVar = jVar2;
            }
            Object objD = D(jVar, i4, andIncrement, null);
            x xVar = d.f۱۲۲۴۱m;
            if (objD == xVar) {
                throw new IllegalStateException("unexpected".toString());
            }
            x xVar2 = d.f۱۲۲۴۳o;
            if (objD == xVar2) {
                if (andIncrement < t()) {
                    jVar.a();
                }
                jVar2 = jVar;
            } else {
                if (objD != d.f۱۲۲۴۲n) {
                    jVar.a();
                    return objD;
                }
                C۰۸۶۵g r5 = AbstractC۰۸۸۳z.l(X.k.C(dVar));
                x xVar3 = xVar;
                try {
                    Object objD2 = D(jVar, i4, andIncrement, r5);
                    try {
                        if (objD2 != xVar3) {
                            r11 = r5;
                            c cVar2 = this.f۱۲۲۲۷i;
                            i iVar2 = r11.f۱۱۷۲۸l;
                            if (objD2 == xVar2) {
                                if (andIncrement < t()) {
                                    jVar.a();
                                }
                                j jVar3 = (j) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (v(atomicLongFieldUpdater.get(this), true)) {
                                        r11.resumeWith(d.s(r()));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                                    long j5 = d.f۱۲۲۳۰b;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                    long j6 = andIncrement2 / j5;
                                    int i5 = (int) (andIncrement2 % j5);
                                    if (jVar3.f۶۳۶j == j6) {
                                        iVar = iVar2;
                                        cVar = cVar2;
                                        objD2 = D(jVar3, i5, andIncrement2, r11);
                                        if (objD2 == d.f۱۲۲۴۱m) {
                                            r11.b(jVar3, i5);
                                            break;
                                        }
                                        if (objD2 == d.f۱۲۲۴۳o) {
                                            if (andIncrement2 < t()) {
                                                jVar3.a();
                                            }
                                            iVar2 = iVar;
                                            cVar2 = cVar;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                        } else {
                                            if (objD2 != d.f۱۲۲۴۲n) {
                                                throw new IllegalStateException("unexpected".toString());
                                            }
                                            jVar3.a();
                                            if (cVar != null) {
                                                qVar = new q(cVar, objD2, iVar, 0);
                                            } else {
                                                qVar = null;
                                            }
                                        }
                                    } else {
                                        j jVarP2 = p(j6, jVar3);
                                        if (jVarP2 == null) {
                                            continue;
                                        } else {
                                            jVar3 = jVarP2;
                                            iVar = iVar2;
                                            cVar = cVar2;
                                            objD2 = D(jVar3, i5, andIncrement2, r11);
                                            if (objD2 == d.f۱۲۲۴۱m) {
                                                r11.b(jVar3, i5);
                                                break;
                                            }
                                            if (objD2 == d.f۱۲۲۴۳o) {
                                                if (andIncrement2 < t()) {
                                                    jVar3.a();
                                                }
                                                iVar2 = iVar;
                                                cVar2 = cVar;
                                            } else {
                                                if (objD2 != d.f۱۲۲۴۲n) {
                                                    throw new IllegalStateException("unexpected".toString());
                                                }
                                                jVar3.a();
                                                if (cVar != null) {
                                                    qVar = new q(cVar, objD2, iVar, 0);
                                                } else {
                                                    qVar = null;
                                                }
                                            }
                                        }
                                        atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                    }
                                }
                            } else {
                                jVar.a();
                                qVar = cVar2 != null ? new q(cVar2, objD2, iVar2, 0) : null;
                            }
                            r11.B(objD2, qVar);
                            break;
                        }
                        r11 = r5;
                        r11.b(jVar, i4);
                        Object objS = r11.s();
                        a aVar = a.f۸۰۵۰h;
                        return objS;
                    } catch (Throwable th) {
                        th = th;
                        r10 = xVar3;
                        r10.A();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r10 = r5;
                }
            }
        }
    }

    public final j p(long j3, j jVar) {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        j jVar2 = d.f۱۲۲۲۹a;
        c cVar = c.f۱۲۲۲۸p;
        loop0: while (true) {
            objB = AbstractC۰۰۴۱a.b(jVar, j3, cVar);
            if (!AbstractC۰۰۴۱a.e(objB)) {
                v vVarC = AbstractC۰۰۴۱a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۲۲۲o;
                    v vVar = (v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f۶۳۶j >= vVarC.f۶۳۶j) {
                        break loop0;
                    }
                    if (!vVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarC)) {
                            if (!vVar.e()) {
                                break loop0;
                            }
                            vVar.d();
                            break loop0;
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
        if (AbstractC۰۰۴۱a.e(objB)) {
            l();
            if (jVar.f۶۳۶j * ((long) d.f۱۲۲۳۰b) >= t()) {
                return null;
            }
        } else {
            jVar = (j) AbstractC۰۰۴۱a.c(objB);
            boolean zX = x();
            long j5 = jVar.f۶۳۶j;
            if (!zX && j3 <= f۱۲۲۱۹l.get(this) / ((long) d.f۱۲۲۳۰b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f۱۲۲۲۳p;
                    v vVar2 = (v) atomicReferenceFieldUpdater2.get(this);
                    if (vVar2.f۶۳۶j >= j5 || !jVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, vVar2, jVar)) {
                            if (!vVar2.e()) {
                                break loop3;
                            }
                            vVar2.d();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == vVar2);
                    if (jVar.e()) {
                        jVar.d();
                    }
                }
            }
            if (j5 <= j3) {
                return jVar;
            }
            long j6 = ((long) d.f۱۲۲۳۰b) * j5;
            do {
                atomicLongFieldUpdater = f۱۲۲۱۸k;
                j4 = atomicLongFieldUpdater.get(this);
                if (j4 >= j6) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j4, j6));
            if (j5 * ((long) d.f۱۲۲۳۰b) >= t()) {
                return null;
            }
        }
        jVar.a();
        return null;
    }

    public final Throwable q() {
        return (Throwable) f۱۲۲۲۴q.get(this);
    }

    public final Throwable r() {
        Throwable thQ = q();
        return thQ == null ? new k("Channel was closed") : thQ;
    }

    public final Throwable s() {
        Throwable thQ = q();
        return thQ == null ? new l("Channel was closed") : thQ;
    }

    public final long t() {
        return f۱۲۲۱۷j.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x006d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0086  */
    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0112  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:52:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0121  */
    /* JADX WARN: Code duplicated, block: B:54:0x0123  */
    /* JADX WARN: Code duplicated, block: B:56:0x012b  */
    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:65:0x0149  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:69:0x0155  */
    /* JADX WARN: Code duplicated, block: B:71:0x015d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    /* JADX WARN: Code duplicated, block: B:75:0x0180  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01af  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d0 A[LOOP:2: B:27:0x00b7->B:88:0x01d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:92:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x019f A[EDGE_INSN: B:99:0x019f->B:79:0x019f BREAK  A[LOOP:2: B:27:0x00b7->B:88:0x01d0], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x00f6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0163, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0180, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        int i3;
        ArrayList arrayList;
        Iterator it;
        Object next;
        j jVar;
        long j3;
        long jT;
        int i4;
        int i5;
        long j4;
        Object objK;
        Object obj;
        boolean zA;
        boolean zEquals;
        boolean zA2;
        boolean zA3;
        boolean zA4;
        boolean zA5;
        boolean zA6;
        String string;
        String str;
        long j5;
        Object next2;
        long j6;
        String str2;
        StringBuilder sb = new StringBuilder();
        int i6 = (int) (f۱۲۲۱۷j.get(this) >> 60);
        if (i6 != 2) {
            str2 = i6 == 3 ? "cancelled," : "closed,";
            sb.append("capacity=" + this.f۱۲۲۲۶h + ',');
            sb.append("data=[");
            i3 = 0;
            List listS = o.S(f۱۲۲۲۲o.get(this), f۱۲۲۲۱n.get(this), f۱۲۲۲۳p.get(this));
            arrayList = new ArrayList();
            for (Object obj2 : listS) {
                if (((j) obj2) != d.f۱۲۲۲۹a) {
                    arrayList.add(obj2);
                }
            }
            it = arrayList.iterator();
            if (it.hasNext()) {
                throw new NoSuchElementException();
            }
            next = it.next();
            if (it.hasNext()) {
                j5 = ((j) next).f۶۳۶j;
                do {
                    next2 = it.next();
                    j6 = ((j) next2).f۶۳۶j;
                    if (j5 > j6) {
                        next = next2;
                        j5 = j6;
                    }
                } while (it.hasNext());
            }
            jVar = (j) next;
            j3 = f۱۲۲۱۸k.get(this);
            jT = t();
            loop2: while (true) {
                i4 = d.f۱۲۲۳۰b;
                for (i5 = i3; i5 < i4; i5++) {
                    j4 = (jVar.f۶۳۶j * ((long) d.f۱۲۲۳۰b)) + ((long) i5);
                    if (j4 < jT && j4 >= j3) {
                        break loop2;
                    }
                    objK = jVar.k(i5);
                    obj = jVar.f۱۲۲۵۴m.get(i5 * 2);
                    if (objK instanceof InterfaceC۰۸۶۴f) {
                        if (j4 >= j3 && j4 >= jT) {
                            string = "receive";
                        } else if (j4 < jT || j4 < j3) {
                            string = "cont";
                        } else {
                            string = "send";
                        }
                    } else if (objK instanceof r) {
                        string = "EB(" + objK + ')';
                    } else {
                        if (j.a(objK, d.f۱۲۲۳۴f)) {
                            zA = true;
                        } else {
                            zA = j.a(objK, d.f۱۲۲۳۵g);
                        }
                        if (zA) {
                            string = "resuming_sender";
                        } else {
                            if (objK == null) {
                                zEquals = true;
                            } else {
                                zEquals = objK.equals(d.f۱۲۲۳۳e);
                            }
                            if (zEquals) {
                                zA2 = true;
                            } else {
                                zA2 = j.a(objK, d.f۱۲۲۳۷i);
                            }
                            if (zA2) {
                                zA3 = true;
                            } else {
                                zA3 = j.a(objK, d.f۱۲۲۳۶h);
                            }
                            if (zA3) {
                                zA4 = true;
                            } else {
                                zA4 = j.a(objK, d.f۱۲۲۳۹k);
                            }
                            if (zA4) {
                                zA5 = true;
                            } else {
                                zA5 = j.a(objK, d.f۱۲۲۳۸j);
                            }
                            if (zA5) {
                                zA6 = true;
                            } else {
                                zA6 = j.a(objK, d.f۱۲۲۴۰l);
                            }
                            if (!zA6) {
                                string = objK.toString();
                            }
                        }
                    }
                    if (obj != null) {
                        str = "(" + string + ',' + obj + "),";
                    } else {
                        str = string + ',';
                    }
                    sb.append(str);
                }
                jVar = (j) jVar.b();
                if (jVar == null) {
                    break;
                }
                i3 = 0;
            }
            if (sb.length() != 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (sb.charAt(g.C(sb)) == ',') {
                j.e(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
            }
            sb.append("]");
            return sb.toString();
        }
        sb.append(str2);
        sb.append("capacity=" + this.f۱۲۲۲۶h + ',');
        sb.append("data=[");
        i3 = 0;
        List listS2 = o.S(f۱۲۲۲۲o.get(this), f۱۲۲۲۱n.get(this), f۱۲۲۲۳p.get(this));
        arrayList = new ArrayList();
        while (r2.hasNext()) {
            if (((j) obj2) != d.f۱۲۲۲۹a) {
                arrayList.add(obj2);
            }
        }
        it = arrayList.iterator();
        if (it.hasNext()) {
            throw new NoSuchElementException();
        }
        next = it.next();
        if (it.hasNext()) {
            j5 = ((j) next).f۶۳۶j;
            do {
                next2 = it.next();
                j6 = ((j) next2).f۶۳۶j;
                if (j5 > j6) {
                    next = next2;
                    j5 = j6;
                }
            } while (it.hasNext());
        }
        jVar = (j) next;
        j3 = f۱۲۲۱۸k.get(this);
        jT = t();
        loop2: while (true) {
            i4 = d.f۱۲۲۳۰b;
            while (i5 < i4) {
                j4 = (jVar.f۶۳۶j * ((long) d.f۱۲۲۳۰b)) + ((long) i5);
                if (j4 < jT) {
                }
                objK = jVar.k(i5);
                obj = jVar.f۱۲۲۵۴m.get(i5 * 2);
                if (objK instanceof InterfaceC۰۸۶۴f) {
                    if (j4 >= j3) {
                        if (j4 < jT) {
                            string = "cont";
                        } else {
                            string = "cont";
                        }
                    } else if (j4 < jT) {
                        string = "cont";
                    } else {
                        string = "cont";
                    }
                } else if (objK instanceof r) {
                    string = "EB(" + objK + ')';
                } else {
                    if (j.a(objK, d.f۱۲۲۳۴f)) {
                        zA = true;
                    } else {
                        zA = j.a(objK, d.f۱۲۲۳۵g);
                    }
                    if (zA) {
                        string = "resuming_sender";
                    } else {
                        if (objK == null) {
                            zEquals = true;
                        } else {
                            zEquals = objK.equals(d.f۱۲۲۳۳e);
                        }
                        if (zEquals) {
                            zA2 = true;
                        } else {
                            zA2 = j.a(objK, d.f۱۲۲۳۷i);
                        }
                        if (zA2) {
                            zA3 = true;
                        } else {
                            zA3 = j.a(objK, d.f۱۲۲۳۶h);
                        }
                        if (zA3) {
                            zA4 = true;
                        } else {
                            zA4 = j.a(objK, d.f۱۲۲۳۹k);
                        }
                        if (zA4) {
                            zA5 = true;
                        } else {
                            zA5 = j.a(objK, d.f۱۲۲۳۸j);
                        }
                        if (zA5) {
                            zA6 = true;
                        } else {
                            zA6 = j.a(objK, d.f۱۲۲۴۰l);
                        }
                        if (!zA6) {
                            string = objK.toString();
                        }
                    }
                }
                if (obj != null) {
                    str = "(" + string + ',' + obj + "),";
                } else {
                    str = string + ',';
                }
                sb.append(str);
            }
            jVar = (j) jVar.b();
            if (jVar == null) {
                break;
                break;
            }
            i3 = 0;
        }
        if (sb.length() != 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(g.C(sb)) == ',') {
            j.e(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean v(long j3, boolean z3) throws IllegalAccessException, InvocationTargetException {
        int i3 = (int) (j3 >> 60);
        if (i3 == 0 || i3 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f۱۲۲۱۸k;
        if (i3 == 2) {
            k(j3 & 1152921504606846975L);
            if (z3) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۲۲۲o;
                    j jVarP = (j) atomicReferenceFieldUpdater.get(this);
                    long j4 = atomicLongFieldUpdater.get(this);
                    if (t() <= j4) {
                        break;
                    }
                    long j5 = d.f۱۲۲۳۰b;
                    long j6 = j4 / j5;
                    if (jVarP.f۶۳۶j != j6 && (jVarP = p(j6, jVarP)) == null) {
                        if (((j) atomicReferenceFieldUpdater.get(this)).f۶۳۶j < j6) {
                            break;
                        }
                    } else {
                        jVarP.a();
                        int i4 = (int) (j4 % j5);
                        while (true) {
                            Object objK = jVarP.k(i4);
                            if (objK != null && objK != d.f۱۲۲۳۳e) {
                                if (objK != d.f۱۲۲۳۲d) {
                                    if (objK != d.f۱۲۲۳۸j && objK != d.f۱۲۲۴۰l && objK != d.f۱۲۲۳۷i && objK != d.f۱۲۲۳۶h) {
                                        if (objK != d.f۱۲۲۳۵g) {
                                            if (objK == d.f۱۲۲۳۴f || j4 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (jVarP.j(objK, i4, d.f۱۲۲۳۶h)) {
                                n();
                                break;
                            }
                        }
                        f۱۲۲۱۸k.compareAndSet(this, j4, j4 + 1);
                    }
                }
            }
        } else {
            if (i3 != 3) {
                throw new IllegalStateException(k.d(i3, "unexpected close status: ").toString());
            }
            j jVarK = k(j3 & 1152921504606846975L);
            B1.c cVarA = null;
            Object objF = null;
            loop0: do {
                for (int i5 = d.f۱۲۲۳۰b - 1; -1 < i5; i5--) {
                    long j7 = (jVarK.f۶۳۶j * ((long) d.f۱۲۲۳۰b)) + ((long) i5);
                    while (true) {
                        Object objK2 = jVarK.k(i5);
                        if (objK2 == d.f۱۲۲۳۷i) {
                            break loop0;
                        }
                        x xVar = d.f۱۲۲۳۲d;
                        AtomicReferenceArray atomicReferenceArray = jVarK.f۱۲۲۵۴m;
                        c cVar = this.f۱۲۲۲۷i;
                        if (objK2 == xVar) {
                            if (j7 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (jVarK.j(objK2, i5, d.f۱۲۲۴۰l)) {
                                if (cVar != null) {
                                    cVarA = AbstractC۰۰۴۱a.a(cVar, atomicReferenceArray.get(i5 * 2), cVarA);
                                }
                                jVarK.m(i5, null);
                                jVarK.h();
                            }
                        } else if (objK2 == d.f۱۲۲۳۳e || objK2 == null) {
                            if (jVarK.j(objK2, i5, d.f۱۲۲۴۰l)) {
                                jVarK.h();
                            }
                        } else if ((objK2 instanceof w0) || (objK2 instanceof r)) {
                            if (j7 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            w0 w0Var = objK2 instanceof r ? ((r) objK2).f۱۲۲۵۷a : (w0) objK2;
                            if (jVarK.j(objK2, i5, d.f۱۲۲۴۰l)) {
                                if (cVar != null) {
                                    cVarA = AbstractC۰۰۴۱a.a(cVar, atomicReferenceArray.get(i5 * 2), cVarA);
                                }
                                objF = AbstractC۰۰۴۱a.f(objF, w0Var);
                                jVarK.m(i5, null);
                                jVarK.h();
                            }
                        } else {
                            x xVar2 = d.f۱۲۲۳۵g;
                            if (objK2 == xVar2 || objK2 == d.f۱۲۲۳۴f) {
                                break loop0;
                            }
                            if (objK2 != xVar2) {
                            }
                        }
                    }
                }
                jVarK = (j) ((AbstractC۰۰۴۴d) AbstractC۰۰۴۴d.f۵۹۷i.get(jVarK));
            } while (jVarK != null);
            if (objF != null) {
                if (objF instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objF;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        A((w0) arrayList.get(size), false);
                    }
                } else {
                    A((w0) objF, false);
                }
            }
            if (cVarA != null) {
                throw cVarA;
            }
        }
        return true;
    }

    public boolean w() {
        return false;
    }

    public final boolean x() {
        long j3 = f۱۲۲۱۹l.get(this);
        return j3 == 0 || j3 == Long.MAX_VALUE;
    }

    public final void y(long j3, j jVar) {
        j jVar2;
        j jVar3;
        while (jVar.f۶۳۶j < j3 && (jVar3 = (j) jVar.b()) != null) {
            jVar = jVar3;
        }
        while (true) {
            if (!jVar.c() || (jVar2 = (j) jVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۲۲۲۳p;
                    v vVar = (v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f۶۳۶j >= jVar.f۶۳۶j) {
                        return;
                    }
                    if (!jVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, jVar)) {
                            if (vVar.e()) {
                                vVar.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == vVar);
                    if (jVar.e()) {
                        jVar.d();
                    }
                }
            } else {
                jVar = jVar2;
            }
        }
    }

    public final Object z(c2.d dVar, Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thS;
        C۰۸۶۵g r3 = new C۰۸۶۵g(1, X.k.C(dVar));
        r3.t();
        c cVar = this.f۱۲۲۲۷i;
        if (cVar == null || (thS = AbstractC۰۰۴۱a.a(cVar, obj, null)) == null) {
            thS = s();
        } else {
            X.d.k(thS, s());
        }
        r3.resumeWith(d.s(thS));
        Object objS = r3.s();
        return objS == a.f۸۰۵۰h ? objS : n.f۶۷۷۲a;
    }
}
