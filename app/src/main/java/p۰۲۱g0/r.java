package p۰۲۱g0;

import A.k;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class r extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۵۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۵۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۲۵۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۸۲۵۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f۸۲۵۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۸۲۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f۸۲۵۸i;

    public r(float f3, float f4, float f5, boolean z3, boolean z4, float f6, float f7) {
        super(3, false, false);
        this.f۸۲۵۲c = f3;
        this.f۸۲۵۳d = f4;
        this.f۸۲۵۴e = f5;
        this.f۸۲۵۵f = z3;
        this.f۸۲۵۶g = z4;
        this.f۸۲۵۷h = f6;
        this.f۸۲۵۸i = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f۸۲۵۲c, rVar.f۸۲۵۲c) == 0 && Float.compare(this.f۸۲۵۳d, rVar.f۸۲۵۳d) == 0 && Float.compare(this.f۸۲۵۴e, rVar.f۸۲۵۴e) == 0 && this.f۸۲۵۵f == rVar.f۸۲۵۵f && this.f۸۲۵۶g == rVar.f۸۲۵۶g && Float.compare(this.f۸۲۵۷h, rVar.f۸۲۵۷h) == 0 && Float.compare(this.f۸۲۵۸i, rVar.f۸۲۵۸i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۵۸i) + H.a(this.f۸۲۵۷h, H.c(H.c(H.a(this.f۸۲۵۴e, H.a(this.f۸۲۵۳d, Float.hashCode(this.f۸۲۵۲c) * 31, 31), 31), 31, this.f۸۲۵۵f), 31, this.f۸۲۵۶g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.f۸۲۵۲c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f۸۲۵۳d);
        sb.append(", theta=");
        sb.append(this.f۸۲۵۴e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f۸۲۵۵f);
        sb.append(", isPositiveArc=");
        sb.append(this.f۸۲۵۶g);
        sb.append(", arcStartDx=");
        sb.append(this.f۸۲۵۷h);
        sb.append(", arcStartDy=");
        return k.i(sb, this.f۸۲۵۸i, ')');
    }
}
