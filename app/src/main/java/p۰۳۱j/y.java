package p۰۳۱j;

import Z1.m;
import p۰۳۵k.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f۸۶۴۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f۸۶۴۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f۸۶۵۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۶۵۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۶۵۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۸۶۵۳f;

    public /* synthetic */ y() {
        this(6);
    }

    public final void a() {
        this.f۸۶۵۲e = 0;
        long[] jArr = this.f۸۶۴۸a;
        if (jArr != E.f۸۵۵۲a) {
            m.g0(jArr);
            long[] jArr2 = this.f۸۶۴۸a;
            int i3 = this.f۸۶۵۱d;
            int i4 = i3 >> 3;
            long j3 = 255 << ((i3 & 7) << 3);
            jArr2[i4] = (jArr2[i4] & (~j3)) | j3;
        }
        m.f0(this.f۸۶۵۰c, 0, this.f۸۶۵۱d);
        m.f0(this.f۸۶۴۹b, 0, this.f۸۶۵۱d);
        this.f۸۶۵۳f = E.a(this.f۸۶۵۱d) - this.f۸۶۵۲e;
    }

    public final boolean b(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f۸۶۵۱d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۴۸a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j3 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j4 = (((long) i4) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i6) & i5;
                if (j.a(this.f۸۶۴۹b[iNumberOfTrailingZeros], obj)) {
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

    public final int c(int i3) {
        int i4 = this.f۸۶۵۱d;
        int i5 = i3 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f۸۶۴۸a;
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

    public final int d(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.f۸۶۵۱d;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f۸۶۴۸a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = i5;
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                if (j.a(this.f۸۶۴۹b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iC = c(i4);
                if (this.f۸۶۵۳f == 0 && ((this.f۸۶۴۸a[iC >> 3] >> ((iC & 7) << 3)) & 255) != 254) {
                    int i12 = this.f۸۶۵۱d;
                    if (i12 > 8) {
                        Long.compare((((long) this.f۸۶۵۲e) * 32) ^ Long.MIN_VALUE, (((long) i12) * 25) ^ Long.MIN_VALUE);
                    }
                    i(E.b(this.f۸۶۵۱d));
                    iC = c(i4);
                }
                this.f۸۶۵۲e++;
                int i13 = this.f۸۶۵۳f;
                long[] jArr2 = this.f۸۶۴۸a;
                int i14 = iC >> 3;
                long j7 = jArr2[i14];
                int i15 = (iC & 7) << 3;
                this.f۸۶۵۳f = i13 - (((j7 >> i15) & 255) == 128 ? 1 : 0);
                jArr2[i14] = (j7 & (~(255 << i15))) | (j4 << i15);
                int i16 = this.f۸۶۵۱d;
                int i17 = ((iC - 7) & i16) + (i16 & 7);
                int i18 = i17 >> 3;
                int i19 = (i17 & 7) << 3;
                jArr2[i18] = ((~(255 << i19)) & jArr2[i18]) | (j4 << i19);
                return ~iC;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
        }
    }

    public final Object e(Object obj) {
        int iNumberOfTrailingZeros;
        int i3 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f۸۶۵۱d;
        int i7 = i4 >>> 7;
        loop0: while (true) {
            int i8 = i7 & i6;
            long[] jArr = this.f۸۶۴۸a;
            int i9 = i8 >> 3;
            int i10 = (i8 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i8) & i6;
                if (j.a(this.f۸۶۴۹b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i3 += 8;
            i7 = i8 + i3;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f۸۶۵۰c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (yVar.f۸۶۵۲e != this.f۸۶۵۲e) {
            return false;
        }
        Object[] objArr = this.f۸۶۴۹b;
        Object[] objArr2 = this.f۸۶۵۰c;
        long[] jArr = this.f۸۶۴۸a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj2 = objArr[i6];
                            Object obj3 = objArr2[i6];
                            if (obj3 == null) {
                                if (yVar.e(obj2) != null || !yVar.b(obj2)) {
                                    return false;
                                }
                            } else if (!obj3.equals(yVar.e(obj2))) {
                                return false;
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return true;
    }

    public final void f(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, E.c(i3)) : 0;
        this.f۸۶۵۱d = iMax;
        if (iMax == 0) {
            jArr = E.f۸۵۵۲a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        this.f۸۶۴۸a = jArr;
        int i4 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j3)) | j3;
        this.f۸۶۵۳f = E.a(this.f۸۶۵۱d) - this.f۸۶۵۲e;
        this.f۸۶۴۹b = new Object[iMax];
        this.f۸۶۵۰c = new Object[iMax];
    }

    public final Object g(Object obj) {
        int iNumberOfTrailingZeros;
        int i3 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f۸۶۵۱d;
        int i7 = i4 >>> 7;
        loop0: while (true) {
            int i8 = i7 & i6;
            long[] jArr = this.f۸۶۴۸a;
            int i9 = i8 >> 3;
            int i10 = (i8 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i8) & i6;
                if (j.a(this.f۸۶۴۹b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i3 += 8;
            i7 = i8 + i3;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return h(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final Object h(int i3) {
        this.f۸۶۵۲e--;
        long[] jArr = this.f۸۶۴۸a;
        int i4 = i3 >> 3;
        int i5 = (i3 & 7) << 3;
        jArr[i4] = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        int i6 = this.f۸۶۵۱d;
        int i7 = ((i3 - 7) & i6) + (i6 & 7);
        int i8 = i7 >> 3;
        int i9 = (i7 & 7) << 3;
        jArr[i8] = (jArr[i8] & (~(255 << i9))) | (254 << i9);
        this.f۸۶۴۹b[i3] = null;
        Object[] objArr = this.f۸۶۵۰c;
        Object obj = objArr[i3];
        objArr[i3] = null;
        return obj;
    }

    public final int hashCode() {
        Object[] objArr = this.f۸۶۴۹b;
        Object[] objArr2 = this.f۸۶۵۰c;
        long[] jArr = this.f۸۶۴۸a;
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
                            int i7 = (i4 << 3) + i6;
                            Object obj = objArr[i7];
                            Object obj2 = objArr2[i7];
                            iHashCode += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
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

    public final void i(int i3) {
        int i4;
        long[] jArr = this.f۸۶۴۸a;
        Object[] objArr = this.f۸۶۴۹b;
        Object[] objArr2 = this.f۸۶۵۰c;
        int i5 = this.f۸۶۵۱d;
        f(i3);
        Object[] objArr3 = this.f۸۶۴۹b;
        Object[] objArr4 = this.f۸۶۵۰c;
        int i6 = 0;
        while (i6 < i5) {
            if (((jArr[i6 >> 3] >> ((i6 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i6];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int iC = c(i7 >>> 7);
                long j3 = i7 & 127;
                long[] jArr2 = this.f۸۶۴۸a;
                int i8 = iC >> 3;
                int i9 = (iC & 7) << 3;
                i4 = i6;
                jArr2[i8] = (jArr2[i8] & (~(255 << i9))) | (j3 << i9);
                int i10 = this.f۸۶۵۱d;
                int i11 = ((iC - 7) & i10) + (i10 & 7);
                int i12 = i11 >> 3;
                int i13 = (i11 & 7) << 3;
                jArr2[i12] = (jArr2[i12] & (~(255 << i13))) | (j3 << i13);
                objArr3[iC] = obj;
                objArr4[iC] = objArr2[i4];
            } else {
                i4 = i6;
            }
            i6 = i4 + 1;
        }
    }

    public final void j(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0) {
            iD = ~iD;
        }
        this.f۸۶۴۹b[iD] = obj;
        this.f۸۶۵۰c[iD] = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[DONT_INVERT, PHI: r8
  0x0070: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:25:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[LOOP:0: B:9:0x001e->B:27:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[EDGE_INSN: B:31:0x0075->B:28:0x0075 BREAK  A[LOOP:0: B:9:0x001e->B:27:0x0072], SYNTHETIC] */
    public final String toString() {
        if (this.f۸۶۵۲e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f۸۶۴۹b;
        Object[] objArr2 = this.f۸۶۵۰c;
        long[] jArr = this.f۸۶۴۸a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j3) < 128) {
                            int i7 = (i3 << 3) + i6;
                            Object obj = objArr[i7];
                            Object obj2 = objArr2[i7];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i4++;
                            if (i4 < this.f۸۶۵۲e) {
                                sb.append(", ");
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.e(string, "s.append('}').toString()");
        return string;
    }

    public y(int i3) {
        this.f۸۶۴۸a = E.f۸۵۵۲a;
        Object[] objArr = a.f۸۶۹۸c;
        this.f۸۶۴۹b = objArr;
        this.f۸۶۵۰c = objArr;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        f(E.d(i3));
    }
}
