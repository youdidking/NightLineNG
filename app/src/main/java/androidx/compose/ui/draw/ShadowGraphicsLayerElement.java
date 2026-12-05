package androidx.compose.ui.draw;

import E.C0;
import N0.e;
import T.p;
import p۰۰۱a0.C۰۴۵۸o;
import p۰۰۱a0.O;
import p۰۰۱a0.u;
import p۰۳۸l.H;
import p۰۵۰o.j;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;
import p۰۶۲s0.b0;

/* JADX INFO: loaded from: classes.dex */
public final class ShadowGraphicsLayerElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۱۹۵b = j.f۹۵۸۱d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O f۷۱۹۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۷۱۹۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f۷۱۹۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f۷۱۹۹f;

    public ShadowGraphicsLayerElement(O o3, boolean z3, long j3, long j4) {
        this.f۷۱۹۶c = o3;
        this.f۷۱۹۷d = z3;
        this.f۷۱۹۸e = j3;
        this.f۷۱۹۹f = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return e.a(this.f۷۱۹۵b, shadowGraphicsLayerElement.f۷۱۹۵b) && p۰۴۵m2.j.a(this.f۷۱۹۶c, shadowGraphicsLayerElement.f۷۱۹۶c) && this.f۷۱۹۷d == shadowGraphicsLayerElement.f۷۱۹۷d && u.c(this.f۷۱۹۸e, shadowGraphicsLayerElement.f۷۱۹۸e) && u.c(this.f۷۱۹۹f, shadowGraphicsLayerElement.f۷۱۹۹f);
    }

    public final int hashCode() {
        int iC = H.c((this.f۷۱۹۶c.hashCode() + (Float.hashCode(this.f۷۱۹۵b) * 31)) * 31, 31, this.f۷۱۹۷d);
        int i3 = u.f۶۹۸۳h;
        return Long.hashCode(this.f۷۱۹۹f) + H.b(iC, 31, this.f۷۱۹۸e);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new C۰۴۵۸o(new C0(13, this));
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        C۰۴۵۸o r3 = (C۰۴۵۸o) pVar;
        r3.f۶۹۷۱u = new C0(13, this);
        b0 b0Var = AbstractC۰۷۷۲g.r(r3, 2).f۱۰۶۵۶u;
        if (b0Var != null) {
            b0Var.m1(r3.f۶۹۷۱u, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) e.b(this.f۷۱۹۵b));
        sb.append(", shape=");
        sb.append(this.f۷۱۹۶c);
        sb.append(", clip=");
        sb.append(this.f۷۱۹۷d);
        sb.append(", ambientColor=");
        H.f(this.f۷۱۹۸e, sb, ", spotColor=");
        sb.append((Object) u.i(this.f۷۱۹۹f));
        sb.append(')');
        return sb.toString();
    }
}
