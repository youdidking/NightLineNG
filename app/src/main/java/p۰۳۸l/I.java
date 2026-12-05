package p۰۳۸l;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۸۷۵۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۸۷۵۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۸۷۶۰c;

    public I(float f3, float f4, long j3) {
        this.f۸۷۵۸a = f3;
        this.f۸۷۵۹b = f4;
        this.f۸۷۶۰c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i3 = (I) obj;
        return Float.compare(this.f۸۷۵۸a, i3.f۸۷۵۸a) == 0 && Float.compare(this.f۸۷۵۹b, i3.f۸۷۵۹b) == 0 && this.f۸۷۶۰c == i3.f۸۷۶۰c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۸۷۶۰c) + H.a(this.f۸۷۵۹b, Float.hashCode(this.f۸۷۵۸a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f۸۷۵۸a + ", distance=" + this.f۸۷۵۹b + ", duration=" + this.f۸۷۶۰c + ')';
    }
}
