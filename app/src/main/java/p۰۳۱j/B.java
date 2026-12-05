package p۰۳۱j;

import Z1.m;
import p۰۳۵k.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f۸۵۴۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f۸۵۴۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۸۵۴۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۵۴۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۵۴۹e;

    public /* synthetic */ B() {
        this(6);
    }

    public final boolean a(Object obj) {
        int i3 = this.f۸۵۴۸d;
        this.f۸۵۴۶b[d(obj)] = obj;
        return this.f۸۵۴۸d != i3;
    }

    public final void b() {
        this.f۸۵۴۸d = 0;
        long[] jArr = this.f۸۵۴۵a;
        if (jArr != E.f۸۵۵۲a) {
            m.g0(jArr);
            long[] jArr2 = this.f۸۵۴۵a;
            int i3 = this.f۸۵۴۷c;
            int i4 = i3 >> 3;
            long j3 = 255 << ((i3 & 7) << 3);
            jArr2[i4] = (jArr2[i4] & (~j3)) | j3;
        }
        m.f0(this.f۸۵۴۶b, 0, this.f۸۵۴۷c);
        this.f۸۵۴۹e = E.a(this.f۸۵۴۷c) - this.f۸۵۴۸d;
    }

    public final boolean c(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f۸۵۴۷c;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۵۴۵a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j3 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j4 = (((long) i4) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i6) & i5;
                if (j.a(this.f۸۵۴۶b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int d(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.f۸۵۴۷c;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f۸۵۴۵a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = i5;
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                if (j.a(this.f۸۵۴۶b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iE = e(i4);
                if (this.f۸۵۴۹e == 0 && ((this.f۸۵۴۵a[iE >> 3] >> ((iE & 7) << 3)) & 255) != 254) {
                    int i12 = this.f۸۵۴۷c;
                    if (i12 > 8) {
                        Long.compare((((long) this.f۸۵۴۸d) * 32) ^ Long.MIN_VALUE, (((long) i12) * 25) ^ Long.MIN_VALUE);
                    }
                    l(E.b(this.f۸۵۴۷c));
                    iE = e(i4);
                }
                this.f۸۵۴۸d++;
                int i13 = this.f۸۵۴۹e;
                long[] jArr2 = this.f۸۵۴۵a;
                int i14 = iE >> 3;
                long j7 = jArr2[i14];
                int i15 = (iE & 7) << 3;
                this.f۸۵۴۹e = i13 - (((j7 >> i15) & 255) == 128 ? 1 : 0);
                jArr2[i14] = (j7 & (~(255 << i15))) | (j4 << i15);
                int i16 = this.f۸۵۴۷c;
                int i17 = ((iE - 7) & i16) + (i16 & 7);
                int i18 = i17 >> 3;
                int i19 = (i17 & 7) << 3;
                jArr2[i18] = ((~(255 << i19)) & jArr2[i18]) | (j4 << i19);
                return iE;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
        }
    }

    public final int e(int i3) {
        int i4 = this.f۸۵۴۷c;
        int i5 = i3 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f۸۵۴۵a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j4 = j3 & ((~j3) << 7) & (-9187201950435737472L);
            if (j4 != 0) {
                return (i5 + (Long.numberOfTrailingZeros(j4) >> 3)) & i4;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b3 = (B) obj;
        if (b3.f۸۵۴۸d != this.f۸۵۴۸d) {
            return false;
        }
        Object[] objArr = this.f۸۵۴۶b;
        long[] jArr = this.f۸۵۴۵a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128 && !b3.c(objArr[(i3 << 3) + i5])) {
                            return false;
                        }
                        j3 >>= 8;
                    }
                    if (i4 == 8) {
                        if (i3 != length) {
                            i3++;
                        }
                    }
                } else if (i3 != length) {
                    i3++;
                }
            }
        }
        return true;
    }

    public final void f(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, E.c(i3)) : 0;
        this.f۸۵۴۷c = iMax;
        if (iMax == 0) {
            jArr = E.f۸۵۵۲a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        this.f۸۵۴۵a = jArr;
        int i4 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j3)) | j3;
        this.f۸۵۴۹e = E.a(this.f۸۵۴۷c) - this.f۸۵۴۸d;
        this.f۸۵۴۶b = new Object[iMax];
    }

    public final boolean g() {
        return this.f۸۵۴۸d == 0;
    }

    public final boolean h() {
        return this.f۸۵۴۸d != 0;
    }

    public final int hashCode() {
        Object[] objArr = this.f۸۵۴۶b;
        long[] jArr = this.f۸۵۴۵a;
        int length = jArr.length - 2;
        int i3 = 0;
        if (length >= 0) {
            int i4 = 0;
            int iHashCode = 0;
            while (true) {
                long j3 = jArr[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j3) < 128) {
                            Object obj = objArr[(i4 << 3) + i6];
                            iHashCode += obj != null ? obj.hashCode() : 0;
                        }
                        j3 >>= 8;
                    }
                    if (i5 != 8) {
                        return iHashCode;
                    }
                }
                if (i4 != length) {
                    i4++;
                } else {
                    i3 = iHashCode;
                }
            }
        }
        return i3;
    }

    public final void i(B b3) {
        j.f(b3, "elements");
        Object[] objArr = b3.f۸۵۴۶b;
        long[] jArr = b3.f۸۵۴۵a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        Object obj = objArr[(i3 << 3) + i5];
                        this.f۸۵۴۶b[d(obj)] = obj;
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final boolean j(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f۸۵۴۷c;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۵۴۵a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j3 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j4 = (((long) i4) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i6) & i5;
                if (j.a(this.f۸۵۴۶b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        boolean z3 = iNumberOfTrailingZeros >= 0;
        if (z3) {
            k(iNumberOfTrailingZeros);
        }
        return z3;
    }

    public final void k(int i3) {
        this.f۸۵۴۸d--;
        long[] jArr = this.f۸۵۴۵a;
        int i4 = i3 >> 3;
        int i5 = (i3 & 7) << 3;
        jArr[i4] = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        int i6 = this.f۸۵۴۷c;
        int i7 = ((i3 - 7) & i6) + (i6 & 7);
        int i8 = i7 >> 3;
        int i9 = (i7 & 7) << 3;
        jArr[i8] = (jArr[i8] & (~(255 << i9))) | (254 << i9);
        this.f۸۵۴۶b[i3] = null;
    }

    public final void l(int i3) {
        long[] jArr = this.f۸۵۴۵a;
        Object[] objArr = this.f۸۵۴۶b;
        int i4 = this.f۸۵۴۷c;
        f(i3);
        Object[] objArr2 = this.f۸۵۴۶b;
        for (int i5 = 0; i5 < i4; i5++) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i5];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i6 = iHashCode ^ (iHashCode << 16);
                int iE = e(i6 >>> 7);
                long j3 = i6 & 127;
                long[] jArr2 = this.f۸۵۴۵a;
                int i7 = iE >> 3;
                int i8 = (iE & 7) << 3;
                jArr2[i7] = (jArr2[i7] & (~(255 << i8))) | (j3 << i8);
                int i9 = this.f۸۵۴۷c;
                int i10 = ((iE - 7) & i9) + (i9 & 7);
                int i11 = i10 >> 3;
                int i12 = (i10 & 7) << 3;
                jArr2[i11] = ((~(255 << i12)) & jArr2[i11]) | (j3 << i12);
                objArr2[iE] = obj;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066 A[DONT_INVERT, PHI: r7
  0x0066: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:22:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[LOOP:0: B:5:0x0018->B:24:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x006b A[SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f۸۵۴۶b;
        long[] jArr = this.f۸۵۴۵a;
        int length = jArr.length - 2;
        if (length < 0) {
            str = "]";
            break;
        }
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j3) < 128) {
                        Object obj = objArr[(i3 << 3) + i6];
                        if (i4 == -1) {
                            str = "...";
                            break loop0;
                        }
                        if (i4 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
                        i4++;
                    }
                    j3 >>= 8;
                }
                if (i5 == 8) {
                    if (i3 == length) {
                        i3++;
                    }
                }
                str = "]";
                break;
            }
            if (i3 == length) {
                str = "]";
                break;
            }
            i3++;
        }
        sb.append((CharSequence) str);
        String string = sb.toString();
        j.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public B(int i3) {
        this.f۸۵۴۵a = E.f۸۵۵۲a;
        this.f۸۵۴۶b = a.f۸۶۹۸c;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        f(E.d(i3));
    }
}
