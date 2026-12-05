package p۰۴۶n;

import T.p;
import p۰۵۶q0.r;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۸۲q;
import p۰۶۲s0.b0;
import p۰۶۲s0.r0;

/* JADX INFO: loaded from: classes.dex */
public final class L extends p implements r0, InterfaceC۰۷۸۲q {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d0 f۹۳۵۱w = new d0(5);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f۹۳۵۲u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public r f۹۳۵۳v;

    public final M I0() {
        if (!this.f۶۴۸۲t) {
            return null;
        }
        r0 r0VarJ = AbstractC۰۷۷۲g.j(this, M.f۹۳۵۴v);
        if (r0VarJ instanceof M) {
            return (M) r0VarJ;
        }
        return null;
    }

    @Override // p۰۶۲s0.r0
    public final Object x() {
        return f۹۳۵۱w;
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۲q
    public final void z(b0 b0Var) {
        M mI0;
        this.f۹۳۵۳v = b0Var;
        if (this.f۹۳۵۲u) {
            if (!b0Var.Q0().f۶۴۸۲t) {
                M mI1 = I0();
                if (mI1 != null) {
                    mI1.I0(null);
                    return;
                }
                return;
            }
            r rVar = this.f۹۳۵۳v;
            if (rVar == null || !rVar.p() || (mI0 = I0()) == null) {
                return;
            }
            mI0.I0(this.f۹۳۵۳v);
        }
    }
}
