package p۰۷۸w2;

import B1.c;
import B2.l;
import B2.r;
import B2.x;
import X.d;
import X.k;
import Y1.n;
import c2.g;
import c2.h;
import c2.i;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۱۱d2.a;
import p۰۴۱l2.e;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public class g0 implements X, InterfaceC۰۸۷۰l, m0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۱۷۲۹h = AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "_state");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۱۱۷۳۰i = AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public g0(boolean z3) {
        this._state = z3 ? AbstractC۰۸۸۳z.f۱۱۷۷۶j : AbstractC۰۸۸۳z.f۱۱۷۷۵i;
    }

    public static C۰۸۶۹k X(l lVar) {
        while (lVar.m()) {
            l lVarH = lVar.h();
            if (lVarH == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f۶۱۷i;
                Object obj = atomicReferenceFieldUpdater.get(lVar);
                while (true) {
                    lVar = (l) obj;
                    if (!lVar.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVar);
                }
            } else {
                lVar = lVarH;
            }
        }
        while (true) {
            lVar = lVar.l();
            if (!lVar.m()) {
                if (lVar instanceof C۰۸۶۹k) {
                    return (C۰۸۶۹k) lVar;
                }
                if (lVar instanceof i0) {
                    return null;
                }
            }
        }
    }

    public static String d0(Object obj) {
        if (!(obj instanceof e0)) {
            if (obj instanceof U) {
                return ((U) obj).a() ? "Active" : "New";
            }
            return obj instanceof C۰۸۷۴p ? "Cancelled" : "Completed";
        }
        e0 e0Var = (e0) obj;
        if (e0Var.e()) {
            return "Cancelling";
        }
        return e0Var.f() ? "Completing" : "Active";
    }

    @Override // c2.i
    public final i A(h hVar) {
        return k.F(this, hVar);
    }

    @Override // p۰۷۸w2.X
    public final InterfaceC۰۸۶۸j B(g0 g0Var) {
        return (InterfaceC۰۸۶۸j) AbstractC۰۸۸۳z.n(this, true, new C۰۸۶۹k(g0Var), 2);
    }

    public final void D(U u3, Object obj) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۳۰i;
        InterfaceC۰۸۶۸j r3 = (InterfaceC۰۸۶۸j) atomicReferenceFieldUpdater.get(this);
        if (r3 != null) {
            r3.b();
            atomicReferenceFieldUpdater.set(this, k0.f۱۱۷۳۶h);
        }
        c cVar = null;
        C۰۸۷۴p r9 = obj instanceof C۰۸۷۴p ? (C۰۸۷۴p) obj : null;
        Throwable th = r9 != null ? r9.f۱۱۷۴۳a : null;
        if (u3 instanceof b0) {
            try {
                ((b0) u3).o(th);
                return;
            } catch (Throwable th2) {
                P(new c("Exception in completion handler " + u3 + " for " + this, th2));
                return;
            }
        }
        i0 i0VarD = u3.d();
        if (i0VarD != null) {
            Object objK = i0VarD.k();
            j.d(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (l lVarL = (l) objK; !lVarL.equals(i0VarD); lVarL = lVarL.l()) {
                if (lVarL instanceof b0) {
                    b0 b0Var = (b0) lVarL;
                    try {
                        b0Var.o(th);
                    } catch (Throwable th3) {
                        if (cVar != null) {
                            d.k(cVar, th3);
                        } else {
                            cVar = new c("Exception in completion handler " + b0Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (cVar != null) {
                P(cVar);
            }
        }
    }

    public final Throwable E(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        g0 g0Var = (g0) ((m0) obj);
        Object objM = g0Var.M();
        if (objM instanceof e0) {
            thC = ((e0) objM).c();
        } else if (objM instanceof C۰۸۷۴p) {
            thC = ((C۰۸۷۴p) objM).f۱۱۷۴۳a;
        } else {
            if (objM instanceof U) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM).toString());
            }
            thC = null;
        }
        CancellationException y3 = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (y3 == null) {
            y3 = new Y("Parent job is ".concat(d0(objM)), thC, g0Var);
        }
        return y3;
    }

    public final Object F(e0 e0Var, Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thH;
        C۰۸۷۴p r3 = obj instanceof C۰۸۷۴p ? (C۰۸۷۴p) obj : null;
        Throwable th = r3 != null ? r3.f۱۱۷۴۳a : null;
        synchronized (e0Var) {
            e0Var.e();
            ArrayList<Throwable> arrayListG = e0Var.g(th);
            thH = H(e0Var, arrayListG);
            if (thH != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                for (Throwable th2 : arrayListG) {
                    if (th2 != thH && th2 != thH && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        d.k(thH, th2);
                    }
                }
            }
        }
        if (thH != null && thH != th) {
            obj = new C۰۸۷۴p(thH, false);
        }
        if (thH != null && (w(thH) || N(thH))) {
            j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C۰۸۷۴p.f۱۱۷۴۲b.compareAndSet((C۰۸۷۴p) obj, 0, 1);
        }
        Z(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۲۹h;
        Object v3 = obj instanceof U ? new V((U) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, e0Var, v3) && atomicReferenceFieldUpdater.get(this) == e0Var) {
        }
        D(e0Var, obj);
        return obj;
    }

    @Override // c2.i
    public final Object G(Object obj, e eVar) {
        return eVar.invoke(obj, this);
    }

    public final Throwable H(e0 e0Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (e0Var.e()) {
                return new Y(x(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof q0) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof q0)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean I() {
        return true;
    }

    public boolean J() {
        return this instanceof C۰۸۷۲n;
    }

    public final i0 K(U u3) {
        i0 i0VarD = u3.d();
        if (i0VarD != null) {
            return i0VarD;
        }
        if (u3 instanceof J) {
            return new i0();
        }
        if (u3 instanceof b0) {
            b0((b0) u3);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + u3).toString());
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:97:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00c7 A[SYNTHETIC] */
    @Override // p۰۷۸w2.X
    public final H L(boolean z3, boolean z4, p۰۴۱l2.c cVar) {
        b0 i3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thC;
        if (z3) {
            i3 = cVar instanceof Z ? (Z) cVar : null;
            if (i3 == null) {
                i3 = new W(cVar);
            }
        } else {
            i3 = cVar instanceof b0 ? (b0) cVar : null;
            if (i3 == null) {
                i3 = new I(1, cVar);
            }
        }
        i3.f۱۱۷۰۵k = this;
        while (true) {
            Object objM = M();
            if (objM instanceof J) {
                J j3 = (J) objM;
                if (j3.f۱۱۶۸۱h) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f۱۱۷۲۹h;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, objM, i3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != objM) {
                        }
                    }
                    return i3;
                }
                i0 i0Var = new i0();
                U t3 = j3.f۱۱۶۸۱h ? i0Var : new T(i0Var);
                do {
                    atomicReferenceFieldUpdater = f۱۱۷۲۹h;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, j3, t3)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == j3);
            } else {
                if (!(objM instanceof U)) {
                    if (z4) {
                        C۰۸۷۴p r3 = objM instanceof C۰۸۷۴p ? (C۰۸۷۴p) objM : null;
                        cVar.i(r3 != null ? r3.f۱۱۷۴۳a : null);
                    }
                    return k0.f۱۱۷۳۶h;
                }
                i0 i0VarD = ((U) objM).d();
                if (i0VarD == null) {
                    j.d(objM, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    b0((b0) objM);
                } else {
                    H h3 = k0.f۱۱۷۳۶h;
                    if (z3 && (objM instanceof e0)) {
                        synchronized (objM) {
                            try {
                                thC = ((e0) objM).c();
                                if (thC == null || ((cVar instanceof C۰۸۶۹k) && !((e0) objM).f())) {
                                    if (r((U) objM, i0VarD, i3)) {
                                        if (thC == null) {
                                            return i3;
                                        }
                                        h3 = i3;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thC != null) {
                            if (z4) {
                                cVar.i(thC);
                            }
                            return h3;
                        }
                        if (r((U) objM, i0VarD, i3)) {
                            return i3;
                        }
                    } else {
                        thC = null;
                        if (thC != null) {
                            if (z4) {
                                cVar.i(thC);
                            }
                            return h3;
                        }
                        if (r((U) objM, i0VarD, i3)) {
                            return i3;
                        }
                    }
                }
            }
        }
    }

    public final Object M() {
        while (true) {
            Object obj = f۱۱۷۲۹h.get(this);
            if (!(obj instanceof r)) {
                return obj;
            }
            ((r) obj).a(this);
        }
    }

    public boolean N(Throwable th) {
        return false;
    }

    @Override // c2.i
    public final g O(h hVar) {
        return k.y(this, hVar);
    }

    @Override // p۰۷۸w2.X
    public final H Q(p۰۴۱l2.c cVar) {
        return L(false, true, cVar);
    }

    public final void R(X x3) {
        k0 k0Var = k0.f۱۱۷۳۶h;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۳۰i;
        if (x3 == null) {
            atomicReferenceFieldUpdater.set(this, k0Var);
            return;
        }
        x3.m();
        InterfaceC۰۸۶۸j r4 = x3.B(this);
        atomicReferenceFieldUpdater.set(this, r4);
        if (S()) {
            r4.b();
            atomicReferenceFieldUpdater.set(this, k0Var);
        }
    }

    public final boolean S() {
        return !(M() instanceof U);
    }

    public boolean T() {
        return this instanceof C۰۸۶۱c;
    }

    public final boolean U(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objE0;
        do {
            objE0 = e0(M(), obj);
            if (objE0 == AbstractC۰۸۸۳z.f۱۱۷۷۰d) {
                return false;
            }
            if (objE0 == AbstractC۰۸۸۳z.f۱۱۷۷۱e) {
                return true;
            }
        } while (objE0 == AbstractC۰۸۸۳z.f۱۱۷۷۲f);
        s(objE0);
        return true;
    }

    public final Object V(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objE0;
        do {
            objE0 = e0(M(), obj);
            if (objE0 == AbstractC۰۸۸۳z.f۱۱۷۷۰d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C۰۸۷۴p r5 = obj instanceof C۰۸۷۴p ? (C۰۸۷۴p) obj : null;
                throw new IllegalStateException(str, r5 != null ? r5.f۱۱۷۴۳a : null);
            }
        } while (objE0 == AbstractC۰۸۸۳z.f۱۱۷۷۲f);
        return objE0;
    }

    public String W() {
        return getClass().getSimpleName();
    }

    public final void Y(i0 i0Var, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Object objK = i0Var.k();
        j.d(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        c cVar = null;
        for (l lVarL = (l) objK; !lVarL.equals(i0Var); lVarL = lVarL.l()) {
            if (lVarL instanceof Z) {
                b0 b0Var = (b0) lVarL;
                try {
                    b0Var.o(th);
                } catch (Throwable th2) {
                    if (cVar != null) {
                        d.k(cVar, th2);
                    } else {
                        cVar = new c("Exception in completion handler " + b0Var + " for " + this, th2);
                    }
                }
            }
        }
        if (cVar != null) {
            P(cVar);
        }
        w(th);
    }

    @Override // p۰۷۸w2.X
    public boolean a() {
        Object objM = M();
        return (objM instanceof U) && ((U) objM).a();
    }

    @Override // p۰۷۸w2.X
    public void b(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        if (cancellationException == null) {
            cancellationException = new Y(x(), null, this);
        }
        v(cancellationException);
    }

    public final void b0(b0 b0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        i0 i0Var = new i0();
        b0Var.getClass();
        l.f۶۱۷i.lazySet(i0Var, b0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = l.f۶۱۶h;
        atomicReferenceFieldUpdater2.lazySet(i0Var, b0Var);
        loop0: while (b0Var.k() == b0Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(b0Var, b0Var, i0Var)) {
                    i0Var.j(b0Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(b0Var) == b0Var);
        }
        l lVarL = b0Var.l();
        do {
            atomicReferenceFieldUpdater = f۱۱۷۲۹h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, b0Var, lVarL)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == b0Var);
    }

    public final int c0(Object obj) {
        boolean z3 = obj instanceof J;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۲۹h;
        if (z3) {
            if (((J) obj).f۱۱۶۸۱h) {
                return 0;
            }
            J j3 = AbstractC۰۸۸۳z.f۱۱۷۷۶j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, j3)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            a0();
            return 1;
        }
        if (!(obj instanceof T)) {
            return 0;
        }
        i0 i0Var = ((T) obj).f۱۱۶۹۶h;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, i0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        a0();
        return 1;
    }

    @Override // p۰۷۸w2.X
    public final Object e(c2.d dVar) {
        Object objM;
        n nVar;
        do {
            objM = M();
            boolean z3 = objM instanceof U;
            nVar = n.f۶۷۷۲a;
            if (!z3) {
                AbstractC۰۸۸۳z.g(dVar.getContext());
                return nVar;
            }
        } while (c0(objM) < 0);
        C۰۸۶۵g r3 = new C۰۸۶۵g(1, k.C(dVar));
        r3.t();
        r3.v(new C۰۸۶۳e(1, L(false, true, new I(3, r3))));
        Object objS = r3.s();
        a aVar = a.f۸۰۵۰h;
        if (objS != aVar) {
            objS = nVar;
        }
        return objS == aVar ? objS : nVar;
    }

    public final Object e0(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof U)) {
            return AbstractC۰۸۸۳z.f۱۱۷۷۰d;
        }
        if (((obj instanceof J) || (obj instanceof b0)) && !(obj instanceof C۰۸۶۹k) && !(obj2 instanceof C۰۸۷۴p)) {
            U u3 = (U) obj;
            Object v3 = obj2 instanceof U ? new V((U) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f۱۱۷۲۹h;
                if (atomicReferenceFieldUpdater.compareAndSet(this, u3, v3)) {
                    Z(obj2);
                    D(u3, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == u3);
            return AbstractC۰۸۸۳z.f۱۱۷۷۲f;
        }
        U u4 = (U) obj;
        i0 i0VarK = K(u4);
        if (i0VarK == null) {
            return AbstractC۰۸۸۳z.f۱۱۷۷۲f;
        }
        C۰۸۶۹k r3 = null;
        e0 e0Var = u4 instanceof e0 ? (e0) u4 : null;
        if (e0Var == null) {
            e0Var = new e0(i0VarK, null);
        }
        synchronized (e0Var) {
            if (e0Var.f()) {
                return AbstractC۰۸۸۳z.f۱۱۷۷۰d;
            }
            e0.f۱۱۷۱۶i.set(e0Var, 1);
            if (e0Var != u4) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f۱۱۷۲۹h;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, u4, e0Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != u4) {
                        return AbstractC۰۸۸۳z.f۱۱۷۷۲f;
                    }
                }
            }
            boolean zE = e0Var.e();
            C۰۸۷۴p r5 = obj2 instanceof C۰۸۷۴p ? (C۰۸۷۴p) obj2 : null;
            if (r5 != null) {
                e0Var.b(r5.f۱۱۷۴۳a);
            }
            Throwable thC = e0Var.c();
            if (!(!zE)) {
                thC = null;
            }
            if (thC != null) {
                Y(i0VarK, thC);
            }
            C۰۸۶۹k r4 = u4 instanceof C۰۸۶۹k ? (C۰۸۶۹k) u4 : null;
            if (r4 == null) {
                i0 i0VarD = u4.d();
                if (i0VarD != null) {
                    r3 = X(i0VarD);
                }
            } else {
                r3 = r4;
            }
            if (r3 != null) {
                while (AbstractC۰۸۸۳z.n(r3.f۱۱۷۳۵l, false, new d0(this, e0Var, r3, obj2), 1) == k0.f۱۱۷۳۶h) {
                    r3 = X(r3);
                    if (r3 == null) {
                    }
                }
                return AbstractC۰۸۸۳z.f۱۱۷۷۱e;
            }
            return F(e0Var, obj2);
        }
    }

    @Override // p۰۷۸w2.X
    public final CancellationException g() {
        CancellationException cancellationException;
        Object objM = M();
        if (!(objM instanceof e0)) {
            if (objM instanceof U) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objM instanceof C۰۸۷۴p)) {
                return new Y(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C۰۸۷۴p) objM).f۱۱۷۴۳a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new Y(x(), th, this) : cancellationException;
        }
        Throwable thC = ((e0) objM).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = x();
        }
        return new Y(strConcat, thC, this);
    }

    @Override // c2.g
    public final h getKey() {
        return C۰۸۷۹v.f۱۱۷۶۲i;
    }

    @Override // p۰۷۸w2.X
    public final X getParent() {
        InterfaceC۰۸۶۸j r3 = (InterfaceC۰۸۶۸j) f۱۱۷۳۰i.get(this);
        if (r3 != null) {
            return r3.getParent();
        }
        return null;
    }

    @Override // c2.i
    public final i k(i iVar) {
        return k.I(this, iVar);
    }

    @Override // p۰۷۸w2.X
    public final boolean m() {
        int iC0;
        do {
            iC0 = c0(M());
            if (iC0 == 0) {
                return false;
            }
        } while (iC0 != 1);
        return true;
    }

    public final boolean r(U u3, i0 i0Var, b0 b0Var) {
        char c3;
        f0 f0Var = new f0(b0Var, this, u3);
        do {
            l lVarH = i0Var.h();
            if (lVarH == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f۶۱۷i;
                Object obj = atomicReferenceFieldUpdater.get(i0Var);
                while (true) {
                    lVarH = (l) obj;
                    if (!lVarH.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVarH);
                }
            }
            l.f۶۱۷i.lazySet(b0Var, lVarH);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = l.f۶۱۶h;
            atomicReferenceFieldUpdater2.lazySet(b0Var, i0Var);
            f0Var.f۱۱۷۲۱c = i0Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(lVarH, i0Var, f0Var)) {
                    if (f0Var.a(lVarH) != null) {
                        c3 = 2;
                        break;
                    }
                    c3 = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(lVarH) != i0Var) {
                    c3 = 0;
                    break;
                }
            }
            if (c3 == 1) {
                return true;
            }
        } while (c3 != 2);
        return false;
    }

    public void t(Object obj) {
        s(obj);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(W() + '{' + d0(M()) + '}');
        sb.append('@');
        sb.append(AbstractC۰۸۸۳z.j(this));
        return sb.toString();
    }

    public final boolean u(Object obj) throws IllegalAccessException, InvocationTargetException {
        x xVar;
        Object objE0 = AbstractC۰۸۸۳z.f۱۱۷۷۰d;
        if (J()) {
            do {
                Object objM = M();
                if (!(objM instanceof U) || ((objM instanceof e0) && ((e0) objM).f())) {
                    objE0 = AbstractC۰۸۸۳z.f۱۱۷۷۰d;
                    break;
                }
                objE0 = e0(objM, new C۰۸۷۴p(E(obj), false));
            } while (objE0 == AbstractC۰۸۸۳z.f۱۱۷۷۲f);
            if (objE0 == AbstractC۰۸۸۳z.f۱۱۷۷۱e) {
                return true;
            }
        }
        if (objE0 == AbstractC۰۸۸۳z.f۱۱۷۷۰d) {
            Throwable thE = null;
            while (true) {
                Object objM2 = M();
                if (objM2 instanceof e0) {
                    synchronized (objM2) {
                        try {
                            e0 e0Var = (e0) objM2;
                            e0Var.getClass();
                            if (e0.f۱۱۷۱۸k.get(e0Var) == AbstractC۰۸۸۳z.f۱۱۷۷۴h) {
                                xVar = AbstractC۰۸۸۳z.f۱۱۷۷۳g;
                            } else {
                                boolean zE = ((e0) objM2).e();
                                if (thE == null) {
                                    thE = E(obj);
                                }
                                ((e0) objM2).b(thE);
                                Throwable thC = zE ^ true ? ((e0) objM2).c() : null;
                                if (thC != null) {
                                    Y(((e0) objM2).f۱۱۷۱۹h, thC);
                                }
                                xVar = AbstractC۰۸۸۳z.f۱۱۷۷۰d;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    objE0 = xVar;
                } else if (objM2 instanceof U) {
                    if (thE == null) {
                        thE = E(obj);
                    }
                    U u3 = (U) objM2;
                    if (u3.a()) {
                        i0 i0VarK = K(u3);
                        if (i0VarK == null) {
                            continue;
                        } else {
                            e0 e0Var2 = new e0(i0VarK, thE);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۱۱۷۲۹h;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, u3, e0Var2)) {
                                    Y(i0VarK, thE);
                                    xVar = AbstractC۰۸۸۳z.f۱۱۷۷۰d;
                                    objE0 = xVar;
                                } else if (atomicReferenceFieldUpdater.get(this) != u3) {
                                }
                            }
                        }
                    } else {
                        Object objE1 = e0(objM2, new C۰۸۷۴p(thE, false));
                        if (objE1 == AbstractC۰۸۸۳z.f۱۱۷۷۰d) {
                            throw new IllegalStateException(("Cannot happen in " + objM2).toString());
                        }
                        if (objE1 != AbstractC۰۸۸۳z.f۱۱۷۷۲f) {
                            objE0 = objE1;
                        }
                    }
                } else {
                    xVar = AbstractC۰۸۸۳z.f۱۱۷۷۳g;
                    objE0 = xVar;
                }
            }
        }
        if (objE0 != AbstractC۰۸۸۳z.f۱۱۷۷۰d && objE0 != AbstractC۰۸۸۳z.f۱۱۷۷۱e) {
            if (objE0 == AbstractC۰۸۸۳z.f۱۱۷۷۳g) {
                return false;
            }
            s(objE0);
        }
        return true;
    }

    public void v(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        u(cancellationException);
    }

    public final boolean w(Throwable th) {
        if (T()) {
            return true;
        }
        boolean z3 = th instanceof CancellationException;
        InterfaceC۰۸۶۸j r3 = (InterfaceC۰۸۶۸j) f۱۱۷۳۰i.get(this);
        if (r3 == null || r3 == k0.f۱۱۷۳۶h) {
            return z3;
        }
        return r3.c(th) || z3;
    }

    public String x() {
        return "Job was cancelled";
    }

    public boolean y(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return u(th) && I();
    }

    public void a0() {
    }

    public void P(c cVar) {
        throw cVar;
    }

    public void Z(Object obj) {
    }

    public void s(Object obj) {
    }
}
