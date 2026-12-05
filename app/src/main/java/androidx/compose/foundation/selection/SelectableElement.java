package androidx.compose.foundation.selection;

import T.p;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۵۵q.l;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;
import p۰۷۲v.b;
import p۰۸۸z0.g;

/* JADX INFO: loaded from: classes.dex */
final class SelectableElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۷۱۴۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f۷۱۵۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p۰۴۶n.U f۷۱۵۱d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۷۱۵۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f۷۱۵۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p۰۴۱l2.a f۷۱۵۴g;

    public SelectableElement(boolean z3, l lVar, boolean z4, g gVar, p۰۴۱l2.a aVar) {
        this.f۷۱۴۹b = z3;
        this.f۷۱۵۰c = lVar;
        this.f۷۱۵۲e = z4;
        this.f۷۱۵۳f = gVar;
        this.f۷۱۵۴g = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SelectableElement.class != obj.getClass()) {
            return false;
        }
        SelectableElement selectableElement = (SelectableElement) obj;
        return this.f۷۱۴۹b == selectableElement.f۷۱۴۹b && j.a(this.f۷۱۵۰c, selectableElement.f۷۱۵۰c) && j.a(this.f۷۱۵۱d, selectableElement.f۷۱۵۱d) && this.f۷۱۵۲e == selectableElement.f۷۱۵۲e && j.a(this.f۷۱۵۳f, selectableElement.f۷۱۵۳f) && this.f۷۱۵۴g == selectableElement.f۷۱۵۴g;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f۷۱۴۹b) * 31;
        l lVar = this.f۷۱۵۰c;
        int iHashCode2 = (iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31;
        p۰۴۶n.U u3 = this.f۷۱۵۱d;
        int iC = H.c((iHashCode2 + (u3 != null ? u3.hashCode() : 0)) * 31, 31, this.f۷۱۵۲e);
        g gVar = this.f۷۱۵۳f;
        return this.f۷۱۵۴g.hashCode() + ((iC + (gVar != null ? Integer.hashCode(gVar.f۱۲۳۵۸a) : 0)) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        b bVar = new b(this.f۷۱۵۰c, this.f۷۱۵۱d, this.f۷۱۵۲e, null, this.f۷۱۵۳f, this.f۷۱۵۴g);
        bVar.f۱۱۶۲۲O = this.f۷۱۴۹b;
        return bVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        b bVar = (b) pVar;
        boolean z3 = bVar.f۱۱۶۲۲O;
        boolean z4 = this.f۷۱۴۹b;
        if (z3 != z4) {
            bVar.f۱۱۶۲۲O = z4;
            AbstractC۰۷۷۲g.o(bVar);
        }
        bVar.O0(this.f۷۱۵۰c, this.f۷۱۵۱d, this.f۷۱۵۲e, null, this.f۷۱۵۳f, this.f۷۱۵۴g);
    }
}
