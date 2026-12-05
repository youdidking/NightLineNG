package p۰۴۲m;

import p۰۰۱a0.K;
import p۰۳۸l.H;
import p۰۵۳o2.a;

/* JADX INFO: renamed from: m.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۳۱u implements InterfaceC۰۶۳۴x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۹۱۸۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۹۱۸۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۹۱۸۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۹۱۸۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۹۱۸۵e;

    public C۰۶۳۱u(float f3, float f4, float f5) {
        int iG;
        this.f۹۱۸۱a = f3;
        this.f۹۱۸۲b = f4;
        this.f۹۱۸۳c = f5;
        if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f3 + ", " + f4 + ", " + f5 + ", 1.0.");
        }
        float[] fArr = new float[5];
        float f6 = (f4 - 0.0f) * 3.0f;
        float f7 = (1.0f - f4) * 3.0f;
        double d3 = f6;
        double d4 = f7;
        double d5 = 0.0f;
        double d6 = d4 * 2.0d;
        double d7 = (d3 - d6) + d5;
        if (d7 == 0.0d) {
            iG = d4 == d5 ? 0 : K.G((float) ((d6 - d5) / (d6 - (d5 * 2.0d))), fArr, 0);
        } else {
            double d8 = -Math.sqrt((d4 * d4) - (d5 * d3));
            double d9 = (-d3) + d4;
            int iG2 = K.G((float) ((-(d8 + d9)) / d7), fArr, 0);
            iG = K.G((float) ((d8 - d9) / d7), fArr, iG2) + iG2;
            if (iG > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    iG--;
                }
            }
        }
        float f10 = (f7 - f6) * 2.0f;
        int iG3 = K.G((-f10) / (((0.0f - f7) * 2.0f) - f10), fArr, iG) + iG;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i3 = 0; i3 < iG3; i3++) {
            float f11 = fArr[i3];
            float f12 = (((((((((f4 - 1.0f) * 3.0f) + 1.0f) - 0.0f) * f11) + (((1.0f - (f4 * 2.0f)) + 0.0f) * 3.0f)) * f11) + f6) * f11) + 0.0f;
            fMin = Math.min(fMin, f12);
            fMax = Math.max(fMax, f12);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        this.f۹۱۸۴d = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        this.f۹۱۸۵e = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    @Override // p۰۴۲m.InterfaceC۰۶۳۴x
    public final float a(float f3) {
        float fR;
        float fCos;
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return f3;
        }
        float f4 = 0.0f - f3;
        float f5 = this.f۹۱۸۱a;
        float f6 = f5 - f3;
        float f7 = this.f۹۱۸۳c;
        float f8 = f7 - f3;
        double d3 = f4;
        double d4 = ((d3 - (((double) f6) * 2.0d)) + ((double) f8)) * 3.0d;
        double d5 = ((double) (f6 - f4)) * 3.0d;
        double d6 = (((double) (f6 - f8)) * 3.0d) + ((double) (-f4)) + ((double) (1.0f - f3));
        float f9 = Float.NaN;
        if (Math.abs(d6 - 0.0d) >= 1.0E-7d) {
            double d7 = d4 / d6;
            double d8 = d5 / d6;
            double d9 = ((d8 * 3.0d) - (d7 * d7)) / 9.0d;
            double d10 = (((d3 / d6) * 27.0d) + ((((2.0d * d7) * d7) * d7) - ((9.0d * d7) * d8))) / 54.0d;
            double d11 = d9 * d9 * d9;
            double d12 = (d10 * d10) + d11;
            double d13 = d7 / 3.0d;
            if (d12 < 0.0d) {
                double dSqrt = Math.sqrt(-d11);
                double d14 = (-d10) / dSqrt;
                if (d14 < -1.0d) {
                    d14 = -1.0d;
                }
                if (d14 > 1.0d) {
                    d14 = 1.0d;
                }
                double dAcos = Math.acos(d14);
                double dR = a.R((float) dSqrt) * 2.0f;
                fCos = (float) ((Math.cos(dAcos / 3.0d) * dR) - d13);
                if (fCos < 0.0f) {
                    if (fCos >= -8.34465E-7f) {
                        fCos = 0.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                } else if (fCos > 1.0f) {
                    if (fCos <= 1.0000008f) {
                        fCos = 1.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                }
                if (Float.isNaN(fCos)) {
                    fCos = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dR) - d13);
                    if (fCos < 0.0f) {
                        if (fCos >= -8.34465E-7f) {
                            fCos = 0.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    } else if (fCos > 1.0f) {
                        if (fCos <= 1.0000008f) {
                            fCos = 1.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    }
                    if (Float.isNaN(fCos)) {
                        fR = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dR) - d13);
                        if (fR < 0.0f) {
                            if (fR >= -8.34465E-7f) {
                                fR = 0.0f;
                            }
                            f9 = fR;
                        } else {
                            if (fR > 1.0f) {
                                if (fR <= 1.0000008f) {
                                    fR = 1.0f;
                                }
                            }
                            f9 = fR;
                        }
                        fR = Float.NaN;
                        f9 = fR;
                    }
                }
                f9 = fCos;
            } else if (d12 == 0.0d) {
                float f10 = -a.R((float) d10);
                float f11 = (float) d13;
                float f12 = (f10 * 2.0f) - f11;
                if (f12 < 0.0f) {
                    if (f12 >= -8.34465E-7f) {
                        f12 = 0.0f;
                    } else {
                        f12 = Float.NaN;
                    }
                } else if (f12 > 1.0f) {
                    if (f12 <= 1.0000008f) {
                        f12 = 1.0f;
                    } else {
                        f12 = Float.NaN;
                    }
                }
                if (Float.isNaN(f12)) {
                    fR = (-f10) - f11;
                    if (fR < 0.0f) {
                        if (fR >= -8.34465E-7f) {
                            fR = 0.0f;
                        }
                        f9 = fR;
                    } else {
                        if (fR > 1.0f) {
                            if (fR <= 1.0000008f) {
                                fR = 1.0f;
                            }
                        }
                        f9 = fR;
                    }
                    fR = Float.NaN;
                    f9 = fR;
                } else {
                    f9 = f12;
                }
            } else {
                double dSqrt2 = Math.sqrt(d12);
                fR = (float) (((double) (a.R((float) ((-d10) + dSqrt2)) - a.R((float) (d10 + dSqrt2)))) - d13);
                if (fR < 0.0f) {
                    if (fR >= -8.34465E-7f) {
                        fR = 0.0f;
                    } else {
                        fR = Float.NaN;
                    }
                } else if (fR > 1.0f) {
                    if (fR <= 1.0000008f) {
                        fR = 1.0f;
                    } else {
                        fR = Float.NaN;
                    }
                }
                f9 = fR;
            }
        } else if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d5 * d5) - ((4.0d * d4) * d3));
            double d15 = d4 * 2.0d;
            fCos = (float) ((dSqrt3 - d5) / d15);
            if (fCos < 0.0f) {
                if (fCos >= -8.34465E-7f) {
                    fCos = 0.0f;
                } else {
                    fCos = Float.NaN;
                }
            } else if (fCos > 1.0f) {
                if (fCos <= 1.0000008f) {
                    fCos = 1.0f;
                } else {
                    fCos = Float.NaN;
                }
            }
            if (Float.isNaN(fCos)) {
                fR = (float) (((-d5) - dSqrt3) / d15);
                if (fR < 0.0f) {
                    if (fR >= -8.34465E-7f) {
                        fR = 0.0f;
                    }
                    f9 = fR;
                } else {
                    if (fR > 1.0f) {
                        if (fR <= 1.0000008f) {
                            fR = 1.0f;
                        }
                    }
                    f9 = fR;
                }
                fR = Float.NaN;
                f9 = fR;
            } else {
                f9 = fCos;
            }
        } else if (Math.abs(d5 - 0.0d) >= 1.0E-7d) {
            fR = (float) ((-d3) / d5);
            if (fR < 0.0f) {
                if (fR >= -8.34465E-7f) {
                    fR = 0.0f;
                }
                f9 = fR;
            } else {
                if (fR > 1.0f) {
                    if (fR <= 1.0000008f) {
                        fR = 1.0f;
                    }
                }
                f9 = fR;
            }
            fR = Float.NaN;
            f9 = fR;
        }
        boolean zIsNaN = Float.isNaN(f9);
        float f13 = this.f۹۱۸۲b;
        if (!zIsNaN) {
            float f14 = ((((((f13 - 1.0f) + 0.33333334f) * f9) + (1.0f - (2.0f * f13))) * f9) + f13) * 3.0f * f9;
            float f15 = this.f۹۱۸۴d;
            if (f14 < f15) {
                f14 = f15;
            }
            float f16 = this.f۹۱۸۵e;
            return f14 > f16 ? f16 : f14;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f5 + ", " + f13 + ", " + f7 + ", 1.0) has no solution at " + f3);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C۰۶۳۱u) {
            C۰۶۳۱u r3 = (C۰۶۳۱u) obj;
            if (this.f۹۱۸۱a == r3.f۹۱۸۱a && this.f۹۱۸۲b == r3.f۹۱۸۲b && this.f۹۱۸۳c == r3.f۹۱۸۳c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + H.a(this.f۹۱۸۳c, H.a(this.f۹۱۸۲b, Float.hashCode(this.f۹۱۸۱a) * 31, 31), 31);
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.f۹۱۸۱a + ", b=" + this.f۹۱۸۲b + ", c=" + this.f۹۱۸۳c + ", d=1.0)";
    }
}
