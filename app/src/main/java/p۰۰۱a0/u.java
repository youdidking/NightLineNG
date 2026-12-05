package p۰۰۱a0;

import p۰۰۴b0.c;
import p۰۰۴b0.d;
import p۰۰۴b0.g;
import p۰۰۴b0.h;
import p۰۰۴b0.j;
import p۰۳۱j.q;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f۶۹۷۷b = K.d(4278190080L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f۶۹۷۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f۶۹۷۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f۶۹۸۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f۶۹۸۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f۶۹۸۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f۶۹۸۳h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۶۹۸۴a;

    static {
        K.d(4282664004L);
        K.d(4287137928L);
        K.d(4291611852L);
        f۶۹۷۸c = K.d(4294967295L);
        f۶۹۷۹d = K.d(4294901760L);
        K.d(4278255360L);
        f۶۹۸۰e = K.d(4278190335L);
        K.d(4294967040L);
        K.d(4278255615L);
        K.d(4294902015L);
        f۶۹۸۱f = K.c(0);
        f۶۹۸۲g = K.b(0.0f, 0.0f, 0.0f, 0.0f, d.f۷۷۳۷s);
    }

    public /* synthetic */ u(long j3) {
        this.f۶۹۸۴a = j3;
    }

    public static final long a(long j3, c cVar) {
        g gVarE;
        c cVarF = f(j3);
        int i3 = cVarF.f۷۷۱۸c;
        int i4 = cVar.f۷۷۱۸c;
        if ((i3 | i4) < 0) {
            gVarE = j.e(cVarF, cVar, 0);
        } else {
            q qVar = h.f۷۷۴۷a;
            int i5 = i3 | (i4 << 6);
            Object objF = qVar.f(i5);
            if (objF == null) {
                objF = j.e(cVarF, cVar, 0);
                qVar.i(i5, objF);
            }
            gVarE = (g) objF;
        }
        return gVarE.a(j3);
    }

    public static long b(float f3, long j3) {
        return K.b(h(j3), g(j3), e(j3), f3, f(j3));
    }

    public static final boolean c(long j3, long j4) {
        return j3 == j4;
    }

    public static final float d(long j3) {
        float fO;
        float f3;
        if ((63 & j3) == 0) {
            fO = (float) X.d.O((j3 >>> 56) & 255);
            f3 = 255.0f;
        } else {
            fO = (float) X.d.O((j3 >>> 6) & 1023);
            f3 = 1023.0f;
        }
        return fO / f3;
    }

    public static final float e(long j3) {
        int i3;
        int i4;
        int i5;
        if ((63 & j3) == 0) {
            return ((float) X.d.O((j3 >>> 32) & 255)) / 255.0f;
        }
        short s3 = (short) ((j3 >>> 16) & 65535);
        int i6 = Short.MIN_VALUE & s3;
        int i7 = ((65535 & s3) >>> 10) & 31;
        int i8 = s3 & 1023;
        if (i7 != 0) {
            int i9 = i8 << 13;
            if (i7 == 31) {
                i3 = 255;
                if (i9 != 0) {
                    i9 |= 4194304;
                }
            } else {
                i3 = i7 + 112;
            }
            int i10 = i3;
            i4 = i9;
            i5 = i10;
        } else {
            if (i8 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i8 + 1056964608) - A.f۶۸۸۹a;
                return i6 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i5 = 0;
            i4 = 0;
        }
        return Float.intBitsToFloat((i5 << 23) | (i6 << 16) | i4);
    }

    public static final c f(long j3) {
        float[] fArr = d.f۷۷۱۹a;
        return d.f۷۷۳۹u[(int) (j3 & 63)];
    }

    public static final float g(long j3) {
        int i3;
        int i4;
        int i5;
        if ((63 & j3) == 0) {
            return ((float) X.d.O((j3 >>> 40) & 255)) / 255.0f;
        }
        short s3 = (short) ((j3 >>> 32) & 65535);
        int i6 = Short.MIN_VALUE & s3;
        int i7 = ((65535 & s3) >>> 10) & 31;
        int i8 = s3 & 1023;
        if (i7 != 0) {
            int i9 = i8 << 13;
            if (i7 == 31) {
                i3 = 255;
                if (i9 != 0) {
                    i9 |= 4194304;
                }
            } else {
                i3 = i7 + 112;
            }
            int i10 = i3;
            i4 = i9;
            i5 = i10;
        } else {
            if (i8 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i8 + 1056964608) - A.f۶۸۸۹a;
                return i6 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i5 = 0;
            i4 = 0;
        }
        return Float.intBitsToFloat((i5 << 23) | (i6 << 16) | i4);
    }

    public static final float h(long j3) {
        int i3;
        int i4;
        int i5;
        long j4 = 63 & j3;
        long j5 = j3 >>> 48;
        if (j4 == 0) {
            return ((float) X.d.O(j5 & 255)) / 255.0f;
        }
        short s3 = (short) (j5 & 65535);
        int i6 = Short.MIN_VALUE & s3;
        int i7 = ((65535 & s3) >>> 10) & 31;
        int i8 = s3 & 1023;
        if (i7 != 0) {
            int i9 = i8 << 13;
            if (i7 == 31) {
                i3 = 255;
                if (i9 != 0) {
                    i9 |= 4194304;
                }
            } else {
                i3 = i7 + 112;
            }
            int i10 = i3;
            i4 = i9;
            i5 = i10;
        } else {
            if (i8 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i8 + 1056964608) - A.f۶۸۸۹a;
                return i6 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i5 = 0;
            i4 = 0;
        }
        return Float.intBitsToFloat((i5 << 23) | (i6 << 16) | i4);
    }

    public static String i(long j3) {
        return "Color(" + h(j3) + ", " + g(j3) + ", " + e(j3) + ", " + d(j3) + ", " + f(j3).f۷۷۱۶a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return this.f۶۹۸۴a == ((u) obj).f۶۹۸۴a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۶۹۸۴a);
    }

    public final String toString() {
        return i(this.f۶۹۸۴a);
    }
}
