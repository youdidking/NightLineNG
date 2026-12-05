package androidx.compose.ui.semantics;

import E.C۰۱۰۰n;
import T.p;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.U;
import p۰۸۸z0.k;

/* JADX INFO: loaded from: classes.dex */
public final class ClearAndSetSemanticsElement extends U implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۲۵۵b = C۰۱۰۰n.f۱۵۷۹n;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClearAndSetSemanticsElement) && j.a(this.f۷۲۵۵b, ((ClearAndSetSemanticsElement) obj).f۷۲۵۵b);
    }

    public final int hashCode() {
        return this.f۷۲۵۵b.hashCode();
    }

    @Override // p۰۸۸z0.k
    public final p۰۸۸z0.j k() {
        p۰۸۸z0.j jVar = new p۰۸۸z0.j();
        jVar.f۱۲۳۹۰i = false;
        jVar.f۱۲۳۹۱j = true;
        this.f۷۲۵۵b.i(jVar);
        return jVar;
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new p۰۸۸z0.c(false, true, this.f۷۲۵۵b);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((p۰۸۸z0.c) pVar).f۱۲۳۵۳w = this.f۷۲۵۵b;
    }

    public final String toString() {
        return "ClearAndSetSemanticsElement(properties=" + this.f۷۲۵۵b + ')';
    }
}
