package androidx.compose.foundation;

import T.p;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۴۶n.s0;
import p۰۴۶n.t0;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLayoutElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s0 f۷۰۶۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۷۰۶۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۷۰۶۲d = true;

    public ScrollingLayoutElement(s0 s0Var, boolean z3) {
        this.f۷۰۶۰b = s0Var;
        this.f۷۰۶۱c = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return j.a(this.f۷۰۶۰b, scrollingLayoutElement.f۷۰۶۰b) && this.f۷۰۶۱c == scrollingLayoutElement.f۷۰۶۱c && this.f۷۰۶۲d == scrollingLayoutElement.f۷۰۶۲d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۷۰۶۲d) + H.c(this.f۷۰۶۰b.hashCode() * 31, 31, this.f۷۰۶۱c);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        t0 t0Var = new t0();
        t0Var.f۹۵۰۹u = this.f۷۰۶۰b;
        t0Var.f۹۵۱۰v = this.f۷۰۶۱c;
        t0Var.f۹۵۱۱w = this.f۷۰۶۲d;
        return t0Var;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        t0 t0Var = (t0) pVar;
        t0Var.f۹۵۰۹u = this.f۷۰۶۰b;
        t0Var.f۹۵۱۰v = this.f۷۰۶۱c;
        t0Var.f۹۵۱۱w = this.f۷۰۶۲d;
    }
}
