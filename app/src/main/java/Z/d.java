package Z;

import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f۶۷۹۵e = new d(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۶۷۹۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۶۷۹۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۶۷۹۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۶۷۹۹d;

    public d(float f3, float f4, float f5, float f6) {
        this.f۶۷۹۶a = f3;
        this.f۶۷۹۷b = f4;
        this.f۶۷۹۸c = f5;
        this.f۶۷۹۹d = f6;
    }

    public final boolean a(long j3) {
        return c.d(j3) >= this.f۶۷۹۶a && c.d(j3) < this.f۶۷۹۸c && c.e(j3) >= this.f۶۷۹۷b && c.e(j3) < this.f۶۷۹۹d;
    }

    public final long b() {
        return X.d.g((d() / 2.0f) + this.f۶۷۹۶a, (c() / 2.0f) + this.f۶۷۹۷b);
    }

    public final float c() {
        return this.f۶۷۹۹d - this.f۶۷۹۷b;
    }

    public final float d() {
        return this.f۶۷۹۸c - this.f۶۷۹۶a;
    }

    public final d e(d dVar) {
        return new d(Math.max(this.f۶۷۹۶a, dVar.f۶۷۹۶a), Math.max(this.f۶۷۹۷b, dVar.f۶۷۹۷b), Math.min(this.f۶۷۹۸c, dVar.f۶۷۹۸c), Math.min(this.f۶۷۹۹d, dVar.f۶۷۹۹d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f۶۷۹۶a, dVar.f۶۷۹۶a) == 0 && Float.compare(this.f۶۷۹۷b, dVar.f۶۷۹۷b) == 0 && Float.compare(this.f۶۷۹۸c, dVar.f۶۷۹۸c) == 0 && Float.compare(this.f۶۷۹۹d, dVar.f۶۷۹۹d) == 0;
    }

    public final boolean f() {
        return this.f۶۷۹۶a >= this.f۶۷۹۸c || this.f۶۷۹۷b >= this.f۶۷۹۹d;
    }

    public final boolean g(d dVar) {
        return this.f۶۷۹۸c > dVar.f۶۷۹۶a && dVar.f۶۷۹۸c > this.f۶۷۹۶a && this.f۶۷۹۹d > dVar.f۶۷۹۷b && dVar.f۶۷۹۹d > this.f۶۷۹۷b;
    }

    public final d h(float f3, float f4) {
        return new d(this.f۶۷۹۶a + f3, this.f۶۷۹۷b + f4, this.f۶۷۹۸c + f3, this.f۶۷۹۹d + f4);
    }

    public final int hashCode() {
        return Float.hashCode(this.f۶۷۹۹d) + H.a(this.f۶۷۹۸c, H.a(this.f۶۷۹۷b, Float.hashCode(this.f۶۷۹۶a) * 31, 31), 31);
    }

    public final d i(long j3) {
        return new d(c.d(j3) + this.f۶۷۹۶a, c.e(j3) + this.f۶۷۹۷b, c.d(j3) + this.f۶۷۹۸c, c.e(j3) + this.f۶۷۹۹d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + Y0.d.U(this.f۶۷۹۶a) + ", " + Y0.d.U(this.f۶۷۹۷b) + ", " + Y0.d.U(this.f۶۷۹۸c) + ", " + Y0.d.U(this.f۶۷۹۹d) + ')';
    }
}
