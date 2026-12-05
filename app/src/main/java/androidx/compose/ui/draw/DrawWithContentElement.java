package androidx.compose.ui.draw;

import T.p;
import X.h;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class DrawWithContentElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۱۸۸b;

    public DrawWithContentElement(c cVar) {
        this.f۷۱۸۸b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithContentElement) && j.a(this.f۷۱۸۸b, ((DrawWithContentElement) obj).f۷۱۸۸b);
    }

    public final int hashCode() {
        return this.f۷۱۸۸b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        h hVar = new h();
        hVar.f۶۶۶۶u = this.f۷۱۸۸b;
        return hVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((h) pVar).f۶۶۶۶u = this.f۷۱۸۸b;
    }

    public final String toString() {
        return "DrawWithContentElement(onDraw=" + this.f۷۱۸۸b + ')';
    }
}
