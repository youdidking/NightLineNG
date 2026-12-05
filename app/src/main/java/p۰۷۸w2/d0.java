package p۰۷۸w2;

import Y1.n;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends b0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g0 f۱۱۷۱۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f۱۱۷۱۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C۰۸۶۹k f۱۱۷۱۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f۱۱۷۱۳o;

    public d0(g0 g0Var, e0 e0Var, C۰۸۶۹k r3, Object obj) {
        this.f۱۱۷۱۰l = g0Var;
        this.f۱۱۷۱۱m = e0Var;
        this.f۱۱۷۱۲n = r3;
        this.f۱۱۷۱۳o = obj;
    }

    @Override // p۰۴۱l2.c
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        o((Throwable) obj);
        return n.f۶۷۷۲a;
    }

    @Override // p۰۷۸w2.b0
    public final void o(Throwable th) {
        g0 g0Var = this.f۱۱۷۱۰l;
        g0Var.getClass();
        C۰۸۶۹k r3 = g0.X(this.f۱۱۷۱۲n);
        e0 e0Var = this.f۱۱۷۱۱m;
        Object obj = this.f۱۱۷۱۳o;
        if (r3 != null) {
            while (AbstractC۰۸۸۳z.n(r3.f۱۱۷۳۵l, false, new d0(g0Var, e0Var, r3, obj), 1) == k0.f۱۱۷۳۶h) {
                r3 = g0.X(r3);
                if (r3 == null) {
                }
            }
            return;
        }
        g0Var.s(g0Var.F(e0Var, obj));
    }
}
