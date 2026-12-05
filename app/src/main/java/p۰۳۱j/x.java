package p۰۳۱j;

import Z1.m;
import java.util.NoSuchElementException;
import p۰۳۵k.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f۸۶۴۲a = E.f۸۵۵۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f۸۶۴۳b = a.f۸۶۹۸c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f۸۶۴۴c = k.f۸۵۸۵a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۶۴۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۶۴۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۸۶۴۷f;

    public x(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        d(E.d(i3));
    }

    public final int a(int i3) {
        int i4 = this.f۸۶۴۵d;
        int i5 = i3 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f۸۶۴۲a;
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

    public final int b(Object obj) {
        int i3 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f۸۶۴۵d;
        int i7 = i4 >>> 7;
        while (true) {
            int i8 = i7 & i6;
            long[] jArr = this.f۸۶۴۲a;
            int i9 = i8 >> 3;
            int i10 = (i8 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i8) & i6;
                if (j.a(this.f۸۶۴۳b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i3 += 8;
            i7 = i8 + i3;
        }
    }

    public final long c(Object obj) {
        int iB = b(obj);
        if (iB >= 0) {
            return this.f۸۶۴۴c[iB];
        }
        throw new NoSuchElementException("There is no key " + obj + " in the map");
    }

    public final void d(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, E.c(i3)) : 0;
        this.f۸۶۴۵d = iMax;
        if (iMax == 0) {
            jArr = E.f۸۵۵۲a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        this.f۸۶۴۲a = jArr;
        int i4 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j3)) | j3;
        this.f۸۶۴۷f = E.a(this.f۸۶۴۵d) - this.f۸۶۴۶e;
        this.f۸۶۴۳b = new Object[iMax];
        this.f۸۶۴۴c = new long[iMax];
    }

    public final void e(int i3) {
        int i4;
        long[] jArr = this.f۸۶۴۲a;
        Object[] objArr = this.f۸۶۴۳b;
        long[] jArr2 = this.f۸۶۴۴c;
        int i5 = this.f۸۶۴۵d;
        d(i3);
        Object[] objArr2 = this.f۸۶۴۳b;
        long[] jArr3 = this.f۸۶۴۴c;
        int i6 = 0;
        while (i6 < i5) {
            if (((jArr[i6 >> 3] >> ((i6 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i6];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int iA = a(i7 >>> 7);
                long j3 = i7 & 127;
                long[] jArr4 = this.f۸۶۴۲a;
                int i8 = iA >> 3;
                int i9 = (iA & 7) << 3;
                i4 = i6;
                jArr4[i8] = (jArr4[i8] & (~(255 << i9))) | (j3 << i9);
                int i10 = this.f۸۶۴۵d;
                int i11 = ((iA - 7) & i10) + (i10 & 7);
                int i12 = i11 >> 3;
                int i13 = (i11 & 7) << 3;
                jArr4[i12] = (jArr4[i12] & (~(255 << i13))) | (j3 << i13);
                objArr2[iA] = obj;
                jArr3[iA] = jArr2[i4];
            } else {
                i4 = i6;
            }
            i6 = i4 + 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[LOOP:0: B:14:0x0023->B:26:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (xVar.f۸۶۴۶e != this.f۸۶۴۶e) {
            return false;
        }
        Object[] objArr = this.f۸۶۴۳b;
        long[] jArr = this.f۸۶۴۴c;
        long[] jArr2 = this.f۸۶۴۲a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr2[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            int i6 = (i3 << 3) + i5;
                            if (jArr[i6] != xVar.c(objArr[i6])) {
                                return false;
                            }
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

    public final void f(long j3, Object obj) {
        int i3;
        int iHashCode = obj.hashCode() * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.f۸۶۴۵d;
        int i8 = i5 & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۴۲a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = i6;
            int i12 = i9;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                int iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j7) >> 3)) & i7;
                if (j.a(this.f۸۶۴۳b[iNumberOfTrailingZeros], obj)) {
                    i3 = iNumberOfTrailingZeros;
                    break loop0;
                }
            }
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int iA = a(i5);
                if (this.f۸۶۴۷f == 0 && ((this.f۸۶۴۲a[iA >> 3] >> ((iA & 7) << 3)) & 255) != 254) {
                    int i13 = this.f۸۶۴۵d;
                    if (i13 > 8) {
                        Long.compare((((long) this.f۸۶۴۶e) * 32) ^ Long.MIN_VALUE, (((long) i13) * 25) ^ Long.MIN_VALUE);
                    }
                    e(E.b(this.f۸۶۴۵d));
                    iA = a(i5);
                }
                this.f۸۶۴۶e++;
                int i14 = this.f۸۶۴۷f;
                long[] jArr2 = this.f۸۶۴۲a;
                int i15 = iA >> 3;
                long j8 = jArr2[i15];
                int i16 = (iA & 7) << 3;
                this.f۸۶۴۷f = i14 - (((j8 >> i16) & 255) != 128 ? 0 : 1);
                jArr2[i15] = (j8 & (~(255 << i16))) | (j5 << i16);
                int i17 = this.f۸۶۴۵d;
                int i18 = ((iA - 7) & i17) + (i17 & 7);
                int i19 = i18 >> 3;
                int i20 = (i18 & 7) << 3;
                jArr2[i19] = ((~(255 << i20)) & jArr2[i19]) | (j5 << i20);
                i3 = ~iA;
                break;
            }
            i9 = i12 + 8;
            i8 = (i8 + i9) & i7;
        }
        if (i3 < 0) {
            i3 = ~i3;
        }
        this.f۸۶۴۳b[i3] = obj;
        this.f۸۶۴۴c[i3] = j3;
    }

    public final int hashCode() {
        Object[] objArr = this.f۸۶۴۳b;
        long[] jArr = this.f۸۶۴۴c;
        long[] jArr2 = this.f۸۶۴۲a;
        int length = jArr2.length - 2;
        int i3 = 0;
        if (length >= 0) {
            int i4 = 0;
            int iHashCode = 0;
            while (true) {
                long j3 = jArr2[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j3) < 128) {
                            int i7 = (i4 << 3) + i6;
                            Object obj = objArr[i7];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(jArr[i7]);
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

    public final String toString() {
        int i3;
        int i4;
        if (this.f۸۶۴۶e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f۸۶۴۳b;
        long[] jArr = this.f۸۶۴۴c;
        long[] jArr2 = this.f۸۶۴۲a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                long j3 = jArr2[i5];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((255 & j3) < 128) {
                            int i9 = (i5 << 3) + i8;
                            Object obj = objArr[i9];
                            i4 = i5;
                            long j4 = jArr[i9];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(j4);
                            i6++;
                            if (i6 < this.f۸۶۴۶e) {
                                sb.append(", ");
                            }
                        } else {
                            i4 = i5;
                        }
                        j3 >>= 8;
                        i8++;
                        i5 = i4;
                    }
                    int i10 = i5;
                    if (i7 != 8) {
                        break;
                    }
                    i3 = i10;
                } else {
                    i3 = i5;
                }
                if (i3 == length) {
                    break;
                }
                i5 = i3 + 1;
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.e(string, "s.append('}').toString()");
        return string;
    }
}
