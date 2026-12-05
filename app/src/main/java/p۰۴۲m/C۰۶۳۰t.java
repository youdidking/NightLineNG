package p۰۴۲m;

/* JADX INFO: renamed from: m.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۳۰t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f۹۱۷۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f۹۱۷۹b;

    public C۰۶۳۰t(double d3, double d4) {
        this.f۹۱۷۸a = d3;
        this.f۹۱۷۹b = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۶۳۰t)) {
            return false;
        }
        C۰۶۳۰t r8 = (C۰۶۳۰t) obj;
        return Double.compare(this.f۹۱۷۸a, r8.f۹۱۷۸a) == 0 && Double.compare(this.f۹۱۷۹b, r8.f۹۱۷۹b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f۹۱۷۹b) + (Double.hashCode(this.f۹۱۷۸a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f۹۱۷۸a + ", _imaginary=" + this.f۹۱۷۹b + ')';
    }
}
