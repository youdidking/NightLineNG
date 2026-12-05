package androidx.compose.ui.layout;

import T.p;
import p۰۴۱l2.f;
import p۰۴۵m2.j;
import p۰۵۶q0.C۰۷۳۵u;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class LayoutElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f۷۲۴۲b;

    public LayoutElement(f fVar) {
        this.f۷۲۴۲b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && j.a(this.f۷۲۴۲b, ((LayoutElement) obj).f۷۲۴۲b);
    }

    public final int hashCode() {
        return this.f۷۲۴۲b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        C۰۷۳۵u r3 = new C۰۷۳۵u();
        r3.f۱۰۰۹۸u = this.f۷۲۴۲b;
        return r3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((C۰۷۳۵u) pVar).f۱۰۰۹۸u = this.f۷۲۴۲b;
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f۷۲۴۲b + ')';
    }
}
