package p۰۷۸w2;

import c2.d;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends C۰۸۶۵g {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final g0 f۱۱۷۰۸p;

    public c0(d dVar, g0 g0Var) {
        super(1, dVar);
        this.f۱۱۷۰۸p = g0Var;
    }

    @Override // p۰۷۸w2.C۰۸۶۵g
    public final Throwable r(g0 g0Var) {
        Throwable thC;
        Object objM = this.f۱۱۷۰۸p.M();
        if (!(objM instanceof e0) || (thC = ((e0) objM).c()) == null) {
            return objM instanceof C۰۸۷۴p ? ((C۰۸۷۴p) objM).f۱۱۷۴۳a : g0Var.g();
        }
        return thC;
    }

    @Override // p۰۷۸w2.C۰۸۶۵g
    public final String z() {
        return "AwaitContinuation";
    }
}
