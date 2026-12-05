package androidx.compose.foundation.layout;

import T.p;
import p۰۵۸r.K;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class OffsetPxElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۴۱l2.c f۷۱۰۵b;

    public OffsetPxElement(p۰۴۱l2.c cVar) {
        this.f۷۱۰۵b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetPxElement offsetPxElement = obj instanceof OffsetPxElement ? (OffsetPxElement) obj : null;
        return offsetPxElement != null && this.f۷۱۰۵b == offsetPxElement.f۷۱۰۵b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f۷۱۰۵b.hashCode() * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        K k2 = new K();
        k2.f۱۰۱۵۴u = this.f۷۱۰۵b;
        k2.f۱۰۱۵۵v = true;
        return k2;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        K k2 = (K) pVar;
        k2.f۱۰۱۵۴u = this.f۷۱۰۵b;
        k2.f۱۰۱۵۵v = true;
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.f۷۱۰۵b + ", rtlAware=true)";
    }
}
