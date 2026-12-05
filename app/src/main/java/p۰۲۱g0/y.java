package p۰۲۱g0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class y extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۷۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۷۹d;

    public y(float f3, float f4) {
        super(1, false, true);
        this.f۸۲۷۸c = f3;
        this.f۸۲۷۹d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Float.compare(this.f۸۲۷۸c, yVar.f۸۲۷۸c) == 0 && Float.compare(this.f۸۲۷۹d, yVar.f۸۲۷۹d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۷۹d) + (Float.hashCode(this.f۸۲۷۸c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.f۸۲۷۸c);
        sb.append(", dy=");
        return k.i(sb, this.f۸۲۷۹d, ')');
    }
}
