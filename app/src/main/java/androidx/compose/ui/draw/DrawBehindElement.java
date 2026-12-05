package androidx.compose.ui.draw;

import T.p;
import X.e;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class DrawBehindElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۱۸۶b;

    public DrawBehindElement(c cVar) {
        this.f۷۱۸۶b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && j.a(this.f۷۱۸۶b, ((DrawBehindElement) obj).f۷۱۸۶b);
    }

    public final int hashCode() {
        return this.f۷۱۸۶b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        e eVar = new e();
        eVar.f۶۶۶۴u = this.f۷۱۸۶b;
        return eVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((e) pVar).f۶۶۶۴u = this.f۷۱۸۶b;
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f۷۱۸۶b + ')';
    }
}
