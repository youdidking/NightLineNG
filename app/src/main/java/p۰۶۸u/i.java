package p۰۶۸u;

import E.C۰۱۳۶z0;
import T.p;
import V2.d;
import Y1.n;
import p۰۴۱l2.a;
import p۰۵۴p.C۰۶۸۵k;
import p۰۵۶q0.r;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۸۷w;
import p۰۶۲s0.b0;
import p۰۶۲s0.r0;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p implements a, InterfaceC۰۷۸۷w, r0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f۱۱۵۵۷w = new d(24);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C۰۶۸۵k f۱۱۵۵۸u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۱۱۵۵۹v;

    public static final Z.d I0(i iVar, b0 b0Var, a aVar) {
        Z.d dVar;
        if (!iVar.f۶۴۸۲t || !iVar.f۱۱۵۵۹v) {
            return null;
        }
        b0 b0VarS = AbstractC۰۷۷۲g.s(iVar);
        if (!b0Var.Q0().f۶۴۸۲t) {
            b0Var = null;
        }
        if (b0Var == null || (dVar = (Z.d) aVar.invoke()) == null) {
            return null;
        }
        Z.d dVarY = b0VarS.Y(b0Var, false);
        return dVar.i(X.d.g(dVarY.f۶۷۹۶a, dVarY.f۶۷۹۷b));
    }

    @Override // p۰۶۸u.a
    public final Object A(b0 b0Var, a aVar, c2.d dVar) throws Throwable {
        Object objE = AbstractC۰۸۸۳z.e(new h(this, b0Var, aVar, new C۰۱۳۶z0(this, b0Var, aVar, 9), null), dVar);
        return objE == p۰۱۱d2.a.f۸۰۵۰h ? objE : n.f۶۷۷۲a;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۷w
    public final void w(r rVar) {
        this.f۱۱۵۵۹v = true;
    }

    @Override // p۰۶۲s0.r0
    public final Object x() {
        return f۱۱۵۵۷w;
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }
}
