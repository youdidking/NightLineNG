package p۰۴۲m;

import p۰۳۸l.H;

/* JADX INFO: renamed from: m.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۲۸q extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f۹۱۶۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f۹۱۶۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f۹۱۶۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f۹۱۶۹d;

    public C۰۶۲۸q(float f3, float f4, float f5, float f6) {
        this.f۹۱۶۶a = f3;
        this.f۹۱۶۷b = f4;
        this.f۹۱۶۸c = f5;
        this.f۹۱۶۹d = f6;
    }

    @Override // p۰۴۲m.r
    public final float a(int i3) {
        if (i3 == 0) {
            return this.f۹۱۶۶a;
        }
        if (i3 == 1) {
            return this.f۹۱۶۷b;
        }
        if (i3 == 2) {
            return this.f۹۱۶۸c;
        }
        if (i3 != 3) {
            return 0.0f;
        }
        return this.f۹۱۶۹d;
    }

    @Override // p۰۴۲m.r
    public final int b() {
        return 4;
    }

    @Override // p۰۴۲m.r
    public final r c() {
        return new C۰۶۲۸q(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p۰۴۲m.r
    public final void d() {
        this.f۹۱۶۶a = 0.0f;
        this.f۹۱۶۷b = 0.0f;
        this.f۹۱۶۸c = 0.0f;
        this.f۹۱۶۹d = 0.0f;
    }

    @Override // p۰۴۲m.r
    public final void e(float f3, int i3) {
        if (i3 == 0) {
            this.f۹۱۶۶a = f3;
            return;
        }
        if (i3 == 1) {
            this.f۹۱۶۷b = f3;
        } else if (i3 == 2) {
            this.f۹۱۶۸c = f3;
        } else {
            if (i3 != 3) {
                return;
            }
            this.f۹۱۶۹d = f3;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C۰۶۲۸q) {
            C۰۶۲۸q r3 = (C۰۶۲۸q) obj;
            if (r3.f۹۱۶۶a == this.f۹۱۶۶a && r3.f۹۱۶۷b == this.f۹۱۶۷b && r3.f۹۱۶۸c == this.f۹۱۶۸c && r3.f۹۱۶۹d == this.f۹۱۶۹d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۹۱۶۹d) + H.a(this.f۹۱۶۸c, H.a(this.f۹۱۶۷b, Float.hashCode(this.f۹۱۶۶a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f۹۱۶۶a + ", v2 = " + this.f۹۱۶۷b + ", v3 = " + this.f۹۱۶۸c + ", v4 = " + this.f۹۱۶۹d;
    }
}
