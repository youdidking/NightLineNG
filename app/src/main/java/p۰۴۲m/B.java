package p۰۴۲m;

/* JADX INFO: loaded from: classes.dex */
public final class B implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۸۹۲۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O f۸۹۲۷b;

    public B(float f3, float f4, float f5) {
        this.f۸۹۲۶a = f5;
        O o3 = new O();
        o3.f۸۹۷۶a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        o3.f۸۹۷۷b = dSqrt;
        o3.f۸۹۸۲g = 1.0f;
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        o3.f۸۹۸۲g = f3;
        o3.f۸۹۷۸c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        o3.f۸۹۷۷b = Math.sqrt(f4);
        o3.f۸۹۷۸c = false;
        this.f۸۹۲۷b = o3;
    }

    @Override // p۰۴۲m.A
    public final float b(long j3, float f3, float f4, float f5) {
        O o3 = this.f۸۹۲۷b;
        o3.f۸۹۷۶a = f4;
        return Float.intBitsToFloat((int) (o3.a(f3, f5, j3 / 1000000) >> 32));
    }

    @Override // p۰۴۲m.A
    public final float c(long j3, float f3, float f4, float f5) {
        O o3 = this.f۸۹۲۷b;
        o3.f۸۹۷۶a = f4;
        return Float.intBitsToFloat((int) (o3.a(f3, f5, j3 / 1000000) & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0151  */
    @Override // p۰۴۲m.A
    public final long d(float f3, float f4, float f5) {
        boolean z3;
        boolean z4;
        double d3;
        double dLog;
        long j3;
        double d4;
        long j4;
        O o3 = this.f۸۹۲۷b;
        double d5 = o3.f۸۹۷۷b;
        float f6 = (float) (d5 * d5);
        float f7 = o3.f۸۹۸۲g;
        float f8 = this.f۸۹۲۶a;
        float f9 = (f3 - f4) / f8;
        float f10 = f5 / f8;
        if (f7 == 0.0f) {
            j4 = 9223372036854L;
        } else {
            double d6 = f6;
            double d7 = f7;
            double d8 = f10;
            double d9 = f9;
            double d10 = 1.0f;
            double dSqrt = d7 * 2.0d * Math.sqrt(d6);
            double d11 = (dSqrt * dSqrt) - (d6 * 4.0d);
            double d12 = -dSqrt;
            C۰۶۳۰t r11 = d11 < 0.0d ? new C۰۶۳۰t(0.0d, Math.sqrt(Math.abs(d11))) : new C۰۶۳۰t(Math.sqrt(d11), 0.0d);
            r11.f۹۱۷۸a = (r11.f۹۱۷۸a + d12) * 0.5d;
            r11.f۹۱۷۹b *= 0.5d;
            C۰۶۳۰t r9 = d11 < 0.0d ? new C۰۶۳۰t(0.0d, Math.sqrt(Math.abs(d11))) : new C۰۶۳۰t(Math.sqrt(d11), 0.0d);
            double d13 = -1;
            double d14 = r9.f۹۱۷۸a * d13;
            double d15 = r9.f۹۱۷۹b * d13;
            r9.f۹۱۷۸a = (d14 + d12) * 0.5d;
            r9.f۹۱۷۹b = d15 * 0.5d;
            if (d9 == 0.0d && d8 == 0.0d) {
                j3 = 0;
            } else {
                if (d9 < 0.0d) {
                    d8 = -d8;
                }
                double dAbs = Math.abs(d9);
                int i3 = 0;
                if (d7 > 1.0d) {
                    double d16 = r11.f۹۱۷۸a;
                    double d17 = r9.f۹۱۷۸a;
                    double d18 = (d16 * dAbs) - d8;
                    double d19 = d16 - d17;
                    double d20 = d18 / d19;
                    double d21 = dAbs - d20;
                    dLog = Math.log(Math.abs(d10 / d21)) / d16;
                    double dLog2 = Math.log(Math.abs(d10 / d20)) / d17;
                    if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
                        dLog = dLog2;
                    } else if (!(!((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true))) {
                        dLog = Math.max(dLog, dLog2);
                    }
                    double d22 = d21 * d16;
                    double dLog3 = Math.log(d22 / ((-d20) * d17)) / (d17 - d16);
                    if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                        d4 = -d10;
                    } else if (dLog3 <= 0.0d) {
                        d4 = d10;
                        dLog = Math.log((-((d20 * d17) * d17)) / (d22 * d16)) / d19;
                    } else if ((-((Math.exp(dLog3 * d17) * d20) + (Math.exp(d16 * dLog3) * d21))) < d10) {
                        d4 = -d10;
                        dLog = (d20 <= 0.0d || d21 >= 0.0d) ? dLog : 0.0d;
                    } else {
                        d4 = d10;
                        dLog = Math.log((-((d20 * d17) * d17)) / (d22 * d16)) / d19;
                    }
                    double d23 = d20 * d17;
                    if (Math.abs((Math.exp(d17 * dLog) * d23) + (Math.exp(d16 * dLog) * d22)) >= 1.0E-4d) {
                        double dAbs2 = Double.MAX_VALUE;
                        for (double d24 = 0.001d; dAbs2 > d24 && i3 < 100; d24 = 0.001d) {
                            i3++;
                            double d25 = d16 * dLog;
                            double d26 = d17 * dLog;
                            double dExp = dLog - ((((Math.exp(d26) * d20) + (Math.exp(d25) * d21)) + d4) / ((Math.exp(d26) * d23) + (Math.exp(d25) * d22)));
                            dAbs2 = Math.abs(dLog - dExp);
                            dLog = dExp;
                        }
                    }
                } else {
                    C۰۶۳۰t r4 = r11;
                    double d27 = d10;
                    if (d7 < 1.0d) {
                        double d28 = r4.f۹۱۷۸a;
                        double d29 = (d8 - (d28 * dAbs)) / r4.f۹۱۷۹b;
                        dLog = Math.log(d27 / Math.sqrt((d29 * d29) + (dAbs * dAbs))) / d28;
                    } else {
                        double d30 = r4.f۹۱۷۸a;
                        double d31 = d30 * dAbs;
                        double d32 = d8 - d31;
                        double dLog4 = Math.log(Math.abs(d27 / dAbs)) / d30;
                        double dLog5 = Math.log(Math.abs(d27 / d32));
                        double dLog6 = dLog5;
                        for (int i4 = 0; i4 < 6; i4++) {
                            dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d30));
                        }
                        double d33 = dLog6 / d30;
                        if (Double.isInfinite(dLog4) || Double.isNaN(dLog4)) {
                            z3 = false;
                            z4 = true;
                        } else {
                            z4 = true;
                            z3 = true;
                        }
                        if (!z3) {
                            dLog4 = d33;
                        } else if (!(!((Double.isInfinite(d33) || Double.isNaN(d33)) ? false : z4))) {
                            dLog4 = Math.max(dLog4, d33);
                        }
                        double d34 = (-(d31 + d32)) / (d30 * d32);
                        double d35 = d30 * d34;
                        double d36 = dLog4;
                        double dExp2 = (Math.exp(d35) * d32 * d34) + (Math.exp(d35) * dAbs);
                        if (Double.isNaN(d34) || d34 <= 0.0d) {
                            d27 = -d27;
                            d3 = d36;
                        } else if (d34 <= 0.0d || (-dExp2) >= d27) {
                            d3 = (-(2.0d / d30)) - (dAbs / d32);
                        } else {
                            d3 = (d32 >= 0.0d || dAbs <= 0.0d) ? d36 : 0.0d;
                            d27 = -d27;
                        }
                        double dAbs3 = Double.MAX_VALUE;
                        for (double d37 = 0.001d; dAbs3 > d37 && i3 < 100; d37 = 0.001d) {
                            i3++;
                            double d38 = d30 * d3;
                            double dExp3 = d3 - (((Math.exp(d38) * ((d32 * d3) + dAbs)) + d27) / (Math.exp(d38) * (((d38 + ((double) 1)) * d32) + d31)));
                            dAbs3 = Math.abs(d3 - dExp3);
                            d3 = dExp3;
                        }
                        dLog = d3;
                    }
                }
                j3 = (long) (dLog * 1000.0d);
            }
            j4 = j3;
        }
        return j4 * 1000000;
    }

    @Override // p۰۴۲m.A
    public final float e(float f3, float f4, float f5) {
        return 0.0f;
    }
}
