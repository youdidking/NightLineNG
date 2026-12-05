package androidx.compose.foundation.lazy.layout;

import T.p;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۵۴p.X;
import p۰۶۱s.d;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;
import p۰۶۴t.D;

/* JADX INFO: loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۴۱l2.a f۷۱۲۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f۷۱۳۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X f۷۱۳۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۷۱۳۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۷۱۳۳f;

    public LazyLayoutSemanticsModifier(p۰۶۳s2.c cVar, d dVar, X x3, boolean z3, boolean z4) {
        this.f۷۱۲۹b = cVar;
        this.f۷۱۳۰c = dVar;
        this.f۷۱۳۱d = x3;
        this.f۷۱۳۲e = z3;
        this.f۷۱۳۳f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.f۷۱۲۹b == lazyLayoutSemanticsModifier.f۷۱۲۹b && j.a(this.f۷۱۳۰c, lazyLayoutSemanticsModifier.f۷۱۳۰c) && this.f۷۱۳۱d == lazyLayoutSemanticsModifier.f۷۱۳۱d && this.f۷۱۳۲e == lazyLayoutSemanticsModifier.f۷۱۳۲e && this.f۷۱۳۳f == lazyLayoutSemanticsModifier.f۷۱۳۳f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۷۱۳۳f) + H.c((this.f۷۱۳۱d.hashCode() + ((this.f۷۱۳۰c.hashCode() + (this.f۷۱۲۹b.hashCode() * 31)) * 31)) * 31, 31, this.f۷۱۳۲e);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new D((p۰۶۳s2.c) this.f۷۱۲۹b, this.f۷۱۳۰c, this.f۷۱۳۱d, this.f۷۱۳۲e, this.f۷۱۳۳f);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        D d3 = (D) pVar;
        d3.f۱۰۹۰۷u = this.f۷۱۲۹b;
        d3.f۱۰۹۰۸v = this.f۷۱۳۰c;
        X x3 = d3.f۱۰۹۰۹w;
        X x4 = this.f۷۱۳۱d;
        if (x3 != x4) {
            d3.f۱۰۹۰۹w = x4;
            AbstractC۰۷۷۲g.o(d3);
        }
        boolean z3 = d3.f۱۰۹۱۰x;
        boolean z4 = this.f۷۱۳۲e;
        boolean z5 = this.f۷۱۳۳f;
        if (z3 == z4 && d3.f۱۰۹۱۱y == z5) {
            return;
        }
        d3.f۱۰۹۱۰x = z4;
        d3.f۱۰۹۱۱y = z5;
        d3.I0();
        AbstractC۰۷۷۲g.o(d3);
    }
}
