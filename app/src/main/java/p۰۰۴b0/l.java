package p۰۰۴b0;

import p۰۰۱a0.K;
import p۰۵۳o2.a;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f۷۷۵۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f۷۷۵۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[] f۷۷۵۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[] f۷۷۵۷g;

    static {
        float[] fArrH = j.h(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, j.c(a.f۷۷۰۹b.f۷۷۱۰a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f۷۷۵۴d = fArrH;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f۷۷۵۵e = fArr;
        f۷۷۵۶f = j.g(fArrH);
        f۷۷۵۷g = j.g(fArr);
    }

    @Override // p۰۰۴b0.c
    public final float a(int i3) {
        return i3 == 0 ? 1.0f : 0.5f;
    }

    @Override // p۰۰۴b0.c
    public final float b(int i3) {
        return i3 == 0 ? 0.0f : -0.5f;
    }

    @Override // p۰۰۴b0.c
    public final long d(float f3, float f4, float f5) {
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (f4 < -0.5f) {
            f4 = -0.5f;
        }
        if (f4 > 0.5f) {
            f4 = 0.5f;
        }
        if (f5 < -0.5f) {
            f5 = -0.5f;
        }
        float f6 = f5 <= 0.5f ? f5 : 0.5f;
        float[] fArr = f۷۷۵۷g;
        float f7 = (fArr[6] * f6) + (fArr[3] * f4) + (fArr[0] * f3);
        float f8 = (fArr[7] * f6) + (fArr[4] * f4) + (fArr[1] * f3);
        float f9 = (fArr[8] * f6) + (fArr[5] * f4) + (fArr[2] * f3);
        float f10 = f7 * f7 * f7;
        float f11 = f8 * f8 * f8;
        float f12 = f9 * f9 * f9;
        float[] fArr2 = f۷۷۵۶f;
        return (((long) Float.floatToRawIntBits((fArr2[7] * f12) + (fArr2[4] * f11) + (fArr2[1] * f10))) & 4294967295L) | (((long) Float.floatToRawIntBits((fArr2[6] * f12) + ((fArr2[3] * f11) + (fArr2[0] * f10)))) << 32);
    }

    @Override // p۰۰۴b0.c
    public final float e(float f3, float f4, float f5) {
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (f4 < -0.5f) {
            f4 = -0.5f;
        }
        if (f4 > 0.5f) {
            f4 = 0.5f;
        }
        if (f5 < -0.5f) {
            f5 = -0.5f;
        }
        float f6 = f5 <= 0.5f ? f5 : 0.5f;
        float[] fArr = f۷۷۵۷g;
        float f7 = (fArr[6] * f6) + (fArr[3] * f4) + (fArr[0] * f3);
        float f8 = (fArr[7] * f6) + (fArr[4] * f4) + (fArr[1] * f3);
        float f9 = (fArr[8] * f6) + (fArr[5] * f4) + (fArr[2] * f3);
        float f10 = f7 * f7 * f7;
        float f11 = f8 * f8 * f8;
        float f12 = f9 * f9 * f9;
        float[] fArr2 = f۷۷۵۶f;
        return (fArr2[8] * f12) + (fArr2[5] * f11) + (fArr2[2] * f10);
    }

    @Override // p۰۰۴b0.c
    public final long f(float f3, float f4, float f5, float f6, c cVar) {
        float[] fArr = f۷۷۵۴d;
        float f7 = (fArr[6] * f5) + (fArr[3] * f4) + (fArr[0] * f3);
        float f8 = (fArr[7] * f5) + (fArr[4] * f4) + (fArr[1] * f3);
        float f9 = (fArr[8] * f5) + (fArr[5] * f4) + (fArr[2] * f3);
        float fR = a.R(f7);
        float fR2 = a.R(f8);
        float fR3 = a.R(f9);
        float[] fArr2 = f۷۷۵۵e;
        return K.b((fArr2[6] * fR3) + (fArr2[3] * fR2) + (fArr2[0] * fR), (fArr2[7] * fR3) + (fArr2[4] * fR2) + (fArr2[1] * fR), (fArr2[8] * fR3) + (fArr2[5] * fR2) + (fArr2[2] * fR), f6, cVar);
    }
}
