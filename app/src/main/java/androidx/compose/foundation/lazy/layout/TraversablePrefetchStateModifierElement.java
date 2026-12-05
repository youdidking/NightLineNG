package androidx.compose.foundation.lazy.layout;

import T.p;
import p۰۴۵m2.j;
import p۰۶۲s0.U;
import p۰۶۴t.J;
import p۰۶۴t.y;

/* JADX INFO: loaded from: classes.dex */
final class TraversablePrefetchStateModifierElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f۷۱۳۴b;

    public TraversablePrefetchStateModifierElement(y yVar) {
        this.f۷۱۳۴b = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && j.a(this.f۷۱۳۴b, ((TraversablePrefetchStateModifierElement) obj).f۷۱۳۴b);
    }

    public final int hashCode() {
        return this.f۷۱۳۴b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        y yVar = this.f۷۱۳۴b;
        J j3 = new J();
        j3.f۱۰۹۳۳u = yVar;
        return j3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((J) pVar).f۱۰۹۳۳u = this.f۷۱۳۴b;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f۷۱۳۴b + ')';
    }
}
