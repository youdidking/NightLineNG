package p۰۷۸w2;

import B2.AbstractC۰۰۴۱a;
import B2.h;
import B2.x;
import G0.C۰۱۶۴d;
import X.k;
import Y1.n;
import Z1.l;
import c2.d;
import c2.f;
import c2.g;
import c2.i;
import c2.j;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p۰۱۱d2.a;
import p۰۴۱l2.e;
import p۰۴۵m2.u;

/* JADX INFO: renamed from: w2.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۸۸۳z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f۱۱۷۶۷a = new x("RESUME_TOKEN", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f۱۱۷۶۸b = new x("REMOVED_TASK", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f۱۱۷۶۹c = new x("CLOSED_EMPTY", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f۱۱۷۷۰d = new x("COMPLETING_ALREADY", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f۱۱۷۷۱e = new x("COMPLETING_WAITING_CHILDREN", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f۱۱۷۷۲f = new x("COMPLETING_RETRY", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f۱۱۷۷۳g = new x("TOO_LATE_TO_CANCEL", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f۱۱۷۷۴h = new x("SEALED", 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final J f۱۱۷۷۵i = new J(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final J f۱۱۷۷۶j = new J(true);

    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object A(long j3, e eVar, d dVar) throws Throwable {
        s0 s0Var;
        u uVar;
        if (dVar instanceof s0) {
            s0Var = (s0) dVar;
            int i3 = s0Var.f۱۱۷۵۵j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                s0Var.f۱۱۷۵۵j = i3 - Integer.MIN_VALUE;
            } else {
                s0Var = new s0(dVar);
            }
        } else {
            s0Var = new s0(dVar);
        }
        Object objV = s0Var.f۱۱۷۵۴i;
        a aVar = a.f۸۰۵۰h;
        int i4 = s0Var.f۱۱۷۵۵j;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uVar = s0Var.f۱۱۷۵۳h;
            try {
                Y0.d.T(objV);
            } catch (q0 e3) {
                e = e3;
                if (e.f۱۱۷۴۷h == uVar.f۹۳۱۲h) {
                    return null;
                }
                throw e;
            }
        }
        Y0.d.T(objV);
        if (j3 <= 0) {
            return null;
        }
        u uVar2 = new u();
        try {
            s0Var.getClass();
            s0Var.f۱۱۷۵۳h = uVar2;
            s0Var.f۱۱۷۵۵j = 1;
            r0 r0Var = new r0(j3, s0Var);
            uVar2.f۹۳۱۲h = r0Var;
            objV = v(r0Var, eVar);
            return objV == aVar ? aVar : objV;
        } catch (q0 e4) {
            e = e4;
            uVar = uVar2;
            if (e.f۱۱۷۴۷h == uVar.f۹۳۱۲h) {
                return null;
            }
            throw e;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object B(C۰۱۶۴d r7) {
        Object obj;
        i context = r7.getContext();
        g(context);
        d dVarC = k.C(r7);
        h hVar = dVarC instanceof h ? (h) dVarC : null;
        n nVar = n.f۶۷۷۲a;
        if (hVar == null) {
            obj = nVar;
        } else {
            AbstractC۰۸۷۸u r3 = hVar.f۶۰۲k;
            if (r3.T()) {
                hVar.f۶۰۴m = nVar;
                hVar.f۱۱۶۷۵j = 1;
                r3.S(context, hVar);
            } else {
                x0 x0Var = new x0(x0.f۱۱۷۶۵j);
                i iVarK = context.k(x0Var);
                hVar.f۶۰۴m = nVar;
                hVar.f۱۱۶۷۵j = 1;
                r3.S(iVarK, hVar);
                if (x0Var.f۱۱۷۶۶i) {
                    P pA = p0.a();
                    l lVar = pA.f۱۱۶۹۴l;
                    if (!(lVar != null ? lVar.isEmpty() : true)) {
                        if (pA.Y()) {
                            hVar.f۶۰۴m = nVar;
                            hVar.f۱۱۶۷۵j = 1;
                            pA.V(hVar);
                        } else {
                            pA.X(true);
                            try {
                                hVar.run();
                                do {
                                } while (pA.a0());
                            } catch (Throwable th) {
                                try {
                                    hVar.g(th, null);
                                } catch (Throwable th2) {
                                    pA.U(true);
                                    throw th2;
                                }
                            }
                            pA.U(true);
                        }
                    }
                    obj = nVar;
                }
            }
            obj = a.f۸۰۵۰h;
        }
        return obj == a.f۸۰۵۰h ? obj : nVar;
    }

    public static final B2.e a(i iVar) {
        if (iVar.O(C۰۸۷۹v.f۱۱۷۶۲i) == null) {
            iVar = iVar.k(new a0(null));
        }
        return new B2.e(iVar);
    }

    public static o0 b() {
        return new o0(null);
    }

    public static final void c(InterfaceC۰۸۸۲y r3, CancellationException cancellationException) {
        X x3 = (X) r3.l().O(C۰۸۷۹v.f۱۱۷۶۲i);
        if (x3 != null) {
            x3.b(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + r3).toString());
        }
    }

    public static final Object d(X x3, d dVar) {
        x3.b(null);
        Object objE = x3.e(dVar);
        return objE == a.f۸۰۵۰h ? objE : n.f۶۷۷۲a;
    }

    public static final Object e(e eVar, d dVar) throws Throwable {
        B2.u uVar = new B2.u(dVar, dVar.getContext());
        Object objJ0 = p۰۰۰a.a.j0(uVar, uVar, eVar);
        a aVar = a.f۸۰۵۰h;
        return objJ0;
    }

    public static final Object f(long j3, d dVar) {
        n nVar = n.f۶۷۷۲a;
        if (j3 <= 0) {
            return nVar;
        }
        C۰۸۶۵g r3 = new C۰۸۶۵g(1, k.C(dVar));
        r3.t();
        if (j3 < Long.MAX_VALUE) {
            i(r3.f۱۱۷۲۸l).f(j3, r3);
        }
        Object objS = r3.s();
        return objS == a.f۸۰۵۰h ? objS : nVar;
    }

    public static final void g(i iVar) {
        X x3 = (X) iVar.O(C۰۸۷۹v.f۱۱۷۶۲i);
        if (x3 != null && !x3.a()) {
            throw x3.g();
        }
    }

    public static final i h(i iVar, i iVar2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        r rVar = r.f۱۱۷۴۹k;
        boolean zBooleanValue = ((Boolean) iVar.G(bool, rVar)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar2.G(bool, rVar)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return iVar.k(iVar2);
        }
        j jVar = j.f۷۹۱۸h;
        i iVar3 = (i) iVar.G(jVar, new r(2, 2));
        Object objG = iVar2;
        if (zBooleanValue2) {
            objG = iVar2.G(jVar, r.f۱۱۷۴۸j);
        }
        return iVar3.k((i) objG);
    }

    public static final C i(i iVar) {
        g gVarO = iVar.O(c2.e.f۷۹۱۶h);
        C c3 = gVarO instanceof C ? (C) gVarO : null;
        return c3 == null ? B.f۱۱۶۷۳a : c3;
    }

    public static final String j(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final X k(i iVar) {
        X x3 = (X) iVar.O(C۰۸۷۹v.f۱۱۷۶۲i);
        if (x3 != null) {
            return x3;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + iVar).toString());
    }

    public static final C۰۸۶۵g l(d dVar) {
        C۰۸۶۵g r4;
        C۰۸۶۵g r3;
        if (!(dVar instanceof h)) {
            return new C۰۸۶۵g(1, dVar);
        }
        h hVar = (h) dVar;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.f۶۰۱o;
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            x xVar = AbstractC۰۰۴۱a.f۵۹۱d;
            r4 = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(hVar, xVar);
                r3 = null;
                break;
            }
            if (obj instanceof C۰۸۶۵g) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, xVar)) {
                        r3 = (C۰۸۶۵g) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(hVar) == obj);
            } else if (obj != xVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (r3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C۰۸۶۵g.f۱۱۷۲۵n;
            Object obj2 = atomicReferenceFieldUpdater2.get(r3);
            if (!(obj2 instanceof C۰۸۷۳o) || ((C۰۸۷۳o) obj2).f۱۱۷۴۰d == null) {
                C۰۸۶۵g.f۱۱۷۲۴m.set(r3, 536870911);
                atomicReferenceFieldUpdater2.set(r3, C۰۸۶۰b.f۱۱۷۰۴h);
                r4 = r3;
            } else {
                r3.m();
            }
            if (r4 != null) {
                return r4;
            }
        }
        return new C۰۸۶۵g(2, dVar);
    }

    public static final void m(i iVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            InterfaceC۰۸۸۰w r3 = (InterfaceC۰۸۸۰w) iVar.O(C۰۸۷۹v.f۱۱۷۶۱h);
            if (r3 != null) {
                r3.z(iVar, th);
            } else {
                AbstractC۰۰۴۱a.d(iVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                X.d.k(runtimeException, th);
                th = runtimeException;
            }
            AbstractC۰۰۴۱a.d(iVar, th);
        }
    }

    public static /* synthetic */ H n(X x3, boolean z3, b0 b0Var, int i3) {
        if ((i3 & 1) != 0) {
            z3 = false;
        }
        return x3.L(z3, (i3 & 2) != 0, b0Var);
    }

    public static final boolean o(i iVar) {
        X x3 = (X) iVar.O(C۰۸۷۹v.f۱۱۷۶۲i);
        if (x3 != null) {
            return x3.a();
        }
        return true;
    }

    public static final boolean p(InterfaceC۰۸۸۲y r3) {
        X x3 = (X) r3.l().O(C۰۸۷۹v.f۱۱۷۶۲i);
        if (x3 != null) {
            return x3.a();
        }
        return true;
    }

    public static final boolean q(int i3) {
        return i3 == 1 || i3 == 2;
    }

    public static n0 r(InterfaceC۰۸۸۲y r3, i iVar, int i3, e eVar, int i4) {
        if ((i4 & 1) != 0) {
            iVar = j.f۷۹۱۸h;
        }
        if ((i4 & 2) != 0) {
            i3 = 1;
        }
        i iVarH = h(r3.l(), iVar, true);
        D2.d dVar = F.f۱۱۶۷۶a;
        if (iVarH != dVar && iVarH.O(c2.e.f۷۹۱۶h) == null) {
            iVarH = iVarH.k(dVar);
        }
        if (i3 == 0) {
            throw null;
        }
        n0 h0Var = i3 == 2 ? new h0(iVarH, eVar) : new n0(iVarH, true);
        h0Var.h0(i3, h0Var, eVar);
        return h0Var;
    }

    public static final Object s(Object obj) {
        return obj instanceof C۰۸۷۴p ? Y0.d.s(((C۰۸۷۴p) obj).f۱۱۷۴۳a) : obj;
    }

    public static final void t(E e3, d dVar, boolean z3) {
        Object objI = e3.i();
        Throwable thE = e3.e(objI);
        Object objS = thE != null ? Y0.d.s(thE) : e3.f(objI);
        if (!z3) {
            dVar.resumeWith(objS);
            return;
        }
        p۰۴۵m2.j.d(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        h hVar = (h) dVar;
        d dVar2 = hVar.f۶۰۳l;
        i context = dVar2.getContext();
        Object objL = AbstractC۰۰۴۱a.l(context, hVar.f۶۰۵n);
        u0 u0VarY = objL != AbstractC۰۰۴۱a.f۵۹۳f ? y(dVar2, context, objL) : null;
        try {
            dVar2.resumeWith(objS);
        } finally {
            if (u0VarY == null || u0VarY.i0()) {
                AbstractC۰۰۴۱a.g(context, objL);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027 A[PHI: r2 r3 r6
  0x0027: PHI (r2v10 w2.P) = (r2v4 w2.P), (r2v11 w2.P) binds: [B:15:0x0046, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0027: PHI (r3v2 D2.d) = (r3v1 D2.d), (r3v3 D2.d) binds: [B:15:0x0046, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0027: PHI (r6v7 c2.i) = (r6v1 c2.i), (r6v10 c2.i) binds: [B:15:0x0046, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object u(i iVar, e eVar) throws Throwable {
        P pA;
        i iVarH;
        D2.d dVar;
        Thread threadCurrentThread = Thread.currentThread();
        c2.h hVar = c2.e.f۷۹۱۶h;
        f fVar = (f) iVar.O(hVar);
        j jVar = j.f۷۹۱۸h;
        if (fVar == null) {
            pA = p0.a();
            iVarH = h(jVar, iVar.k(pA), true);
            dVar = F.f۱۱۶۷۶a;
            if (iVarH != dVar && iVarH.O(hVar) == null) {
                iVarH = iVarH.k(dVar);
            }
        } else {
            if (fVar instanceof P) {
            }
            pA = (P) p0.f۱۱۷۴۴a.get();
            iVarH = h(jVar, iVar, true);
            dVar = F.f۱۱۶۷۶a;
            if (iVarH != dVar && iVarH.O(hVar) == null) {
                iVarH = iVarH.k(dVar);
            }
        }
        C۰۸۶۱c r3 = new C۰۸۶۱c(iVarH, threadCurrentThread, pA);
        r3.h0(1, r3, eVar);
        P p3 = r3.f۱۱۷۰۷l;
        if (p3 != null) {
            int i3 = P.f۱۱۶۹۱m;
            p3.X(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jZ = p3 != null ? p3.Z() : Long.MAX_VALUE;
                if (r3.S()) {
                    if (p3 != null) {
                        int i4 = P.f۱۱۶۹۱m;
                        p3.U(false);
                    }
                    Object objX = x(r3.M());
                    C۰۸۷۴p r7 = objX instanceof C۰۸۷۴p ? (C۰۸۷۴p) objX : null;
                    if (r7 == null) {
                        return objX;
                    }
                    throw r7.f۱۱۷۴۳a;
                }
                LockSupport.parkNanos(r3, jZ);
            } catch (Throwable th) {
                if (p3 != null) {
                    int i5 = P.f۱۱۶۹۱m;
                    p3.U(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        r3.u(interruptedException);
        throw interruptedException;
    }

    public static final Object v(r0 r0Var, e eVar) throws Throwable {
        Object objX;
        Object objV;
        r0Var.Q(new I(0, i(r0Var.f۶۳۴k.getContext()).j(r0Var.f۱۱۷۵۱l, r0Var, r0Var.f۱۱۷۰۲j)));
        try {
            p۰۴۵m2.x.d(2, eVar);
            objX = eVar.invoke(r0Var, r0Var);
        } catch (Throwable th) {
            objX = new C۰۸۷۴p(th, false);
        }
        a aVar = a.f۸۰۵۰h;
        if (objX == aVar || (objV = r0Var.V(objX)) == f۱۱۷۷۱e) {
            return aVar;
        }
        if (objV instanceof C۰۸۷۴p) {
            Throwable th2 = ((C۰۸۷۴p) objV).f۱۱۷۴۳a;
            if (!(th2 instanceof q0) || ((q0) th2).f۱۱۷۴۷h != r0Var) {
                throw th2;
            }
            if (objX instanceof C۰۸۷۴p) {
                throw ((C۰۸۷۴p) objX).f۱۱۷۴۳a;
            }
        } else {
            objX = x(objV);
        }
        return objX;
    }

    public static final String w(d dVar) {
        Object objS;
        if (dVar instanceof h) {
            return dVar.toString();
        }
        try {
            objS = dVar + '@' + j(dVar);
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (Y1.j.a(objS) != null) {
            objS = dVar.getClass().getName() + '@' + j(dVar);
        }
        return (String) objS;
    }

    public static final Object x(Object obj) {
        U u3;
        V v3 = obj instanceof V ? (V) obj : null;
        return (v3 == null || (u3 = v3.f۱۱۶۹۷a) == null) ? obj : u3;
    }

    public static final u0 y(d dVar, i iVar, Object obj) {
        u0 u0Var = null;
        if (!(dVar instanceof p۰۱۵e2.d)) {
            return null;
        }
        if (iVar.O(v0.f۱۱۷۶۳h) != null) {
            p۰۱۵e2.d callerFrame = (p۰۱۵e2.d) dVar;
            while (!(callerFrame instanceof D) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof u0) {
                    u0Var = (u0) callerFrame;
                    break;
                }
            }
            if (u0Var != null) {
                u0Var.j0(iVar, obj);
            }
        }
        return u0Var;
    }

    public static final Object z(i iVar, e eVar, d dVar) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        Object objX;
        i context = dVar.getContext();
        i iVarK = !((Boolean) iVar.G(Boolean.FALSE, r.f۱۱۷۴۹k)).booleanValue() ? context.k(iVar) : h(context, iVar, false);
        g(iVarK);
        if (iVarK == context) {
            B2.u uVar = new B2.u(dVar, iVarK);
            objX = p۰۰۰a.a.j0(uVar, uVar, eVar);
        } else {
            c2.e eVar2 = c2.e.f۷۹۱۶h;
            if (p۰۴۵m2.j.a(iVarK.O(eVar2), context.O(eVar2))) {
                u0 u0Var = new u0(dVar, iVarK);
                i iVar2 = u0Var.f۱۱۷۰۲j;
                Object objL = AbstractC۰۰۴۱a.l(iVar2, null);
                try {
                    Object objJ0 = p۰۰۰a.a.j0(u0Var, u0Var, eVar);
                    AbstractC۰۰۴۱a.g(iVar2, objL);
                    objX = objJ0;
                } catch (Throwable th) {
                    AbstractC۰۰۴۱a.g(iVar2, objL);
                    throw th;
                }
            } else {
                D d3 = new D(dVar, iVarK);
                p۰۵۳o2.a.u0(eVar, d3, d3);
                do {
                    atomicIntegerFieldUpdater = D.f۱۱۶۷۴l;
                    int i3 = atomicIntegerFieldUpdater.get(d3);
                    if (i3 != 0) {
                        if (i3 != 2) {
                            throw new IllegalStateException("Already suspended".toString());
                        }
                        objX = x(d3.M());
                        if (objX instanceof C۰۸۷۴p) {
                            throw ((C۰۸۷۴p) objX).f۱۱۷۴۳a;
                        }
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(d3, 0, 1));
                objX = a.f۸۰۵۰h;
            }
        }
        a aVar = a.f۸۰۵۰h;
        return objX;
    }
}
