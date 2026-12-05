package androidx.compose.foundation;

import T.p;
import p۰۴۵m2.j;
import p۰۴۶n.J;
import p۰۵۵q.l;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class FocusableElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f۷۰۴۲b;

    public FocusableElement(l lVar) {
        this.f۷۰۴۲b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return j.a(this.f۷۰۴۲b, ((FocusableElement) obj).f۷۰۴۲b);
        }
        return false;
    }

    public final int hashCode() {
        l lVar = this.f۷۰۴۲b;
        if (lVar != null) {
            return lVar.hashCode();
        }
        return 0;
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new J(this.f۷۰۴۲b);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((J) pVar).L0(this.f۷۰۴۲b);
    }
}
