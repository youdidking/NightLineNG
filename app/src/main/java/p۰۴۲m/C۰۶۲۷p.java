package p۰۴۲m;

import p۰۳۸l.H;

/* JADX INFO: renamed from: m.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۲۷p extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f۹۱۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f۹۱۶۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f۹۱۶۵c;

    public C۰۶۲۷p(float f3, float f4, float f5) {
        this.f۹۱۶۳a = f3;
        this.f۹۱۶۴b = f4;
        this.f۹۱۶۵c = f5;
    }

    @Override // p۰۴۲m.r
    public final float a(int i3) {
        if (i3 == 0) {
            return this.f۹۱۶۳a;
        }
        if (i3 == 1) {
            return this.f۹۱۶۴b;
        }
        if (i3 != 2) {
            return 0.0f;
        }
        return this.f۹۱۶۵c;
    }

    @Override // p۰۴۲m.r
    public final int b() {
        return 3;
    }

    @Override // p۰۴۲m.r
    public final r c() {
        return new C۰۶۲۷p(0.0f, 0.0f, 0.0f);
    }

    @Override // p۰۴۲m.r
    public final void d() {
        this.f۹۱۶۳a = 0.0f;
        this.f۹۱۶۴b = 0.0f;
        this.f۹۱۶۵c = 0.0f;
    }

    @Override // p۰۴۲m.r
    public final void e(float f3, int i3) {
        if (i3 == 0) {
            this.f۹۱۶۳a = f3;
        } else if (i3 == 1) {
            this.f۹۱۶۴b = f3;
        } else {
            if (i3 != 2) {
                return;
            }
            this.f۹۱۶۵c = f3;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C۰۶۲۷p) {
            C۰۶۲۷p r3 = (C۰۶۲۷p) obj;
            if (r3.f۹۱۶۳a == this.f۹۱۶۳a && r3.f۹۱۶۴b == this.f۹۱۶۴b && r3.f۹۱۶۵c == this.f۹۱۶۵c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۹۱۶۵c) + H.a(this.f۹۱۶۴b, Float.hashCode(this.f۹۱۶۳a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f۹۱۶۳a + ", v2 = " + this.f۹۱۶۴b + ", v3 = " + this.f۹۱۶۵c;
    }
}
