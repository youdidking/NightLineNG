package p۰۷۸w2;

import B2.AbstractC۰۰۴۱a;
import B2.u;
import Y1.g;
import c2.d;
import c2.e;
import c2.i;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends u {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThreadLocal f۱۱۷۶۰l;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public u0(d dVar, i iVar) {
        v0 v0Var = v0.f۱۱۷۶۳h;
        super(dVar, iVar.O(v0Var) == null ? iVar.k(v0Var) : iVar);
        this.f۱۱۷۶۰l = new ThreadLocal();
        if (dVar.getContext().O(e.f۷۹۱۶h) instanceof AbstractC۰۸۷۸u) {
            return;
        }
        Object objL = AbstractC۰۰۴۱a.l(iVar, null);
        AbstractC۰۰۴۱a.g(iVar, objL);
        j0(iVar, objL);
    }

    public final boolean i0() {
        boolean z3 = this.threadLocalIsSet && this.f۱۱۷۶۰l.get() == null;
        this.f۱۱۷۶۰l.remove();
        return !z3;
    }

    public final void j0(i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f۱۱۷۶۰l.set(new g(iVar, obj));
    }

    @Override // B2.u, p۰۷۸w2.g0
    public final void t(Object obj) {
        if (this.threadLocalIsSet) {
            g gVar = (g) this.f۱۱۷۶۰l.get();
            if (gVar != null) {
                AbstractC۰۰۴۱a.g((i) gVar.f۶۷۶۱h, gVar.f۶۷۶۲i);
            }
            this.f۱۱۷۶۰l.remove();
        }
        Object objS = AbstractC۰۸۸۳z.s(obj);
        d dVar = this.f۶۳۴k;
        i context = dVar.getContext();
        Object objL = AbstractC۰۰۴۱a.l(context, null);
        u0 u0VarY = objL != AbstractC۰۰۴۱a.f۵۹۳f ? AbstractC۰۸۸۳z.y(dVar, context, objL) : null;
        try {
            this.f۶۳۴k.resumeWith(objS);
        } finally {
            if (u0VarY == null || u0VarY.i0()) {
                AbstractC۰۰۴۱a.g(context, objL);
            }
        }
    }
}
