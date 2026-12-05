package p۰۷۸w2;

import c2.a;
import c2.d;
import java.util.concurrent.CancellationException;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends a implements X {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j0 f۱۱۷۳۴i = new j0(C۰۸۷۹v.f۱۱۷۶۲i);

    @Override // p۰۷۸w2.X
    public final InterfaceC۰۸۶۸j B(g0 g0Var) {
        return k0.f۱۱۷۳۶h;
    }

    @Override // p۰۷۸w2.X
    public final H L(boolean z3, boolean z4, c cVar) {
        return k0.f۱۱۷۳۶h;
    }

    @Override // p۰۷۸w2.X
    public final H Q(c cVar) {
        return k0.f۱۱۷۳۶h;
    }

    @Override // p۰۷۸w2.X
    public final boolean a() {
        return true;
    }

    @Override // p۰۷۸w2.X
    public final Object e(d dVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p۰۷۸w2.X
    public final CancellationException g() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p۰۷۸w2.X
    public final X getParent() {
        return null;
    }

    @Override // p۰۷۸w2.X
    public final boolean m() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // p۰۷۸w2.X
    public final void b(CancellationException cancellationException) {
    }
}
