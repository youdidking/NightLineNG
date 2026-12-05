package p۰۲۱g0;

import A.k;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class p extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۴۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۴۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۲۴۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۸۲۴۹f;

    public p(float f3, float f4, float f5, float f6) {
        super(2, true, false);
        this.f۸۲۴۶c = f3;
        this.f۸۲۴۷d = f4;
        this.f۸۲۴۸e = f5;
        this.f۸۲۴۹f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f۸۲۴۶c, pVar.f۸۲۴۶c) == 0 && Float.compare(this.f۸۲۴۷d, pVar.f۸۲۴۷d) == 0 && Float.compare(this.f۸۲۴۸e, pVar.f۸۲۴۸e) == 0 && Float.compare(this.f۸۲۴۹f, pVar.f۸۲۴۹f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۴۹f) + H.a(this.f۸۲۴۸e, H.a(this.f۸۲۴۷d, Float.hashCode(this.f۸۲۴۶c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.f۸۲۴۶c);
        sb.append(", y1=");
        sb.append(this.f۸۲۴۷d);
        sb.append(", x2=");
        sb.append(this.f۸۲۴۸e);
        sb.append(", y2=");
        return k.i(sb, this.f۸۲۴۹f, ')');
    }
}
