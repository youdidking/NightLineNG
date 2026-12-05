package androidx.compose.ui.graphics;

import E.C0;
import T.p;
import p۰۰۱a0.K;
import p۰۰۱a0.O;
import p۰۰۱a0.P;
import p۰۰۱a0.S;
import p۰۰۱a0.u;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;
import p۰۶۲s0.b0;

/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۲۱۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۷۲۱۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۷۲۱۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۷۲۱۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۷۲۱۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f۷۲۲۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۷۲۲۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f۷۲۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f۷۲۲۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f۷۲۲۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f۷۲۲۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final O f۷۲۲۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f۷۲۲۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f۷۲۲۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f۷۲۲۹p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f۷۲۳۰q;

    public GraphicsLayerElement(float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, long j3, O o3, boolean z3, long j4, long j5, int i3) {
        this.f۷۲۱۵b = f3;
        this.f۷۲۱۶c = f4;
        this.f۷۲۱۷d = f5;
        this.f۷۲۱۸e = f6;
        this.f۷۲۱۹f = f7;
        this.f۷۲۲۰g = f8;
        this.f۷۲۲۱h = f9;
        this.f۷۲۲۲i = f10;
        this.f۷۲۲۳j = f11;
        this.f۷۲۲۴k = f12;
        this.f۷۲۲۵l = j3;
        this.f۷۲۲۶m = o3;
        this.f۷۲۲۷n = z3;
        this.f۷۲۲۸o = j4;
        this.f۷۲۲۹p = j5;
        this.f۷۲۳۰q = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.f۷۲۱۵b, graphicsLayerElement.f۷۲۱۵b) == 0 && Float.compare(this.f۷۲۱۶c, graphicsLayerElement.f۷۲۱۶c) == 0 && Float.compare(this.f۷۲۱۷d, graphicsLayerElement.f۷۲۱۷d) == 0 && Float.compare(this.f۷۲۱۸e, graphicsLayerElement.f۷۲۱۸e) == 0 && Float.compare(this.f۷۲۱۹f, graphicsLayerElement.f۷۲۱۹f) == 0 && Float.compare(this.f۷۲۲۰g, graphicsLayerElement.f۷۲۲۰g) == 0 && Float.compare(this.f۷۲۲۱h, graphicsLayerElement.f۷۲۲۱h) == 0 && Float.compare(this.f۷۲۲۲i, graphicsLayerElement.f۷۲۲۲i) == 0 && Float.compare(this.f۷۲۲۳j, graphicsLayerElement.f۷۲۲۳j) == 0 && Float.compare(this.f۷۲۲۴k, graphicsLayerElement.f۷۲۲۴k) == 0 && S.a(this.f۷۲۲۵l, graphicsLayerElement.f۷۲۲۵l) && j.a(this.f۷۲۲۶m, graphicsLayerElement.f۷۲۲۶m) && this.f۷۲۲۷n == graphicsLayerElement.f۷۲۲۷n && j.a(null, null) && u.c(this.f۷۲۲۸o, graphicsLayerElement.f۷۲۲۸o) && u.c(this.f۷۲۲۹p, graphicsLayerElement.f۷۲۲۹p) && K.p(this.f۷۲۳۰q, graphicsLayerElement.f۷۲۳۰q);
    }

    public final int hashCode() {
        int iA = H.a(this.f۷۲۲۴k, H.a(this.f۷۲۲۳j, H.a(this.f۷۲۲۲i, H.a(this.f۷۲۲۱h, H.a(this.f۷۲۲۰g, H.a(this.f۷۲۱۹f, H.a(this.f۷۲۱۸e, H.a(this.f۷۲۱۷d, H.a(this.f۷۲۱۶c, Float.hashCode(this.f۷۲۱۵b) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i3 = S.f۶۹۴۴c;
        int iC = H.c((this.f۷۲۲۶m.hashCode() + H.b(iA, 31, this.f۷۲۲۵l)) * 31, 961, this.f۷۲۲۷n);
        int i4 = u.f۶۹۸۳h;
        return Integer.hashCode(this.f۷۲۳۰q) + H.b(H.b(iC, 31, this.f۷۲۲۸o), 31, this.f۷۲۲۹p);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        P p3 = new P();
        p3.f۶۹۳۶u = this.f۷۲۱۵b;
        p3.f۶۹۳۷v = this.f۷۲۱۶c;
        p3.f۶۹۳۸w = this.f۷۲۱۷d;
        p3.f۶۹۳۹x = this.f۷۲۱۸e;
        p3.f۶۹۴۰y = this.f۷۲۱۹f;
        p3.f۶۹۴۱z = this.f۷۲۲۰g;
        p3.f۶۹۲۶A = this.f۷۲۲۱h;
        p3.f۶۹۲۷B = this.f۷۲۲۲i;
        p3.C = this.f۷۲۲۳j;
        p3.f۶۹۲۸D = this.f۷۲۲۴k;
        p3.f۶۹۲۹E = this.f۷۲۲۵l;
        p3.f۶۹۳۰F = this.f۷۲۲۶m;
        p3.f۶۹۳۱G = this.f۷۲۲۷n;
        p3.f۶۹۳۲H = this.f۷۲۲۸o;
        p3.f۶۹۳۳I = this.f۷۲۲۹p;
        p3.f۶۹۳۴J = this.f۷۲۳۰q;
        p3.f۶۹۳۵K = new C0(16, p3);
        return p3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        P p3 = (P) pVar;
        p3.f۶۹۳۶u = this.f۷۲۱۵b;
        p3.f۶۹۳۷v = this.f۷۲۱۶c;
        p3.f۶۹۳۸w = this.f۷۲۱۷d;
        p3.f۶۹۳۹x = this.f۷۲۱۸e;
        p3.f۶۹۴۰y = this.f۷۲۱۹f;
        p3.f۶۹۴۱z = this.f۷۲۲۰g;
        p3.f۶۹۲۶A = this.f۷۲۲۱h;
        p3.f۶۹۲۷B = this.f۷۲۲۲i;
        p3.C = this.f۷۲۲۳j;
        p3.f۶۹۲۸D = this.f۷۲۲۴k;
        p3.f۶۹۲۹E = this.f۷۲۲۵l;
        p3.f۶۹۳۰F = this.f۷۲۲۶m;
        p3.f۶۹۳۱G = this.f۷۲۲۷n;
        p3.f۶۹۳۲H = this.f۷۲۲۸o;
        p3.f۶۹۳۳I = this.f۷۲۲۹p;
        p3.f۶۹۳۴J = this.f۷۲۳۰q;
        b0 b0Var = AbstractC۰۷۷۲g.r(p3, 2).f۱۰۶۵۶u;
        if (b0Var != null) {
            b0Var.m1(p3.f۶۹۳۵K, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.f۷۲۱۵b);
        sb.append(", scaleY=");
        sb.append(this.f۷۲۱۶c);
        sb.append(", alpha=");
        sb.append(this.f۷۲۱۷d);
        sb.append(", translationX=");
        sb.append(this.f۷۲۱۸e);
        sb.append(", translationY=");
        sb.append(this.f۷۲۱۹f);
        sb.append(", shadowElevation=");
        sb.append(this.f۷۲۲۰g);
        sb.append(", rotationX=");
        sb.append(this.f۷۲۲۱h);
        sb.append(", rotationY=");
        sb.append(this.f۷۲۲۲i);
        sb.append(", rotationZ=");
        sb.append(this.f۷۲۲۳j);
        sb.append(", cameraDistance=");
        sb.append(this.f۷۲۲۴k);
        sb.append(", transformOrigin=");
        sb.append((Object) S.d(this.f۷۲۲۵l));
        sb.append(", shape=");
        sb.append(this.f۷۲۲۶m);
        sb.append(", clip=");
        sb.append(this.f۷۲۲۷n);
        sb.append(", renderEffect=null, ambientShadowColor=");
        H.f(this.f۷۲۲۸o, sb, ", spotShadowColor=");
        sb.append((Object) u.i(this.f۷۲۲۹p));
        sb.append(", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.f۷۲۳۰q + ')'));
        sb.append(')');
        return sb.toString();
    }
}
