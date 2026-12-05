package p۰۰۴b0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f۷۷۸۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f۷۷۸۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f۷۷۸۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f۷۷۸۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f۷۷۸۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f۷۷۸۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f۷۷۸۷g;

    public /* synthetic */ r(double d3, double d4, double d5, double d6, double d7) {
        this(d3, d4, d5, d6, d7, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Double.compare(this.f۷۷۸۱a, rVar.f۷۷۸۱a) == 0 && Double.compare(this.f۷۷۸۲b, rVar.f۷۷۸۲b) == 0 && Double.compare(this.f۷۷۸۳c, rVar.f۷۷۸۳c) == 0 && Double.compare(this.f۷۷۸۴d, rVar.f۷۷۸۴d) == 0 && Double.compare(this.f۷۷۸۵e, rVar.f۷۷۸۵e) == 0 && Double.compare(this.f۷۷۸۶f, rVar.f۷۷۸۶f) == 0 && Double.compare(this.f۷۷۸۷g, rVar.f۷۷۸۷g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f۷۷۸۷g) + ((Double.hashCode(this.f۷۷۸۶f) + ((Double.hashCode(this.f۷۷۸۵e) + ((Double.hashCode(this.f۷۷۸۴d) + ((Double.hashCode(this.f۷۷۸۳c) + ((Double.hashCode(this.f۷۷۸۲b) + (Double.hashCode(this.f۷۷۸۱a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f۷۷۸۱a + ", a=" + this.f۷۷۸۲b + ", b=" + this.f۷۷۸۳c + ", c=" + this.f۷۷۸۴d + ", d=" + this.f۷۷۸۵e + ", e=" + this.f۷۷۸۶f + ", f=" + this.f۷۷۸۷g + ')';
    }

    public r(double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.f۷۷۸۱a = d3;
        this.f۷۷۸۲b = d4;
        this.f۷۷۸۳c = d5;
        this.f۷۷۸۴d = d6;
        this.f۷۷۸۵e = d7;
        this.f۷۷۸۶f = d8;
        this.f۷۷۸۷g = d9;
        if (Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d8) || Double.isNaN(d9) || Double.isNaN(d3)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d7 < 0.0d || d7 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d7);
        }
        if (d7 == 0.0d && (d4 == 0.0d || d3 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d7 >= 1.0d && d6 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d4 == 0.0d || d3 == 0.0d) && d6 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d6 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d4 < 0.0d || d3 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
