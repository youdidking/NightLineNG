package p۰۲۱g0;

import A.k;
import p۰۳۸l.H;

/* JADX INFO: renamed from: g0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۵۹i extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۲۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۲۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۲۲۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۸۲۲۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f۸۲۲۷g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۸۲۲۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f۸۲۲۹i;

    public C۰۵۵۹i(float f3, float f4, float f5, boolean z3, boolean z4, float f6, float f7) {
        super(3, false, false);
        this.f۸۲۲۳c = f3;
        this.f۸۲۲۴d = f4;
        this.f۸۲۲۵e = f5;
        this.f۸۲۲۶f = z3;
        this.f۸۲۲۷g = z4;
        this.f۸۲۲۸h = f6;
        this.f۸۲۲۹i = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۵۵۹i)) {
            return false;
        }
        C۰۵۵۹i r5 = (C۰۵۵۹i) obj;
        return Float.compare(this.f۸۲۲۳c, r5.f۸۲۲۳c) == 0 && Float.compare(this.f۸۲۲۴d, r5.f۸۲۲۴d) == 0 && Float.compare(this.f۸۲۲۵e, r5.f۸۲۲۵e) == 0 && this.f۸۲۲۶f == r5.f۸۲۲۶f && this.f۸۲۲۷g == r5.f۸۲۲۷g && Float.compare(this.f۸۲۲۸h, r5.f۸۲۲۸h) == 0 && Float.compare(this.f۸۲۲۹i, r5.f۸۲۲۹i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۲۹i) + H.a(this.f۸۲۲۸h, H.c(H.c(H.a(this.f۸۲۲۵e, H.a(this.f۸۲۲۴d, Float.hashCode(this.f۸۲۲۳c) * 31, 31), 31), 31, this.f۸۲۲۶f), 31, this.f۸۲۲۷g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.f۸۲۲۳c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f۸۲۲۴d);
        sb.append(", theta=");
        sb.append(this.f۸۲۲۵e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f۸۲۲۶f);
        sb.append(", isPositiveArc=");
        sb.append(this.f۸۲۲۷g);
        sb.append(", arcStartX=");
        sb.append(this.f۸۲۲۸h);
        sb.append(", arcStartY=");
        return k.i(sb, this.f۸۲۲۹i, ')');
    }
}
