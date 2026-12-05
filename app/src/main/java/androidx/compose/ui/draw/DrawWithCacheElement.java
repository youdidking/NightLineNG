package androidx.compose.ui.draw;

import T.p;
import X.b;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class DrawWithCacheElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۱۸۷b;

    public DrawWithCacheElement(c cVar) {
        this.f۷۱۸۷b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithCacheElement) && j.a(this.f۷۱۸۷b, ((DrawWithCacheElement) obj).f۷۱۸۷b);
    }

    public final int hashCode() {
        return this.f۷۱۸۷b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new b(new X.c(), this.f۷۱۸۷b);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        b bVar = (b) pVar;
        bVar.f۶۶۶۱w = this.f۷۱۸۷b;
        bVar.I0();
    }

    public final String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.f۷۱۸۷b + ')';
    }
}
