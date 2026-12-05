package p۰۰۴b0;

import B.r;
import java.util.Arrays;
import p۰۰۱a0.K;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final r f۷۷۶۶r = new r(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f۷۷۶۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۷۷۶۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f۷۷۶۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f۷۷۷۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f۷۷۷۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f۷۷۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f۷۷۷۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f۷۷۷۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f۷۷۷۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m f۷۷۷۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i f۷۷۷۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p f۷۷۷۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final m f۷۷۷۹p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f۷۷۸۰q;

    /* JADX WARN: Illegal instructions before constructor call */
    public q(String str, float[] fArr, s sVar, final double d3, float f3, float f4, int i3) {
        i iVar;
        i iVar2 = f۷۷۶۶r;
        if (d3 == 1.0d) {
            iVar = iVar2;
        } else {
            final int i4 = 0;
            iVar = new i() { // from class: b0.n
                @Override // p۰۰۴b0.i
                public final double d(double d4) {
                    switch (i4) {
                        case 0:
                            if (d4 < 0.0d) {
                                d4 = 0.0d;
                            }
                            return Math.pow(d4, 1.0d / d3);
                        default:
                            if (d4 < 0.0d) {
                                d4 = 0.0d;
                            }
                            return Math.pow(d4, d3);
                    }
                }
            };
        }
        if (d3 != 1.0d) {
            final int i5 = 1;
            iVar2 = new i() { // from class: b0.n
                @Override // p۰۰۴b0.i
                public final double d(double d4) {
                    switch (i5) {
                        case 0:
                            if (d4 < 0.0d) {
                                d4 = 0.0d;
                            }
                            return Math.pow(d4, 1.0d / d3);
                        default:
                            if (d4 < 0.0d) {
                                d4 = 0.0d;
                            }
                            return Math.pow(d4, d3);
                    }
                }
            };
        }
        this(str, fArr, sVar, null, iVar, iVar2, f3, f4, new r(d3, 1.0d, 0.0d, 0.0d, 0.0d), i3);
    }

    @Override // p۰۰۴b0.c
    public final float a(int i3) {
        return this.f۷۷۶۹f;
    }

    @Override // p۰۰۴b0.c
    public final float b(int i3) {
        return this.f۷۷۶۸e;
    }

    @Override // p۰۰۴b0.c
    public final boolean c() {
        return this.f۷۷۸۰q;
    }

    @Override // p۰۰۴b0.c
    public final long d(float f3, float f4, float f5) {
        double d3 = f3;
        m mVar = this.f۷۷۷۹p;
        float fD = (float) mVar.d(d3);
        float fD2 = (float) mVar.d(f4);
        float fD3 = (float) mVar.d(f5);
        float[] fArr = this.f۷۷۷۲i;
        float f6 = (fArr[6] * fD3) + (fArr[3] * fD2) + (fArr[0] * fD);
        return (((long) Float.floatToRawIntBits((fArr[7] * fD3) + (fArr[4] * fD2) + (fArr[1] * fD))) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
    }

    @Override // p۰۰۴b0.c
    public final float e(float f3, float f4, float f5) {
        double d3 = f3;
        m mVar = this.f۷۷۷۹p;
        float fD = (float) mVar.d(d3);
        float fD2 = (float) mVar.d(f4);
        float fD3 = (float) mVar.d(f5);
        float[] fArr = this.f۷۷۷۲i;
        return (fArr[8] * fD3) + (fArr[5] * fD2) + (fArr[2] * fD);
    }

    @Override // p۰۰۴b0.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        q qVar = (q) obj;
        if (Float.compare(qVar.f۷۷۶۸e, this.f۷۷۶۸e) != 0 || Float.compare(qVar.f۷۷۶۹f, this.f۷۷۶۹f) != 0 || !j.a(this.f۷۷۶۷d, qVar.f۷۷۶۷d) || !Arrays.equals(this.f۷۷۷۱h, qVar.f۷۷۷۱h)) {
            return false;
        }
        r rVar = qVar.f۷۷۷۰g;
        r rVar2 = this.f۷۷۷۰g;
        if (rVar2 != null) {
            return j.a(rVar2, rVar);
        }
        if (rVar == null) {
            return true;
        }
        if (j.a(this.f۷۷۷۴k, qVar.f۷۷۷۴k)) {
            return j.a(this.f۷۷۷۷n, qVar.f۷۷۷۷n);
        }
        return false;
    }

    @Override // p۰۰۴b0.c
    public final long f(float f3, float f4, float f5, float f6, c cVar) {
        float[] fArr = this.f۷۷۷۳j;
        float f7 = (fArr[6] * f5) + (fArr[3] * f4) + (fArr[0] * f3);
        float f8 = (fArr[7] * f5) + (fArr[4] * f4) + (fArr[1] * f3);
        float f9 = (fArr[8] * f5) + (fArr[5] * f4) + (fArr[2] * f3);
        m mVar = this.f۷۷۷۶m;
        return K.b((float) mVar.d(f7), (float) mVar.d(f8), (float) mVar.d(f9), f6, cVar);
    }

    @Override // p۰۰۴b0.c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f۷۷۷۱h) + ((this.f۷۷۶۷d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f3 = this.f۷۷۶۸e;
        int iFloatToIntBits = (iHashCode + (f3 == 0.0f ? 0 : Float.floatToIntBits(f3))) * 31;
        float f4 = this.f۷۷۶۹f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f4 == 0.0f ? 0 : Float.floatToIntBits(f4))) * 31;
        r rVar = this.f۷۷۷۰g;
        int iHashCode2 = iFloatToIntBits2 + (rVar != null ? rVar.hashCode() : 0);
        if (rVar == null) {
            return this.f۷۷۷۷n.hashCode() + ((this.f۷۷۷۴k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    public q(String str, float[] fArr, s sVar, final r rVar, int i3) {
        i iVar;
        i iVar2;
        double d3 = rVar.f۷۷۸۶f;
        double d4 = rVar.f۷۷۸۷g;
        if (d3 == 0.0d && d4 == 0.0d) {
            final int i4 = 0;
            iVar = new i() { // from class: b0.o
                @Override // p۰۰۴b0.i
                public final double d(double d5) {
                    switch (i4) {
                        case 0:
                            r rVar2 = rVar;
                            double d6 = rVar2.f۷۷۸۲b;
                            double d7 = rVar2.f۷۷۸۵e;
                            double d8 = rVar2.f۷۷۸۴d;
                            return d5 >= d7 * d8 ? (Math.pow(d5, 1.0d / rVar2.f۷۷۸۱a) - rVar2.f۷۷۸۳c) / d6 : d5 / d8;
                        case 1:
                            r rVar3 = rVar;
                            double d9 = rVar3.f۷۷۸۲b;
                            double d10 = rVar3.f۷۷۸۵e;
                            double d11 = rVar3.f۷۷۸۴d;
                            return d5 >= d10 * d11 ? (Math.pow(d5 - rVar3.f۷۷۸۶f, 1.0d / rVar3.f۷۷۸۱a) - rVar3.f۷۷۸۳c) / d9 : (d5 - rVar3.f۷۷۸۷g) / d11;
                        case 2:
                            r rVar4 = rVar;
                            return d5 >= rVar4.f۷۷۸۵e ? Math.pow((rVar4.f۷۷۸۲b * d5) + rVar4.f۷۷۸۳c, rVar4.f۷۷۸۱a) : d5 * rVar4.f۷۷۸۴d;
                        default:
                            r rVar5 = rVar;
                            double d12 = rVar5.f۷۷۸۲b;
                            if (d5 >= rVar5.f۷۷۸۵e) {
                                return Math.pow((d12 * d5) + rVar5.f۷۷۸۳c, rVar5.f۷۷۸۱a) + rVar5.f۷۷۸۶f;
                            }
                            return rVar5.f۷۷۸۷g + (rVar5.f۷۷۸۴d * d5);
                    }
                }
            };
        } else {
            final int i5 = 1;
            iVar = new i() { // from class: b0.o
                @Override // p۰۰۴b0.i
                public final double d(double d5) {
                    switch (i5) {
                        case 0:
                            r rVar2 = rVar;
                            double d6 = rVar2.f۷۷۸۲b;
                            double d7 = rVar2.f۷۷۸۵e;
                            double d8 = rVar2.f۷۷۸۴d;
                            return d5 >= d7 * d8 ? (Math.pow(d5, 1.0d / rVar2.f۷۷۸۱a) - rVar2.f۷۷۸۳c) / d6 : d5 / d8;
                        case 1:
                            r rVar3 = rVar;
                            double d9 = rVar3.f۷۷۸۲b;
                            double d10 = rVar3.f۷۷۸۵e;
                            double d11 = rVar3.f۷۷۸۴d;
                            return d5 >= d10 * d11 ? (Math.pow(d5 - rVar3.f۷۷۸۶f, 1.0d / rVar3.f۷۷۸۱a) - rVar3.f۷۷۸۳c) / d9 : (d5 - rVar3.f۷۷۸۷g) / d11;
                        case 2:
                            r rVar4 = rVar;
                            return d5 >= rVar4.f۷۷۸۵e ? Math.pow((rVar4.f۷۷۸۲b * d5) + rVar4.f۷۷۸۳c, rVar4.f۷۷۸۱a) : d5 * rVar4.f۷۷۸۴d;
                        default:
                            r rVar5 = rVar;
                            double d12 = rVar5.f۷۷۸۲b;
                            if (d5 >= rVar5.f۷۷۸۵e) {
                                return Math.pow((d12 * d5) + rVar5.f۷۷۸۳c, rVar5.f۷۷۸۱a) + rVar5.f۷۷۸۶f;
                            }
                            return rVar5.f۷۷۸۷g + (rVar5.f۷۷۸۴d * d5);
                    }
                }
            };
        }
        i iVar3 = iVar;
        if (d3 == 0.0d && d4 == 0.0d) {
            final int i6 = 2;
            iVar2 = new i() { // from class: b0.o
                @Override // p۰۰۴b0.i
                public final double d(double d5) {
                    switch (i6) {
                        case 0:
                            r rVar2 = rVar;
                            double d6 = rVar2.f۷۷۸۲b;
                            double d7 = rVar2.f۷۷۸۵e;
                            double d8 = rVar2.f۷۷۸۴d;
                            return d5 >= d7 * d8 ? (Math.pow(d5, 1.0d / rVar2.f۷۷۸۱a) - rVar2.f۷۷۸۳c) / d6 : d5 / d8;
                        case 1:
                            r rVar3 = rVar;
                            double d9 = rVar3.f۷۷۸۲b;
                            double d10 = rVar3.f۷۷۸۵e;
                            double d11 = rVar3.f۷۷۸۴d;
                            return d5 >= d10 * d11 ? (Math.pow(d5 - rVar3.f۷۷۸۶f, 1.0d / rVar3.f۷۷۸۱a) - rVar3.f۷۷۸۳c) / d9 : (d5 - rVar3.f۷۷۸۷g) / d11;
                        case 2:
                            r rVar4 = rVar;
                            return d5 >= rVar4.f۷۷۸۵e ? Math.pow((rVar4.f۷۷۸۲b * d5) + rVar4.f۷۷۸۳c, rVar4.f۷۷۸۱a) : d5 * rVar4.f۷۷۸۴d;
                        default:
                            r rVar5 = rVar;
                            double d12 = rVar5.f۷۷۸۲b;
                            if (d5 >= rVar5.f۷۷۸۵e) {
                                return Math.pow((d12 * d5) + rVar5.f۷۷۸۳c, rVar5.f۷۷۸۱a) + rVar5.f۷۷۸۶f;
                            }
                            return rVar5.f۷۷۸۷g + (rVar5.f۷۷۸۴d * d5);
                    }
                }
            };
        } else {
            final int i7 = 3;
            iVar2 = new i() { // from class: b0.o
                @Override // p۰۰۴b0.i
                public final double d(double d5) {
                    switch (i7) {
                        case 0:
                            r rVar2 = rVar;
                            double d6 = rVar2.f۷۷۸۲b;
                            double d7 = rVar2.f۷۷۸۵e;
                            double d8 = rVar2.f۷۷۸۴d;
                            return d5 >= d7 * d8 ? (Math.pow(d5, 1.0d / rVar2.f۷۷۸۱a) - rVar2.f۷۷۸۳c) / d6 : d5 / d8;
                        case 1:
                            r rVar3 = rVar;
                            double d9 = rVar3.f۷۷۸۲b;
                            double d10 = rVar3.f۷۷۸۵e;
                            double d11 = rVar3.f۷۷۸۴d;
                            return d5 >= d10 * d11 ? (Math.pow(d5 - rVar3.f۷۷۸۶f, 1.0d / rVar3.f۷۷۸۱a) - rVar3.f۷۷۸۳c) / d9 : (d5 - rVar3.f۷۷۸۷g) / d11;
                        case 2:
                            r rVar4 = rVar;
                            return d5 >= rVar4.f۷۷۸۵e ? Math.pow((rVar4.f۷۷۸۲b * d5) + rVar4.f۷۷۸۳c, rVar4.f۷۷۸۱a) : d5 * rVar4.f۷۷۸۴d;
                        default:
                            r rVar5 = rVar;
                            double d12 = rVar5.f۷۷۸۲b;
                            if (d5 >= rVar5.f۷۷۸۵e) {
                                return Math.pow((d12 * d5) + rVar5.f۷۷۸۳c, rVar5.f۷۷۸۱a) + rVar5.f۷۷۸۶f;
                            }
                            return rVar5.f۷۷۸۷g + (rVar5.f۷۷۸۴d * d5);
                    }
                }
            };
        }
        this(str, fArr, sVar, null, iVar3, iVar2, 0.0f, 1.0f, rVar, i3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:40:0x022c  */
    /* JADX WARN: Code duplicated, block: B:65:0x027e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public q(String str, float[] fArr, s sVar, float[] fArr2, i iVar, i iVar2, float f3, float f4, r rVar, int i3) {
        int i4;
        boolean z3;
        q qVar;
        double d3;
        super(str, b.f۷۷۱۱a, i3);
        int i5 = 0;
        int i6 = 1;
        this.f۷۷۶۷d = sVar;
        this.f۷۷۶۸e = f3;
        this.f۷۷۶۹f = f4;
        this.f۷۷۷۰g = rVar;
        this.f۷۷۷۴k = iVar;
        this.f۷۷۷۵l = new p(this, i6);
        this.f۷۷۷۶m = new m(this, i5);
        this.f۷۷۷۷n = iVar2;
        this.f۷۷۷۸o = new p(this, i5);
        this.f۷۷۷۹p = new m(this, i6);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f3 >= f4) {
            throw new IllegalArgumentException("Invalid range: min=" + f3 + ", max=" + f4 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = f5 + f6 + fArr[2];
            fArr3[0] = f5 / f7;
            fArr3[1] = f6 / f7;
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = f8 + f9 + fArr[5];
            fArr3[2] = f8 / f10;
            fArr3[3] = f9 / f10;
            float f11 = fArr[6];
            float f12 = fArr[7];
            float f13 = f11 + f12 + fArr[8];
            fArr3[4] = f11 / f13;
            fArr3[5] = f12 / f13;
        } else {
            System.arraycopy(fArr, 0, fArr3, 0, 6);
        }
        this.f۷۷۷۱h = fArr3;
        if (fArr2 == null) {
            float f14 = fArr3[0];
            float f15 = fArr3[1];
            float f16 = fArr3[2];
            float f17 = fArr3[3];
            float f18 = fArr3[4];
            float f19 = fArr3[5];
            float f20 = 1;
            float f21 = (f20 - f14) / f15;
            float f22 = (f20 - f16) / f17;
            float f23 = (f20 - f18) / f19;
            float f24 = sVar.f۷۷۸۸a;
            float f25 = sVar.f۷۷۸۹b;
            float f26 = (f20 - f24) / f25;
            float f27 = f14 / f15;
            float f28 = (f16 / f17) - f27;
            float f29 = (f24 / f25) - f27;
            float f30 = f22 - f21;
            float f31 = (f18 / f19) - f27;
            float f32 = (((f26 - f21) * f28) - (f29 * f30)) / (((f23 - f21) * f28) - (f30 * f31));
            float f33 = (f29 - (f31 * f32)) / f28;
            float f34 = (1.0f - f33) - f32;
            float f35 = f34 / f15;
            float f36 = f33 / f17;
            float f37 = f32 / f19;
            this.f۷۷۷۲i = new float[]{f35 * f14, f34, ((1.0f - f14) - f15) * f35, f36 * f16, f33, ((1.0f - f16) - f17) * f36, f37 * f18, f32, ((1.0f - f18) - f19) * f37};
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f۷۷۷۲i = fArr2;
        }
        this.f۷۷۷۳j = j.g(this.f۷۷۷۲i);
        float fB = j.b(fArr3);
        float[] fArr4 = d.f۷۷۱۹a;
        if (fB / j.b(d.f۷۷۲۰b) > 0.9f) {
            float[] fArr5 = d.f۷۷۱۹a;
            float f38 = fArr3[0];
            float f39 = fArr5[0];
            float f40 = fArr3[1];
            float f41 = fArr5[1];
            float f42 = fArr3[2] - fArr5[2];
            float f43 = fArr3[3] - fArr5[3];
            float f44 = fArr3[4];
            float f45 = fArr5[4];
            float f46 = fArr3[5];
            float f47 = fArr5[5];
            float[] fArr6 = {f38 - f39, f40 - f41, f42, f43, f44 - f45, f46 - f47};
            if (j.f(fArr6[0], fArr6[1], f39 - f45, f41 - f47) < 0.0f) {
                i4 = 0;
            } else if (j.f(fArr5[0] - fArr5[2], fArr5[1] - fArr5[3], fArr6[0], fArr6[1]) >= 0.0f && j.f(fArr6[2], fArr6[3], fArr5[2] - fArr5[0], fArr5[3] - fArr5[1]) >= 0.0f && j.f(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f && j.f(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                i4 = 0;
                if (j.f(fArr5[4] - fArr5[0], fArr5[5] - fArr5[1], fArr6[4], fArr6[5]) < 0.0f) {
                }
            } else {
                i4 = 0;
            }
            int i7 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
        } else {
            i4 = 0;
            int i8 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
        }
        if (i3 != 0) {
            float[] fArr7 = d.f۷۷۱۹a;
            if (fArr3 != fArr7) {
                int i9 = i4;
                while (true) {
                    if (i9 < 6) {
                        if (Float.compare(fArr3[i9], fArr7[i9]) == 0 || Math.abs(fArr3[i9] - fArr7[i9]) <= 0.001f) {
                            i9++;
                        }
                    } else {
                        if (j.d(sVar, j.f۷۷۵۱d)) {
                            break;
                        }
                        float[] fArr8 = d.f۷۷۱۹a;
                        qVar = d.f۷۷۲۱c;
                        d3 = 0.0d;
                        while (true) {
                            if (d3 <= 1.0d) {
                                z3 = 1;
                                break;
                            } else if (Math.abs(iVar.d(d3) - qVar.f۷۷۷۴k.d(d3)) <= 0.001d) {
                            }
                            d3 += 0.00392156862745098d;
                        }
                    }
                    z3 = i4;
                    break;
                }
            }
            if (j.d(sVar, j.f۷۷۵۱d) || f3 != 0.0f || f4 != 1.0f) {
                z3 = i4;
                break;
            }
            float[] fArr9 = d.f۷۷۱۹a;
            qVar = d.f۷۷۲۱c;
            d3 = 0.0d;
            while (true) {
                if (d3 <= 1.0d) {
                    z3 = 1;
                    break;
                } else {
                    if (Math.abs(iVar.d(d3) - qVar.f۷۷۷۴k.d(d3)) <= 0.001d || Math.abs(iVar2.d(d3) - qVar.f۷۷۷۷n.d(d3)) > 0.001d) {
                        z3 = i4;
                        break;
                    }
                    d3 += 0.00392156862745098d;
                }
            }
        } else {
            z3 = 1;
        }
        this.f۷۷۸۰q = z3;
    }
}
