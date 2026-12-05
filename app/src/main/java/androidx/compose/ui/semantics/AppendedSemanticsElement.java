package androidx.compose.ui.semantics;

import T.p;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.U;
import p۰۸۸z0.k;

/* JADX INFO: loaded from: classes.dex */
public final class AppendedSemanticsElement extends U implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۷۲۵۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f۷۲۵۴c;

    public AppendedSemanticsElement(c cVar, boolean z3) {
        this.f۷۲۵۳b = z3;
        this.f۷۲۵۴c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f۷۲۵۳b == appendedSemanticsElement.f۷۲۵۳b && j.a(this.f۷۲۵۴c, appendedSemanticsElement.f۷۲۵۴c);
    }

    public final int hashCode() {
        return this.f۷۲۵۴c.hashCode() + (Boolean.hashCode(this.f۷۲۵۳b) * 31);
    }

    @Override // p۰۸۸z0.k
    public final p۰۸۸z0.j k() {
        p۰۸۸z0.j jVar = new p۰۸۸z0.j();
        jVar.f۱۲۳۹۰i = this.f۷۲۵۳b;
        this.f۷۲۵۴c.i(jVar);
        return jVar;
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new p۰۸۸z0.c(this.f۷۲۵۳b, false, this.f۷۲۵۴c);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        p۰۸۸z0.c cVar = (p۰۸۸z0.c) pVar;
        cVar.f۱۲۳۵۱u = this.f۷۲۵۳b;
        cVar.f۱۲۳۵۳w = this.f۷۲۵۴c;
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f۷۲۵۳b + ", properties=" + this.f۷۲۵۴c + ')';
    }
}
