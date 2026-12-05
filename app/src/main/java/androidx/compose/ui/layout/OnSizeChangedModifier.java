package androidx.compose.ui.layout;

import T.p;
import p۰۴۱l2.c;
import p۰۵۶q0.M;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class OnSizeChangedModifier extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۲۴۵b;

    public OnSizeChangedModifier(c cVar) {
        this.f۷۲۴۵b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.f۷۲۴۵b == ((OnSizeChangedModifier) obj).f۷۲۴۵b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f۷۲۴۵b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        c cVar = this.f۷۲۴۵b;
        M m3 = new M();
        m3.f۱۰۰۴۰u = cVar;
        m3.f۱۰۰۴۱v = p۰۰۰a.a.m(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return m3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        M m3 = (M) pVar;
        m3.f۱۰۰۴۰u = this.f۷۲۴۵b;
        m3.f۱۰۰۴۱v = p۰۰۰a.a.m(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
