package androidx.compose.foundation;

import T.p;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۴۶n.p0;
import p۰۴۶n.s0;
import p۰۵۴p.C۰۶۸۹m;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class ScrollSemanticsElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s0 f۷۰۵۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۷۰۵۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۶۸۹m f۷۰۵۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۷۰۵۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۷۰۵۹f = true;

    public ScrollSemanticsElement(s0 s0Var, boolean z3, C۰۶۸۹m r3, boolean z4) {
        this.f۷۰۵۵b = s0Var;
        this.f۷۰۵۶c = z3;
        this.f۷۰۵۷d = r3;
        this.f۷۰۵۸e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return j.a(this.f۷۰۵۵b, scrollSemanticsElement.f۷۰۵۵b) && this.f۷۰۵۶c == scrollSemanticsElement.f۷۰۵۶c && j.a(this.f۷۰۵۷d, scrollSemanticsElement.f۷۰۵۷d) && this.f۷۰۵۸e == scrollSemanticsElement.f۷۰۵۸e && this.f۷۰۵۹f == scrollSemanticsElement.f۷۰۵۹f;
    }

    public final int hashCode() {
        int iC = H.c(this.f۷۰۵۵b.hashCode() * 31, 31, this.f۷۰۵۶c);
        C۰۶۸۹m r3 = this.f۷۰۵۷d;
        return Boolean.hashCode(this.f۷۰۵۹f) + H.c((iC + (r3 == null ? 0 : r3.hashCode())) * 31, 31, this.f۷۰۵۸e);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        p0 p0Var = new p0();
        p0Var.f۹۴۷۵u = this.f۷۰۵۵b;
        p0Var.f۹۴۷۶v = this.f۷۰۵۶c;
        p0Var.f۹۴۷۷w = this.f۷۰۵۹f;
        return p0Var;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        p0 p0Var = (p0) pVar;
        p0Var.f۹۴۷۵u = this.f۷۰۵۵b;
        p0Var.f۹۴۷۶v = this.f۷۰۵۶c;
        p0Var.f۹۴۷۷w = this.f۷۰۵۹f;
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.f۷۰۵۵b + ", reverseScrolling=" + this.f۷۰۵۶c + ", flingBehavior=" + this.f۷۰۵۷d + ", isScrollable=" + this.f۷۰۵۸e + ", isVertical=" + this.f۷۰۵۹f + ')';
    }
}
