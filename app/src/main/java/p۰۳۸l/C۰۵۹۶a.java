package p۰۳۸l;

import A.k;

/* JADX INFO: renamed from: l.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۹۶a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۸۷۷۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۸۷۷۴b;

    public C۰۵۹۶a(float f3, float f4) {
        this.f۸۷۷۳a = f3;
        this.f۸۷۷۴b = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۵۹۶a)) {
            return false;
        }
        C۰۵۹۶a r5 = (C۰۵۹۶a) obj;
        return Float.compare(this.f۸۷۷۳a, r5.f۸۷۷۳a) == 0 && Float.compare(this.f۸۷۷۴b, r5.f۸۷۷۴b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۷۷۴b) + (Float.hashCode(this.f۸۷۷۳a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.f۸۷۷۳a);
        sb.append(", velocityCoefficient=");
        return k.i(sb, this.f۸۷۷۴b, ')');
    }
}
