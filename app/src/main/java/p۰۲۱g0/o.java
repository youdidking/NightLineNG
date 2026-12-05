package p۰۲۱g0;

import A.k;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class o extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۴۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۴۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۲۴۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۸۲۴۵f;

    public o(float f3, float f4, float f5, float f6) {
        super(1, false, true);
        this.f۸۲۴۲c = f3;
        this.f۸۲۴۳d = f4;
        this.f۸۲۴۴e = f5;
        this.f۸۲۴۵f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.f۸۲۴۲c, oVar.f۸۲۴۲c) == 0 && Float.compare(this.f۸۲۴۳d, oVar.f۸۲۴۳d) == 0 && Float.compare(this.f۸۲۴۴e, oVar.f۸۲۴۴e) == 0 && Float.compare(this.f۸۲۴۵f, oVar.f۸۲۴۵f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۴۵f) + H.a(this.f۸۲۴۴e, H.a(this.f۸۲۴۳d, Float.hashCode(this.f۸۲۴۲c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuadTo(x1=");
        sb.append(this.f۸۲۴۲c);
        sb.append(", y1=");
        sb.append(this.f۸۲۴۳d);
        sb.append(", x2=");
        sb.append(this.f۸۲۴۴e);
        sb.append(", y2=");
        return k.i(sb, this.f۸۲۴۵f, ')');
    }
}
