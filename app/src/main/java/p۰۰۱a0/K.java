package p۰۰۱a0;

import N0.i;
import V2.d;
import X.k;
import Z.a;
import Z.e;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.DisplayMetrics;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p۰۰۴b0.b;
import p۰۰۴b0.c;
import p۰۰۴b0.l;
import p۰۰۴b0.m;
import p۰۰۴b0.q;
import p۰۰۷c0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f۶۸۹۷a = new d(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f۶۸۹۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f۶۸۹۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f۶۹۰۰d;

    public static final Rect A(Z.d dVar) {
        return new Rect((int) dVar.f۶۷۹۶a, (int) dVar.f۶۷۹۷b, (int) dVar.f۶۷۹۸c, (int) dVar.f۶۷۹۹d);
    }

    public static final RectF B(Z.d dVar) {
        return new RectF(dVar.f۶۷۹۶a, dVar.f۶۷۹۷b, dVar.f۶۷۹۸c, dVar.f۶۷۹۹d);
    }

    public static final int C(long j3) {
        float[] fArr = p۰۰۴b0.d.f۷۷۱۹a;
        return (int) (u.a(j3, p۰۰۴b0.d.f۷۷۲۱c) >>> 32);
    }

    public static final Bitmap.Config D(int i3) {
        if (!D.a(i3, 0)) {
            if (D.a(i3, 1)) {
                return Bitmap.Config.ALPHA_8;
            }
            if (D.a(i3, 2)) {
                return Bitmap.Config.RGB_565;
            }
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 26 && D.a(i3, 3)) {
                return Bitmap.Config.RGBA_F16;
            }
            if (i4 >= 26 && D.a(i3, 4)) {
                return Bitmap.Config.HARDWARE;
            }
        }
        return Bitmap.Config.ARGB_8888;
    }

    public static final Z.d E(RectF rectF) {
        return new Z.d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final PorterDuff.Mode F(int i3) {
        if (o(i3, 0)) {
            return PorterDuff.Mode.CLEAR;
        }
        if (o(i3, 1)) {
            return PorterDuff.Mode.SRC;
        }
        if (o(i3, 2)) {
            return PorterDuff.Mode.DST;
        }
        if (!o(i3, 3)) {
            if (o(i3, 4)) {
                return PorterDuff.Mode.DST_OVER;
            }
            if (o(i3, 5)) {
                return PorterDuff.Mode.SRC_IN;
            }
            if (o(i3, 6)) {
                return PorterDuff.Mode.DST_IN;
            }
            if (o(i3, 7)) {
                return PorterDuff.Mode.SRC_OUT;
            }
            if (o(i3, 8)) {
                return PorterDuff.Mode.DST_OUT;
            }
            if (o(i3, 9)) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            if (o(i3, 10)) {
                return PorterDuff.Mode.DST_ATOP;
            }
            if (o(i3, 11)) {
                return PorterDuff.Mode.XOR;
            }
            if (o(i3, 12)) {
                return PorterDuff.Mode.ADD;
            }
            if (o(i3, 14)) {
                return PorterDuff.Mode.SCREEN;
            }
            if (o(i3, 15)) {
                return PorterDuff.Mode.OVERLAY;
            }
            if (o(i3, 16)) {
                return PorterDuff.Mode.DARKEN;
            }
            if (o(i3, 17)) {
                return PorterDuff.Mode.LIGHTEN;
            }
            if (o(i3, 13)) {
                return PorterDuff.Mode.MULTIPLY;
            }
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d A[PHI: r0
  0x000d: PHI (r0v2 float) = (r0v1 float), (r0v0 float) binds: [B:11:0x001c, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public static final int G(float f3, float[] fArr, int i3) {
        float f4 = 0.0f;
        if (f3 >= 0.0f) {
            f4 = 1.0f;
            if (f3 > 1.0f) {
                if (f3 <= 1.0000008f) {
                    f3 = f4;
                } else {
                    f3 = Float.NaN;
                }
            }
        } else if (f3 >= -8.34465E-7f) {
            f3 = f4;
        } else {
            f3 = Float.NaN;
        }
        fArr[i3] = f3;
        return !Float.isNaN(f3) ? 1 : 0;
    }

    public static final C۰۴۴۶c a(C۰۴۵۰g r3) {
        Canvas canvas = AbstractC۰۴۴۷d.f۶۹۵۱a;
        C۰۴۴۶c r4 = new C۰۴۴۶c();
        r4.f۶۹۴۸a = new Canvas(l(r3));
        return r4;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x014b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0161  */
    /* JADX WARN: Code duplicated, block: B:113:0x0164  */
    /* JADX WARN: Code duplicated, block: B:115:0x0168  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a A[PHI: r2
  0x016a: PHI (r2v5 int) = (r2v2 int), (r2v4 int), (r2v0 int) binds: [B:123:0x017f, B:115:0x0168, B:111:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:121:0x0178  */
    /* JADX WARN: Code duplicated, block: B:123:0x017f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x019d  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final long b(float f3, float f4, float f5, float f6, c cVar) {
        int i3;
        int i4;
        int i5;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float f7;
        int i21 = 31;
        if (cVar.c()) {
            float f8 = f6 < 0.0f ? 0.0f : f6;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i22 = ((int) ((f8 * 255.0f) + 0.5f)) << 24;
            float f9 = f3 < 0.0f ? 0.0f : f3;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            int i23 = i22 | (((int) ((f9 * 255.0f) + 0.5f)) << 16);
            float f10 = f4 < 0.0f ? 0.0f : f4;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            int i24 = i23 | (((int) ((f10 * 255.0f) + 0.5f)) << 8);
            f7 = f5 >= 0.0f ? f5 : 0.0f;
            long j3 = ((long) (i24 | ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i25 = u.f۶۹۸۳h;
            return j3;
        }
        int i26 = b.f۷۷۱۵e;
        if (((int) (cVar.f۷۷۱۷b >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i27 = cVar.f۷۷۱۸c;
        if (i27 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float fB3 = cVar.b(0);
        float fA3 = cVar.a(0);
        if (f3 >= fB3) {
            fB3 = f3;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i28 = iFloatToRawIntBits3 >>> 31;
        int i29 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i30 = iFloatToRawIntBits3 & 8388607;
        if (i29 == 255) {
            i4 = i30 != 0 ? 512 : 0;
            i3 = 31;
        } else {
            i3 = i29 - 112;
            if (i3 >= 31) {
                i3 = 49;
                i4 = 0;
            } else {
                if (i3 > 0) {
                    int i31 = i30 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i5 = (((i3 << 10) | i31) + 1) | (i28 << 15);
                    } else {
                        i4 = i31;
                    }
                    short s3 = (short) i5;
                    fB = cVar.b(1);
                    fA = cVar.a(1);
                    if (f4 >= fB) {
                        fB = f4;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i6 = iFloatToRawIntBits >>> 31;
                    i7 = (iFloatToRawIntBits >>> 23) & 255;
                    i8 = iFloatToRawIntBits & 8388607;
                    if (i7 == 255) {
                        if (i8 != 0) {
                            i11 = 512;
                        } else {
                            i11 = 0;
                        }
                        i9 = 31;
                    } else {
                        i9 = i7 - 112;
                        if (i9 >= 31) {
                            i9 = 49;
                            i11 = 0;
                        } else {
                            if (i9 <= 0) {
                                i10 = i8 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i12 = (((i9 << 10) | i10) + 1) | (i6 << 15);
                                } else {
                                    i11 = i10;
                                }
                                short s4 = (short) i12;
                                fB2 = cVar.b(2);
                                fA2 = cVar.a(2);
                                if (f5 >= fB2) {
                                    fB2 = f5;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i14 = iFloatToRawIntBits2 >>> 31;
                                i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i16 = 8388607 & iFloatToRawIntBits2;
                                if (i15 == 255) {
                                    if (i16 != 0) {
                                        i18 = 512;
                                    } else {
                                        i18 = 0;
                                    }
                                    i19 = (i14 << 15) | (i21 << 10) | i18;
                                } else {
                                    i17 = i15 - 112;
                                    if (i17 >= 31) {
                                        i21 = 49;
                                    } else {
                                        if (i17 <= 0) {
                                            i18 = i16 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i19 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                                            } else {
                                                i21 = i17;
                                            }
                                        } else if (i17 >= -10) {
                                            i20 = (i16 | 8388608) >> (1 - i17);
                                            if ((i20 & 4096) != 0) {
                                                i20 += 8192;
                                            }
                                            i18 = i20 >> 13;
                                            i21 = 0;
                                        } else {
                                            i21 = 0;
                                        }
                                        i19 = (i14 << 15) | (i21 << 10) | i18;
                                    }
                                    i18 = 0;
                                    i19 = (i14 << 15) | (i21 << 10) | i18;
                                }
                                short s5 = (short) i19;
                                f7 = f6 >= 0.0f ? f6 : 0.0f;
                                long j4 = ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s3) & 65535) << 48) | ((((long) s4) & 65535) << 32) | ((((long) s5) & 65535) << 16) | (((long) i27) & 63);
                                int i32 = u.f۶۹۸۳h;
                                return j4;
                            }
                            if (i9 >= -10) {
                                i13 = (i8 | 8388608) >> (1 - i9);
                                if ((i13 & 4096) != 0) {
                                    i13 += 8192;
                                }
                                i11 = i13 >> 13;
                            } else {
                                i11 = 0;
                            }
                            i9 = 0;
                        }
                    }
                    i12 = i11 | (i6 << 15) | (i9 << 10);
                    short s6 = (short) i12;
                    fB2 = cVar.b(2);
                    fA2 = cVar.a(2);
                    if (f5 >= fB2) {
                        fB2 = f5;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i14 = iFloatToRawIntBits2 >>> 31;
                    i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i16 = 8388607 & iFloatToRawIntBits2;
                    if (i15 == 255) {
                        if (i16 != 0) {
                            i18 = 512;
                        } else {
                            i18 = 0;
                        }
                        i19 = (i14 << 15) | (i21 << 10) | i18;
                    } else {
                        i17 = i15 - 112;
                        if (i17 >= 31) {
                            i21 = 49;
                        } else {
                            if (i17 <= 0) {
                                i18 = i16 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i19 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                                } else {
                                    i21 = i17;
                                }
                            } else if (i17 >= -10) {
                                i20 = (i16 | 8388608) >> (1 - i17);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i18 = i20 >> 13;
                                i21 = 0;
                            } else {
                                i21 = 0;
                            }
                            i19 = (i14 << 15) | (i21 << 10) | i18;
                        }
                        i18 = 0;
                        i19 = (i14 << 15) | (i21 << 10) | i18;
                    }
                    short s7 = (short) i19;
                    if (f6 >= 0.0f) {
                    }
                    long j5 = ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s3) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) s7) & 65535) << 16) | (((long) i27) & 63);
                    int i33 = u.f۶۹۸۳h;
                    return j5;
                }
                if (i3 >= -10) {
                    int i34 = (i30 | 8388608) >> (1 - i3);
                    if ((i34 & 4096) != 0) {
                        i34 += 8192;
                    }
                    i4 = i34 >> 13;
                } else {
                    i4 = 0;
                }
                i3 = 0;
            }
        }
        i5 = i4 | (i28 << 15) | (i3 << 10);
        short s8 = (short) i5;
        fB = cVar.b(1);
        fA = cVar.a(1);
        if (f4 >= fB) {
            fB = f4;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i6 = iFloatToRawIntBits >>> 31;
        i7 = (iFloatToRawIntBits >>> 23) & 255;
        i8 = iFloatToRawIntBits & 8388607;
        if (i7 == 255) {
            if (i8 != 0) {
                i11 = 512;
            } else {
                i11 = 0;
            }
            i9 = 31;
        } else {
            i9 = i7 - 112;
            if (i9 >= 31) {
                i9 = 49;
                i11 = 0;
            } else {
                if (i9 <= 0) {
                    i10 = i8 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i12 = (((i9 << 10) | i10) + 1) | (i6 << 15);
                    } else {
                        i11 = i10;
                    }
                    short s9 = (short) i12;
                    fB2 = cVar.b(2);
                    fA2 = cVar.a(2);
                    if (f5 >= fB2) {
                        fB2 = f5;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i14 = iFloatToRawIntBits2 >>> 31;
                    i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i16 = 8388607 & iFloatToRawIntBits2;
                    if (i15 == 255) {
                        if (i16 != 0) {
                            i18 = 512;
                        } else {
                            i18 = 0;
                        }
                        i19 = (i14 << 15) | (i21 << 10) | i18;
                    } else {
                        i17 = i15 - 112;
                        if (i17 >= 31) {
                            i21 = 49;
                        } else {
                            if (i17 <= 0) {
                                i18 = i16 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i19 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                                } else {
                                    i21 = i17;
                                }
                            } else if (i17 >= -10) {
                                i20 = (i16 | 8388608) >> (1 - i17);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i18 = i20 >> 13;
                                i21 = 0;
                            } else {
                                i21 = 0;
                            }
                            i19 = (i14 << 15) | (i21 << 10) | i18;
                        }
                        i18 = 0;
                        i19 = (i14 << 15) | (i21 << 10) | i18;
                    }
                    short s10 = (short) i19;
                    if (f6 >= 0.0f) {
                    }
                    long j6 = ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s8) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((((long) s10) & 65535) << 16) | (((long) i27) & 63);
                    int i35 = u.f۶۹۸۳h;
                    return j6;
                }
                if (i9 >= -10) {
                    i13 = (i8 | 8388608) >> (1 - i9);
                    if ((i13 & 4096) != 0) {
                        i13 += 8192;
                    }
                    i11 = i13 >> 13;
                } else {
                    i11 = 0;
                }
                i9 = 0;
            }
        }
        i12 = i11 | (i6 << 15) | (i9 << 10);
        short s11 = (short) i12;
        fB2 = cVar.b(2);
        fA2 = cVar.a(2);
        if (f5 >= fB2) {
            fB2 = f5;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i14 = iFloatToRawIntBits2 >>> 31;
        i15 = (iFloatToRawIntBits2 >>> 23) & 255;
        i16 = 8388607 & iFloatToRawIntBits2;
        if (i15 == 255) {
            if (i16 != 0) {
                i18 = 512;
            } else {
                i18 = 0;
            }
            i19 = (i14 << 15) | (i21 << 10) | i18;
        } else {
            i17 = i15 - 112;
            if (i17 >= 31) {
                i21 = 49;
            } else {
                if (i17 <= 0) {
                    i18 = i16 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i19 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                    } else {
                        i21 = i17;
                    }
                } else if (i17 >= -10) {
                    i20 = (i16 | 8388608) >> (1 - i17);
                    if ((i20 & 4096) != 0) {
                        i20 += 8192;
                    }
                    i18 = i20 >> 13;
                    i21 = 0;
                } else {
                    i21 = 0;
                }
                i19 = (i14 << 15) | (i21 << 10) | i18;
            }
            i18 = 0;
            i19 = (i14 << 15) | (i21 << 10) | i18;
        }
        short s12 = (short) i19;
        if (f6 >= 0.0f) {
        }
        long j7 = ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s8) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((((long) s12) & 65535) << 16) | (((long) i27) & 63);
        int i36 = u.f۶۹۸۳h;
        return j7;
    }

    public static final long c(int i3) {
        long j3 = ((long) i3) << 32;
        int i4 = u.f۶۹۸۳h;
        return j3;
    }

    public static final long d(long j3) {
        long j4 = j3 << 32;
        int i3 = u.f۶۹۸۳h;
        return j4;
    }

    public static long e(int i3, int i4, int i5) {
        return c(((i3 & 255) << 16) | (-16777216) | ((i4 & 255) << 8) | (i5 & 255));
    }

    public static C۰۴۵۰g f(int i3, int i4, int i5) {
        Bitmap bitmapCreateBitmap;
        q qVar = p۰۰۴b0.d.f۷۷۲۱c;
        Bitmap.Config configD = D(i5);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = AbstractC۰۴۵۵l.b(i3, i4, i5, true, qVar);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i3, i4, configD);
            bitmapCreateBitmap.setHasAlpha(true);
        }
        return new C۰۴۵۰g(bitmapCreateBitmap);
    }

    public static final C۰۴۵۱h g() {
        return new C۰۴۵۱h(new Paint(7));
    }

    public static final C۰۴۵۳j h() {
        return new C۰۴۵۳j(new Path());
    }

    public static final long i(float f3, float f4) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
        int i3 = S.f۶۹۴۴c;
        return jFloatToRawIntBits;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x0112  */
    public static final long j(float f3, float f4, float f5, float f6, c cVar) {
        int i3;
        int i4;
        int i5;
        int iFloatToRawIntBits;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iFloatToRawIntBits2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20 = 31;
        if (cVar.c()) {
            long j3 = ((long) ((((((int) ((f6 * 255.0f) + 0.5f)) << 24) | (((int) ((f3 * 255.0f) + 0.5f)) << 16)) | (((int) ((f4 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f5) + 0.5f)))) << 32;
            int i21 = u.f۶۹۸۳h;
            return j3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f3);
        int i22 = iFloatToRawIntBits3 >>> 31;
        int i23 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i24 = iFloatToRawIntBits3 & 8388607;
        int i25 = 0;
        if (i23 == 255) {
            i4 = i24 != 0 ? 512 : 0;
            i3 = 31;
        } else {
            i3 = i23 - 112;
            if (i3 >= 31) {
                i4 = 0;
                i3 = 49;
            } else {
                if (i3 > 0) {
                    int i26 = i24 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i5 = (((i3 << 10) | i26) + 1) | (i22 << 15);
                    } else {
                        i4 = i26;
                    }
                    short s3 = (short) i5;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f4);
                    i6 = iFloatToRawIntBits >>> 31;
                    i7 = (iFloatToRawIntBits >>> 23) & 255;
                    i8 = iFloatToRawIntBits & 8388607;
                    if (i7 == 255) {
                        if (i8 != 0) {
                            i11 = 512;
                        } else {
                            i11 = 0;
                        }
                        i9 = 31;
                    } else {
                        i9 = i7 - 112;
                        if (i9 >= 31) {
                            i11 = 0;
                            i9 = 49;
                        } else {
                            if (i9 <= 0) {
                                i10 = i8 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i12 = (((i9 << 10) | i10) + 1) | (i6 << 15);
                                } else {
                                    i11 = i10;
                                }
                                short s4 = (short) i12;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f5);
                                i14 = iFloatToRawIntBits2 >>> 31;
                                i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i16 = 8388607 & iFloatToRawIntBits2;
                                if (i15 == 255) {
                                    i25 = i16 == 0 ? 0 : 512;
                                } else {
                                    i17 = i15 - 112;
                                    if (i17 >= 31) {
                                        i20 = 49;
                                    } else {
                                        if (i17 <= 0) {
                                            i25 = i16 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i18 = (((i17 << 10) | i25) + 1) | (i14 << 15);
                                            } else {
                                                i20 = i17;
                                            }
                                            long jMax = ((((long) s4) & 65535) << 32) | ((((long) s3) & 65535) << 48) | ((((long) ((short) i18)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f۷۷۱۸c) & 63);
                                            int i27 = u.f۶۹۸۳h;
                                            return jMax;
                                        }
                                        if (i17 >= -10) {
                                            i19 = (i16 | 8388608) >> (1 - i17);
                                            if ((i19 & 4096) != 0) {
                                                i19 += 8192;
                                            }
                                            i25 = i19 >> 13;
                                            i20 = 0;
                                        } else {
                                            i20 = 0;
                                        }
                                    }
                                }
                                i18 = (i20 << 10) | (i14 << 15) | i25;
                                long jMax2 = ((((long) s4) & 65535) << 32) | ((((long) s3) & 65535) << 48) | ((((long) ((short) i18)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f۷۷۱۸c) & 63);
                                int i28 = u.f۶۹۸۳h;
                                return jMax2;
                            }
                            if (i9 >= -10) {
                                i13 = (i8 | 8388608) >> (1 - i9);
                                if ((i13 & 4096) != 0) {
                                    i13 += 8192;
                                }
                                i11 = i13 >> 13;
                                i9 = 0;
                            } else {
                                i11 = 0;
                                i9 = 0;
                            }
                        }
                    }
                    i12 = i11 | (i6 << 15) | (i9 << 10);
                    short s5 = (short) i12;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f5);
                    i14 = iFloatToRawIntBits2 >>> 31;
                    i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i16 = 8388607 & iFloatToRawIntBits2;
                    if (i15 == 255) {
                        i25 = i16 == 0 ? 0 : 512;
                    } else {
                        i17 = i15 - 112;
                        if (i17 >= 31) {
                            i20 = 49;
                        } else {
                            if (i17 <= 0) {
                                i25 = i16 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i17 << 10) | i25) + 1) | (i14 << 15);
                                } else {
                                    i20 = i17;
                                }
                                long jMax3 = ((((long) s5) & 65535) << 32) | ((((long) s3) & 65535) << 48) | ((((long) ((short) i18)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f۷۷۱۸c) & 63);
                                int i29 = u.f۶۹۸۳h;
                                return jMax3;
                            }
                            if (i17 >= -10) {
                                i19 = (i16 | 8388608) >> (1 - i17);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i25 = i19 >> 13;
                                i20 = 0;
                            } else {
                                i20 = 0;
                            }
                        }
                    }
                    i18 = (i20 << 10) | (i14 << 15) | i25;
                    long jMax4 = ((((long) s5) & 65535) << 32) | ((((long) s3) & 65535) << 48) | ((((long) ((short) i18)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f۷۷۱۸c) & 63);
                    int i210 = u.f۶۹۸۳h;
                    return jMax4;
                }
                if (i3 >= -10) {
                    int i30 = (i24 | 8388608) >> (1 - i3);
                    if ((i30 & 4096) != 0) {
                        i30 += 8192;
                    }
                    i4 = i30 >> 13;
                    i3 = 0;
                } else {
                    i4 = 0;
                    i3 = 0;
                }
            }
        }
        i5 = i4 | (i22 << 15) | (i3 << 10);
        short s6 = (short) i5;
        iFloatToRawIntBits = Float.floatToRawIntBits(f4);
        i6 = iFloatToRawIntBits >>> 31;
        i7 = (iFloatToRawIntBits >>> 23) & 255;
        i8 = iFloatToRawIntBits & 8388607;
        if (i7 == 255) {
            if (i8 != 0) {
                i11 = 512;
            } else {
                i11 = 0;
            }
            i9 = 31;
        } else {
            i9 = i7 - 112;
            if (i9 >= 31) {
                i11 = 0;
                i9 = 49;
            } else {
                if (i9 <= 0) {
                    i10 = i8 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i12 = (((i9 << 10) | i10) + 1) | (i6 << 15);
                    } else {
                        i11 = i10;
                    }
                    short s7 = (short) i12;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f5);
                    i14 = iFloatToRawIntBits2 >>> 31;
                    i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i16 = 8388607 & iFloatToRawIntBits2;
                    if (i15 == 255) {
                        i25 = i16 == 0 ? 0 : 512;
                    } else {
                        i17 = i15 - 112;
                        if (i17 >= 31) {
                            i20 = 49;
                        } else {
                            if (i17 <= 0) {
                                i25 = i16 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i17 << 10) | i25) + 1) | (i14 << 15);
                                } else {
                                    i20 = i17;
                                }
                                long jMax5 = ((((long) s7) & 65535) << 32) | ((((long) s6) & 65535) << 48) | ((((long) ((short) i18)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f۷۷۱۸c) & 63);
                                int i211 = u.f۶۹۸۳h;
                                return jMax5;
                            }
                            if (i17 >= -10) {
                                i19 = (i16 | 8388608) >> (1 - i17);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i25 = i19 >> 13;
                                i20 = 0;
                            } else {
                                i20 = 0;
                            }
                        }
                    }
                    i18 = (i20 << 10) | (i14 << 15) | i25;
                    long jMax6 = ((((long) s7) & 65535) << 32) | ((((long) s6) & 65535) << 48) | ((((long) ((short) i18)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f۷۷۱۸c) & 63);
                    int i212 = u.f۶۹۸۳h;
                    return jMax6;
                }
                if (i9 >= -10) {
                    i13 = (i8 | 8388608) >> (1 - i9);
                    if ((i13 & 4096) != 0) {
                        i13 += 8192;
                    }
                    i11 = i13 >> 13;
                    i9 = 0;
                } else {
                    i11 = 0;
                    i9 = 0;
                }
            }
        }
        i12 = i11 | (i6 << 15) | (i9 << 10);
        short s8 = (short) i12;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f5);
        i14 = iFloatToRawIntBits2 >>> 31;
        i15 = (iFloatToRawIntBits2 >>> 23) & 255;
        i16 = 8388607 & iFloatToRawIntBits2;
        if (i15 == 255) {
            i25 = i16 == 0 ? 0 : 512;
        } else {
            i17 = i15 - 112;
            if (i17 >= 31) {
                i20 = 49;
            } else {
                if (i17 <= 0) {
                    i25 = i16 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i18 = (((i17 << 10) | i25) + 1) | (i14 << 15);
                    } else {
                        i20 = i17;
                    }
                    long jMax7 = ((((long) s8) & 65535) << 32) | ((((long) s6) & 65535) << 48) | ((((long) ((short) i18)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f۷۷۱۸c) & 63);
                    int i213 = u.f۶۹۸۳h;
                    return jMax7;
                }
                if (i17 >= -10) {
                    i19 = (i16 | 8388608) >> (1 - i17);
                    if ((i19 & 4096) != 0) {
                        i19 += 8192;
                    }
                    i25 = i19 >> 13;
                    i20 = 0;
                } else {
                    i20 = 0;
                }
            }
        }
        i18 = (i20 << 10) | (i14 << 15) | i25;
        long jMax8 = ((((long) s8) & 65535) << 32) | ((((long) s6) & 65535) << 48) | ((((long) ((short) i18)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f۷۷۱۸c) & 63);
        int i214 = u.f۶۹۸۳h;
        return jMax8;
    }

    public static final float k(float[] fArr, int i3, float[] fArr2, int i4) {
        int i5 = i3 * 4;
        return (fArr[i5 + 3] * fArr2[12 + i4]) + (fArr[i5 + 2] * fArr2[8 + i4]) + (fArr[i5 + 1] * fArr2[4 + i4]) + (fArr[i5] * fArr2[i4]);
    }

    public static final Bitmap l(C۰۴۵۰g r3) {
        if (r3 instanceof C۰۴۵۰g) {
            return r3.f۶۹۵۶a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static void m(p۰۰۷c0.d dVar, I i3, long j3) {
        J j4;
        g gVar = g.f۷۸۸۶a;
        if (i3 instanceof G) {
            Z.d dVar2 = ((G) i3).f۶۸۹۴a;
            dVar.U(j3, X.d.g(dVar2.f۶۷۹۶a, dVar2.f۶۷۹۷b), X.d.h(dVar2.d(), dVar2.c()), 1.0f, gVar, null, 3);
            return;
        }
        if (i3 instanceof H) {
            H h3 = (H) i3;
            j4 = h3.f۶۸۹۶b;
            if (j4 == null) {
                e eVar = h3.f۶۸۹۵a;
                float fB = a.b(eVar.f۶۸۰۷h);
                dVar.s0(j3, X.d.g(eVar.f۶۸۰۰a, eVar.f۶۸۰۱b), X.d.h(eVar.b(), eVar.a()), k.b(fB, fB), gVar, 1.0f, null, 3);
                return;
            }
        } else {
            if (!(i3 instanceof F)) {
                throw new B1.c();
            }
            j4 = ((F) i3).f۶۸۹۳a;
        }
        dVar.o(j4, j3, 1.0f, gVar, null, 3);
    }

    public static void n(Canvas canvas, boolean z3) {
        Method method;
        Method declaredMethod;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            C۰۴۶۲t.f۶۹۷۶a.a(canvas, z3);
            return;
        }
        if (!f۶۹۰۰d) {
            try {
                if (i3 == 28) {
                    Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f۶۸۹۸b = (Method) declaredMethod2.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    declaredMethod = (Method) declaredMethod2.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f۶۸۹۸b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    declaredMethod = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                f۶۸۹۹c = declaredMethod;
                Method method2 = f۶۸۹۸b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f۶۸۹۹c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f۶۹۰۰d = true;
        }
        if (z3) {
            try {
                Method method4 = f۶۸۹۸b;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z3 || (method = f۶۸۹۹c) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final boolean o(int i3, int i4) {
        return i3 == i4;
    }

    public static final boolean p(int i3, int i4) {
        return i3 == i4;
    }

    public static final boolean q(int i3, int i4) {
        return i3 == i4;
    }

    public static final boolean r(int i3, int i4) {
        return i3 == i4;
    }

    public static final boolean s(int i3, int i4) {
        return i3 == i4;
    }

    public static long t() {
        return u.f۶۹۷۷b;
    }

    public static final long u(long j3, long j4, float f3) {
        l lVar = p۰۰۴b0.d.f۷۷۳۸t;
        long jA = u.a(j3, lVar);
        long jA2 = u.a(j4, lVar);
        float fD = u.d(jA);
        float fH = u.h(jA);
        float fG = u.g(jA);
        float fE = u.e(jA);
        float fD2 = u.d(jA2);
        float fH2 = u.h(jA2);
        float fG2 = u.g(jA2);
        float fE2 = u.e(jA2);
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        return u.a(j(p۰۵۳o2.a.f0(fH, fH2, f3), p۰۵۳o2.a.f0(fG, fG2, f3), p۰۵۳o2.a.f0(fE, fE2, f3), p۰۵۳o2.a.f0(fD, fD2, f3), lVar), u.f(j4));
    }

    public static final float v(long j3) {
        c cVarF = u.f(j3);
        if (!b.a(cVarF.f۷۷۱۷b, b.f۷۷۱۱a)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) b.b(cVarF.f۷۷۱۷b)));
        }
        double dH = u.h(j3);
        m mVar = ((q) cVarF).f۷۷۷۹p;
        double d3 = mVar.d(dH);
        float fD = (float) ((mVar.d(u.e(j3)) * 0.0722d) + (mVar.d(u.g(j3)) * 0.7152d) + (d3 * 0.2126d));
        if (fD < 0.0f) {
            fD = 0.0f;
        }
        if (fD > 1.0f) {
            return 1.0f;
        }
        return fD;
    }

    public static final void w(Matrix matrix, float[] fArr) {
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float f9 = fArr[6];
        float f10 = fArr[7];
        float f11 = fArr[8];
        float f12 = fArr[12];
        float f13 = fArr[13];
        float f14 = fArr[15];
        fArr[0] = f3;
        fArr[1] = f7;
        fArr[2] = f12;
        fArr[3] = f4;
        fArr[4] = f8;
        fArr[5] = f13;
        fArr[6] = f6;
        fArr[7] = f10;
        fArr[8] = f14;
        matrix.setValues(fArr);
        fArr[0] = f3;
        fArr[1] = f4;
        fArr[2] = f5;
        fArr[3] = f6;
        fArr[4] = f7;
        fArr[5] = f8;
        fArr[6] = f9;
        fArr[7] = f10;
        fArr[8] = f11;
    }

    public static final void x(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float f9 = fArr[6];
        float f10 = fArr[7];
        float f11 = fArr[8];
        fArr[0] = f3;
        fArr[1] = f6;
        fArr[2] = 0.0f;
        fArr[3] = f9;
        fArr[4] = f4;
        fArr[5] = f7;
        fArr[6] = 0.0f;
        fArr[7] = f10;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f5;
        fArr[13] = f8;
        fArr[14] = 0.0f;
        fArr[15] = f11;
    }

    public static final BlendMode y(int i3) {
        if (o(i3, 0)) {
            return BlendMode.CLEAR;
        }
        if (o(i3, 1)) {
            return BlendMode.SRC;
        }
        if (o(i3, 2)) {
            return BlendMode.DST;
        }
        if (!o(i3, 3)) {
            if (o(i3, 4)) {
                return BlendMode.DST_OVER;
            }
            if (o(i3, 5)) {
                return BlendMode.SRC_IN;
            }
            if (o(i3, 6)) {
                return BlendMode.DST_IN;
            }
            if (o(i3, 7)) {
                return BlendMode.SRC_OUT;
            }
            if (o(i3, 8)) {
                return BlendMode.DST_OUT;
            }
            if (o(i3, 9)) {
                return BlendMode.SRC_ATOP;
            }
            if (o(i3, 10)) {
                return BlendMode.DST_ATOP;
            }
            if (o(i3, 11)) {
                return BlendMode.XOR;
            }
            if (o(i3, 12)) {
                return BlendMode.PLUS;
            }
            if (o(i3, 13)) {
                return BlendMode.MODULATE;
            }
            if (o(i3, 14)) {
                return BlendMode.SCREEN;
            }
            if (o(i3, 15)) {
                return BlendMode.OVERLAY;
            }
            if (o(i3, 16)) {
                return BlendMode.DARKEN;
            }
            if (o(i3, 17)) {
                return BlendMode.LIGHTEN;
            }
            if (o(i3, 18)) {
                return BlendMode.COLOR_DODGE;
            }
            if (o(i3, 19)) {
                return BlendMode.COLOR_BURN;
            }
            if (o(i3, 20)) {
                return BlendMode.HARD_LIGHT;
            }
            if (o(i3, 21)) {
                return BlendMode.SOFT_LIGHT;
            }
            if (o(i3, 22)) {
                return BlendMode.DIFFERENCE;
            }
            if (o(i3, 23)) {
                return BlendMode.EXCLUSION;
            }
            if (o(i3, 24)) {
                return BlendMode.MULTIPLY;
            }
            if (o(i3, 25)) {
                return BlendMode.HUE;
            }
            if (o(i3, 26)) {
                return BlendMode.SATURATION;
            }
            if (o(i3, 27)) {
                return BlendMode.COLOR;
            }
            if (o(i3, 28)) {
                return BlendMode.LUMINOSITY;
            }
        }
        return BlendMode.SRC_OVER;
    }

    public static final Rect z(i iVar) {
        return new Rect(iVar.f۴۶۰۲a, iVar.f۴۶۰۳b, iVar.f۴۶۰۴c, iVar.f۴۶۰۵d);
    }
}
