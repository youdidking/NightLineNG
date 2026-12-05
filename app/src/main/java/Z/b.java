package Z;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f۶۷۹۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f۶۷۹۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f۶۷۹۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f۶۷۹۳d;

    public final void a(float f3, float f4, float f5, float f6) {
        this.f۶۷۹۰a = Math.max(f3, this.f۶۷۹۰a);
        this.f۶۷۹۱b = Math.max(f4, this.f۶۷۹۱b);
        this.f۶۷۹۲c = Math.min(f5, this.f۶۷۹۲c);
        this.f۶۷۹۳d = Math.min(f6, this.f۶۷۹۳d);
    }

    public final boolean b() {
        return this.f۶۷۹۰a >= this.f۶۷۹۲c || this.f۶۷۹۱b >= this.f۶۷۹۳d;
    }

    public final String toString() {
        return "MutableRect(" + Y0.d.U(this.f۶۷۹۰a) + ", " + Y0.d.U(this.f۶۷۹۱b) + ", " + Y0.d.U(this.f۶۷۹۲c) + ", " + Y0.d.U(this.f۶۷۹۳d) + ')';
    }
}
