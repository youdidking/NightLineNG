package p۰۴۲m;

/* JADX INFO: renamed from: m.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۲۵n extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f۹۱۵۱a;

    public C۰۶۲۵n(float f3) {
        this.f۹۱۵۱a = f3;
    }

    @Override // p۰۴۲m.r
    public final float a(int i3) {
        if (i3 == 0) {
            return this.f۹۱۵۱a;
        }
        return 0.0f;
    }

    @Override // p۰۴۲m.r
    public final int b() {
        return 1;
    }

    @Override // p۰۴۲m.r
    public final r c() {
        return new C۰۶۲۵n(0.0f);
    }

    @Override // p۰۴۲m.r
    public final void d() {
        this.f۹۱۵۱a = 0.0f;
    }

    @Override // p۰۴۲m.r
    public final void e(float f3, int i3) {
        if (i3 == 0) {
            this.f۹۱۵۱a = f3;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C۰۶۲۵n) && ((C۰۶۲۵n) obj).f۹۱۵۱a == this.f۹۱۵۱a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۹۱۵۱a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f۹۱۵۱a;
    }
}
