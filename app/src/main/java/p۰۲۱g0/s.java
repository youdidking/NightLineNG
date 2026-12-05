package p۰۲۱g0;

import A.k;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class s extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۵۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۶۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۲۶۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۸۲۶۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f۸۲۶۳g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۸۲۶۴h;

    public s(float f3, float f4, float f5, float f6, float f7, float f8) {
        super(2, true, false);
        this.f۸۲۵۹c = f3;
        this.f۸۲۶۰d = f4;
        this.f۸۲۶۱e = f5;
        this.f۸۲۶۲f = f6;
        this.f۸۲۶۳g = f7;
        this.f۸۲۶۴h = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f۸۲۵۹c, sVar.f۸۲۵۹c) == 0 && Float.compare(this.f۸۲۶۰d, sVar.f۸۲۶۰d) == 0 && Float.compare(this.f۸۲۶۱e, sVar.f۸۲۶۱e) == 0 && Float.compare(this.f۸۲۶۲f, sVar.f۸۲۶۲f) == 0 && Float.compare(this.f۸۲۶۳g, sVar.f۸۲۶۳g) == 0 && Float.compare(this.f۸۲۶۴h, sVar.f۸۲۶۴h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۶۴h) + H.a(this.f۸۲۶۳g, H.a(this.f۸۲۶۲f, H.a(this.f۸۲۶۱e, H.a(this.f۸۲۶۰d, Float.hashCode(this.f۸۲۵۹c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.f۸۲۵۹c);
        sb.append(", dy1=");
        sb.append(this.f۸۲۶۰d);
        sb.append(", dx2=");
        sb.append(this.f۸۲۶۱e);
        sb.append(", dy2=");
        sb.append(this.f۸۲۶۲f);
        sb.append(", dx3=");
        sb.append(this.f۸۲۶۳g);
        sb.append(", dy3=");
        return k.i(sb, this.f۸۲۶۴h, ')');
    }
}
