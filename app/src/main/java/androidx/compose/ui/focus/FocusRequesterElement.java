package androidx.compose.ui.focus;

import T.p;
import Y.o;
import Y.q;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class FocusRequesterElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f۷۲۰۳b;

    public FocusRequesterElement(o oVar) {
        this.f۷۲۰۳b = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && j.a(this.f۷۲۰۳b, ((FocusRequesterElement) obj).f۷۲۰۳b);
    }

    public final int hashCode() {
        return this.f۷۲۰۳b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        q qVar = new q();
        qVar.f۶۷۴۶u = this.f۷۲۰۳b;
        return qVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        q qVar = (q) pVar;
        qVar.f۶۷۴۶u.f۶۷۴۵a.n(qVar);
        o oVar = this.f۷۲۰۳b;
        qVar.f۶۷۴۶u = oVar;
        oVar.f۶۷۴۵a.b(qVar);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f۷۲۰۳b + ')';
    }
}
