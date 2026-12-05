package p۰۴۲m;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f۸۹۷۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f۸۹۷۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f۸۹۷۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f۸۹۷۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f۸۹۸۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f۸۹۸۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f۸۹۸۲g;

    public final long a(float f3, float f4, long j3) {
        double dCos;
        double dExp;
        if (!this.f۸۹۷۸c) {
            if (this.f۸۹۷۶a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f5 = this.f۸۹۸۲g;
            double d3 = f5;
            double d4 = d3 * d3;
            if (f5 > 1.0f) {
                double d5 = this.f۸۹۷۷b;
                double d6 = d4 - ((double) 1);
                this.f۸۹۷۹d = (Math.sqrt(d6) * d5) + (((double) (-f5)) * d5);
                double d7 = -this.f۸۹۸۲g;
                double d8 = this.f۸۹۷۷b;
                this.f۸۹۸۰e = (d7 * d8) - (Math.sqrt(d6) * d8);
            } else if (f5 >= 0.0f && f5 < 1.0f) {
                this.f۸۹۸۱f = Math.sqrt(((double) 1) - d4) * this.f۸۹۷۷b;
            }
            this.f۸۹۷۸c = true;
        }
        float f6 = f3 - this.f۸۹۷۶a;
        double d9 = j3 / 1000.0d;
        float f7 = this.f۸۹۸۲g;
        if (f7 > 1.0f) {
            double d10 = f6;
            double d11 = this.f۸۹۸۰e;
            double d12 = f4;
            double d13 = this.f۸۹۷۹d;
            double d14 = d10 - (((d11 * d10) - d12) / (d11 - d13));
            double d15 = ((d10 * d11) - d12) / (d11 - d13);
            dExp = (Math.exp(this.f۸۹۷۹d * d9) * d15) + (Math.exp(d11 * d9) * d14);
            double d16 = this.f۸۹۸۰e;
            double dExp2 = Math.exp(d16 * d9) * d14 * d16;
            double d17 = this.f۸۹۷۹d;
            dCos = (Math.exp(d17 * d9) * d15 * d17) + dExp2;
        } else if (f7 == 1.0f) {
            double d18 = this.f۸۹۷۷b;
            double d19 = f6;
            double d20 = (d18 * d19) + ((double) f4);
            double d21 = (d20 * d9) + d19;
            dExp = Math.exp((-d18) * d9) * d21;
            double dExp3 = Math.exp((-this.f۸۹۷۷b) * d9) * d21;
            double d22 = this.f۸۹۷۷b;
            dCos = (Math.exp((-d22) * d9) * d20) + (dExp3 * (-d22));
        } else {
            double d23 = ((double) 1) / this.f۸۹۸۱f;
            double d24 = this.f۸۹۷۷b;
            double d25 = f6;
            double d26 = ((((double) f7) * d24 * d25) + ((double) f4)) * d23;
            double dExp4 = Math.exp(((double) (-f7)) * d24 * d9) * ((Math.sin(this.f۸۹۸۱f * d9) * d26) + (Math.cos(this.f۸۹۸۱f * d9) * d25));
            double d27 = this.f۸۹۷۷b;
            float f8 = this.f۸۹۸۲g;
            double d28 = (-d27) * dExp4 * ((double) f8);
            double dExp5 = Math.exp(((double) (-f8)) * d27 * d9);
            double d29 = this.f۸۹۸۱f;
            double dSin = Math.sin(d29 * d9) * (-d29) * d25;
            double d30 = this.f۸۹۸۱f;
            dCos = (((Math.cos(d30 * d9) * d26 * d30) + dSin) * dExp5) + d28;
            dExp = dExp4;
        }
        return (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L) | (Float.floatToRawIntBits((float) (dExp + ((double) this.f۸۹۷۶a))) << 32);
    }
}
