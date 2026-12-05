package androidx.compose.foundation.layout;

import T.g;
import T.p;
import p۰۴۵m2.j;
import p۰۵۸r.B;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
public final class HorizontalAlignElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T.c f۷۰۹۹b;

    public HorizontalAlignElement(g gVar) {
        this.f۷۰۹۹b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return j.a(this.f۷۰۹۹b, horizontalAlignElement.f۷۰۹۹b);
    }

    public final int hashCode() {
        return this.f۷۰۹۹b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        B b3 = new B();
        b3.f۱۰۱۲۹u = this.f۷۰۹۹b;
        return b3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((B) pVar).f۱۰۱۲۹u = this.f۷۰۹۹b;
    }
}
