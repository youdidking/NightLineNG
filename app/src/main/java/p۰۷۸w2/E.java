package p۰۷۸w2;

import B2.AbstractC۰۰۴۱a;
import D2.h;
import D2.i;
import D2.k;
import Y1.f;
import Y1.n;
import c2.d;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class E extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۱۶۷۵j;

    public E(int i3) {
        super(0L, k.f۸۸۱g);
        this.f۱۱۶۷۵j = i3;
    }

    public abstract void c(Object obj, CancellationException cancellationException);

    public abstract d d();

    public Throwable e(Object obj) {
        C۰۸۷۴p r3 = obj instanceof C۰۸۷۴p ? (C۰۸۷۴p) obj : null;
        if (r3 != null) {
            return r3.f۱۱۷۴۳a;
        }
        return null;
    }

    public final void g(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            X.d.k(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        j.c(th);
        AbstractC۰۸۸۳z.m(d().getContext(), new f("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        Object objS;
        Object objS2 = n.f۶۷۷۲a;
        i iVar = this.f۸۷۲i;
        try {
            d dVarD = d();
            j.d(dVarD, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            B2.h hVar = (B2.h) dVarD;
            d dVar = hVar.f۶۰۳l;
            Object obj = hVar.f۶۰۵n;
            c2.i context = dVar.getContext();
            Object objL = AbstractC۰۰۴۱a.l(context, obj);
            u0 u0VarY = objL != AbstractC۰۰۴۱a.f۵۹۳f ? AbstractC۰۸۸۳z.y(dVar, context, objL) : null;
            try {
                c2.i context2 = dVar.getContext();
                Object objI = i();
                Throwable thE = e(objI);
                X x3 = (thE == null && AbstractC۰۸۸۳z.q(this.f۱۱۶۷۵j)) ? (X) context2.O(C۰۸۷۹v.f۱۱۷۶۲i) : null;
                if (x3 == null || x3.a()) {
                    objS = thE != null ? Y0.d.s(thE) : f(objI);
                } else {
                    CancellationException cancellationExceptionG = x3.g();
                    c(objI, cancellationExceptionG);
                    objS = Y0.d.s(cancellationExceptionG);
                }
                dVar.resumeWith(objS);
                if (u0VarY == null || u0VarY.i0()) {
                    AbstractC۰۰۴۱a.g(context, objL);
                }
                try {
                    iVar.getClass();
                } catch (Throwable th) {
                    objS2 = Y0.d.s(th);
                }
                g(null, Y1.j.a(objS2));
            } catch (Throwable th2) {
                if (u0VarY == null || u0VarY.i0()) {
                    AbstractC۰۰۴۱a.g(context, objL);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                iVar.getClass();
            } catch (Throwable th4) {
                objS2 = Y0.d.s(th4);
            }
            g(th3, Y1.j.a(objS2));
        }
    }

    public Object f(Object obj) {
        return obj;
    }
}
