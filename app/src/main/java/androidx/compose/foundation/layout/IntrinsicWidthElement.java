package androidx.compose.foundation.layout;

import T.p;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۵۸r.G;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class IntrinsicWidthElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۷۱۰۰b = 2;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        IntrinsicWidthElement intrinsicWidthElement = obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null;
        return intrinsicWidthElement != null && this.f۷۱۰۰b == intrinsicWidthElement.f۷۱۰۰b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (AbstractC۰۶۲۱j.c(this.f۷۱۰۰b) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        G g3 = new G();
        g3.f۱۰۱۴۵u = this.f۷۱۰۰b;
        g3.f۱۰۱۴۶v = true;
        return g3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        G g3 = (G) pVar;
        g3.f۱۰۱۴۵u = this.f۷۱۰۰b;
        g3.f۱۰۱۴۶v = true;
    }
}
