package androidx.compose.foundation.layout;

import T.p;
import p۰۵۸r.H;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutWeightElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۱۰۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۷۱۰۲c;

    public LayoutWeightElement(float f3, boolean z3) {
        this.f۷۱۰۱b = f3;
        this.f۷۱۰۲c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        if (layoutWeightElement == null) {
            return false;
        }
        return this.f۷۱۰۱b == layoutWeightElement.f۷۱۰۱b && this.f۷۱۰۲c == layoutWeightElement.f۷۱۰۲c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۷۱۰۲c) + (Float.hashCode(this.f۷۱۰۱b) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        H h3 = new H();
        h3.f۱۰۱۴۷u = this.f۷۱۰۱b;
        h3.f۱۰۱۴۸v = this.f۷۱۰۲c;
        return h3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        H h3 = (H) pVar;
        h3.f۱۰۱۴۷u = this.f۷۱۰۱b;
        h3.f۱۰۱۴۸v = this.f۷۱۰۲c;
    }
}
