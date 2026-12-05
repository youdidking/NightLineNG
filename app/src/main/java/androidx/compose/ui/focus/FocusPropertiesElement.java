package androidx.compose.ui.focus;

import T.p;
import Y.l;
import Y.n;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class FocusPropertiesElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f۷۲۰۲b;

    public FocusPropertiesElement(l lVar) {
        this.f۷۲۰۲b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && j.a(this.f۷۲۰۲b, ((FocusPropertiesElement) obj).f۷۲۰۲b);
    }

    public final int hashCode() {
        return this.f۷۲۰۲b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        n nVar = new n();
        nVar.f۶۷۴۲u = this.f۷۲۰۲b;
        return nVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((n) pVar).f۶۷۴۲u = this.f۷۲۰۲b;
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f۷۲۰۲b + ')';
    }
}
