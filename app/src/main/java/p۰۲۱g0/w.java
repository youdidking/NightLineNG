package p۰۲۱g0;

import A.k;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class w extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۷۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۷۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۲۷۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۸۲۷۳f;

    public w(float f3, float f4, float f5, float f6) {
        super(1, false, true);
        this.f۸۲۷۰c = f3;
        this.f۸۲۷۱d = f4;
        this.f۸۲۷۲e = f5;
        this.f۸۲۷۳f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Float.compare(this.f۸۲۷۰c, wVar.f۸۲۷۰c) == 0 && Float.compare(this.f۸۲۷۱d, wVar.f۸۲۷۱d) == 0 && Float.compare(this.f۸۲۷۲e, wVar.f۸۲۷۲e) == 0 && Float.compare(this.f۸۲۷۳f, wVar.f۸۲۷۳f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۷۳f) + H.a(this.f۸۲۷۲e, H.a(this.f۸۲۷۱d, Float.hashCode(this.f۸۲۷۰c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
        sb.append(this.f۸۲۷۰c);
        sb.append(", dy1=");
        sb.append(this.f۸۲۷۱d);
        sb.append(", dx2=");
        sb.append(this.f۸۲۷۲e);
        sb.append(", dy2=");
        return k.i(sb, this.f۸۲۷۳f, ')');
    }
}
