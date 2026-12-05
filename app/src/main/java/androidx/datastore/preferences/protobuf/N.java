package androidx.datastore.preferences.protobuf;

import B.C۰۰۱۸o;
import io.nekohasekai.libbox.Libbox;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class N implements X {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f۷۲۸۹o = new int[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Unsafe f۷۲۹۰p = q0.m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f۷۲۹۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f۷۲۹۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۷۲۹۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۷۲۹۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC۰۴۶۳a f۷۲۹۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۷۲۹۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f۷۲۹۷g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f۷۲۹۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۷۲۹۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۷۳۰۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P f۷۳۰۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final E f۷۳۰۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f۷۳۰۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final J f۷۳۰۴n;

    public N(int[] iArr, Object[] objArr, int i3, int i4, AbstractC۰۴۶۳a r5, boolean z3, int[] iArr2, int i5, int i6, P p3, E e3, i0 i0Var, C۰۴۷۶n r13, J j3) {
        this.f۷۲۹۱a = iArr;
        this.f۷۲۹۲b = objArr;
        this.f۷۲۹۳c = i3;
        this.f۷۲۹۴d = i4;
        this.f۷۲۹۶f = r5 instanceof AbstractC۰۴۸۲u;
        this.f۷۲۹۷g = z3;
        this.f۷۲۹۸h = iArr2;
        this.f۷۲۹۹i = i5;
        this.f۷۳۰۰j = i6;
        this.f۷۳۰۱k = p3;
        this.f۷۳۰۲l = e3;
        this.f۷۳۰۳m = i0Var;
        this.f۷۲۹۵e = r5;
        this.f۷۳۰۴n = j3;
    }

    public static N A(W w3, P p3, E e3, i0 i0Var, C۰۴۷۶n r38, J j3) {
        int i3;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int i21;
        int iObjectFieldOffset2;
        int i22;
        Field fieldJ;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Field fieldJ2;
        Field fieldJ3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        int i30 = 0;
        boolean z3 = w3.d() == 2;
        String strC = w3.c();
        int length = strC.length();
        if (strC.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i3 = i31 + 1;
                if (strC.charAt(i31) < 55296) {
                    break;
                }
                i31 = i3;
            }
        } else {
            i3 = 1;
        }
        int i32 = i3 + 1;
        int iCharAt4 = strC.charAt(i3);
        if (iCharAt4 >= 55296) {
            int i33 = iCharAt4 & 8191;
            int i34 = 13;
            while (true) {
                i29 = i32 + 1;
                cCharAt13 = strC.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i29;
            }
            iCharAt4 = i33 | (cCharAt13 << i34);
            i32 = i29;
        }
        if (iCharAt4 == 0) {
            i6 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i4 = 0;
            iCharAt3 = 0;
            iArr = f۷۲۸۹o;
            i5 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt5 = strC.charAt(i32);
            if (iCharAt5 >= 55296) {
                int i36 = iCharAt5 & 8191;
                int i37 = 13;
                while (true) {
                    i14 = i35 + 1;
                    cCharAt8 = strC.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i14;
                }
                iCharAt5 = i36 | (cCharAt8 << i37);
                i35 = i14;
            }
            int i38 = i35 + 1;
            int iCharAt6 = strC.charAt(i35);
            if (iCharAt6 >= 55296) {
                int i39 = iCharAt6 & 8191;
                int i40 = 13;
                while (true) {
                    i13 = i38 + 1;
                    cCharAt7 = strC.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i13;
                }
                iCharAt6 = i39 | (cCharAt7 << i40);
                i38 = i13;
            }
            int i41 = i38 + 1;
            int iCharAt7 = strC.charAt(i38);
            if (iCharAt7 >= 55296) {
                int i42 = iCharAt7 & 8191;
                int i43 = 13;
                while (true) {
                    i12 = i41 + 1;
                    cCharAt6 = strC.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i12;
                }
                iCharAt7 = i42 | (cCharAt6 << i43);
                i41 = i12;
            }
            int i44 = i41 + 1;
            iCharAt = strC.charAt(i41);
            if (iCharAt >= 55296) {
                int i45 = iCharAt & 8191;
                int i46 = 13;
                while (true) {
                    i11 = i44 + 1;
                    cCharAt5 = strC.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i11;
                }
                iCharAt = i45 | (cCharAt5 << i46);
                i44 = i11;
            }
            int i47 = i44 + 1;
            int iCharAt8 = strC.charAt(i44);
            if (iCharAt8 >= 55296) {
                int i48 = iCharAt8 & 8191;
                int i49 = 13;
                while (true) {
                    i10 = i47 + 1;
                    cCharAt4 = strC.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i10;
                }
                iCharAt8 = i48 | (cCharAt4 << i49);
                i47 = i10;
            }
            int i50 = i47 + 1;
            iCharAt2 = strC.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i9 = i50 + 1;
                    cCharAt3 = strC.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i9;
                }
                iCharAt2 = i51 | (cCharAt3 << i52);
                i50 = i9;
            }
            int i53 = i50 + 1;
            int iCharAt9 = strC.charAt(i50);
            if (iCharAt9 >= 55296) {
                int i54 = iCharAt9 & 8191;
                int i55 = 13;
                while (true) {
                    i8 = i53 + 1;
                    cCharAt2 = strC.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i8;
                }
                iCharAt9 = i54 | (cCharAt2 << i55);
                i53 = i8;
            }
            int i56 = i53 + 1;
            iCharAt3 = strC.charAt(i53);
            if (iCharAt3 >= 55296) {
                int i57 = iCharAt3 & 8191;
                int i58 = i56;
                int i59 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = strC.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i58 = i7;
                }
                iCharAt3 = i57 | (cCharAt << i59);
                i56 = i7;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt2 + iCharAt9];
            i4 = (iCharAt5 * 2) + iCharAt6;
            i5 = iCharAt7;
            i6 = iCharAt8;
            iArr = iArr2;
            i30 = iCharAt5;
            i32 = i56;
        }
        Unsafe unsafe = f۷۲۹۰p;
        Object[] objArrB = w3.b();
        Class<?> cls = w3.a().getClass();
        int[] iArr3 = new int[i6 * 3];
        Object[] objArr = new Object[i6 * 2];
        int i60 = iCharAt2 + iCharAt3;
        int i61 = i60;
        int i62 = iCharAt3;
        int i63 = 0;
        int i64 = 0;
        while (i32 < length) {
            int i65 = i32 + 1;
            int iCharAt10 = strC.charAt(i32);
            if (iCharAt10 >= 55296) {
                int i66 = iCharAt10 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i28 = i67 + 1;
                    cCharAt12 = strC.charAt(i67);
                    i15 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt12 & 8191) << i68;
                    i68 += 13;
                    i67 = i28;
                    length = i15;
                }
                iCharAt10 = i66 | (cCharAt12 << i68);
                i16 = i28;
            } else {
                i15 = length;
                i16 = i65;
            }
            int i69 = i16 + 1;
            int iCharAt11 = strC.charAt(i16);
            if (iCharAt11 >= 55296) {
                int i70 = iCharAt11 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i27 = i71 + 1;
                    cCharAt11 = strC.charAt(i71);
                    i17 = i60;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i70 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i71 = i27;
                    i60 = i17;
                }
                iCharAt11 = i70 | (cCharAt11 << i72);
                i18 = i27;
            } else {
                i17 = i60;
                i18 = i69;
            }
            int i73 = iCharAt11 & 255;
            int i74 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i63] = i64;
                i63++;
            }
            if (i73 >= 51) {
                int i75 = i18 + 1;
                int iCharAt12 = strC.charAt(i18);
                if (iCharAt12 >= 55296) {
                    int i76 = iCharAt12 & 8191;
                    int i77 = i75;
                    int i78 = 13;
                    while (true) {
                        i26 = i77 + 1;
                        cCharAt10 = strC.charAt(i77);
                        i19 = iCharAt;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i76 |= (cCharAt10 & 8191) << i78;
                        i78 += 13;
                        i77 = i26;
                        iCharAt = i19;
                    }
                    iCharAt12 = i76 | (cCharAt10 << i78);
                    i24 = i26;
                } else {
                    i19 = iCharAt;
                    i24 = i75;
                }
                int i79 = i73 - 51;
                int i80 = i24;
                if (i79 == 9 || i79 == 17) {
                    i25 = 2;
                    objArr[((i64 / 3) * 2) + 1] = objArrB[i4];
                    i4++;
                } else {
                    if (i79 == 12 && !z3) {
                        objArr[((i64 / 3) * 2) + 1] = objArrB[i4];
                        i4++;
                    }
                    i25 = 2;
                }
                int i81 = iCharAt12 * i25;
                Object obj = objArrB[i81];
                if (obj instanceof Field) {
                    fieldJ2 = (Field) obj;
                } else {
                    fieldJ2 = J(cls, (String) obj);
                    objArrB[i81] = fieldJ2;
                }
                int i82 = i4;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldJ2);
                int i83 = i81 + 1;
                Object obj2 = objArrB[i83];
                if (obj2 instanceof Field) {
                    fieldJ3 = (Field) obj2;
                } else {
                    fieldJ3 = J(cls, (String) obj2);
                    objArrB[i83] = fieldJ3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldJ3);
                i21 = 0;
                i22 = i82;
                i20 = i80;
            } else {
                i19 = iCharAt;
                int i84 = i4 + 1;
                Field fieldJ4 = J(cls, (String) objArrB[i4]);
                if (i73 == 9 || i73 == 17) {
                    objArr[((i64 / 3) * 2) + 1] = fieldJ4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i23 = i4 + 2;
                        objArr[((i64 / 3) * 2) + 1] = objArrB[i84];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        if (!z3) {
                            i23 = i4 + 2;
                            objArr[((i64 / 3) * 2) + 1] = objArrB[i84];
                        }
                    } else if (i73 == 50) {
                        int i85 = i62 + 1;
                        iArr[i62] = i64;
                        int i86 = (i64 / 3) * 2;
                        int i87 = i4 + 2;
                        objArr[i86] = objArrB[i84];
                        if ((iCharAt11 & 2048) != 0) {
                            i84 = i4 + 3;
                            objArr[i86 + 1] = objArrB[i87];
                            i62 = i85;
                        } else {
                            i62 = i85;
                            i84 = i87;
                        }
                    }
                    i84 = i23;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldJ4);
                if ((iCharAt11 & 4096) != 4096 || i73 > 17) {
                    iObjectFieldOffset = 1048575;
                    i20 = i18;
                    i21 = 0;
                } else {
                    int i88 = i18 + 1;
                    int iCharAt13 = strC.charAt(i18);
                    if (iCharAt13 >= 55296) {
                        int i89 = iCharAt13 & 8191;
                        int i90 = 13;
                        while (true) {
                            i20 = i88 + 1;
                            cCharAt9 = strC.charAt(i88);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i89 |= (cCharAt9 & 8191) << i90;
                            i90 += 13;
                            i88 = i20;
                        }
                        iCharAt13 = i89 | (cCharAt9 << i90);
                    } else {
                        i20 = i88;
                    }
                    int i91 = (iCharAt13 / 32) + (i30 * 2);
                    Object obj3 = objArrB[i91];
                    if (obj3 instanceof Field) {
                        fieldJ = (Field) obj3;
                    } else {
                        fieldJ = J(cls, (String) obj3);
                        objArrB[i91] = fieldJ;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldJ);
                    i21 = iCharAt13 % 32;
                }
                if (i73 >= 18 && i73 <= 49) {
                    iArr[i61] = iObjectFieldOffset3;
                    i61++;
                }
                int i92 = i84;
                iObjectFieldOffset2 = iObjectFieldOffset3;
                i22 = i92;
            }
            int i93 = i64 + 1;
            iArr3[i64] = iCharAt10;
            int i94 = i64 + 2;
            String str = strC;
            iArr3[i93] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i73 << 20) | iObjectFieldOffset2;
            i64 += 3;
            iArr3[i94] = (i21 << 20) | iObjectFieldOffset;
            i4 = i22;
            iCharAt3 = i74;
            strC = str;
            i5 = i5;
            length = i15;
            i60 = i17;
            i32 = i20;
            iCharAt = i19;
        }
        return new N(iArr3, objArr, i5, iCharAt, w3.a(), z3, iArr, iCharAt3, i60, p3, e3, i0Var, r38, j3);
    }

    public static long B(int i3) {
        return i3 & 1048575;
    }

    public static int C(long j3, Object obj) {
        return ((Integer) q0.f۷۴۰۳c.i(j3, obj)).intValue();
    }

    public static long D(long j3, Object obj) {
        return ((Long) q0.f۷۴۰۳c.i(j3, obj)).longValue();
    }

    public static Field J(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int O(int i3) {
        return (i3 & 267386880) >>> 20;
    }

    public static void S(int i3, Object obj, G g3) throws IOException {
        if (!(obj instanceof String)) {
            g3.b(i3, (C۰۴۶۹g) obj);
        } else {
            ((C۰۴۷۳k) g3.f۷۲۸۰a).Z(i3, (String) obj);
        }
    }

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC۰۴۸۲u) {
            return ((AbstractC۰۴۸۲u) obj).j();
        }
        return true;
    }

    public static List t(long j3, Object obj) {
        return (List) q0.f۷۴۰۳c.i(j3, obj);
    }

    public static N z(W w3, P p3, E e3, i0 i0Var, C۰۴۷۶n r5, J j3) {
        if (w3 instanceof W) {
            return A(w3, p3, e3, i0Var, r5, j3);
        }
        p۰۳۸l.H.h(w3);
        throw null;
    }

    public final int E(int i3) {
        if (i3 < this.f۷۲۹۳c || i3 > this.f۷۲۹۴d) {
            return -1;
        }
        int[] iArr = this.f۷۲۹۱a;
        int length = (iArr.length / 3) - 1;
        int i4 = 0;
        while (i4 <= length) {
            int i5 = (length + i4) >>> 1;
            int i6 = i5 * 3;
            int i7 = iArr[i6];
            if (i3 == i7) {
                return i6;
            }
            if (i3 < i7) {
                length = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        return -1;
    }

    public final void F(Object obj, long j3, C۰۰۱۸o r5, X x3, C۰۴۷۵m r7) throws C۰۴۸۵x {
        int iX;
        List listC = this.f۷۳۰۲l.c(j3, obj);
        int i3 = r5.f۳۲۷b;
        if ((i3 & 7) != 3) {
            throw C۰۴۸۶y.b();
        }
        do {
            AbstractC۰۴۸۲u r4 = x3.g();
            r5.f(r4, x3, r7);
            x3.h(r4);
            listC.add(r4);
            p۰۰۲a2.e eVar = (p۰۰۲a2.e) r5.f۳۳۰e;
            if (eVar.f() || r5.f۳۲۹d != 0) {
                return;
            } else {
                iX = eVar.x();
            }
        } while (iX == i3);
        r5.f۳۲۹d = iX;
    }

    public final void G(Object obj, int i3, C۰۰۱۸o r5, X x3, C۰۴۷۵m r7) throws C۰۴۸۶y {
        int iX;
        List listC = this.f۷۳۰۲l.c(i3 & 1048575, obj);
        int i4 = r5.f۳۲۷b;
        if ((i4 & 7) != 2) {
            throw C۰۴۸۶y.b();
        }
        do {
            AbstractC۰۴۸۲u r3 = x3.g();
            r5.g(r3, x3, r7);
            x3.h(r3);
            listC.add(r3);
            p۰۰۲a2.e eVar = (p۰۰۲a2.e) r5.f۳۳۰e;
            if (eVar.f() || r5.f۳۲۹d != 0) {
                return;
            } else {
                iX = eVar.x();
            }
        } while (iX == i4);
        r5.f۳۲۹d = iX;
    }

    public final void H(Object obj, int i3, C۰۰۱۸o r7) throws C۰۴۸۵x {
        long j3;
        String strV;
        if ((536870912 & i3) != 0) {
            j3 = i3 & 1048575;
            r7.A(2);
            strV = ((p۰۰۲a2.e) r7.f۳۳۰e).w();
        } else if (!this.f۷۲۹۶f) {
            q0.s(i3 & 1048575, obj, r7.i());
            return;
        } else {
            j3 = i3 & 1048575;
            r7.A(2);
            strV = ((p۰۰۲a2.e) r7.f۳۳۰e).v();
        }
        q0.s(j3, obj, strV);
    }

    public final void I(Object obj, int i3, C۰۰۱۸o r8) throws C۰۴۸۵x {
        boolean z3 = (536870912 & i3) != 0;
        E e3 = this.f۷۳۰۲l;
        if (z3) {
            r8.w(e3.c(i3 & 1048575, obj), true);
        } else {
            r8.w(e3.c(i3 & 1048575, obj), false);
        }
    }

    public final void K(int i3, Object obj) {
        int i4 = this.f۷۲۹۱a[i3 + 2];
        long j3 = 1048575 & i4;
        if (j3 == 1048575) {
            return;
        }
        q0.q((1 << (i4 >>> 20)) | q0.f۷۴۰۳c.g(j3, obj), j3, obj);
    }

    public final void L(int i3, int i4, Object obj) {
        q0.q(i3, this.f۷۲۹۱a[i4 + 2] & 1048575, obj);
    }

    public final void M(Object obj, int i3, AbstractC۰۴۶۳a r6) {
        f۷۲۹۰p.putObject(obj, P(i3) & 1048575, r6);
        K(i3, obj);
    }

    public final void N(Object obj, int i3, int i4, AbstractC۰۴۶۳a r7) {
        f۷۲۹۰p.putObject(obj, P(i4) & 1048575, r7);
        L(i3, i4, obj);
    }

    public final int P(int i3) {
        return this.f۷۲۹۱a[i3 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void Q(Object obj, G g3) throws IOException {
        int i3;
        boolean z3;
        int[] iArr = this.f۷۲۹۱a;
        int length = iArr.length;
        Unsafe unsafe = f۷۲۹۰p;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int iP = P(i6);
            int i8 = iArr[i6];
            int iO = O(iP);
            if (iO <= 17) {
                int i9 = iArr[i6 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i7 = unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i3 = 1 << (i9 >>> 20);
            } else {
                i3 = 0;
            }
            int i11 = i3;
            long j3 = iP & i4;
            switch (iO) {
                case 0:
                    if ((i7 & i11) != 0) {
                        g3.c(q0.f۷۴۰۳c.e(j3, obj), i8);
                    }
                    break;
                case 1:
                    if ((i7 & i11) != 0) {
                        g3.g(q0.f۷۴۰۳c.f(j3, obj), i8);
                    }
                    break;
                case 2:
                    if ((i7 & i11) != 0) {
                        g3.j(i8, unsafe.getLong(obj, j3));
                    }
                    break;
                case 3:
                    if ((i7 & i11) != 0) {
                        g3.q(i8, unsafe.getLong(obj, j3));
                    }
                    break;
                case 4:
                    if ((i7 & i11) != 0) {
                        g3.i(i8, unsafe.getInt(obj, j3));
                    }
                    break;
                case 5:
                    if ((i7 & i11) != 0) {
                        g3.f(i8, unsafe.getLong(obj, j3));
                    }
                    break;
                case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if ((i7 & i11) != 0) {
                        g3.e(i8, unsafe.getInt(obj, j3));
                    }
                    break;
                case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ((i7 & i11) != 0) {
                        g3.a(i8, q0.f۷۴۰۳c.c(j3, obj));
                    }
                    break;
                case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                    if ((i7 & i11) != 0) {
                        S(i8, unsafe.getObject(obj, j3), g3);
                    }
                    break;
                case 9:
                    if ((i7 & i11) != 0) {
                        g3.k(i8, unsafe.getObject(obj, j3), n(i6));
                    }
                    break;
                case 10:
                    if ((i7 & i11) != 0) {
                        g3.b(i8, (C۰۴۶۹g) unsafe.getObject(obj, j3));
                    }
                    break;
                case 11:
                    if ((i7 & i11) != 0) {
                        g3.p(i8, unsafe.getInt(obj, j3));
                    }
                    break;
                case 12:
                    if ((i7 & i11) != 0) {
                        g3.d(i8, unsafe.getInt(obj, j3));
                    }
                    break;
                case 13:
                    if ((i7 & i11) != 0) {
                        g3.l(i8, unsafe.getInt(obj, j3));
                    }
                    break;
                case 14:
                    if ((i7 & i11) != 0) {
                        g3.m(i8, unsafe.getLong(obj, j3));
                    }
                    break;
                case 15:
                    if ((i7 & i11) != 0) {
                        g3.n(i8, unsafe.getInt(obj, j3));
                    }
                    break;
                case 16:
                    if ((i7 & i11) != 0) {
                        g3.o(i8, unsafe.getLong(obj, j3));
                    }
                    break;
                case 17:
                    if ((i7 & i11) != 0) {
                        g3.h(i8, unsafe.getObject(obj, j3), n(i6));
                    }
                    break;
                case 18:
                    Y.F(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 19:
                    Y.J(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                    Y.M(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 21:
                    Y.U(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 22:
                    Y.L(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 23:
                    Y.I(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 24:
                    Y.H(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 25:
                    Y.D(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 26:
                    Y.S(iArr[i6], (List) unsafe.getObject(obj, j3), g3);
                    break;
                case 27:
                    Y.N(iArr[i6], (List) unsafe.getObject(obj, j3), g3, n(i6));
                    break;
                case 28:
                    Y.E(iArr[i6], (List) unsafe.getObject(obj, j3), g3);
                    break;
                case 29:
                    z3 = false;
                    Y.T(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 30:
                    z3 = false;
                    Y.G(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 31:
                    z3 = false;
                    Y.O(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 32:
                    z3 = false;
                    Y.P(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 33:
                    z3 = false;
                    Y.Q(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 34:
                    z3 = false;
                    Y.R(iArr[i6], (List) unsafe.getObject(obj, j3), g3, false);
                    break;
                case 35:
                    Y.F(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 36:
                    Y.J(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 37:
                    Y.M(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 38:
                    Y.U(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 39:
                    Y.L(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 40:
                    Y.I(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 41:
                    Y.H(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 42:
                    Y.D(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 43:
                    Y.T(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 44:
                    Y.G(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 45:
                    Y.O(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 46:
                    Y.P(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 47:
                    Y.Q(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 48:
                    Y.R(iArr[i6], (List) unsafe.getObject(obj, j3), g3, true);
                    break;
                case 49:
                    Y.K(iArr[i6], (List) unsafe.getObject(obj, j3), g3, n(i6));
                    break;
                case 50:
                    R(g3, i8, unsafe.getObject(obj, j3), i6);
                    break;
                case 51:
                    if (s(i8, i6, obj)) {
                        g3.c(((Double) q0.f۷۴۰۳c.i(j3, obj)).doubleValue(), i8);
                    }
                    break;
                case 52:
                    if (s(i8, i6, obj)) {
                        g3.g(((Float) q0.f۷۴۰۳c.i(j3, obj)).floatValue(), i8);
                    }
                    break;
                case 53:
                    if (s(i8, i6, obj)) {
                        g3.j(i8, D(j3, obj));
                    }
                    break;
                case 54:
                    if (s(i8, i6, obj)) {
                        g3.q(i8, D(j3, obj));
                    }
                    break;
                case 55:
                    if (s(i8, i6, obj)) {
                        g3.i(i8, C(j3, obj));
                    }
                    break;
                case 56:
                    if (s(i8, i6, obj)) {
                        g3.f(i8, D(j3, obj));
                    }
                    break;
                case 57:
                    if (s(i8, i6, obj)) {
                        g3.e(i8, C(j3, obj));
                    }
                    break;
                case 58:
                    if (s(i8, i6, obj)) {
                        g3.a(i8, ((Boolean) q0.f۷۴۰۳c.i(j3, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (s(i8, i6, obj)) {
                        S(i8, unsafe.getObject(obj, j3), g3);
                    }
                    break;
                case 60:
                    if (s(i8, i6, obj)) {
                        g3.k(i8, unsafe.getObject(obj, j3), n(i6));
                    }
                    break;
                case 61:
                    if (s(i8, i6, obj)) {
                        g3.b(i8, (C۰۴۶۹g) unsafe.getObject(obj, j3));
                    }
                    break;
                case 62:
                    if (s(i8, i6, obj)) {
                        g3.p(i8, C(j3, obj));
                    }
                    break;
                case 63:
                    if (s(i8, i6, obj)) {
                        g3.d(i8, C(j3, obj));
                    }
                    break;
                case 64:
                    if (s(i8, i6, obj)) {
                        g3.l(i8, C(j3, obj));
                    }
                    break;
                case 65:
                    if (s(i8, i6, obj)) {
                        g3.m(i8, D(j3, obj));
                    }
                    break;
                case 66:
                    if (s(i8, i6, obj)) {
                        g3.n(i8, C(j3, obj));
                    }
                    break;
                case 67:
                    if (s(i8, i6, obj)) {
                        g3.o(i8, D(j3, obj));
                    }
                    break;
                case 68:
                    if (s(i8, i6, obj)) {
                        g3.h(i8, unsafe.getObject(obj, j3), n(i6));
                    }
                    break;
                default:
                    break;
            }
            i6 += 3;
            i4 = 1048575;
        }
        this.f۷۳۰۳m.getClass();
        ((AbstractC۰۴۸۲u) obj).unknownFields.d(g3);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:41:0x0123  */
    /* JADX WARN: Code duplicated, block: B:46:0x0131  */
    /* JADX WARN: Code duplicated, block: B:47:0x0141  */
    /* JADX WARN: Code duplicated, block: B:48:0x0152  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Code duplicated, block: B:52:0x0162  */
    /* JADX WARN: Code duplicated, block: B:53:0x016e  */
    /* JADX WARN: Code duplicated, block: B:54:0x017a  */
    /* JADX WARN: Code duplicated, block: B:56:0x017e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0185  */
    /* JADX WARN: Code duplicated, block: B:59:0x018f  */
    /* JADX WARN: Code duplicated, block: B:60:0x019a  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01af  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01db  */
    /* JADX WARN: Code duplicated, block: B:75:0x012b A[SYNTHETIC] */
    public final void R(G g3, int i3, Object obj, int i4) throws IOException {
        Object obj2;
        Object obj3;
        int iH;
        int iA;
        int iF;
        int i5;
        int iD;
        y0 y0Var;
        Object obj4;
        Object obj5;
        int iA2;
        int iF2;
        if (obj != null) {
            Object objM = m(i4);
            this.f۷۳۰۴n.getClass();
            H2.e eVar = ((H) objM).f۷۲۸۱a;
            C۰۴۷۳k r5 = (C۰۴۷۳k) g3.f۷۲۸۰a;
            r5.getClass();
            for (Map.Entry entry : ((I) obj).entrySet()) {
                r5.b0(i3, 2);
                Object key = entry.getKey();
                Object value = entry.getValue();
                y0 y0Var2 = (y0) eVar.f۳۳۳۵j;
                int i6 = C۰۴۷۸p.f۷۳۹۲c;
                int iD2 = C۰۴۷۳k.D(1);
                v0 v0Var = y0.f۷۴۱۸k;
                if (y0Var2 == v0Var) {
                    iD2 *= 2;
                }
                int iH2 = 8;
                switch (y0Var2.ordinal()) {
                    case 0:
                        obj2 = (Double) key;
                        obj2.getClass();
                        iH = 8;
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key2 = entry.getKey();
                                Object value2 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key2);
                                C۰۴۷۸p.b(r5, y0Var, 2, value2);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key3 = entry.getKey();
                                Object value3 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key3);
                                C۰۴۷۸p.b(r5, y0Var, 2, value3);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key4 = entry.getKey();
                                Object value4 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key4);
                                C۰۴۷۸p.b(r5, y0Var, 2, value4);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key5 = entry.getKey();
                                Object value5 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key5);
                                C۰۴۷۸p.b(r5, y0Var, 2, value5);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key6 = entry.getKey();
                                Object value6 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key6);
                                C۰۴۷۸p.b(r5, y0Var, 2, value6);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key7 = entry.getKey();
                                Object value7 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key7);
                                C۰۴۷۸p.b(r5, y0Var, 2, value7);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key8 = entry.getKey();
                                Object value8 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key8);
                                C۰۴۷۸p.b(r5, y0Var, 2, value8);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key9 = entry.getKey();
                                Object value9 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key9);
                                C۰۴۷۸p.b(r5, y0Var, 2, value9);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key10 = entry.getKey();
                                Object value10 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key10);
                                C۰۴۷۸p.b(r5, y0Var, 2, value10);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key11 = entry.getKey();
                                Object value11 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key12 = entry.getKey();
                                Object value12 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key12);
                                C۰۴۷۸p.b(r5, y0Var, 2, value12);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key13 = entry.getKey();
                                Object value13 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key13);
                                C۰۴۷۸p.b(r5, y0Var, 2, value13);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key14 = entry.getKey();
                                Object value14 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key14);
                                C۰۴۷۸p.b(r5, y0Var, 2, value14);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key15 = entry.getKey();
                                Object value15 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key15);
                                C۰۴۷۸p.b(r5, y0Var, 2, value15);
                                break;
                            case 16:
                                int iIntValue = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue >> 31) ^ (iIntValue << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key16 = entry.getKey();
                                Object value16 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key16);
                                C۰۴۷۸p.b(r5, y0Var, 2, value16);
                                break;
                            case 17:
                                long jLongValue = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue >> 63) ^ (jLongValue << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key17 = entry.getKey();
                                Object value17 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key17);
                                C۰۴۷۸p.b(r5, y0Var, 2, value17);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 1:
                        obj3 = (Float) key;
                        obj3.getClass();
                        iH = 4;
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key18 = entry.getKey();
                                Object value18 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key18);
                                C۰۴۷۸p.b(r5, y0Var, 2, value18);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key19 = entry.getKey();
                                Object value19 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key19);
                                C۰۴۷۸p.b(r5, y0Var, 2, value19);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key110 = entry.getKey();
                                Object value110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value110);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111 = entry.getKey();
                                Object value111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key112 = entry.getKey();
                                Object value112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value112);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key113 = entry.getKey();
                                Object value113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value113);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key114 = entry.getKey();
                                Object value114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value114);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key115 = entry.getKey();
                                Object value115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value115);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key116 = entry.getKey();
                                Object value116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value116);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key117 = entry.getKey();
                                Object value117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value117);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key118 = entry.getKey();
                                Object value118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value118);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key119 = entry.getKey();
                                Object value119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value119);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1110 = entry.getKey();
                                Object value1110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1110);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111 = entry.getKey();
                                Object value1111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111);
                                break;
                            case 16:
                                int iIntValue2 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1112 = entry.getKey();
                                Object value1112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1112);
                                break;
                            case 17:
                                long jLongValue2 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1113 = entry.getKey();
                                Object value1113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1113);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 2:
                        iH = C۰۴۷۳k.H(((Long) key).longValue());
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1114 = entry.getKey();
                                Object value1114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1114);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1115 = entry.getKey();
                                Object value1115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1115);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1116 = entry.getKey();
                                Object value1116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1116);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1117 = entry.getKey();
                                Object value1117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1117);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1118 = entry.getKey();
                                Object value1118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1118);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1119 = entry.getKey();
                                Object value1119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1119);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key11110 = entry.getKey();
                                Object value11110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11110);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key11111 = entry.getKey();
                                Object value11111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11112 = entry.getKey();
                                Object value11112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11112);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key11113 = entry.getKey();
                                Object value11113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11113);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key11114 = entry.getKey();
                                Object value11114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11114);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11115 = entry.getKey();
                                Object value11115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11115);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11116 = entry.getKey();
                                Object value11116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11116);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11117 = entry.getKey();
                                Object value11117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11117);
                                break;
                            case 16:
                                int iIntValue3 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11118 = entry.getKey();
                                Object value11118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11118);
                                break;
                            case 17:
                                long jLongValue3 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11119 = entry.getKey();
                                Object value11119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11119);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 3:
                        iH = C۰۴۷۳k.H(((Long) key).longValue());
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key111110 = entry.getKey();
                                Object value111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111110);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key111111 = entry.getKey();
                                Object value111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111112 = entry.getKey();
                                Object value111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111112);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111113 = entry.getKey();
                                Object value111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111113);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111114 = entry.getKey();
                                Object value111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111114);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key111115 = entry.getKey();
                                Object value111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111115);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key111116 = entry.getKey();
                                Object value111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111116);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key111117 = entry.getKey();
                                Object value111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111117);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key111118 = entry.getKey();
                                Object value111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111118);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key111119 = entry.getKey();
                                Object value111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111119);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key1111110 = entry.getKey();
                                Object value1111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111110);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111 = entry.getKey();
                                Object value1111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111112 = entry.getKey();
                                Object value1111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111112);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111113 = entry.getKey();
                                Object value1111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111113);
                                break;
                            case 16:
                                int iIntValue4 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1111114 = entry.getKey();
                                Object value1111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111114);
                                break;
                            case 17:
                                long jLongValue4 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1111115 = entry.getKey();
                                Object value1111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 4:
                        iH = C۰۴۷۳k.v(((Integer) key).intValue());
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1111116 = entry.getKey();
                                Object value1111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111116);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1111117 = entry.getKey();
                                Object value1111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111117);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111118 = entry.getKey();
                                Object value1111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111118);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111119 = entry.getKey();
                                Object value1111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111119);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111110 = entry.getKey();
                                Object value11111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111110);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key11111111 = entry.getKey();
                                Object value11111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key11111112 = entry.getKey();
                                Object value11111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111112);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key11111113 = entry.getKey();
                                Object value11111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111113);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11111114 = entry.getKey();
                                Object value11111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111114);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key11111115 = entry.getKey();
                                Object value11111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111115);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key11111116 = entry.getKey();
                                Object value11111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111116);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11111117 = entry.getKey();
                                Object value11111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111117);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111118 = entry.getKey();
                                Object value11111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111118);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111119 = entry.getKey();
                                Object value11111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111119);
                                break;
                            case 16:
                                int iIntValue5 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111110 = entry.getKey();
                                Object value111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111110);
                                break;
                            case 17:
                                long jLongValue5 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111111 = entry.getKey();
                                Object value111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 5:
                    case 15:
                        obj2 = (Long) key;
                        obj2.getClass();
                        iH = 8;
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key111111112 = entry.getKey();
                                Object value111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111112);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key111111113 = entry.getKey();
                                Object value111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111113);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111114 = entry.getKey();
                                Object value111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111114);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111115 = entry.getKey();
                                Object value111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111115);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111116 = entry.getKey();
                                Object value111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111116);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key111111117 = entry.getKey();
                                Object value111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111117);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key111111118 = entry.getKey();
                                Object value111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111118);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key111111119 = entry.getKey();
                                Object value111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111119);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111110 = entry.getKey();
                                Object value1111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111110);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111 = entry.getKey();
                                Object value1111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111112 = entry.getKey();
                                Object value1111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111112);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111113 = entry.getKey();
                                Object value1111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111113);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111114 = entry.getKey();
                                Object value1111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111114);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111115 = entry.getKey();
                                Object value1111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111115);
                                break;
                            case 16:
                                int iIntValue6 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1111111116 = entry.getKey();
                                Object value1111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111116);
                                break;
                            case 17:
                                long jLongValue6 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1111111117 = entry.getKey();
                                Object value1111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                    case 14:
                        obj3 = (Integer) key;
                        obj3.getClass();
                        iH = 4;
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1111111118 = entry.getKey();
                                Object value1111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111118);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111119 = entry.getKey();
                                Object value1111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111119);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111110 = entry.getKey();
                                Object value11111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111110);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111 = entry.getKey();
                                Object value11111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111112 = entry.getKey();
                                Object value11111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111112);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key11111111113 = entry.getKey();
                                Object value11111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111113);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111114 = entry.getKey();
                                Object value11111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111114);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111115 = entry.getKey();
                                Object value11111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111115);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11111111116 = entry.getKey();
                                Object value11111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111116);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key11111111117 = entry.getKey();
                                Object value11111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111117);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111118 = entry.getKey();
                                Object value11111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111118);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11111111119 = entry.getKey();
                                Object value11111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111119);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111110 = entry.getKey();
                                Object value111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111110);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111 = entry.getKey();
                                Object value111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111);
                                break;
                            case 16:
                                int iIntValue7 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111111112 = entry.getKey();
                                Object value111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111112);
                                break;
                            case 17:
                                long jLongValue7 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111111113 = entry.getKey();
                                Object value111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111113);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) key).getClass();
                        iH = 1;
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key111111111114 = entry.getKey();
                                Object value111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111114);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111115 = entry.getKey();
                                Object value111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111115);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111116 = entry.getKey();
                                Object value111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111116);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111117 = entry.getKey();
                                Object value111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111117);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111118 = entry.getKey();
                                Object value111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111118);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key111111111119 = entry.getKey();
                                Object value111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111119);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111110 = entry.getKey();
                                Object value1111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111110);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111 = entry.getKey();
                                Object value1111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111112 = entry.getKey();
                                Object value1111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111112);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111113 = entry.getKey();
                                Object value1111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111113);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111114 = entry.getKey();
                                Object value1111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111114);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111115 = entry.getKey();
                                Object value1111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111115);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111116 = entry.getKey();
                                Object value1111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111116);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111117 = entry.getKey();
                                Object value1111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111117);
                                break;
                            case 16:
                                int iIntValue8 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111118 = entry.getKey();
                                Object value1111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111118);
                                break;
                            case 17:
                                long jLongValue8 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111119 = entry.getKey();
                                Object value1111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111119);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                        if (key instanceof C۰۴۶۹g) {
                            iH = C۰۴۷۳k.n((C۰۴۶۹g) key);
                        } else {
                            iH = C۰۴۷۳k.C((String) key);
                        }
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111110 = entry.getKey();
                                Object value11111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111110);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111 = entry.getKey();
                                Object value11111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111112 = entry.getKey();
                                Object value11111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111112);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111113 = entry.getKey();
                                Object value11111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111113);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111114 = entry.getKey();
                                Object value11111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111114);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111115 = entry.getKey();
                                Object value11111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111115);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111116 = entry.getKey();
                                Object value11111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111116);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111117 = entry.getKey();
                                Object value11111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111117);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111118 = entry.getKey();
                                Object value11111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111118);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111119 = entry.getKey();
                                Object value11111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111119);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111110 = entry.getKey();
                                Object value111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111110);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111 = entry.getKey();
                                Object value111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111112 = entry.getKey();
                                Object value111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111112);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111113 = entry.getKey();
                                Object value111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111113);
                                break;
                            case 16:
                                int iIntValue9 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111114 = entry.getKey();
                                Object value111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111114);
                                break;
                            case 17:
                                long jLongValue9 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111115 = entry.getKey();
                                Object value111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 9:
                        iH = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) key)).b(null);
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111116 = entry.getKey();
                                Object value111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111116);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111117 = entry.getKey();
                                Object value111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111117);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111118 = entry.getKey();
                                Object value111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111118);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111119 = entry.getKey();
                                Object value111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111119);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111110 = entry.getKey();
                                Object value1111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111110);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111 = entry.getKey();
                                Object value1111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111112 = entry.getKey();
                                Object value1111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111112);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111113 = entry.getKey();
                                Object value1111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111113);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111114 = entry.getKey();
                                Object value1111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111114);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111115 = entry.getKey();
                                Object value1111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111115);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111116 = entry.getKey();
                                Object value1111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111116);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111117 = entry.getKey();
                                Object value1111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111117);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111118 = entry.getKey();
                                Object value1111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111118);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111119 = entry.getKey();
                                Object value1111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111119);
                                break;
                            case 16:
                                int iIntValue10 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111110 = entry.getKey();
                                Object value11111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111110);
                                break;
                            case 17:
                                long jLongValue10 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111 = entry.getKey();
                                Object value11111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 10:
                        iA = ((AbstractC۰۴۶۳a) key).a();
                        iF = C۰۴۷۳k.F(iA);
                        iH = iA + iF;
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111112 = entry.getKey();
                                Object value11111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111112);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111113 = entry.getKey();
                                Object value11111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111113);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111114 = entry.getKey();
                                Object value11111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111114);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111115 = entry.getKey();
                                Object value11111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111115);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111116 = entry.getKey();
                                Object value11111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111116);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111117 = entry.getKey();
                                Object value11111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111117);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111118 = entry.getKey();
                                Object value11111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111118);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111119 = entry.getKey();
                                Object value11111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111119);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111110 = entry.getKey();
                                Object value111111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111110);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111 = entry.getKey();
                                Object value111111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111112 = entry.getKey();
                                Object value111111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111112);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111113 = entry.getKey();
                                Object value111111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111113);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111114 = entry.getKey();
                                Object value111111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111114);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111115 = entry.getKey();
                                Object value111111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111115);
                                break;
                            case 16:
                                int iIntValue11 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111116 = entry.getKey();
                                Object value111111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111116);
                                break;
                            case 17:
                                long jLongValue11 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111117 = entry.getKey();
                                Object value111111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 11:
                        if (key instanceof C۰۴۶۹g) {
                            iH = C۰۴۷۳k.n((C۰۴۶۹g) key);
                        } else {
                            iA = ((byte[]) key).length;
                            iF = C۰۴۷۳k.F(iA);
                            iH = iA + iF;
                        }
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111118 = entry.getKey();
                                Object value111111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111118);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111119 = entry.getKey();
                                Object value111111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111119);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111110 = entry.getKey();
                                Object value1111111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111110);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111 = entry.getKey();
                                Object value1111111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111112 = entry.getKey();
                                Object value1111111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111112);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111113 = entry.getKey();
                                Object value1111111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111113);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111114 = entry.getKey();
                                Object value1111111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111114);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111115 = entry.getKey();
                                Object value1111111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111115);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111116 = entry.getKey();
                                Object value1111111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111116);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111117 = entry.getKey();
                                Object value1111111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111117);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111118 = entry.getKey();
                                Object value1111111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111118);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111119 = entry.getKey();
                                Object value1111111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111119);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111110 = entry.getKey();
                                Object value11111111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111110);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111 = entry.getKey();
                                Object value11111111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111);
                                break;
                            case 16:
                                int iIntValue12 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111112 = entry.getKey();
                                Object value11111111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111112);
                                break;
                            case 17:
                                long jLongValue12 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111113 = entry.getKey();
                                Object value11111111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111113);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 12:
                        iH = C۰۴۷۳k.F(((Integer) key).intValue());
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111114 = entry.getKey();
                                Object value11111111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111114);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111115 = entry.getKey();
                                Object value11111111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111115);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111116 = entry.getKey();
                                Object value11111111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111116);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111117 = entry.getKey();
                                Object value11111111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111117);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111118 = entry.getKey();
                                Object value11111111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111118);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111119 = entry.getKey();
                                Object value11111111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111119);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111110 = entry.getKey();
                                Object value111111111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111110);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111 = entry.getKey();
                                Object value111111111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111112 = entry.getKey();
                                Object value111111111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111112);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111113 = entry.getKey();
                                Object value111111111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111113);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111114 = entry.getKey();
                                Object value111111111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111114);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111115 = entry.getKey();
                                Object value111111111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111115);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111116 = entry.getKey();
                                Object value111111111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111116);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111117 = entry.getKey();
                                Object value111111111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111117);
                                break;
                            case 16:
                                int iIntValue13 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111118 = entry.getKey();
                                Object value111111111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111118);
                                break;
                            case 17:
                                long jLongValue13 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111119 = entry.getKey();
                                Object value111111111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111119);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 13:
                        iH = C۰۴۷۳k.v(((Integer) key).intValue());
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111110 = entry.getKey();
                                Object value1111111111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111110);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111112 = entry.getKey();
                                Object value1111111111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111112);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111113 = entry.getKey();
                                Object value1111111111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111113);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111114 = entry.getKey();
                                Object value1111111111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111114);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111115 = entry.getKey();
                                Object value1111111111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111115);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111116 = entry.getKey();
                                Object value1111111111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111116);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111117 = entry.getKey();
                                Object value1111111111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111117);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111118 = entry.getKey();
                                Object value1111111111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111118);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111119 = entry.getKey();
                                Object value1111111111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111119);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111110 = entry.getKey();
                                Object value11111111111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111110);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111111);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111112 = entry.getKey();
                                Object value11111111111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111112);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111113 = entry.getKey();
                                Object value11111111111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111113);
                                break;
                            case 16:
                                int iIntValue14 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111114 = entry.getKey();
                                Object value11111111111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111114);
                                break;
                            case 17:
                                long jLongValue14 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111115 = entry.getKey();
                                Object value11111111111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111115);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 16:
                        int iIntValue15 = ((Integer) key).intValue();
                        iH = C۰۴۷۳k.F((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111116 = entry.getKey();
                                Object value11111111111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111116);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111117 = entry.getKey();
                                Object value11111111111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111117);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111118 = entry.getKey();
                                Object value11111111111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111118);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111119 = entry.getKey();
                                Object value11111111111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111119);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111110);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111111);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111112);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111113);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111114);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111115);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111116);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111117);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111118);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key111111111111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value111111111111111111111119);
                                break;
                            case 16:
                                int iIntValue16 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111110);
                                break;
                            case 17:
                                long jLongValue15 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111111);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 17:
                        long jLongValue16 = ((Long) key).longValue();
                        iH = C۰۴۷۳k.H((jLongValue16 << 1) ^ (jLongValue16 >> 63));
                        i5 = iH + iD2;
                        iD = C۰۴۷۳k.D(2);
                        y0Var = (y0) eVar.f۳۳۳۶k;
                        if (y0Var == v0Var) {
                            iD *= 2;
                        }
                        switch (y0Var.ordinal()) {
                            case 0:
                                obj4 = (Double) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111112);
                                break;
                            case 1:
                                obj5 = (Float) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111113);
                                break;
                            case 2:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111114);
                                break;
                            case 3:
                                iH2 = C۰۴۷۳k.H(((Long) value).longValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111115);
                                break;
                            case 4:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111116);
                                break;
                            case 5:
                            case 15:
                                obj4 = (Long) value;
                                obj4.getClass();
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111117);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 14:
                                obj5 = (Integer) value;
                                obj5.getClass();
                                iH2 = 4;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111118 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111118);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111118);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                r5.d0(iH2 + iD + i5);
                                Object key1111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111119 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key1111111111111111111111119);
                                C۰۴۷۸p.b(r5, y0Var, 2, value1111111111111111111111119);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iH2 = C۰۴۷۳k.C((String) value);
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111110 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111111110);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111111110);
                                break;
                            case 9:
                                iH2 = ((AbstractC۰۴۸۲u) ((AbstractC۰۴۶۳a) value)).b(null);
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111111111);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111111111);
                                break;
                            case 10:
                                iA2 = ((AbstractC۰۴۶۳a) value).a();
                                iF2 = C۰۴۷۳k.F(iA2);
                                iH2 = iF2 + iA2;
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111112 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111111112);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111111112);
                                break;
                            case 11:
                                if (value instanceof C۰۴۶۹g) {
                                    iH2 = C۰۴۷۳k.n((C۰۴۶۹g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C۰۴۷۳k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111113 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111111113);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111111113);
                                break;
                            case 12:
                                iH2 = C۰۴۷۳k.F(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111114 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111111114);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111111114);
                                break;
                            case 13:
                                iH2 = C۰۴۷۳k.v(((Integer) value).intValue());
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111115 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111111115);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111111115);
                                break;
                            case 16:
                                int iIntValue17 = ((Integer) value).intValue();
                                iH2 = C۰۴۷۳k.F((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111116 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111111116);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111111116);
                                break;
                            case 17:
                                long jLongValue17 = ((Long) value).longValue();
                                iH2 = C۰۴۷۳k.H((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                                r5.d0(iH2 + iD + i5);
                                Object key11111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111117 = entry.getValue();
                                C۰۴۷۸p.b(r5, (y0) eVar.f۳۳۳۵j, 1, key11111111111111111111111117);
                                C۰۴۷۸p.b(r5, y0Var, 2, value11111111111111111111111117);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fa A[LOOP:2: B:59:0x00e9->B:64:0x00fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x011f A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean a(Object obj) {
        List list;
        X xN;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            boolean zQ = true;
            if (i5 >= this.f۷۲۹۹i) {
                return true;
            }
            int i7 = this.f۷۲۹۸h[i5];
            int[] iArr = this.f۷۲۹۱a;
            int i8 = iArr[i7];
            int iP = P(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i6 = f۷۲۹۰p.getInt(obj, i10);
                }
                i4 = i10;
            }
            if ((268435456 & iP) != 0) {
                if (!(i4 == 1048575 ? q(i7, obj) : (i6 & i11) != 0)) {
                    return false;
                }
            }
            int iO = O(iP);
            if (iO == 9 || iO == 17) {
                if (i4 == 1048575) {
                    zQ = q(i7, obj);
                } else if ((i11 & i6) == 0) {
                    zQ = false;
                }
                if (zQ) {
                    if (!n(i7).a(q0.f۷۴۰۳c.i(iP & 1048575, obj))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iO == 27) {
                list = (List) q0.f۷۴۰۳c.i(iP & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    xN = n(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!xN.a(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iO == 60 || iO == 68) {
                if (s(i8, i7, obj)) {
                    if (!n(i7).a(q0.f۷۴۰۳c.i(iP & 1048575, obj))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iO == 49) {
                list = (List) q0.f۷۴۰۳c.i(iP & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    xN = n(i7);
                    while (i3 < list.size()) {
                        if (!xN.a(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iO != 50) {
                continue;
            } else {
                Object objI = q0.f۷۴۰۳c.i(iP & 1048575, obj);
                this.f۷۳۰۴n.getClass();
                I i12 = (I) objI;
                if (!i12.isEmpty() && ((y0) ((H) m(i7)).f۷۲۸۱a.f۳۳۳۶k).f۷۴۲۱h == z0.MESSAGE) {
                    X xA = null;
                    for (Object obj2 : i12.values()) {
                        if (xA == null) {
                            xA = U.f۷۳۱۰c.a(obj2.getClass());
                        }
                        if (!xA.a(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i5++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void b(Object obj, C۰۰۱۸o r20, C۰۴۷۵m r21) {
        AbstractC۰۴۶۳a r3;
        List listC;
        List listC2;
        List listC3;
        List listC4;
        List listC5;
        List listC6;
        List listC7;
        List listC8;
        List listC9;
        List listC10;
        List listC11;
        List listC12;
        List listC13;
        List listC14;
        AbstractC۰۴۶۳a r4;
        r21.getClass();
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        i0 i0Var = this.f۷۳۰۳m;
        int[] iArr = this.f۷۲۹۸h;
        int i3 = this.f۷۳۰۰j;
        int i4 = this.f۷۲۹۹i;
        h0 h0VarA = null;
        while (true) {
            try {
                int iC = r20.c();
                int iE = E(iC);
                if (iE >= 0) {
                    int iP = P(iE);
                    try {
                        int iO = O(iP);
                        p۰۰۲a2.e eVar = (p۰۰۲a2.e) r20.f۳۳۰e;
                        E e3 = this.f۷۳۰۲l;
                        switch (iO) {
                            case 0:
                                long jB = B(iP);
                                r20.A(1);
                                q0.f۷۴۰۳c.m(obj, jB, eVar.k());
                                K(iE, obj);
                                break;
                            case 1:
                                long jB2 = B(iP);
                                r20.A(5);
                                q0.f۷۴۰۳c.n(obj, jB2, eVar.o());
                                K(iE, obj);
                                break;
                            case 2:
                                long jB3 = B(iP);
                                r20.A(0);
                                q0.r(obj, jB3, eVar.q());
                                K(iE, obj);
                                break;
                            case 3:
                                long jB4 = B(iP);
                                r20.A(0);
                                q0.r(obj, jB4, eVar.z());
                                K(iE, obj);
                                break;
                            case 4:
                                long jB5 = B(iP);
                                r20.A(0);
                                q0.q(eVar.p(), jB5, obj);
                                K(iE, obj);
                                break;
                            case 5:
                                long jB6 = B(iP);
                                r20.A(1);
                                q0.r(obj, jB6, eVar.n());
                                K(iE, obj);
                                break;
                            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                                long jB7 = B(iP);
                                r20.A(5);
                                q0.q(eVar.m(), jB7, obj);
                                K(iE, obj);
                                break;
                            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                                long jB8 = B(iP);
                                r20.A(0);
                                q0.f۷۴۰۳c.k(obj, jB8, eVar.i());
                                K(iE, obj);
                                break;
                            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                                H(obj, iP, r20);
                                K(iE, obj);
                                break;
                            case 9:
                                r3 = (AbstractC۰۴۶۳a) x(iE, obj);
                                X xN = n(iE);
                                r20.A(2);
                                r20.g(r3, xN, r21);
                                M(obj, iE, r3);
                                break;
                            case 10:
                                q0.s(B(iP), obj, r20.i());
                                K(iE, obj);
                                break;
                            case 11:
                                long jB9 = B(iP);
                                r20.A(0);
                                q0.q(eVar.y(), jB9, obj);
                                K(iE, obj);
                                break;
                            case 12:
                                r20.A(0);
                                int iL = eVar.l();
                                l(iE);
                                q0.q(iL, B(iP), obj);
                                K(iE, obj);
                                break;
                            case 13:
                                long jB10 = B(iP);
                                r20.A(5);
                                q0.q(eVar.r(), jB10, obj);
                                K(iE, obj);
                                break;
                            case 14:
                                long jB11 = B(iP);
                                r20.A(1);
                                q0.r(obj, jB11, eVar.s());
                                K(iE, obj);
                                break;
                            case 15:
                                long jB12 = B(iP);
                                r20.A(0);
                                q0.q(eVar.t(), jB12, obj);
                                K(iE, obj);
                                break;
                            case 16:
                                long jB13 = B(iP);
                                r20.A(0);
                                q0.r(obj, jB13, eVar.u());
                                K(iE, obj);
                                break;
                            case 17:
                                r3 = (AbstractC۰۴۶۳a) x(iE, obj);
                                X xN2 = n(iE);
                                r20.A(3);
                                r20.f(r3, xN2, r21);
                                M(obj, iE, r3);
                                break;
                            case 18:
                                listC = e3.c(B(iP), obj);
                                r20.k(listC);
                                break;
                            case 19:
                                listC2 = e3.c(B(iP), obj);
                                r20.p(listC2);
                                break;
                            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                                listC3 = e3.c(B(iP), obj);
                                r20.r(listC3);
                                break;
                            case 21:
                                listC4 = e3.c(B(iP), obj);
                                r20.y(listC4);
                                break;
                            case 22:
                                listC5 = e3.c(B(iP), obj);
                                r20.q(listC5);
                                break;
                            case 23:
                                listC6 = e3.c(B(iP), obj);
                                r20.o(listC6);
                                break;
                            case 24:
                                listC7 = e3.c(B(iP), obj);
                                r20.n(listC7);
                                break;
                            case 25:
                                listC8 = e3.c(B(iP), obj);
                                r20.h(listC8);
                                break;
                            case 26:
                                I(obj, iP, r20);
                                break;
                            case 27:
                                G(obj, iP, r20, n(iE), r21);
                                break;
                            case 28:
                                r20.j(e3.c(B(iP), obj));
                                break;
                            case 29:
                                listC9 = e3.c(B(iP), obj);
                                r20.x(listC9);
                                break;
                            case 30:
                                listC10 = e3.c(B(iP), obj);
                                r20.l(listC10);
                                l(iE);
                                Y.z(obj, iC, listC10, h0VarA, i0Var);
                                break;
                            case 31:
                                listC11 = e3.c(B(iP), obj);
                                r20.s(listC11);
                                break;
                            case 32:
                                listC12 = e3.c(B(iP), obj);
                                r20.t(listC12);
                                break;
                            case 33:
                                listC13 = e3.c(B(iP), obj);
                                r20.u(listC13);
                                break;
                            case 34:
                                listC14 = e3.c(B(iP), obj);
                                r20.v(listC14);
                                break;
                            case 35:
                                listC = e3.c(B(iP), obj);
                                r20.k(listC);
                                break;
                            case 36:
                                listC2 = e3.c(B(iP), obj);
                                r20.p(listC2);
                                break;
                            case 37:
                                listC3 = e3.c(B(iP), obj);
                                r20.r(listC3);
                                break;
                            case 38:
                                listC4 = e3.c(B(iP), obj);
                                r20.y(listC4);
                                break;
                            case 39:
                                listC5 = e3.c(B(iP), obj);
                                r20.q(listC5);
                                break;
                            case 40:
                                listC6 = e3.c(B(iP), obj);
                                r20.o(listC6);
                                break;
                            case 41:
                                listC7 = e3.c(B(iP), obj);
                                r20.n(listC7);
                                break;
                            case 42:
                                listC8 = e3.c(B(iP), obj);
                                r20.h(listC8);
                                break;
                            case 43:
                                listC9 = e3.c(B(iP), obj);
                                r20.x(listC9);
                                break;
                            case 44:
                                listC10 = e3.c(B(iP), obj);
                                r20.l(listC10);
                                l(iE);
                                Y.z(obj, iC, listC10, h0VarA, i0Var);
                                break;
                            case 45:
                                listC11 = e3.c(B(iP), obj);
                                r20.s(listC11);
                                break;
                            case 46:
                                listC12 = e3.c(B(iP), obj);
                                r20.t(listC12);
                                break;
                            case 47:
                                listC13 = e3.c(B(iP), obj);
                                r20.u(listC13);
                                break;
                            case 48:
                                listC14 = e3.c(B(iP), obj);
                                r20.v(listC14);
                                break;
                            case 49:
                                F(obj, B(iP), r20, n(iE), r21);
                                break;
                            case 50:
                                u(obj, iE, m(iE), r21, r20);
                                break;
                            case 51:
                                long jB14 = B(iP);
                                r20.A(1);
                                q0.s(jB14, obj, Double.valueOf(eVar.k()));
                                L(iC, iE, obj);
                                break;
                            case 52:
                                long jB15 = B(iP);
                                r20.A(5);
                                q0.s(jB15, obj, Float.valueOf(eVar.o()));
                                L(iC, iE, obj);
                                break;
                            case 53:
                                long jB16 = B(iP);
                                r20.A(0);
                                q0.s(jB16, obj, Long.valueOf(eVar.q()));
                                L(iC, iE, obj);
                                break;
                            case 54:
                                long jB17 = B(iP);
                                r20.A(0);
                                q0.s(jB17, obj, Long.valueOf(eVar.z()));
                                L(iC, iE, obj);
                                break;
                            case 55:
                                long jB18 = B(iP);
                                r20.A(0);
                                q0.s(jB18, obj, Integer.valueOf(eVar.p()));
                                L(iC, iE, obj);
                                break;
                            case 56:
                                long jB19 = B(iP);
                                r20.A(1);
                                q0.s(jB19, obj, Long.valueOf(eVar.n()));
                                L(iC, iE, obj);
                                break;
                            case 57:
                                long jB20 = B(iP);
                                r20.A(5);
                                q0.s(jB20, obj, Integer.valueOf(eVar.m()));
                                L(iC, iE, obj);
                                break;
                            case 58:
                                long jB21 = B(iP);
                                r20.A(0);
                                q0.s(jB21, obj, Boolean.valueOf(eVar.i()));
                                L(iC, iE, obj);
                                break;
                            case 59:
                                H(obj, iP, r20);
                                L(iC, iE, obj);
                                break;
                            case 60:
                                r4 = (AbstractC۰۴۶۳a) y(iC, iE, obj);
                                X xN3 = n(iE);
                                r20.A(2);
                                r20.g(r4, xN3, r21);
                                N(obj, iC, iE, r4);
                                break;
                            case 61:
                                q0.s(B(iP), obj, r20.i());
                                L(iC, iE, obj);
                                break;
                            case 62:
                                long jB22 = B(iP);
                                r20.A(0);
                                q0.s(jB22, obj, Integer.valueOf(eVar.y()));
                                L(iC, iE, obj);
                                break;
                            case 63:
                                r20.A(0);
                                int iL2 = eVar.l();
                                l(iE);
                                q0.s(B(iP), obj, Integer.valueOf(iL2));
                                L(iC, iE, obj);
                                break;
                            case 64:
                                long jB23 = B(iP);
                                r20.A(5);
                                q0.s(jB23, obj, Integer.valueOf(eVar.r()));
                                L(iC, iE, obj);
                                break;
                            case 65:
                                long jB24 = B(iP);
                                r20.A(1);
                                q0.s(jB24, obj, Long.valueOf(eVar.s()));
                                L(iC, iE, obj);
                                break;
                            case 66:
                                long jB25 = B(iP);
                                r20.A(0);
                                q0.s(jB25, obj, Integer.valueOf(eVar.t()));
                                L(iC, iE, obj);
                                break;
                            case 67:
                                long jB26 = B(iP);
                                r20.A(0);
                                q0.s(jB26, obj, Long.valueOf(eVar.u()));
                                L(iC, iE, obj);
                                break;
                            case 68:
                                r4 = (AbstractC۰۴۶۳a) y(iC, iE, obj);
                                X xN4 = n(iE);
                                r20.A(3);
                                r20.f(r4, xN4, r21);
                                N(obj, iC, iE, r4);
                                break;
                            default:
                                if (h0VarA == null) {
                                    i0Var.getClass();
                                    h0VarA = i0.a(obj);
                                }
                                i0Var.getClass();
                                if (!i0.c(h0VarA, r20)) {
                                    while (i4 < i3) {
                                        k(obj, iArr[i4], h0VarA);
                                        i4++;
                                    }
                                    if (h0VarA == null) {
                                        return;
                                    }
                                }
                                break;
                        }
                    } catch (C۰۴۸۵x unused) {
                        i0Var.getClass();
                        if (h0VarA == null) {
                            h0VarA = i0.a(obj);
                        }
                        if (!i0.c(h0VarA, r20)) {
                            while (i4 < i3) {
                                k(obj, iArr[i4], h0VarA);
                                i4++;
                            }
                            if (h0VarA == null) {
                                return;
                            }
                            ((AbstractC۰۴۸۲u) obj).unknownFields = h0VarA;
                        }
                    }
                } else if (iC == Integer.MAX_VALUE) {
                    while (i4 < i3) {
                        k(obj, iArr[i4], h0VarA);
                        i4++;
                    }
                    if (h0VarA == null) {
                        return;
                    } else {
                        i0Var.getClass();
                    }
                } else {
                    i0Var.getClass();
                    if (h0VarA == null) {
                        h0VarA = i0.a(obj);
                    }
                    if (!i0.c(h0VarA, r20)) {
                        while (i4 < i3) {
                            k(obj, iArr[i4], h0VarA);
                            i4++;
                        }
                        if (h0VarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                while (i4 < i3) {
                    k(obj, iArr[i4], h0VarA);
                    i4++;
                }
                if (h0VarA != null) {
                    i0Var.getClass();
                    ((AbstractC۰۴۸۲u) obj).unknownFields = h0VarA;
                }
                throw th;
            }
        }
        ((AbstractC۰۴۸۲u) obj).unknownFields = h0VarA;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x00af  */
    @Override // androidx.datastore.preferences.protobuf.X
    public final void c(Object obj, Object obj2) {
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i3 = 0;
        while (true) {
            int[] iArr = this.f۷۲۹۱a;
            if (i3 >= iArr.length) {
                Y.B(this.f۷۳۰۳m, obj, obj2);
                return;
            }
            int iP = P(i3);
            long j3 = 1048575 & iP;
            int i4 = iArr[i3];
            switch (O(iP)) {
                case 0:
                    if (q(i3, obj2)) {
                        p0 p0Var = q0.f۷۴۰۳c;
                        p0Var.m(obj, j3, p0Var.e(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case 1:
                    if (q(i3, obj2)) {
                        p0 p0Var2 = q0.f۷۴۰۳c;
                        p0Var2.n(obj, j3, p0Var2.f(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case 2:
                    if (q(i3, obj2)) {
                        q0.r(obj, j3, q0.f۷۴۰۳c.h(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case 3:
                    if (q(i3, obj2)) {
                        q0.r(obj, j3, q0.f۷۴۰۳c.h(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case 4:
                    if (q(i3, obj2)) {
                        q0.q(q0.f۷۴۰۳c.g(j3, obj2), j3, obj);
                        K(i3, obj);
                    }
                    break;
                case 5:
                    if (q(i3, obj2)) {
                        q0.r(obj, j3, q0.f۷۴۰۳c.h(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (q(i3, obj2)) {
                        q0.q(q0.f۷۴۰۳c.g(j3, obj2), j3, obj);
                        K(i3, obj);
                    }
                    break;
                case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (q(i3, obj2)) {
                        p0 p0Var3 = q0.f۷۴۰۳c;
                        p0Var3.k(obj, j3, p0Var3.c(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                    if (q(i3, obj2)) {
                        q0.s(j3, obj, q0.f۷۴۰۳c.i(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case 9:
                case 17:
                    v(obj, i3, obj2);
                    break;
                case 10:
                    if (q(i3, obj2)) {
                        q0.s(j3, obj, q0.f۷۴۰۳c.i(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case 11:
                    if (q(i3, obj2)) {
                        q0.q(q0.f۷۴۰۳c.g(j3, obj2), j3, obj);
                        K(i3, obj);
                    }
                    break;
                case 12:
                    if (q(i3, obj2)) {
                        q0.q(q0.f۷۴۰۳c.g(j3, obj2), j3, obj);
                        K(i3, obj);
                    }
                    break;
                case 13:
                    if (q(i3, obj2)) {
                        q0.q(q0.f۷۴۰۳c.g(j3, obj2), j3, obj);
                        K(i3, obj);
                    }
                    break;
                case 14:
                    if (q(i3, obj2)) {
                        q0.r(obj, j3, q0.f۷۴۰۳c.h(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case 15:
                    if (q(i3, obj2)) {
                        q0.q(q0.f۷۴۰۳c.g(j3, obj2), j3, obj);
                        K(i3, obj);
                    }
                    break;
                case 16:
                    if (q(i3, obj2)) {
                        q0.r(obj, j3, q0.f۷۴۰۳c.h(j3, obj2));
                        K(i3, obj);
                    }
                    break;
                case 18:
                case 19:
                case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f۷۳۰۲l.b(j3, obj, obj2);
                    break;
                case 50:
                    Class cls = Y.f۷۳۲۰a;
                    p0 p0Var4 = q0.f۷۴۰۳c;
                    Object objI = p0Var4.i(j3, obj);
                    Object objI2 = p0Var4.i(j3, obj2);
                    this.f۷۳۰۴n.getClass();
                    q0.s(j3, obj, J.b(objI, objI2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (s(i4, i3, obj2)) {
                        q0.s(j3, obj, q0.f۷۴۰۳c.i(j3, obj2));
                        L(i4, i3, obj);
                    }
                    break;
                case 60:
                case 68:
                    w(obj, i3, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(i4, i3, obj2)) {
                        q0.s(j3, obj, q0.f۷۴۰۳c.i(j3, obj2));
                        L(i4, i3, obj);
                    }
                    break;
            }
            i3 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void d(Object obj, G g3) throws IOException {
        double dE;
        float f3;
        long jH;
        long jH2;
        int iG;
        long jH3;
        int iG2;
        boolean zC;
        long j3;
        long j4;
        long j5;
        int iG3;
        int iG4;
        int iG5;
        long jH4;
        int iG6;
        long jH5;
        long j6;
        g3.getClass();
        if (!this.f۷۲۹۷g) {
            Q(obj, g3);
            return;
        }
        int[] iArr = this.f۷۲۹۱a;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iP = P(i3);
            int i4 = iArr[i3];
            switch (O(iP)) {
                case 0:
                    if (q(i3, obj)) {
                        dE = q0.f۷۴۰۳c.e(iP & 1048575, obj);
                        g3.c(dE, i4);
                    }
                    break;
                case 1:
                    if (q(i3, obj)) {
                        f3 = q0.f۷۴۰۳c.f(iP & 1048575, obj);
                        g3.g(f3, i4);
                    }
                    break;
                case 2:
                    if (q(i3, obj)) {
                        jH = q0.f۷۴۰۳c.h(iP & 1048575, obj);
                        g3.j(i4, jH);
                    }
                    break;
                case 3:
                    if (q(i3, obj)) {
                        jH2 = q0.f۷۴۰۳c.h(iP & 1048575, obj);
                        g3.q(i4, jH2);
                    }
                    break;
                case 4:
                    if (q(i3, obj)) {
                        iG = q0.f۷۴۰۳c.g(iP & 1048575, obj);
                        g3.i(i4, iG);
                    }
                    break;
                case 5:
                    if (q(i3, obj)) {
                        jH3 = q0.f۷۴۰۳c.h(iP & 1048575, obj);
                        g3.f(i4, jH3);
                    }
                    break;
                case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (q(i3, obj)) {
                        iG2 = q0.f۷۴۰۳c.g(iP & 1048575, obj);
                        g3.e(i4, iG2);
                    }
                    break;
                case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (q(i3, obj)) {
                        zC = q0.f۷۴۰۳c.c(iP & 1048575, obj);
                        g3.a(i4, zC);
                    }
                    break;
                case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                    if (q(i3, obj)) {
                        j3 = iP & 1048575;
                        S(i4, q0.f۷۴۰۳c.i(j3, obj), g3);
                    }
                    break;
                case 9:
                    if (q(i3, obj)) {
                        j4 = iP & 1048575;
                        g3.k(i4, q0.f۷۴۰۳c.i(j4, obj), n(i3));
                    }
                    break;
                case 10:
                    if (q(i3, obj)) {
                        j5 = iP & 1048575;
                        g3.b(i4, (C۰۴۶۹g) q0.f۷۴۰۳c.i(j5, obj));
                    }
                    break;
                case 11:
                    if (q(i3, obj)) {
                        iG3 = q0.f۷۴۰۳c.g(iP & 1048575, obj);
                        g3.p(i4, iG3);
                    }
                    break;
                case 12:
                    if (q(i3, obj)) {
                        iG4 = q0.f۷۴۰۳c.g(iP & 1048575, obj);
                        g3.d(i4, iG4);
                    }
                    break;
                case 13:
                    if (q(i3, obj)) {
                        iG5 = q0.f۷۴۰۳c.g(iP & 1048575, obj);
                        g3.l(i4, iG5);
                    }
                    break;
                case 14:
                    if (q(i3, obj)) {
                        jH4 = q0.f۷۴۰۳c.h(iP & 1048575, obj);
                        g3.m(i4, jH4);
                    }
                    break;
                case 15:
                    if (q(i3, obj)) {
                        iG6 = q0.f۷۴۰۳c.g(iP & 1048575, obj);
                        g3.n(i4, iG6);
                    }
                    break;
                case 16:
                    if (q(i3, obj)) {
                        jH5 = q0.f۷۴۰۳c.h(iP & 1048575, obj);
                        g3.o(i4, jH5);
                    }
                    break;
                case 17:
                    if (q(i3, obj)) {
                        j6 = iP & 1048575;
                        g3.h(i4, q0.f۷۴۰۳c.i(j6, obj), n(i3));
                    }
                    break;
                case 18:
                    Y.F(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 19:
                    Y.J(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                    Y.M(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 21:
                    Y.U(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 22:
                    Y.L(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 23:
                    Y.I(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 24:
                    Y.H(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 25:
                    Y.D(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 26:
                    Y.S(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3);
                    break;
                case 27:
                    Y.N(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, n(i3));
                    break;
                case 28:
                    Y.E(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3);
                    break;
                case 29:
                    Y.T(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 30:
                    Y.G(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 31:
                    Y.O(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 32:
                    Y.P(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 33:
                    Y.Q(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 34:
                    Y.R(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, false);
                    break;
                case 35:
                    Y.F(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 36:
                    Y.J(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 37:
                    Y.M(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 38:
                    Y.U(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 39:
                    Y.L(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 40:
                    Y.I(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 41:
                    Y.H(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 42:
                    Y.D(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 43:
                    Y.T(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 44:
                    Y.G(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 45:
                    Y.O(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 46:
                    Y.P(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 47:
                    Y.Q(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 48:
                    Y.R(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, true);
                    break;
                case 49:
                    Y.K(iArr[i3], (List) q0.f۷۴۰۳c.i(iP & 1048575, obj), g3, n(i3));
                    break;
                case 50:
                    R(g3, i4, q0.f۷۴۰۳c.i(iP & 1048575, obj), i3);
                    break;
                case 51:
                    if (s(i4, i3, obj)) {
                        dE = ((Double) q0.f۷۴۰۳c.i(iP & 1048575, obj)).doubleValue();
                        g3.c(dE, i4);
                    }
                    break;
                case 52:
                    if (s(i4, i3, obj)) {
                        f3 = ((Float) q0.f۷۴۰۳c.i(iP & 1048575, obj)).floatValue();
                        g3.g(f3, i4);
                    }
                    break;
                case 53:
                    if (s(i4, i3, obj)) {
                        jH = D(iP & 1048575, obj);
                        g3.j(i4, jH);
                    }
                    break;
                case 54:
                    if (s(i4, i3, obj)) {
                        jH2 = D(iP & 1048575, obj);
                        g3.q(i4, jH2);
                    }
                    break;
                case 55:
                    if (s(i4, i3, obj)) {
                        iG = C(iP & 1048575, obj);
                        g3.i(i4, iG);
                    }
                    break;
                case 56:
                    if (s(i4, i3, obj)) {
                        jH3 = D(iP & 1048575, obj);
                        g3.f(i4, jH3);
                    }
                    break;
                case 57:
                    if (s(i4, i3, obj)) {
                        iG2 = C(iP & 1048575, obj);
                        g3.e(i4, iG2);
                    }
                    break;
                case 58:
                    if (s(i4, i3, obj)) {
                        zC = ((Boolean) q0.f۷۴۰۳c.i(iP & 1048575, obj)).booleanValue();
                        g3.a(i4, zC);
                    }
                    break;
                case 59:
                    if (s(i4, i3, obj)) {
                        j3 = iP & 1048575;
                        S(i4, q0.f۷۴۰۳c.i(j3, obj), g3);
                    }
                    break;
                case 60:
                    if (s(i4, i3, obj)) {
                        j4 = iP & 1048575;
                        g3.k(i4, q0.f۷۴۰۳c.i(j4, obj), n(i3));
                    }
                    break;
                case 61:
                    if (s(i4, i3, obj)) {
                        j5 = iP & 1048575;
                        g3.b(i4, (C۰۴۶۹g) q0.f۷۴۰۳c.i(j5, obj));
                    }
                    break;
                case 62:
                    if (s(i4, i3, obj)) {
                        iG3 = C(iP & 1048575, obj);
                        g3.p(i4, iG3);
                    }
                    break;
                case 63:
                    if (s(i4, i3, obj)) {
                        iG4 = C(iP & 1048575, obj);
                        g3.d(i4, iG4);
                    }
                    break;
                case 64:
                    if (s(i4, i3, obj)) {
                        iG5 = C(iP & 1048575, obj);
                        g3.l(i4, iG5);
                    }
                    break;
                case 65:
                    if (s(i4, i3, obj)) {
                        jH4 = D(iP & 1048575, obj);
                        g3.m(i4, jH4);
                    }
                    break;
                case 66:
                    if (s(i4, i3, obj)) {
                        iG6 = C(iP & 1048575, obj);
                        g3.n(i4, iG6);
                    }
                    break;
                case 67:
                    if (s(i4, i3, obj)) {
                        jH5 = D(iP & 1048575, obj);
                        g3.o(i4, jH5);
                    }
                    break;
                case 68:
                    if (s(i4, i3, obj)) {
                        j6 = iP & 1048575;
                        g3.h(i4, q0.f۷۴۰۳c.i(j6, obj), n(i3));
                    }
                    break;
            }
        }
        this.f۷۳۰۳m.getClass();
        ((AbstractC۰۴۸۲u) obj).unknownFields.d(g3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean e(Object obj, Object obj2) {
        p0 p0Var;
        Object objI;
        int[] iArr = this.f۷۲۹۱a;
        int length = iArr.length;
        int i3 = 0;
        while (true) {
            boolean zC = true;
            if (i3 >= length) {
                this.f۷۳۰۳m.getClass();
                return ((AbstractC۰۴۸۲u) obj).unknownFields.equals(((AbstractC۰۴۸۲u) obj2).unknownFields);
            }
            int iP = P(i3);
            long j3 = iP & 1048575;
            switch (O(iP)) {
                case 0:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var2 = q0.f۷۴۰۳c;
                        if (Double.doubleToLongBits(p0Var2.e(j3, obj)) != Double.doubleToLongBits(p0Var2.e(j3, obj2))) {
                            zC = false;
                        }
                    }
                    break;
                case 1:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var3 = q0.f۷۴۰۳c;
                        if (Float.floatToIntBits(p0Var3.f(j3, obj)) != Float.floatToIntBits(p0Var3.f(j3, obj2))) {
                            zC = false;
                        }
                    }
                    break;
                case 2:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var4 = q0.f۷۴۰۳c;
                        if (p0Var4.h(j3, obj) != p0Var4.h(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case 3:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var5 = q0.f۷۴۰۳c;
                        if (p0Var5.h(j3, obj) != p0Var5.h(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case 4:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var6 = q0.f۷۴۰۳c;
                        if (p0Var6.g(j3, obj) != p0Var6.g(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case 5:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var7 = q0.f۷۴۰۳c;
                        if (p0Var7.h(j3, obj) != p0Var7.h(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var8 = q0.f۷۴۰۳c;
                        if (p0Var8.g(j3, obj) != p0Var8.g(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var9 = q0.f۷۴۰۳c;
                        if (p0Var9.c(j3, obj) != p0Var9.c(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var10 = q0.f۷۴۰۳c;
                        if (!Y.C(p0Var10.i(j3, obj), p0Var10.i(j3, obj2))) {
                            zC = false;
                        }
                    }
                    break;
                case 9:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var11 = q0.f۷۴۰۳c;
                        if (!Y.C(p0Var11.i(j3, obj), p0Var11.i(j3, obj2))) {
                            zC = false;
                        }
                    }
                    break;
                case 10:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var12 = q0.f۷۴۰۳c;
                        if (!Y.C(p0Var12.i(j3, obj), p0Var12.i(j3, obj2))) {
                            zC = false;
                        }
                    }
                    break;
                case 11:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var13 = q0.f۷۴۰۳c;
                        if (p0Var13.g(j3, obj) != p0Var13.g(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case 12:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var14 = q0.f۷۴۰۳c;
                        if (p0Var14.g(j3, obj) != p0Var14.g(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case 13:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var15 = q0.f۷۴۰۳c;
                        if (p0Var15.g(j3, obj) != p0Var15.g(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case 14:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var16 = q0.f۷۴۰۳c;
                        if (p0Var16.h(j3, obj) != p0Var16.h(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case 15:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var17 = q0.f۷۴۰۳c;
                        if (p0Var17.g(j3, obj) != p0Var17.g(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case 16:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var18 = q0.f۷۴۰۳c;
                        if (p0Var18.h(j3, obj) != p0Var18.h(j3, obj2)) {
                            zC = false;
                        }
                    }
                    break;
                case 17:
                    if (!j(obj, i3, obj2)) {
                        zC = false;
                    } else {
                        p0 p0Var19 = q0.f۷۴۰۳c;
                        if (!Y.C(p0Var19.i(j3, obj), p0Var19.i(j3, obj2))) {
                            zC = false;
                        }
                    }
                    break;
                case 18:
                case 19:
                case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    p0Var = q0.f۷۴۰۳c;
                    objI = p0Var.i(j3, obj);
                    zC = Y.C(objI, p0Var.i(j3, obj2));
                    break;
                case 50:
                    p0Var = q0.f۷۴۰۳c;
                    objI = p0Var.i(j3, obj);
                    zC = Y.C(objI, p0Var.i(j3, obj2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j4 = iArr[i3 + 2] & 1048575;
                    p0 p0Var20 = q0.f۷۴۰۳c;
                    if (p0Var20.g(j4, obj) != p0Var20.g(j4, obj2) || !Y.C(p0Var20.i(j3, obj), p0Var20.i(j3, obj2))) {
                        zC = false;
                    }
                    break;
            }
            if (!zC) {
                return false;
            }
            i3 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final int f(Object obj) {
        return this.f۷۲۹۷g ? p(obj) : o(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final AbstractC۰۴۸۲u g() {
        this.f۷۳۰۱k.getClass();
        return ((AbstractC۰۴۸۲u) this.f۷۲۹۵e).l();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Switch 'out' block B:24:0x005c for B:16:0x0036 already processed. Defaulting to fallback option. */
    @Override // androidx.datastore.preferences.protobuf.X
    public final void h(Object obj) {
        if (r(obj)) {
            if (obj instanceof AbstractC۰۴۸۲u) {
                AbstractC۰۴۸۲u r3 = (AbstractC۰۴۸۲u) obj;
                r3.e();
                r3.d();
                r3.k();
            }
            int[] iArr = this.f۷۲۹۱a;
            int length = iArr.length;
            for (int i3 = 0; i3 < length; i3 += 3) {
                int iP = P(i3);
                long j3 = 1048575 & iP;
                int iO = O(iP);
                if (iO != 9) {
                    if (iO != 60 && iO != 68) {
                        switch (iO) {
                            case 17:
                                if (q(i3, obj)) {
                                    n(i3).h(f۷۲۹۰p.getObject(obj, j3));
                                }
                                break;
                            case 18:
                            case 19:
                            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f۷۳۰۲l.a(j3, obj);
                                continue;
                            case 50:
                                Unsafe unsafe = f۷۲۹۰p;
                                Object object = unsafe.getObject(obj, j3);
                                if (object != null) {
                                    this.f۷۳۰۴n.getClass();
                                    J.c(object);
                                    unsafe.putObject(obj, j3, object);
                                } else {
                                    continue;
                                }
                                break;
                            default:
                                continue;
                        }
                    } else if (s(iArr[i3], i3, obj)) {
                        n(i3).h(f۷۲۹۰p.getObject(obj, j3));
                    }
                } else if (q(i3, obj)) {
                    n(i3).h(f۷۲۹۰p.getObject(obj, j3));
                }
            }
            this.f۷۳۰۳m.getClass();
            i0.b(obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4 A[PHI: r3
  0x00b4: PHI (r3v31 int) = (r3v10 int), (r3v32 int) binds: [B:91:0x0168, B:45:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0124 A[PHI: r4
  0x0124: PHI (r4v14 java.lang.Object) = (r4v9 java.lang.Object), (r4v16 java.lang.Object) binds: [B:87:0x0157, B:74:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // androidx.datastore.preferences.protobuf.X
    public final int i(Object obj) {
        int i3;
        double dE;
        float f3;
        int i4;
        Object objI;
        int iG;
        long jH;
        Object objI2;
        int[] iArr = this.f۷۲۹۱a;
        int length = iArr.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int iP = P(i6);
            int i7 = iArr[i6];
            long j3 = 1048575 & iP;
            int i8 = 1237;
            int iHashCode = 37;
            switch (O(iP)) {
                case 0:
                    i3 = i5 * 53;
                    dE = q0.f۷۴۰۳c.e(j3, obj);
                    jH = Double.doubleToLongBits(dE);
                    iG = AbstractC۰۴۸۴w.b(jH);
                    i5 = iG + i3;
                    break;
                case 1:
                    i3 = i5 * 53;
                    f3 = q0.f۷۴۰۳c.f(j3, obj);
                    iG = Float.floatToIntBits(f3);
                    i5 = iG + i3;
                    break;
                case 2:
                    i3 = i5 * 53;
                    jH = q0.f۷۴۰۳c.h(j3, obj);
                    iG = AbstractC۰۴۸۴w.b(jH);
                    i5 = iG + i3;
                    break;
                case 3:
                    i3 = i5 * 53;
                    jH = q0.f۷۴۰۳c.h(j3, obj);
                    iG = AbstractC۰۴۸۴w.b(jH);
                    i5 = iG + i3;
                    break;
                case 4:
                    i3 = i5 * 53;
                    iG = q0.f۷۴۰۳c.g(j3, obj);
                    i5 = iG + i3;
                    break;
                case 5:
                    i3 = i5 * 53;
                    jH = q0.f۷۴۰۳c.h(j3, obj);
                    iG = AbstractC۰۴۸۴w.b(jH);
                    i5 = iG + i3;
                    break;
                case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                    i3 = i5 * 53;
                    iG = q0.f۷۴۰۳c.g(j3, obj);
                    i5 = iG + i3;
                    break;
                case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                    i4 = i5 * 53;
                    boolean zC = q0.f۷۴۰۳c.c(j3, obj);
                    Charset charset = AbstractC۰۴۸۴w.f۷۴۱۴a;
                    if (zC) {
                        i8 = 1231;
                    }
                    i5 = i8 + i4;
                    break;
                case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                    i3 = i5 * 53;
                    iG = ((String) q0.f۷۴۰۳c.i(j3, obj)).hashCode();
                    i5 = iG + i3;
                    break;
                case 9:
                    objI = q0.f۷۴۰۳c.i(j3, obj);
                    if (objI != null) {
                        iHashCode = objI.hashCode();
                    }
                    i5 = (i5 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i5 * 53;
                    objI2 = q0.f۷۴۰۳c.i(j3, obj);
                    iG = objI2.hashCode();
                    i5 = iG + i3;
                    break;
                case 11:
                    i3 = i5 * 53;
                    iG = q0.f۷۴۰۳c.g(j3, obj);
                    i5 = iG + i3;
                    break;
                case 12:
                    i3 = i5 * 53;
                    iG = q0.f۷۴۰۳c.g(j3, obj);
                    i5 = iG + i3;
                    break;
                case 13:
                    i3 = i5 * 53;
                    iG = q0.f۷۴۰۳c.g(j3, obj);
                    i5 = iG + i3;
                    break;
                case 14:
                    i3 = i5 * 53;
                    jH = q0.f۷۴۰۳c.h(j3, obj);
                    iG = AbstractC۰۴۸۴w.b(jH);
                    i5 = iG + i3;
                    break;
                case 15:
                    i3 = i5 * 53;
                    iG = q0.f۷۴۰۳c.g(j3, obj);
                    i5 = iG + i3;
                    break;
                case 16:
                    i3 = i5 * 53;
                    jH = q0.f۷۴۰۳c.h(j3, obj);
                    iG = AbstractC۰۴۸۴w.b(jH);
                    i5 = iG + i3;
                    break;
                case 17:
                    objI = q0.f۷۴۰۳c.i(j3, obj);
                    if (objI != null) {
                        iHashCode = objI.hashCode();
                    }
                    i5 = (i5 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i3 = i5 * 53;
                    objI2 = q0.f۷۴۰۳c.i(j3, obj);
                    iG = objI2.hashCode();
                    i5 = iG + i3;
                    break;
                case 50:
                    i3 = i5 * 53;
                    objI2 = q0.f۷۴۰۳c.i(j3, obj);
                    iG = objI2.hashCode();
                    i5 = iG + i3;
                    break;
                case 51:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        dE = ((Double) q0.f۷۴۰۳c.i(j3, obj)).doubleValue();
                        jH = Double.doubleToLongBits(dE);
                        iG = AbstractC۰۴۸۴w.b(jH);
                        i5 = iG + i3;
                    }
                    break;
                case 52:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        f3 = ((Float) q0.f۷۴۰۳c.i(j3, obj)).floatValue();
                        iG = Float.floatToIntBits(f3);
                        i5 = iG + i3;
                    }
                    break;
                case 53:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        jH = D(j3, obj);
                        iG = AbstractC۰۴۸۴w.b(jH);
                        i5 = iG + i3;
                    }
                    break;
                case 54:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        jH = D(j3, obj);
                        iG = AbstractC۰۴۸۴w.b(jH);
                        i5 = iG + i3;
                    }
                    break;
                case 55:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        iG = C(j3, obj);
                        i5 = iG + i3;
                    }
                    break;
                case 56:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        jH = D(j3, obj);
                        iG = AbstractC۰۴۸۴w.b(jH);
                        i5 = iG + i3;
                    }
                    break;
                case 57:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        iG = C(j3, obj);
                        i5 = iG + i3;
                    }
                    break;
                case 58:
                    if (s(i7, i6, obj)) {
                        i4 = i5 * 53;
                        boolean zBooleanValue = ((Boolean) q0.f۷۴۰۳c.i(j3, obj)).booleanValue();
                        Charset charset2 = AbstractC۰۴۸۴w.f۷۴۱۴a;
                        if (zBooleanValue) {
                            i8 = 1231;
                        }
                        i5 = i8 + i4;
                    }
                    break;
                case 59:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        iG = ((String) q0.f۷۴۰۳c.i(j3, obj)).hashCode();
                        i5 = iG + i3;
                    }
                    break;
                case 60:
                    if (s(i7, i6, obj)) {
                        objI2 = q0.f۷۴۰۳c.i(j3, obj);
                        i3 = i5 * 53;
                        iG = objI2.hashCode();
                        i5 = iG + i3;
                    }
                    break;
                case 61:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        objI2 = q0.f۷۴۰۳c.i(j3, obj);
                        iG = objI2.hashCode();
                        i5 = iG + i3;
                    }
                    break;
                case 62:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        iG = C(j3, obj);
                        i5 = iG + i3;
                    }
                    break;
                case 63:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        iG = C(j3, obj);
                        i5 = iG + i3;
                    }
                    break;
                case 64:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        iG = C(j3, obj);
                        i5 = iG + i3;
                    }
                    break;
                case 65:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        jH = D(j3, obj);
                        iG = AbstractC۰۴۸۴w.b(jH);
                        i5 = iG + i3;
                    }
                    break;
                case 66:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        iG = C(j3, obj);
                        i5 = iG + i3;
                    }
                    break;
                case 67:
                    if (s(i7, i6, obj)) {
                        i3 = i5 * 53;
                        jH = D(j3, obj);
                        iG = AbstractC۰۴۸۴w.b(jH);
                        i5 = iG + i3;
                    }
                    break;
                case 68:
                    if (s(i7, i6, obj)) {
                        objI2 = q0.f۷۴۰۳c.i(j3, obj);
                        i3 = i5 * 53;
                        iG = objI2.hashCode();
                        i5 = iG + i3;
                    }
                    break;
            }
        }
        this.f۷۳۰۳m.getClass();
        return ((AbstractC۰۴۸۲u) obj).unknownFields.hashCode() + (i5 * 53);
    }

    public final boolean j(Object obj, int i3, Object obj2) {
        return q(i3, obj) == q(i3, obj2);
    }

    public final void k(Object obj, int i3, Object obj2) {
        int i4 = this.f۷۲۹۱a[i3];
        if (q0.f۷۴۰۳c.i(P(i3) & 1048575, obj) == null) {
            return;
        }
        l(i3);
    }

    public final void l(int i3) {
        p۰۳۸l.H.h(this.f۷۲۹۲b[((i3 / 3) * 2) + 1]);
    }

    public final Object m(int i3) {
        return this.f۷۲۹۲b[(i3 / 3) * 2];
    }

    public final X n(int i3) {
        int i4 = (i3 / 3) * 2;
        Object[] objArr = this.f۷۲۹۲b;
        X x3 = (X) objArr[i4];
        if (x3 != null) {
            return x3;
        }
        X xA = U.f۷۳۱۰c.a((Class) objArr[i4 + 1]);
        objArr[i4] = xA;
        return xA;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4 A[PHI: r7
  0x00d4: PHI (r7v143 java.lang.Object) = (r7v15 java.lang.Object), (r7v147 java.lang.Object) binds: [B:167:0x031d, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00de A[PHI: r7
  0x00de: PHI (r7v138 java.lang.Object) = (r7v15 java.lang.Object), (r7v147 java.lang.Object) binds: [B:167:0x031d, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:61:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:0x013f  */
    /* JADX WARN: Code duplicated, block: B:79:0x014b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0180 A[PHI: r7
  0x0180: PHI (r7v107 int) = 
  (r7v70 int)
  (r7v73 int)
  (r7v76 int)
  (r7v79 int)
  (r7v82 int)
  (r7v85 int)
  (r7v88 int)
  (r7v91 int)
  (r7v94 int)
  (r7v97 int)
  (r7v100 int)
  (r7v103 int)
  (r7v106 int)
  (r7v110 int)
 binds: [B:122:0x0233, B:119:0x0225, B:116:0x0217, B:113:0x0209, B:110:0x01fc, B:107:0x01ef, B:104:0x01e2, B:101:0x01d5, B:98:0x01c8, B:95:0x01bb, B:92:0x01ae, B:89:0x01a1, B:86:0x0194, B:83:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    public final int o(Object obj) {
        int i3;
        long jD;
        long jD2;
        int iC;
        Object object;
        int iC2;
        int iC3;
        int iC4;
        long jD3;
        int iM;
        int i4;
        int iB;
        Unsafe unsafe = f۷۲۹۰p;
        int i5 = 0;
        int iA = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (true) {
            int[] iArr = this.f۷۲۹۱a;
            if (i5 >= iArr.length) {
                this.f۷۳۰۳m.getClass();
                return ((AbstractC۰۴۸۲u) obj).unknownFields.b() + iA;
            }
            int iP = P(i5);
            int i8 = iArr[i5];
            int iO = O(iP);
            if (iO <= 17) {
                int i9 = iArr[i5 + 2];
                int i10 = i9 & 1048575;
                i3 = 1 << (i9 >>> 20);
                if (i10 != i7) {
                    i6 = unsafe.getInt(obj, i10);
                    i7 = i10;
                }
            } else {
                i3 = 0;
            }
            long j3 = iP & 1048575;
            switch (iO) {
                case 0:
                    if ((i3 & i6) != 0) {
                        iM = C۰۴۷۳k.o(i8);
                        iA += iM;
                    }
                    break;
                case 1:
                    if ((i3 & i6) != 0) {
                        iM = C۰۴۷۳k.s(i8);
                        iA += iM;
                    }
                    break;
                case 2:
                    if ((i3 & i6) != 0) {
                        jD = unsafe.getLong(obj, j3);
                        iM = C۰۴۷۳k.w(i8, jD);
                        iA += iM;
                    }
                    break;
                case 3:
                    if ((i3 & i6) != 0) {
                        jD2 = unsafe.getLong(obj, j3);
                        iM = C۰۴۷۳k.G(i8, jD2);
                        iA += iM;
                    }
                    break;
                case 4:
                    if ((i3 & i6) != 0) {
                        iC = unsafe.getInt(obj, j3);
                        iM = C۰۴۷۳k.u(i8, iC);
                        iA += iM;
                    }
                    break;
                case 5:
                    if ((i3 & i6) != 0) {
                        iM = C۰۴۷۳k.r(i8);
                        iA += iM;
                    }
                    break;
                case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if ((i3 & i6) != 0) {
                        iM = C۰۴۷۳k.q(i8);
                        iA += iM;
                    }
                    break;
                case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ((i3 & i6) != 0) {
                        iM = C۰۴۷۳k.l(i8);
                        iA += iM;
                    }
                    break;
                case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                    if ((i3 & i6) != 0) {
                        object = unsafe.getObject(obj, j3);
                        if (object instanceof C۰۴۶۹g) {
                            iB = C۰۴۷۳k.m(i8, (C۰۴۶۹g) object);
                        } else {
                            iB = C۰۴۷۳k.B(i8, (String) object);
                        }
                        iA = iB + iA;
                    }
                    break;
                case 9:
                    if ((i3 & i6) != 0) {
                        iM = Y.o(i8, unsafe.getObject(obj, j3), n(i5));
                        iA += iM;
                    }
                    break;
                case 10:
                    if ((i3 & i6) != 0) {
                        iM = C۰۴۷۳k.m(i8, (C۰۴۶۹g) unsafe.getObject(obj, j3));
                        iA += iM;
                    }
                    break;
                case 11:
                    if ((i3 & i6) != 0) {
                        iC2 = unsafe.getInt(obj, j3);
                        iM = C۰۴۷۳k.E(i8, iC2);
                        iA += iM;
                    }
                    break;
                case 12:
                    if ((i3 & i6) != 0) {
                        iC3 = unsafe.getInt(obj, j3);
                        iM = C۰۴۷۳k.p(i8, iC3);
                        iA += iM;
                    }
                    break;
                case 13:
                    if ((i3 & i6) != 0) {
                        iM = C۰۴۷۳k.x(i8);
                        iA += iM;
                    }
                    break;
                case 14:
                    if ((i3 & i6) != 0) {
                        iM = C۰۴۷۳k.y(i8);
                        iA += iM;
                    }
                    break;
                case 15:
                    if ((i3 & i6) != 0) {
                        iC4 = unsafe.getInt(obj, j3);
                        iM = C۰۴۷۳k.z(i8, iC4);
                        iA += iM;
                    }
                    break;
                case 16:
                    if ((i3 & i6) != 0) {
                        jD3 = unsafe.getLong(obj, j3);
                        iM = C۰۴۷۳k.A(i8, jD3);
                        iA += iM;
                    }
                    break;
                case 17:
                    if ((i3 & i6) != 0) {
                        iM = C۰۴۷۳k.t(i8, (AbstractC۰۴۶۳a) unsafe.getObject(obj, j3), n(i5));
                        iA += iM;
                    }
                    break;
                case 18:
                case 23:
                case 32:
                    iM = Y.h(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 19:
                case 24:
                case 31:
                    iM = Y.f(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                    iM = Y.m(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 21:
                    iM = Y.x(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 22:
                    iM = Y.k(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 25:
                    iM = Y.a(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 26:
                    iM = Y.u(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 27:
                    iM = Y.p(i8, (List) unsafe.getObject(obj, j3), n(i5));
                    iA += iM;
                    break;
                case 28:
                    iM = Y.c(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 29:
                    iM = Y.v(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 30:
                    iM = Y.d(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 33:
                    iM = Y.q(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 34:
                    iM = Y.s(i8, (List) unsafe.getObject(obj, j3));
                    iA += iM;
                    break;
                case 35:
                    i4 = Y.i((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 36:
                    i4 = Y.g((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 37:
                    i4 = Y.n((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 38:
                    i4 = Y.y((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 39:
                    i4 = Y.l((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 40:
                    i4 = Y.i((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 41:
                    i4 = Y.g((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 42:
                    i4 = Y.b((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 43:
                    i4 = Y.w((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 44:
                    i4 = Y.e((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 45:
                    i4 = Y.g((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 46:
                    i4 = Y.i((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 47:
                    i4 = Y.r((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 48:
                    i4 = Y.t((List) unsafe.getObject(obj, j3));
                    if (i4 > 0) {
                        iA = A.k.a(i4, C۰۴۷۳k.D(i8), i4, iA);
                    }
                    break;
                case 49:
                    iM = Y.j(i8, (List) unsafe.getObject(obj, j3), n(i5));
                    iA += iM;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j3);
                    Object objM = m(i5);
                    this.f۷۳۰۴n.getClass();
                    iM = J.a(object2, i8, objM);
                    iA += iM;
                    break;
                case 51:
                    if (s(i8, i5, obj)) {
                        iM = C۰۴۷۳k.o(i8);
                        iA += iM;
                    }
                    break;
                case 52:
                    if (s(i8, i5, obj)) {
                        iM = C۰۴۷۳k.s(i8);
                        iA += iM;
                    }
                    break;
                case 53:
                    if (s(i8, i5, obj)) {
                        jD = D(j3, obj);
                        iM = C۰۴۷۳k.w(i8, jD);
                        iA += iM;
                    }
                    break;
                case 54:
                    if (s(i8, i5, obj)) {
                        jD2 = D(j3, obj);
                        iM = C۰۴۷۳k.G(i8, jD2);
                        iA += iM;
                    }
                    break;
                case 55:
                    if (s(i8, i5, obj)) {
                        iC = C(j3, obj);
                        iM = C۰۴۷۳k.u(i8, iC);
                        iA += iM;
                    }
                    break;
                case 56:
                    if (s(i8, i5, obj)) {
                        iM = C۰۴۷۳k.r(i8);
                        iA += iM;
                    }
                    break;
                case 57:
                    if (s(i8, i5, obj)) {
                        iM = C۰۴۷۳k.q(i8);
                        iA += iM;
                    }
                    break;
                case 58:
                    if (s(i8, i5, obj)) {
                        iM = C۰۴۷۳k.l(i8);
                        iA += iM;
                    }
                    break;
                case 59:
                    if (s(i8, i5, obj)) {
                        object = unsafe.getObject(obj, j3);
                        if (object instanceof C۰۴۶۹g) {
                            iB = C۰۴۷۳k.m(i8, (C۰۴۶۹g) object);
                        } else {
                            iB = C۰۴۷۳k.B(i8, (String) object);
                        }
                        iA = iB + iA;
                    }
                    break;
                case 60:
                    if (s(i8, i5, obj)) {
                        iM = Y.o(i8, unsafe.getObject(obj, j3), n(i5));
                        iA += iM;
                    }
                    break;
                case 61:
                    if (s(i8, i5, obj)) {
                        iM = C۰۴۷۳k.m(i8, (C۰۴۶۹g) unsafe.getObject(obj, j3));
                        iA += iM;
                    }
                    break;
                case 62:
                    if (s(i8, i5, obj)) {
                        iC2 = C(j3, obj);
                        iM = C۰۴۷۳k.E(i8, iC2);
                        iA += iM;
                    }
                    break;
                case 63:
                    if (s(i8, i5, obj)) {
                        iC3 = C(j3, obj);
                        iM = C۰۴۷۳k.p(i8, iC3);
                        iA += iM;
                    }
                    break;
                case 64:
                    if (s(i8, i5, obj)) {
                        iM = C۰۴۷۳k.x(i8);
                        iA += iM;
                    }
                    break;
                case 65:
                    if (s(i8, i5, obj)) {
                        iM = C۰۴۷۳k.y(i8);
                        iA += iM;
                    }
                    break;
                case 66:
                    if (s(i8, i5, obj)) {
                        iC4 = C(j3, obj);
                        iM = C۰۴۷۳k.z(i8, iC4);
                        iA += iM;
                    }
                    break;
                case 67:
                    if (s(i8, i5, obj)) {
                        jD3 = D(j3, obj);
                        iM = C۰۴۷۳k.A(i8, jD3);
                        iA += iM;
                    }
                    break;
                case 68:
                    if (s(i8, i5, obj)) {
                        iM = C۰۴۷۳k.t(i8, (AbstractC۰۴۶۳a) unsafe.getObject(obj, j3), n(i5));
                        iA += iM;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0137  */
    /* JADX WARN: Code duplicated, block: B:76:0x0143  */
    /* JADX WARN: Code duplicated, block: B:81:0x0176 A[PHI: r3
  0x0176: PHI (r3v96 int) = 
  (r3v59 int)
  (r3v62 int)
  (r3v65 int)
  (r3v68 int)
  (r3v71 int)
  (r3v74 int)
  (r3v77 int)
  (r3v80 int)
  (r3v83 int)
  (r3v86 int)
  (r3v89 int)
  (r3v92 int)
  (r3v95 int)
  (r3v99 int)
 binds: [B:119:0x0229, B:116:0x021b, B:113:0x020d, B:110:0x01ff, B:107:0x01f2, B:104:0x01e5, B:101:0x01d8, B:98:0x01cb, B:95:0x01be, B:92:0x01b1, B:89:0x01a4, B:86:0x0197, B:83:0x018a, B:80:0x0174] A[DONT_GENERATE, DONT_INLINE]] */
    public final int p(Object obj) {
        long jK;
        long jK2;
        int iJ;
        int iM;
        int iJ2;
        int iJ3;
        int iJ4;
        long jK3;
        int i3;
        Unsafe unsafe = f۷۲۹۰p;
        int i4 = 0;
        int iA = 0;
        while (true) {
            int[] iArr = this.f۷۲۹۱a;
            if (i4 >= iArr.length) {
                this.f۷۳۰۳m.getClass();
                return ((AbstractC۰۴۸۲u) obj).unknownFields.b() + iA;
            }
            int iP = P(i4);
            int iO = O(iP);
            int i5 = iArr[i4];
            long j3 = iP & 1048575;
            if (iO >= EnumC۰۴۷۹q.f۷۳۹۶i.a() && iO <= EnumC۰۴۷۹q.f۷۳۹۷j.a()) {
                int i6 = iArr[i4 + 2];
            }
            switch (iO) {
                case 0:
                    if (q(i4, obj)) {
                        iM = C۰۴۷۳k.o(i5);
                        iA = iM + iA;
                    }
                    break;
                case 1:
                    if (q(i4, obj)) {
                        iM = C۰۴۷۳k.s(i5);
                        iA = iM + iA;
                    }
                    break;
                case 2:
                    if (q(i4, obj)) {
                        jK = q0.k(j3, obj);
                        iM = C۰۴۷۳k.w(i5, jK);
                        iA = iM + iA;
                    }
                    break;
                case 3:
                    if (q(i4, obj)) {
                        jK2 = q0.k(j3, obj);
                        iM = C۰۴۷۳k.G(i5, jK2);
                        iA = iM + iA;
                    }
                    break;
                case 4:
                    if (q(i4, obj)) {
                        iJ = q0.j(j3, obj);
                        iM = C۰۴۷۳k.u(i5, iJ);
                        iA = iM + iA;
                    }
                    break;
                case 5:
                    if (q(i4, obj)) {
                        iM = C۰۴۷۳k.r(i5);
                        iA = iM + iA;
                    }
                    break;
                case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (q(i4, obj)) {
                        iM = C۰۴۷۳k.q(i5);
                        iA = iM + iA;
                    }
                    break;
                case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (q(i4, obj)) {
                        iM = C۰۴۷۳k.l(i5);
                        iA = iM + iA;
                    }
                    break;
                case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                    if (q(i4, obj)) {
                        Object objL = q0.l(j3, obj);
                        iM = objL instanceof C۰۴۶۹g ? C۰۴۷۳k.m(i5, (C۰۴۶۹g) objL) : C۰۴۷۳k.B(i5, (String) objL);
                        iA = iM + iA;
                    }
                    break;
                case 9:
                    if (q(i4, obj)) {
                        iM = Y.o(i5, q0.l(j3, obj), n(i4));
                        iA = iM + iA;
                    }
                    break;
                case 10:
                    if (q(i4, obj)) {
                        iM = C۰۴۷۳k.m(i5, (C۰۴۶۹g) q0.l(j3, obj));
                        iA = iM + iA;
                    }
                    break;
                case 11:
                    if (q(i4, obj)) {
                        iJ2 = q0.j(j3, obj);
                        iM = C۰۴۷۳k.E(i5, iJ2);
                        iA = iM + iA;
                    }
                    break;
                case 12:
                    if (q(i4, obj)) {
                        iJ3 = q0.j(j3, obj);
                        iM = C۰۴۷۳k.p(i5, iJ3);
                        iA = iM + iA;
                    }
                    break;
                case 13:
                    if (q(i4, obj)) {
                        iM = C۰۴۷۳k.x(i5);
                        iA = iM + iA;
                    }
                    break;
                case 14:
                    if (q(i4, obj)) {
                        iM = C۰۴۷۳k.y(i5);
                        iA = iM + iA;
                    }
                    break;
                case 15:
                    if (q(i4, obj)) {
                        iJ4 = q0.j(j3, obj);
                        iM = C۰۴۷۳k.z(i5, iJ4);
                        iA = iM + iA;
                    }
                    break;
                case 16:
                    if (q(i4, obj)) {
                        jK3 = q0.k(j3, obj);
                        iM = C۰۴۷۳k.A(i5, jK3);
                        iA = iM + iA;
                    }
                    break;
                case 17:
                    if (q(i4, obj)) {
                        iM = C۰۴۷۳k.t(i5, (AbstractC۰۴۶۳a) q0.l(j3, obj), n(i4));
                        iA = iM + iA;
                    }
                    break;
                case 18:
                case 23:
                case 32:
                    iM = Y.h(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 19:
                case 24:
                case 31:
                    iM = Y.f(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                    iM = Y.m(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 21:
                    iM = Y.x(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 22:
                    iM = Y.k(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 25:
                    iM = Y.a(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 26:
                    iM = Y.u(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 27:
                    iM = Y.p(i5, t(j3, obj), n(i4));
                    iA = iM + iA;
                    break;
                case 28:
                    iM = Y.c(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 29:
                    iM = Y.v(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 30:
                    iM = Y.d(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 33:
                    iM = Y.q(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 34:
                    iM = Y.s(i5, t(j3, obj));
                    iA = iM + iA;
                    break;
                case 35:
                    i3 = Y.i((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 36:
                    i3 = Y.g((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 37:
                    i3 = Y.n((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 38:
                    i3 = Y.y((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 39:
                    i3 = Y.l((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 40:
                    i3 = Y.i((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 41:
                    i3 = Y.g((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 42:
                    i3 = Y.b((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 43:
                    i3 = Y.w((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 44:
                    i3 = Y.e((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 45:
                    i3 = Y.g((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 46:
                    i3 = Y.i((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 47:
                    i3 = Y.r((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 48:
                    i3 = Y.t((List) unsafe.getObject(obj, j3));
                    if (i3 > 0) {
                        iA = A.k.a(i3, C۰۴۷۳k.D(i5), i3, iA);
                    }
                    break;
                case 49:
                    iM = Y.j(i5, t(j3, obj), n(i4));
                    iA = iM + iA;
                    break;
                case 50:
                    Object objL2 = q0.l(j3, obj);
                    Object objM = m(i4);
                    this.f۷۳۰۴n.getClass();
                    iM = J.a(objL2, i5, objM);
                    iA = iM + iA;
                    break;
                case 51:
                    if (s(i5, i4, obj)) {
                        iM = C۰۴۷۳k.o(i5);
                        iA = iM + iA;
                    }
                    break;
                case 52:
                    if (s(i5, i4, obj)) {
                        iM = C۰۴۷۳k.s(i5);
                        iA = iM + iA;
                    }
                    break;
                case 53:
                    if (s(i5, i4, obj)) {
                        jK = D(j3, obj);
                        iM = C۰۴۷۳k.w(i5, jK);
                        iA = iM + iA;
                    }
                    break;
                case 54:
                    if (s(i5, i4, obj)) {
                        jK2 = D(j3, obj);
                        iM = C۰۴۷۳k.G(i5, jK2);
                        iA = iM + iA;
                    }
                    break;
                case 55:
                    if (s(i5, i4, obj)) {
                        iJ = C(j3, obj);
                        iM = C۰۴۷۳k.u(i5, iJ);
                        iA = iM + iA;
                    }
                    break;
                case 56:
                    if (s(i5, i4, obj)) {
                        iM = C۰۴۷۳k.r(i5);
                        iA = iM + iA;
                    }
                    break;
                case 57:
                    if (s(i5, i4, obj)) {
                        iM = C۰۴۷۳k.q(i5);
                        iA = iM + iA;
                    }
                    break;
                case 58:
                    if (s(i5, i4, obj)) {
                        iM = C۰۴۷۳k.l(i5);
                        iA = iM + iA;
                    }
                    break;
                case 59:
                    if (s(i5, i4, obj)) {
                        Object objL3 = q0.l(j3, obj);
                        iM = objL3 instanceof C۰۴۶۹g ? C۰۴۷۳k.m(i5, (C۰۴۶۹g) objL3) : C۰۴۷۳k.B(i5, (String) objL3);
                        iA = iM + iA;
                    }
                    break;
                case 60:
                    if (s(i5, i4, obj)) {
                        iM = Y.o(i5, q0.l(j3, obj), n(i4));
                        iA = iM + iA;
                    }
                    break;
                case 61:
                    if (s(i5, i4, obj)) {
                        iM = C۰۴۷۳k.m(i5, (C۰۴۶۹g) q0.l(j3, obj));
                        iA = iM + iA;
                    }
                    break;
                case 62:
                    if (s(i5, i4, obj)) {
                        iJ2 = C(j3, obj);
                        iM = C۰۴۷۳k.E(i5, iJ2);
                        iA = iM + iA;
                    }
                    break;
                case 63:
                    if (s(i5, i4, obj)) {
                        iJ3 = C(j3, obj);
                        iM = C۰۴۷۳k.p(i5, iJ3);
                        iA = iM + iA;
                    }
                    break;
                case 64:
                    if (s(i5, i4, obj)) {
                        iM = C۰۴۷۳k.x(i5);
                        iA = iM + iA;
                    }
                    break;
                case 65:
                    if (s(i5, i4, obj)) {
                        iM = C۰۴۷۳k.y(i5);
                        iA = iM + iA;
                    }
                    break;
                case 66:
                    if (s(i5, i4, obj)) {
                        iJ4 = C(j3, obj);
                        iM = C۰۴۷۳k.z(i5, iJ4);
                        iA = iM + iA;
                    }
                    break;
                case 67:
                    if (s(i5, i4, obj)) {
                        jK3 = D(j3, obj);
                        iM = C۰۴۷۳k.A(i5, jK3);
                        iA = iM + iA;
                    }
                    break;
                case 68:
                    if (s(i5, i4, obj)) {
                        iM = C۰۴۷۳k.t(i5, (AbstractC۰۴۶۳a) q0.l(j3, obj), n(i4));
                        iA = iM + iA;
                    }
                    break;
            }
            i4 += 3;
        }
    }

    public final boolean q(int i3, Object obj) {
        int i4 = this.f۷۲۹۱a[i3 + 2];
        long j3 = i4 & 1048575;
        if (j3 != 1048575) {
            return ((1 << (i4 >>> 20)) & q0.f۷۴۰۳c.g(j3, obj)) != 0;
        }
        int iP = P(i3);
        long j4 = iP & 1048575;
        switch (O(iP)) {
            case 0:
                return Double.doubleToRawLongBits(q0.f۷۴۰۳c.e(j4, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(q0.f۷۴۰۳c.f(j4, obj)) != 0;
            case 2:
                return q0.f۷۴۰۳c.h(j4, obj) != 0;
            case 3:
                return q0.f۷۴۰۳c.h(j4, obj) != 0;
            case 4:
                return q0.f۷۴۰۳c.g(j4, obj) != 0;
            case 5:
                return q0.f۷۴۰۳c.h(j4, obj) != 0;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                return q0.f۷۴۰۳c.g(j4, obj) != 0;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                return q0.f۷۴۰۳c.c(j4, obj);
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                Object objI = q0.f۷۴۰۳c.i(j4, obj);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof C۰۴۶۹g) {
                    return !C۰۴۶۹g.f۷۳۵۱j.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return q0.f۷۴۰۳c.i(j4, obj) != null;
            case 10:
                return !C۰۴۶۹g.f۷۳۵۱j.equals(q0.f۷۴۰۳c.i(j4, obj));
            case 11:
                return q0.f۷۴۰۳c.g(j4, obj) != 0;
            case 12:
                return q0.f۷۴۰۳c.g(j4, obj) != 0;
            case 13:
                return q0.f۷۴۰۳c.g(j4, obj) != 0;
            case 14:
                return q0.f۷۴۰۳c.h(j4, obj) != 0;
            case 15:
                return q0.f۷۴۰۳c.g(j4, obj) != 0;
            case 16:
                return q0.f۷۴۰۳c.h(j4, obj) != 0;
            case 17:
                return q0.f۷۴۰۳c.i(j4, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean s(int i3, int i4, Object obj) {
        return q0.f۷۴۰۳c.g((long) (this.f۷۲۹۱a[i4 + 2] & 1048575), obj) == i3;
    }

    public final void u(Object obj, int i3, Object obj2, C۰۴۷۵m r13, C۰۰۱۸o r14) throws C۰۴۸۵x {
        long jP = P(i3) & 1048575;
        Object objI = q0.f۷۴۰۳c.i(jP, obj);
        J j3 = this.f۷۳۰۴n;
        j3.getClass();
        if (objI == null) {
            objI = I.f۷۲۸۴i.b();
            q0.s(jP, obj, objI);
        } else if (!((I) objI).f۷۲۸۵h) {
            I iB = I.f۷۲۸۴i.b();
            J.b(iB, objI);
            q0.s(jP, obj, iB);
            objI = iB;
        }
        j3.getClass();
        I i4 = (I) objI;
        H2.e eVar = ((H) obj2).f۷۲۸۱a;
        r14.A(2);
        p۰۰۲a2.e eVar2 = (p۰۰۲a2.e) r14.f۳۳۰e;
        int iH = eVar2.h(eVar2.y());
        Object objM = eVar.f۳۳۳۴i;
        Object obj3 = eVar.f۳۳۳۷l;
        Object objM2 = obj3;
        while (true) {
            try {
                int iC = r14.c();
                if (iC == Integer.MAX_VALUE || eVar2.f()) {
                    break;
                }
                if (iC == 1) {
                    objM = r14.m((y0) eVar.f۳۳۳۵j, null, null);
                } else if (iC != 2) {
                    try {
                        if (!r14.B()) {
                            throw new C۰۴۸۶y("Unable to parse map entry.");
                        }
                    } catch (C۰۴۸۵x unused) {
                        if (!r14.B()) {
                            throw new C۰۴۸۶y("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM2 = r14.m((y0) eVar.f۳۳۳۶k, obj3.getClass(), r13);
                }
            } catch (Throwable th) {
                eVar2.g(iH);
                throw th;
            }
        }
        i4.put(objM, objM2);
        eVar2.g(iH);
    }

    public final void v(Object obj, int i3, Object obj2) {
        if (q(i3, obj2)) {
            long jP = P(i3) & 1048575;
            Unsafe unsafe = f۷۲۹۰p;
            Object object = unsafe.getObject(obj2, jP);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f۷۲۹۱a[i3] + " is present but null: " + obj2);
            }
            X xN = n(i3);
            if (!q(i3, obj)) {
                if (r(object)) {
                    AbstractC۰۴۸۲u r4 = xN.g();
                    xN.c(r4, object);
                    unsafe.putObject(obj, jP, r4);
                } else {
                    unsafe.putObject(obj, jP, object);
                }
                K(i3, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jP);
            if (!r(object2)) {
                AbstractC۰۴۸۲u r5 = xN.g();
                xN.c(r5, object2);
                unsafe.putObject(obj, jP, r5);
                object2 = r5;
            }
            xN.c(object2, object);
        }
    }

    public final void w(Object obj, int i3, Object obj2) {
        int[] iArr = this.f۷۲۹۱a;
        int i4 = iArr[i3];
        if (s(i4, i3, obj2)) {
            long jP = P(i3) & 1048575;
            Unsafe unsafe = f۷۲۹۰p;
            Object object = unsafe.getObject(obj2, jP);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i3] + " is present but null: " + obj2);
            }
            X xN = n(i3);
            if (!s(i4, i3, obj)) {
                if (r(object)) {
                    AbstractC۰۴۸۲u r3 = xN.g();
                    xN.c(r3, object);
                    unsafe.putObject(obj, jP, r3);
                } else {
                    unsafe.putObject(obj, jP, object);
                }
                L(i4, i3, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jP);
            if (!r(object2)) {
                AbstractC۰۴۸۲u r4 = xN.g();
                xN.c(r4, object2);
                unsafe.putObject(obj, jP, r4);
                object2 = r4;
            }
            xN.c(object2, object);
        }
    }

    public final Object x(int i3, Object obj) {
        X xN = n(i3);
        long jP = P(i3) & 1048575;
        if (!q(i3, obj)) {
            return xN.g();
        }
        Object object = f۷۲۹۰p.getObject(obj, jP);
        if (r(object)) {
            return object;
        }
        AbstractC۰۴۸۲u r5 = xN.g();
        if (object != null) {
            xN.c(r5, object);
        }
        return r5;
    }

    public final Object y(int i3, int i4, Object obj) {
        X xN = n(i4);
        if (!s(i3, i4, obj)) {
            return xN.g();
        }
        Object object = f۷۲۹۰p.getObject(obj, P(i4) & 1048575);
        if (r(object)) {
            return object;
        }
        AbstractC۰۴۸۲u r5 = xN.g();
        if (object != null) {
            xN.c(r5, object);
        }
        return r5;
    }
}
