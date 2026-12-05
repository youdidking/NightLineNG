package androidx.compose.animation;

import T.p;
import p۰۳۸l.D;
import p۰۳۸l.E;
import p۰۳۸l.F;
import p۰۳۸l.w;
import p۰۴۲m.a0;
import p۰۴۲m.g0;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class EnterExitTransitionElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f۷۰۲۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f۷۰۲۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E f۷۰۲۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F f۷۰۲۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p۰۴۱l2.a f۷۰۲۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f۷۰۲۸g;

    public EnterExitTransitionElement(g0 g0Var, a0 a0Var, E e3, F f3, p۰۴۱l2.a aVar, w wVar) {
        this.f۷۰۲۳b = g0Var;
        this.f۷۰۲۴c = a0Var;
        this.f۷۰۲۵d = e3;
        this.f۷۰۲۶e = f3;
        this.f۷۰۲۷f = aVar;
        this.f۷۰۲۸g = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return j.a(this.f۷۰۲۳b, enterExitTransitionElement.f۷۰۲۳b) && j.a(null, null) && j.a(null, null) && j.a(this.f۷۰۲۴c, enterExitTransitionElement.f۷۰۲۴c) && j.a(this.f۷۰۲۵d, enterExitTransitionElement.f۷۰۲۵d) && j.a(this.f۷۰۲۶e, enterExitTransitionElement.f۷۰۲۶e) && j.a(this.f۷۰۲۷f, enterExitTransitionElement.f۷۰۲۷f) && j.a(this.f۷۰۲۸g, enterExitTransitionElement.f۷۰۲۸g);
    }

    public final int hashCode() {
        int iHashCode = this.f۷۰۲۳b.hashCode() * 29791;
        a0 a0Var = this.f۷۰۲۴c;
        return this.f۷۰۲۸g.hashCode() + ((this.f۷۰۲۷f.hashCode() + ((this.f۷۰۲۶e.f۸۷۵۵a.hashCode() + ((this.f۷۰۲۵d.f۸۷۵۲a.hashCode() + ((iHashCode + (a0Var == null ? 0 : a0Var.hashCode())) * 31)) * 31)) * 31)) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        E e3 = this.f۷۰۲۵d;
        F f3 = this.f۷۰۲۶e;
        return new D(this.f۷۰۲۳b, this.f۷۰۲۴c, e3, f3, this.f۷۰۲۷f, this.f۷۰۲۸g);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        D d3 = (D) pVar;
        d3.f۸۷۴۵u = this.f۷۰۲۳b;
        d3.f۸۷۴۶v = null;
        d3.f۸۷۴۷w = null;
        d3.f۸۷۴۸x = this.f۷۰۲۴c;
        d3.f۸۷۴۹y = this.f۷۰۲۵d;
        d3.f۸۷۵۰z = this.f۷۰۲۶e;
        d3.f۸۷۴۰A = this.f۷۰۲۷f;
        d3.f۸۷۴۱B = this.f۷۰۲۸g;
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.f۷۰۲۳b + ", sizeAnimation=null, offsetAnimation=null, slideAnimation=" + this.f۷۰۲۴c + ", enter=" + this.f۷۰۲۵d + ", exit=" + this.f۷۰۲۶e + ", isEnabled=" + this.f۷۰۲۷f + ", graphicsLayerBlock=" + this.f۷۰۲۸g + ')';
    }
}
