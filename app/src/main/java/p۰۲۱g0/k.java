package p۰۲۱g0;

import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class k extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۳۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۳۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۲۳۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۸۲۳۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f۸۲۳۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۸۲۳۶h;

    public k(float f3, float f4, float f5, float f6, float f7, float f8) {
        super(2, true, false);
        this.f۸۲۳۱c = f3;
        this.f۸۲۳۲d = f4;
        this.f۸۲۳۳e = f5;
        this.f۸۲۳۴f = f6;
        this.f۸۲۳۵g = f7;
        this.f۸۲۳۶h = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f۸۲۳۱c, kVar.f۸۲۳۱c) == 0 && Float.compare(this.f۸۲۳۲d, kVar.f۸۲۳۲d) == 0 && Float.compare(this.f۸۲۳۳e, kVar.f۸۲۳۳e) == 0 && Float.compare(this.f۸۲۳۴f, kVar.f۸۲۳۴f) == 0 && Float.compare(this.f۸۲۳۵g, kVar.f۸۲۳۵g) == 0 && Float.compare(this.f۸۲۳۶h, kVar.f۸۲۳۶h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۳۶h) + H.a(this.f۸۲۳۵g, H.a(this.f۸۲۳۴f, H.a(this.f۸۲۳۳e, H.a(this.f۸۲۳۲d, Float.hashCode(this.f۸۲۳۱c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.f۸۲۳۱c);
        sb.append(", y1=");
        sb.append(this.f۸۲۳۲d);
        sb.append(", x2=");
        sb.append(this.f۸۲۳۳e);
        sb.append(", y2=");
        sb.append(this.f۸۲۳۴f);
        sb.append(", x3=");
        sb.append(this.f۸۲۳۵g);
        sb.append(", y3=");
        return A.k.i(sb, this.f۸۲۳۶h, ')');
    }
}
