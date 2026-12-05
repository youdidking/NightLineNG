package p۰۴۲m;

/* JADX INFO: renamed from: m.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۲۶o extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f۹۱۶۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f۹۱۶۲b;

    public C۰۶۲۶o(float f3, float f4) {
        this.f۹۱۶۱a = f3;
        this.f۹۱۶۲b = f4;
    }

    @Override // p۰۴۲m.r
    public final float a(int i3) {
        if (i3 == 0) {
            return this.f۹۱۶۱a;
        }
        if (i3 != 1) {
            return 0.0f;
        }
        return this.f۹۱۶۲b;
    }

    @Override // p۰۴۲m.r
    public final int b() {
        return 2;
    }

    @Override // p۰۴۲m.r
    public final r c() {
        return new C۰۶۲۶o(0.0f, 0.0f);
    }

    @Override // p۰۴۲m.r
    public final void d() {
        this.f۹۱۶۱a = 0.0f;
        this.f۹۱۶۲b = 0.0f;
    }

    @Override // p۰۴۲m.r
    public final void e(float f3, int i3) {
        if (i3 == 0) {
            this.f۹۱۶۱a = f3;
        } else {
            if (i3 != 1) {
                return;
            }
            this.f۹۱۶۲b = f3;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C۰۶۲۶o) {
            C۰۶۲۶o r3 = (C۰۶۲۶o) obj;
            if (r3.f۹۱۶۱a == this.f۹۱۶۱a && r3.f۹۱۶۲b == this.f۹۱۶۲b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۹۱۶۲b) + (Float.hashCode(this.f۹۱۶۱a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f۹۱۶۱a + ", v2 = " + this.f۹۱۶۲b;
    }
}
