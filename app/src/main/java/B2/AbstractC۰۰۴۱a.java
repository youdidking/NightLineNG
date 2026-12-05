package B2;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۷۸w2.AbstractC۰۸۷۸u;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۴p;
import p۰۷۸w2.C۰۸۷۵q;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۸۰w;
import p۰۷۸w2.P;
import p۰۷۸w2.X;
import p۰۷۸w2.p0;
import p۰۷۸w2.u0;

/* JADX INFO: renamed from: B2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۴۱a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f۵۸۸a = new x("NO_DECISION", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f۵۸۹b = new x("CLOSED", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f۵۹۰c = new x("UNDEFINED", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f۵۹۱d = new x("REUSABLE_CLAIMED", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f۵۹۲e = new x("CONDITION_FALSE", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f۵۹۳f = new x("NO_THREAD_ELEMENTS", 0);

    public static final B1.c a(p۰۴۱l2.c cVar, Object obj, B1.c cVar2) throws IllegalAccessException, InvocationTargetException {
        try {
            cVar.i(obj);
        } catch (Throwable th) {
            if (cVar2 == null || cVar2.getCause() == th) {
                return new B1.c("Exception in undelivered element handler for " + obj, th);
            }
            X.d.k(cVar2, th);
        }
        return cVar2;
    }

    public static final Object b(v vVar, long j3, p۰۴۱l2.e eVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (vVar.f۶۳۶j >= j3 && !vVar.c()) {
                return vVar;
            }
            Object obj = AbstractC۰۰۴۴d.f۵۹۶h.get(vVar);
            x xVar = f۵۸۹b;
            if (obj == xVar) {
                return xVar;
            }
            v vVar2 = (v) ((AbstractC۰۰۴۴d) obj);
            if (vVar2 == null) {
                vVar2 = (v) eVar.invoke(Long.valueOf(vVar.f۶۳۶j + 1), vVar);
                do {
                    atomicReferenceFieldUpdater = AbstractC۰۰۴۴d.f۵۹۶h;
                    if (atomicReferenceFieldUpdater.compareAndSet(vVar, null, vVar2)) {
                        if (vVar.c()) {
                            vVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(vVar) == null);
            }
            vVar = vVar2;
        }
    }

    public static final v c(Object obj) {
        if (obj != f۵۸۹b) {
            return (v) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final void d(c2.i iVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = f.f۵۹۹a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC۰۸۸۰w) it.next()).z(iVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    X.d.k(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            X.d.k(th, new g(iVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean e(Object obj) {
        return obj == f۵۸۹b;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(c2.i iVar, Object obj) {
        if (obj == f۵۹۳f) {
            return;
        }
        if (!(obj instanceof D)) {
            Object objG = iVar.G(null, z.f۶۴۲k);
            p۰۴۵m2.j.d(objG, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((A) objG).c(obj);
            return;
        }
        D d3 = (D) obj;
        A[] aArr = d3.f۵۸۶c;
        int length = aArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i3 = length - 1;
            A a3 = aArr[length];
            p۰۴۵m2.j.c(a3);
            a3.c(d3.f۵۸۵b[length]);
            if (i3 < 0) {
                return;
            } else {
                length = i3;
            }
        }
    }

    public static final void h(c2.d dVar, Object obj, p۰۴۱l2.c cVar) {
        Object obj2;
        if (!(dVar instanceof h)) {
            dVar.resumeWith(obj);
            return;
        }
        h hVar = (h) dVar;
        Throwable thA = Y1.j.a(obj);
        if (thA == null) {
            obj2 = cVar != null ? new C۰۸۷۵q(obj, cVar) : obj;
        } else {
            obj2 = new C۰۸۷۴p(thA, false);
        }
        c2.d dVar2 = hVar.f۶۰۳l;
        dVar2.getContext();
        AbstractC۰۸۷۸u r3 = hVar.f۶۰۲k;
        if (r3.T()) {
            hVar.f۶۰۴m = obj2;
            hVar.f۱۱۶۷۵j = 1;
            r3.R(dVar2.getContext(), hVar);
            return;
        }
        P pA = p0.a();
        if (pA.Y()) {
            hVar.f۶۰۴m = obj2;
            hVar.f۱۱۶۷۵j = 1;
            pA.V(hVar);
            return;
        }
        pA.X(true);
        try {
            X x3 = (X) dVar2.getContext().O(C۰۸۷۹v.f۱۱۷۶۲i);
            if (x3 == null || x3.a()) {
                Object obj3 = hVar.f۶۰۵n;
                c2.i context = dVar2.getContext();
                Object objL = l(context, obj3);
                u0 u0VarY = objL != f۵۹۳f ? AbstractC۰۸۸۳z.y(dVar2, context, objL) : null;
                try {
                    dVar2.resumeWith(obj);
                    if (u0VarY == null || u0VarY.i0()) {
                        g(context, objL);
                    }
                } catch (Throwable th) {
                    if (u0VarY == null || u0VarY.i0()) {
                        g(context, objL);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionG = x3.g();
                hVar.c(obj2, cancellationExceptionG);
                hVar.resumeWith(Y0.d.s(cancellationExceptionG));
            }
            while (pA.a0()) {
            }
        } catch (Throwable th2) {
            try {
                hVar.g(th2, null);
            } finally {
                pA.U(true);
            }
        }
    }

    public static final long i(String str, long j3, long j4, long j5) {
        String property;
        int i3 = y.f۶۴۰a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j3;
        }
        Long lX = p۰۷۱u2.n.x(property);
        if (lX == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lX.longValue();
        if (j4 <= jLongValue && jLongValue <= j5) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j4 + ".." + j5 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int j(String str, int i3, int i4, int i5, int i6) {
        if ((i6 & 4) != 0) {
            i4 = 1;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return (int) i(str, i3, i4, i5);
    }

    public static final Object k(c2.i iVar) {
        Object objG = iVar.G(0, z.f۶۴۱j);
        p۰۴۵m2.j.c(objG);
        return objG;
    }

    public static final Object l(c2.i iVar, Object obj) {
        if (obj == null) {
            obj = k(iVar);
        }
        if (obj == 0) {
            return f۵۹۳f;
        }
        return obj instanceof Integer ? iVar.G(new D(((Number) obj).intValue(), iVar), z.f۶۴۳l) : ((A) obj).d(iVar);
    }
}
