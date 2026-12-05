package T;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۶۴۵۹b;

    public f(float f3) {
        this.f۶۴۵۹b = f3;
    }

    @Override // T.d
    public final long a(long j3, long j4, N0.k kVar) {
        long jM = p۰۰۰a.a.m(((int) (j4 >> 32)) - ((int) (j3 >> 32)), ((int) (j4 & 4294967295L)) - ((int) (j3 & 4294967295L)));
        float f3 = 1;
        return p۰۵۳o2.a.j(Math.round((this.f۶۴۵۹b + f3) * (((int) (jM >> 32)) / 2.0f)), Math.round((f3 - 1.0f) * (((int) (jM & 4294967295L)) / 2.0f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            return Float.compare(this.f۶۴۵۹b, ((f) obj).f۶۴۵۹b) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f۶۴۵۹b) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f۶۴۵۹b + ", verticalBias=-1.0)";
    }
}
