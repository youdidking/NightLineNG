package p۰۷۸w2;

import B2.AbstractC۰۰۴۱a;
import B2.h;
import B2.v;
import B2.x;
import Y1.j;
import Y1.n;
import c2.i;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۱۱d2.a;
import p۰۱۵e2.d;
import p۰۴۱l2.c;

/* JADX INFO: renamed from: w2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C۰۸۶۵g extends E implements InterfaceC۰۸۶۴f, d, w0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۱۱۷۲۴m = AtomicIntegerFieldUpdater.newUpdater(C۰۸۶۵g.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۱۷۲۵n = AtomicReferenceFieldUpdater.newUpdater(C۰۸۶۵g.class, Object.class, "_state");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۱۷۲۶o = AtomicReferenceFieldUpdater.newUpdater(C۰۸۶۵g.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c2.d f۱۱۷۲۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f۱۱۷۲۸l;

    public C۰۸۶۵g(int i3, c2.d dVar) {
        super(i3);
        this.f۱۱۷۲۷k = dVar;
        this.f۱۱۷۲۸l = dVar.getContext();
        this._decisionAndIndex = 536870911;
        this._state = C۰۸۶۰b.f۱۱۷۰۴h;
    }

    public static Object D(l0 l0Var, Object obj, int i3, c cVar) {
        if ((obj instanceof C۰۸۷۴p) || !AbstractC۰۸۸۳z.q(i3)) {
            return obj;
        }
        if (cVar != null || (l0Var instanceof C۰۸۶۳e)) {
            return new C۰۸۷۳o(obj, l0Var instanceof C۰۸۶۳e ? (C۰۸۶۳e) l0Var : null, cVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void y(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void A() {
        c2.d dVar = this.f۱۱۷۲۷k;
        Throwable th = null;
        h hVar = dVar instanceof h ? (h) dVar : null;
        if (hVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.f۶۰۱o;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                x xVar = AbstractC۰۰۴۱a.f۵۹۱d;
                if (obj != xVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(hVar, xVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(hVar) == xVar);
            }
            if (th == null) {
                return;
            }
            m();
            q(th);
        }
    }

    public final void B(Object obj, c cVar) {
        C(this.f۱۱۶۷۵j, obj, cVar);
    }

    public final void C(int i3, Object obj, c cVar) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۲۵n;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof l0)) {
                if (obj2 instanceof C۰۸۶۶h) {
                    C۰۸۶۶h r3 = (C۰۸۶۶h) obj2;
                    r3.getClass();
                    if (C۰۸۶۶h.f۱۱۷۳۱c.compareAndSet(r3, 0, 1)) {
                        if (cVar != null) {
                            k(cVar, r3.f۱۱۷۴۳a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objD = D((l0) obj2, obj, i3, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    if (!x()) {
                        m();
                    }
                    o(i3);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final boolean a() {
        return f۱۱۷۲۵n.get(this) instanceof l0;
    }

    @Override // p۰۷۸w2.w0
    public final void b(v vVar, int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f۱۱۷۲۴m;
            i4 = atomicIntegerFieldUpdater.get(this);
            if ((i4 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, ((i4 >> 29) << 29) + i3));
        w(vVar);
    }

    @Override // p۰۷۸w2.E
    public final void c(Object obj, CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۲۵n;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof l0) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof C۰۸۷۴p) {
                return;
            }
            if (!(obj2 instanceof C۰۸۷۳o)) {
                C۰۸۷۳o r7 = new C۰۸۷۳o(obj2, (C۰۸۶۳e) null, (c) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, r7)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C۰۸۷۳o r3 = (C۰۸۷۳o) obj2;
            if (!(!(r3.f۱۱۷۴۱e != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            C۰۸۷۳o r4 = C۰۸۷۳o.a(r3, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, r4)) {
                    C۰۸۶۳e r9 = r3.f۱۱۷۳۸b;
                    if (r9 != null) {
                        j(r9, cancellationException);
                    }
                    c cVar = r3.f۱۱۷۳۹c;
                    if (cVar != null) {
                        k(cVar, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // p۰۷۸w2.E
    public final c2.d d() {
        return this.f۱۱۷۲۷k;
    }

    @Override // p۰۷۸w2.E
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // p۰۷۸w2.E
    public final Object f(Object obj) {
        return obj instanceof C۰۸۷۳o ? ((C۰۸۷۳o) obj).f۱۱۷۳۷a : obj;
    }

    @Override // p۰۱۵e2.d
    public final d getCallerFrame() {
        c2.d dVar = this.f۱۱۷۲۷k;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    @Override // c2.d
    public final i getContext() {
        return this.f۱۱۷۲۸l;
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final x h(Object obj, c cVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۲۵n;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj2 instanceof l0;
            x xVar = AbstractC۰۸۸۳z.f۱۱۷۶۷a;
            if (!z3) {
                boolean z4 = obj2 instanceof C۰۸۷۳o;
                return null;
            }
            Object objD = D((l0) obj2, obj, this.f۱۱۶۷۵j, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    if (x()) {
                        return xVar;
                    }
                    m();
                    return xVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // p۰۷۸w2.E
    public final Object i() {
        return f۱۱۷۲۵n.get(this);
    }

    public final void j(C۰۸۶۳e r3, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            r3.a(th);
        } catch (Throwable th2) {
            AbstractC۰۸۸۳z.m(this.f۱۱۷۲۸l, new B1.c("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(c cVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            cVar.i(th);
        } catch (Throwable th2) {
            AbstractC۰۸۸۳z.m(this.f۱۱۷۲۸l, new B1.c("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(v vVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        i iVar = this.f۱۱۷۲۸l;
        int i3 = f۱۱۷۲۴m.get(this) & 536870911;
        if (i3 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            vVar.g(i3, iVar);
        } catch (Throwable th2) {
            AbstractC۰۸۸۳z.m(iVar, new B1.c("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۲۶o;
        H h3 = (H) atomicReferenceFieldUpdater.get(this);
        if (h3 == null) {
            return;
        }
        h3.b();
        atomicReferenceFieldUpdater.set(this, k0.f۱۱۷۳۶h);
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final void n(AbstractC۰۸۷۸u r5) {
        n nVar = n.f۶۷۷۲a;
        c2.d dVar = this.f۱۱۷۲۷k;
        h hVar = dVar instanceof h ? (h) dVar : null;
        C((hVar != null ? hVar.f۶۰۲k : null) == r5 ? 4 : this.f۱۱۶۷۵j, nVar, null);
    }

    public final void o(int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f۱۱۷۲۴m;
            i4 = atomicIntegerFieldUpdater.get(this);
            int i5 = i4 >> 29;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                boolean z3 = i3 == 4;
                c2.d dVar = this.f۱۱۷۲۷k;
                if (z3 || !(dVar instanceof h) || AbstractC۰۸۸۳z.q(i3) != AbstractC۰۸۸۳z.q(this.f۱۱۶۷۵j)) {
                    AbstractC۰۸۸۳z.t(this, dVar, z3);
                    return;
                }
                AbstractC۰۸۷۸u r5 = ((h) dVar).f۶۰۲k;
                i context = ((h) dVar).f۶۰۳l.getContext();
                if (r5.T()) {
                    r5.R(context, this);
                    return;
                }
                P pA = p0.a();
                if (pA.Y()) {
                    pA.V(this);
                    return;
                }
                pA.X(true);
                try {
                    AbstractC۰۸۸۳z.t(this, dVar, true);
                    do {
                    } while (pA.a0());
                } catch (Throwable th) {
                    try {
                        g(th, null);
                    } finally {
                        pA.U(true);
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 1073741824 + (536870911 & i4)));
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final void p(Object obj) {
        o(this.f۱۱۶۷۵j);
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۶۴f
    public final boolean q(Throwable th) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۲۵n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof l0)) {
                return false;
            }
            C۰۸۶۶h r3 = new C۰۸۶۶h(this, th, (obj instanceof C۰۸۶۳e) || (obj instanceof v));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, r3)) {
                    l0 l0Var = (l0) obj;
                    if (l0Var instanceof C۰۸۶۳e) {
                        j((C۰۸۶۳e) obj, th);
                    } else if (l0Var instanceof v) {
                        l((v) obj, th);
                    }
                    if (!x()) {
                        m();
                    }
                    o(this.f۱۱۶۷۵j);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public Throwable r(g0 g0Var) {
        return g0Var.g();
    }

    @Override // c2.d
    public final void resumeWith(Object obj) {
        Throwable thA = j.a(obj);
        if (thA != null) {
            obj = new C۰۸۷۴p(thA, false);
        }
        C(this.f۱۱۶۷۵j, obj, null);
    }

    public final Object s() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        boolean zX = x();
        do {
            atomicIntegerFieldUpdater = f۱۱۷۲۴m;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                if (zX) {
                    A();
                }
                Object obj = f۱۱۷۲۵n.get(this);
                if (obj instanceof C۰۸۷۴p) {
                    throw ((C۰۸۷۴p) obj).f۱۱۷۴۳a;
                }
                if (AbstractC۰۸۸۳z.q(this.f۱۱۶۷۵j)) {
                    X x3 = (X) this.f۱۱۷۲۸l.O(C۰۸۷۹v.f۱۱۷۶۲i);
                    if (x3 != null && !x3.a()) {
                        CancellationException cancellationExceptionG = x3.g();
                        c(obj, cancellationExceptionG);
                        throw cancellationExceptionG;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 536870912 + (536870911 & i3)));
        if (((H) f۱۱۷۲۶o.get(this)) == null) {
            u();
        }
        if (zX) {
            A();
        }
        return a.f۸۰۵۰h;
    }

    public final void t() {
        H hU = u();
        if (hU != null && (!(f۱۱۷۲۵n.get(this) instanceof l0))) {
            hU.b();
            f۱۱۷۲۶o.set(this, k0.f۱۱۷۳۶h);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(z());
        sb.append('(');
        sb.append(AbstractC۰۸۸۳z.w(this.f۱۱۷۲۷k));
        sb.append("){");
        Object obj = f۱۱۷۲۵n.get(this);
        if (obj instanceof l0) {
            str = "Active";
        } else {
            str = obj instanceof C۰۸۶۶h ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC۰۸۸۳z.j(this));
        return sb.toString();
    }

    public final H u() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        X x3 = (X) this.f۱۱۷۲۸l.O(C۰۸۷۹v.f۱۱۷۶۲i);
        if (x3 == null) {
            return null;
        }
        H hN = AbstractC۰۸۸۳z.n(x3, true, new C۰۸۶۷i(this), 2);
        do {
            atomicReferenceFieldUpdater = f۱۱۷۲۶o;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, hN)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return hN;
    }

    public final void v(c cVar) {
        w(cVar instanceof C۰۸۶۳e ? (C۰۸۶۳e) cVar : new C۰۸۶۳e(2, cVar));
    }

    public final void w(Object obj) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۲۵n;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C۰۸۶۰b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            if (obj2 instanceof C۰۸۶۳e ? true : obj2 instanceof v) {
                y(obj, obj2);
                throw null;
            }
            if (obj2 instanceof C۰۸۷۴p) {
                C۰۸۷۴p r3 = (C۰۸۷۴p) obj2;
                r3.getClass();
                if (!C۰۸۷۴p.f۱۱۷۴۲b.compareAndSet(r3, 0, 1)) {
                    y(obj, obj2);
                    throw null;
                }
                if (obj2 instanceof C۰۸۶۶h) {
                    if (!(obj2 instanceof C۰۸۷۴p)) {
                        r3 = null;
                    }
                    Throwable th = r3 != null ? r3.f۱۱۷۴۳a : null;
                    if (obj instanceof C۰۸۶۳e) {
                        j((C۰۸۶۳e) obj, th);
                        return;
                    } else {
                        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        l((v) obj, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj2 instanceof C۰۸۷۳o)) {
                if (obj instanceof v) {
                    return;
                }
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C۰۸۷۳o r8 = new C۰۸۷۳o(obj2, (C۰۸۶۳e) obj, (c) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, r8)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C۰۸۷۳o r4 = (C۰۸۷۳o) obj2;
            if (r4.f۱۱۷۳۸b != null) {
                y(obj, obj2);
                throw null;
            }
            if (obj instanceof v) {
                return;
            }
            p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            C۰۸۶۳e r5 = (C۰۸۶۳e) obj;
            Throwable th2 = r4.f۱۱۷۴۱e;
            if (th2 != null) {
                j(r5, th2);
                return;
            }
            C۰۸۷۳o r6 = C۰۸۷۳o.a(r4, r5, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, r6)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                }
            }
            return;
        }
    }

    public final boolean x() {
        if (this.f۱۱۶۷۵j == 2) {
            c2.d dVar = this.f۱۱۷۲۷k;
            p۰۴۵m2.j.d(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (h.f۶۰۱o.get((h) dVar) != null) {
                return true;
            }
        }
        return false;
    }

    public String z() {
        return "CancellableContinuation";
    }
}
