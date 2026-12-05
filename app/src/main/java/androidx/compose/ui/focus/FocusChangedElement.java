package androidx.compose.ui.focus;

import T.p;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class FocusChangedElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۲۰۰b;

    public FocusChangedElement(c cVar) {
        this.f۷۲۰۰b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && j.a(this.f۷۲۰۰b, ((FocusChangedElement) obj).f۷۲۰۰b);
    }

    public final int hashCode() {
        return this.f۷۲۰۰b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        Y.a aVar = new Y.a();
        aVar.f۶۷۰۹u = this.f۷۲۰۰b;
        return aVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((Y.a) pVar).f۶۷۰۹u = this.f۷۲۰۰b;
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.f۷۲۰۰b + ')';
    }
}
