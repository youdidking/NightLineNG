package p۰۰۱a0;

import X.d;
import Z.b;
import Z.c;
import java.util.Arrays;
import p۰۴۵m2.j;
import p۰۷۱u2.h;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f۶۸۹۲a;

    public static float[] a() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final long b(long j3, float[] fArr) {
        float fD = c.d(j3);
        float fE = c.e(j3);
        float f3 = 1 / (((fArr[7] * fE) + (fArr[3] * fD)) + fArr[15]);
        if (Float.isInfinite(f3) || Float.isNaN(f3)) {
            f3 = 0.0f;
        }
        return d.g(((fArr[4] * fE) + (fArr[0] * fD) + fArr[12]) * f3, ((fArr[5] * fE) + (fArr[1] * fD) + fArr[13]) * f3);
    }

    public static final void c(float[] fArr, b bVar) {
        long jB = b(d.g(bVar.f۶۷۹۰a, bVar.f۶۷۹۱b), fArr);
        long jB2 = b(d.g(bVar.f۶۷۹۰a, bVar.f۶۷۹۳d), fArr);
        long jB3 = b(d.g(bVar.f۶۷۹۲c, bVar.f۶۷۹۱b), fArr);
        long jB4 = b(d.g(bVar.f۶۷۹۲c, bVar.f۶۷۹۳d), fArr);
        bVar.f۶۷۹۰a = Math.min(Math.min(c.d(jB), c.d(jB2)), Math.min(c.d(jB3), c.d(jB4)));
        bVar.f۶۷۹۱b = Math.min(Math.min(c.e(jB), c.e(jB2)), Math.min(c.e(jB3), c.e(jB4)));
        bVar.f۶۷۹۲c = Math.max(Math.max(c.d(jB), c.d(jB2)), Math.max(c.d(jB3), c.d(jB4)));
        bVar.f۶۷۹۳d = Math.max(Math.max(c.e(jB), c.e(jB2)), Math.max(c.e(jB3), c.e(jB4)));
    }

    public static final void d(float[] fArr) {
        int i3 = 0;
        while (i3 < 4) {
            int i4 = 0;
            while (i4 < 4) {
                fArr[(i4 * 4) + i3] = i3 == i4 ? 1.0f : 0.0f;
                i4++;
            }
            i3++;
        }
    }

    public static final void e(float[] fArr, float f3) {
        double d3 = (((double) f3) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d3);
        float fSin = (float) Math.sin(d3);
        float f4 = fArr[0];
        float f5 = fArr[4];
        float f6 = (fSin * f5) + (fCos * f4);
        float f7 = -fSin;
        float f8 = (f5 * fCos) + (f4 * f7);
        float f9 = fArr[1];
        float f10 = fArr[5];
        float f11 = (fSin * f10) + (fCos * f9);
        float f12 = (f10 * fCos) + (f9 * f7);
        float f13 = fArr[2];
        float f14 = fArr[6];
        float f15 = (fSin * f14) + (fCos * f13);
        float f16 = (f14 * fCos) + (f13 * f7);
        float f17 = fArr[3];
        float f18 = fArr[7];
        float f19 = (fSin * f18) + (fCos * f17);
        fArr[0] = f6;
        fArr[1] = f11;
        fArr[2] = f15;
        fArr[3] = f19;
        fArr[4] = f8;
        fArr[5] = f12;
        fArr[6] = f16;
        fArr[7] = (fCos * f18) + (f7 * f17);
    }

    public static final void f(float[] fArr, float f3, float f4, float f5) {
        fArr[0] = fArr[0] * f3;
        fArr[1] = fArr[1] * f3;
        fArr[2] = fArr[2] * f3;
        fArr[3] = fArr[3] * f3;
        fArr[4] = fArr[4] * f4;
        fArr[5] = fArr[5] * f4;
        fArr[6] = fArr[6] * f4;
        fArr[7] = fArr[7] * f4;
        fArr[8] = fArr[8] * f5;
        fArr[9] = fArr[9] * f5;
        fArr[10] = fArr[10] * f5;
        fArr[11] = fArr[11] * f5;
    }

    public static final void g(float[] fArr, float[] fArr2) {
        float fK = K.k(fArr, 0, fArr2, 0);
        float fK2 = K.k(fArr, 0, fArr2, 1);
        float fK3 = K.k(fArr, 0, fArr2, 2);
        float fK4 = K.k(fArr, 0, fArr2, 3);
        float fK5 = K.k(fArr, 1, fArr2, 0);
        float fK6 = K.k(fArr, 1, fArr2, 1);
        float fK7 = K.k(fArr, 1, fArr2, 2);
        float fK8 = K.k(fArr, 1, fArr2, 3);
        float fK9 = K.k(fArr, 2, fArr2, 0);
        float fK10 = K.k(fArr, 2, fArr2, 1);
        float fK11 = K.k(fArr, 2, fArr2, 2);
        float fK12 = K.k(fArr, 2, fArr2, 3);
        float fK13 = K.k(fArr, 3, fArr2, 0);
        float fK14 = K.k(fArr, 3, fArr2, 1);
        float fK15 = K.k(fArr, 3, fArr2, 2);
        float fK16 = K.k(fArr, 3, fArr2, 3);
        fArr[0] = fK;
        fArr[1] = fK2;
        fArr[2] = fK3;
        fArr[3] = fK4;
        fArr[4] = fK5;
        fArr[5] = fK6;
        fArr[6] = fK7;
        fArr[7] = fK8;
        fArr[8] = fK9;
        fArr[9] = fK10;
        fArr[10] = fK11;
        fArr[11] = fK12;
        fArr[12] = fK13;
        fArr[13] = fK14;
        fArr[14] = fK15;
        fArr[15] = fK16;
    }

    public static final void h(float[] fArr, float f3, float f4, float f5) {
        float f6 = (fArr[8] * f5) + (fArr[4] * f4) + (fArr[0] * f3) + fArr[12];
        float f7 = (fArr[9] * f5) + (fArr[5] * f4) + (fArr[1] * f3) + fArr[13];
        float f8 = (fArr[10] * f5) + (fArr[6] * f4) + (fArr[2] * f3) + fArr[14];
        float f9 = (fArr[11] * f5) + (fArr[7] * f4) + (fArr[3] * f3) + fArr[15];
        fArr[12] = f6;
        fArr[13] = f7;
        fArr[14] = f8;
        fArr[15] = f9;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof E) {
            return j.a(this.f۶۸۹۲a, ((E) obj).f۶۸۹۲a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f۶۸۹۲a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |");
        float[] fArr = this.f۶۸۹۲a;
        sb.append(fArr[0]);
        sb.append(' ');
        sb.append(fArr[1]);
        sb.append(' ');
        sb.append(fArr[2]);
        sb.append(' ');
        sb.append(fArr[3]);
        sb.append("|\n            |");
        sb.append(fArr[4]);
        sb.append(' ');
        sb.append(fArr[5]);
        sb.append(' ');
        sb.append(fArr[6]);
        sb.append(' ');
        sb.append(fArr[7]);
        sb.append("|\n            |");
        sb.append(fArr[8]);
        sb.append(' ');
        sb.append(fArr[9]);
        sb.append(' ');
        sb.append(fArr[10]);
        sb.append(' ');
        sb.append(fArr[11]);
        sb.append("|\n            |");
        sb.append(fArr[12]);
        sb.append(' ');
        sb.append(fArr[13]);
        sb.append(' ');
        sb.append(fArr[14]);
        sb.append(' ');
        sb.append(fArr[15]);
        sb.append("|\n        ");
        return h.n(sb.toString());
    }
}
