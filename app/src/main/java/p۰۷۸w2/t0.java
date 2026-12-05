package p۰۷۸w2;

import c2.i;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends AbstractC۰۸۷۸u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f۱۱۷۵۸j = 0;

    static {
        new t0();
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void R(i iVar, Runnable runnable) {
        x0 x0Var = (x0) iVar.O(x0.f۱۱۷۶۵j);
        if (x0Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        x0Var.f۱۱۷۶۶i = true;
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
