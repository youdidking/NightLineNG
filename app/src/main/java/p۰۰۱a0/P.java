package p۰۰۱a0;

import B.C۰۰۲۶x;
import E.C0;
import T.p;
import Z1.x;
import p۰۳۸l.H;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: loaded from: classes.dex */
public final class P extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f۶۹۲۶A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f۶۹۲۷B;
    public float C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public float f۶۹۲۸D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f۶۹۲۹E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public O f۶۹۳۰F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f۶۹۳۱G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f۶۹۳۲H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f۶۹۳۳I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f۶۹۳۴J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C0 f۶۹۳۵K;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f۶۹۳۶u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f۶۹۳۷v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f۶۹۳۸w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f۶۹۳۹x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f۶۹۴۰y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f۶۹۴۱z;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        p۰۵۶q0.P pA = g3.a(j4);
        return j3.v0(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i, x.f۶۸۷۸h, new C۰۰۲۶x(pA, 18, this));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.f۶۹۳۶u);
        sb.append(", scaleY=");
        sb.append(this.f۶۹۳۷v);
        sb.append(", alpha = ");
        sb.append(this.f۶۹۳۸w);
        sb.append(", translationX=");
        sb.append(this.f۶۹۳۹x);
        sb.append(", translationY=");
        sb.append(this.f۶۹۴۰y);
        sb.append(", shadowElevation=");
        sb.append(this.f۶۹۴۱z);
        sb.append(", rotationX=");
        sb.append(this.f۶۹۲۶A);
        sb.append(", rotationY=");
        sb.append(this.f۶۹۲۷B);
        sb.append(", rotationZ=");
        sb.append(this.C);
        sb.append(", cameraDistance=");
        sb.append(this.f۶۹۲۸D);
        sb.append(", transformOrigin=");
        sb.append((Object) S.d(this.f۶۹۲۹E));
        sb.append(", shape=");
        sb.append(this.f۶۹۳۰F);
        sb.append(", clip=");
        sb.append(this.f۶۹۳۱G);
        sb.append(", renderEffect=null, ambientShadowColor=");
        H.f(this.f۶۹۳۲H, sb, ", spotShadowColor=");
        H.f(this.f۶۹۳۳I, sb, ", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.f۶۹۳۴J + ')'));
        sb.append(')');
        return sb.toString();
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }
}
