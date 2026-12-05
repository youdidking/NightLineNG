package p۰۲۱g0;

import A.k;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class x extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۷۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۷۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۲۷۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۸۲۷۷f;

    public x(float f3, float f4, float f5, float f6) {
        super(2, true, false);
        this.f۸۲۷۴c = f3;
        this.f۸۲۷۵d = f4;
        this.f۸۲۷۶e = f5;
        this.f۸۲۷۷f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Float.compare(this.f۸۲۷۴c, xVar.f۸۲۷۴c) == 0 && Float.compare(this.f۸۲۷۵d, xVar.f۸۲۷۵d) == 0 && Float.compare(this.f۸۲۷۶e, xVar.f۸۲۷۶e) == 0 && Float.compare(this.f۸۲۷۷f, xVar.f۸۲۷۷f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۷۷f) + H.a(this.f۸۲۷۶e, H.a(this.f۸۲۷۵d, Float.hashCode(this.f۸۲۷۴c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.f۸۲۷۴c);
        sb.append(", dy1=");
        sb.append(this.f۸۲۷۵d);
        sb.append(", dx2=");
        sb.append(this.f۸۲۷۶e);
        sb.append(", dy2=");
        return k.i(sb, this.f۸۲۷۷f, ')');
    }
}
