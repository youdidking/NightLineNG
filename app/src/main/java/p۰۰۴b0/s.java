package p۰۰۴b0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۷۷۸۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۷۸۹b;

    public s(float f3, float f4) {
        this.f۷۷۸۸a = f3;
        this.f۷۷۸۹b = f4;
    }

    public final float[] a() {
        float f3 = this.f۷۷۸۸a;
        float f4 = this.f۷۷۸۹b;
        return new float[]{f3 / f4, 1.0f, ((1.0f - f3) - f4) / f4};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f۷۷۸۸a, sVar.f۷۷۸۸a) == 0 && Float.compare(this.f۷۷۸۹b, sVar.f۷۷۸۹b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۷۷۸۹b) + (Float.hashCode(this.f۷۷۸۸a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.f۷۷۸۸a);
        sb.append(", y=");
        return k.i(sb, this.f۷۷۸۹b, ')');
    }
}
