package androidx.compose.ui.layout;

import T.p;
import p۰۴۱l2.c;
import p۰۵۶q0.L;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class OnGloballyPositionedElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۲۴۴b;

    public OnGloballyPositionedElement(c cVar) {
        this.f۷۲۴۴b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnGloballyPositionedElement) {
            return this.f۷۲۴۴b == ((OnGloballyPositionedElement) obj).f۷۲۴۴b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f۷۲۴۴b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        L l3 = new L();
        l3.f۱۰۰۳۹u = this.f۷۲۴۴b;
        return l3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((L) pVar).f۱۰۰۳۹u = this.f۷۲۴۴b;
    }
}
