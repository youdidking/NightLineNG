package B2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۷۸w2.AbstractC۰۸۷۸u;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۴p;
import p۰۷۸w2.C۰۸۷۵q;
import p۰۷۸w2.E;
import p۰۷۸w2.P;
import p۰۷۸w2.p0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends E implements p۰۱۵e2.d, c2.d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۶۰۱o = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC۰۸۷۸u f۶۰۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c2.d f۶۰۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f۶۰۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f۶۰۵n;

    public h(AbstractC۰۸۷۸u r3, c2.d dVar) {
        super(-1);
        this.f۶۰۲k = r3;
        this.f۶۰۳l = dVar;
        this.f۶۰۴m = AbstractC۰۰۴۱a.f۵۹۰c;
        this.f۶۰۵n = AbstractC۰۰۴۱a.k(dVar.getContext());
    }

    @Override // p۰۷۸w2.E
    public final void c(Object obj, CancellationException cancellationException) {
        if (obj instanceof C۰۸۷۵q) {
            ((C۰۸۷۵q) obj).f۱۱۷۴۶b.i(cancellationException);
        }
    }

    @Override // p۰۱۵e2.d
    public final p۰۱۵e2.d getCallerFrame() {
        c2.d dVar = this.f۶۰۳l;
        if (dVar instanceof p۰۱۵e2.d) {
            return (p۰۱۵e2.d) dVar;
        }
        return null;
    }

    @Override // c2.d
    public final c2.i getContext() {
        return this.f۶۰۳l.getContext();
    }

    @Override // p۰۷۸w2.E
    public final Object i() {
        Object obj = this.f۶۰۴m;
        this.f۶۰۴m = AbstractC۰۰۴۱a.f۵۹۰c;
        return obj;
    }

    @Override // c2.d
    public final void resumeWith(Object obj) {
        c2.d dVar = this.f۶۰۳l;
        c2.i context = dVar.getContext();
        Throwable thA = Y1.j.a(obj);
        Object obj2 = thA == null ? obj : new C۰۸۷۴p(thA, false);
        AbstractC۰۸۷۸u r3 = this.f۶۰۲k;
        if (r3.T()) {
            this.f۶۰۴m = obj2;
            this.f۱۱۶۷۵j = 0;
            r3.R(context, this);
            return;
        }
        P pA = p0.a();
        if (pA.Y()) {
            this.f۶۰۴m = obj2;
            this.f۱۱۶۷۵j = 0;
            pA.V(this);
            return;
        }
        pA.X(true);
        try {
            c2.i context2 = dVar.getContext();
            Object objL = AbstractC۰۰۴۱a.l(context2, this.f۶۰۵n);
            try {
                dVar.resumeWith(obj);
                AbstractC۰۰۴۱a.g(context2, objL);
                while (pA.a0()) {
                }
            } catch (Throwable th) {
                AbstractC۰۰۴۱a.g(context2, objL);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g(th2, null);
            } finally {
                pA.U(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f۶۰۲k + ", " + AbstractC۰۸۸۳z.w(this.f۶۰۳l) + ']';
    }

    @Override // p۰۷۸w2.E
    public final c2.d d() {
        return this;
    }
}
