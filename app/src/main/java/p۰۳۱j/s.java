package p۰۳۱j;

import Z1.m;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f۸۶۱۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f۸۶۱۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f۸۶۱۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۶۲۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۶۲۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۸۶۲۲f;

    public final boolean a(long j3) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j3) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f۸۶۲۰d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۱۷a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j4 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j5 = (((long) i4) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i6) & i5;
                if (this.f۸۶۱۸b[iNumberOfTrailingZeros] == j3) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int b(int i3) {
        int i4 = this.f۸۶۲۰d;
        int i5 = i3 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f۸۶۱۷a;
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

    public final Object c(long j3) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j3) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f۸۶۲۰d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۱۷a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j4 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j5 = (((long) i4) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i6) & i5;
                if (this.f۸۶۱۸b[iNumberOfTrailingZeros] == j3) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f۸۶۱۹c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void d(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, E.c(i3)) : 0;
        this.f۸۶۲۰d = iMax;
        if (iMax == 0) {
            jArr = E.f۸۵۵۲a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        this.f۸۶۱۷a = jArr;
        int i4 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j3)) | j3;
        this.f۸۶۲۲f = E.a(this.f۸۶۲۰d) - this.f۸۶۲۱e;
        this.f۸۶۱۸b = new long[iMax];
        this.f۸۶۱۹c = new Object[iMax];
    }

    public final void e(int i3) {
        long[] jArr = this.f۸۶۱۷a;
        long[] jArr2 = this.f۸۶۱۸b;
        Object[] objArr = this.f۸۶۱۹c;
        int i4 = this.f۸۶۲۰d;
        d(i3);
        long[] jArr3 = this.f۸۶۱۸b;
        Object[] objArr2 = this.f۸۶۱۹c;
        int i5 = 0;
        while (i5 < i4) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                long j3 = jArr2[i5];
                int iHashCode = Long.hashCode(j3) * (-862048943);
                int i6 = iHashCode ^ (iHashCode << 16);
                int iB = b(i6 >>> 7);
                long j4 = i6 & 127;
                long[] jArr4 = this.f۸۶۱۷a;
                int i7 = iB >> 3;
                int i8 = (iB & 7) << 3;
                jArr4[i7] = (jArr4[i7] & (~(255 << i8))) | (j4 << i8);
                int i9 = this.f۸۶۲۰d;
                int i10 = ((iB - 7) & i9) + (i9 & 7);
                int i11 = i10 >> 3;
                int i12 = (i10 & 7) << 3;
                jArr4[i11] = (jArr4[i11] & (~(255 << i12))) | (j4 << i12);
                jArr3[iB] = j3;
                objArr2[iB] = objArr[i5];
            }
            i5++;
            jArr = jArr;
            jArr2 = jArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0076 A[LOOP:0: B:14:0x0023->B:35:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0079 A[EDGE_INSN: B:38:0x0079->B:36:0x0079 BREAK  A[LOOP:0: B:14:0x0023->B:35:0x0076], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (sVar.f۸۶۲۱e != this.f۸۶۲۱e) {
            return false;
        }
        long[] jArr = this.f۸۶۱۸b;
        Object[] objArr = this.f۸۶۱۹c;
        long[] jArr2 = this.f۸۶۱۷a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr2[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j3) < 128) {
                            int i7 = (i3 << 3) + i6;
                            long j4 = jArr[i7];
                            Object obj2 = objArr[i7];
                            if (obj2 == null) {
                                if (sVar.c(j4) != null || !sVar.a(j4)) {
                                    return false;
                                }
                            } else if (!obj2.equals(sVar.c(j4))) {
                                return false;
                            }
                            i4 = 8;
                        }
                        j3 >>= i4;
                    }
                    if (i5 != i4) {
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

    public final void f(long j3, w wVar) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j3) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.f۸۶۲۰d;
        int i7 = i4 & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۱۷a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j5 = i5;
            int i11 = i8;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j7) >> 3) + i7) & i6;
                if (this.f۸۶۱۸b[iNumberOfTrailingZeros] == j3) {
                    break loop0;
                }
            }
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int iB = b(i4);
                if (this.f۸۶۲۲f == 0 && ((this.f۸۶۱۷a[iB >> 3] >> ((iB & 7) << 3)) & 255) != 254) {
                    int i12 = this.f۸۶۲۰d;
                    if (i12 > 8) {
                        Long.compare((((long) this.f۸۶۲۱e) * 32) ^ Long.MIN_VALUE, (((long) i12) * 25) ^ Long.MIN_VALUE);
                    }
                    e(E.b(this.f۸۶۲۰d));
                    iB = b(i4);
                }
                iNumberOfTrailingZeros = iB;
                this.f۸۶۲۱e++;
                int i13 = this.f۸۶۲۲f;
                long[] jArr2 = this.f۸۶۱۷a;
                int i14 = iNumberOfTrailingZeros >> 3;
                long j8 = jArr2[i14];
                int i15 = (iNumberOfTrailingZeros & 7) << 3;
                this.f۸۶۲۲f = i13 - (((j8 >> i15) & 255) != 128 ? 0 : 1);
                jArr2[i14] = (j8 & (~(255 << i15))) | (j5 << i15);
                int i16 = this.f۸۶۲۰d;
                int i17 = ((iNumberOfTrailingZeros - 7) & i16) + (i16 & 7);
                int i18 = i17 >> 3;
                int i19 = (i17 & 7) << 3;
                jArr2[i18] = ((~(255 << i19)) & jArr2[i18]) | (j5 << i19);
                break;
            }
            i8 = i11 + 8;
            i7 = (i7 + i8) & i6;
        }
        this.f۸۶۱۸b[iNumberOfTrailingZeros] = j3;
        this.f۸۶۱۹c[iNumberOfTrailingZeros] = wVar;
    }

    public final int hashCode() {
        long[] jArr = this.f۸۶۱۸b;
        Object[] objArr = this.f۸۶۱۹c;
        long[] jArr2 = this.f۸۶۱۷a;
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
                            long j4 = jArr[i7];
                            Object obj = objArr[i7];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(j4);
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
        if (this.f۸۶۲۱e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.f۸۶۱۸b;
        Object[] objArr = this.f۸۶۱۹c;
        long[] jArr2 = this.f۸۶۱۷a;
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
                            i4 = i5;
                            long j4 = jArr[i9];
                            Object obj = objArr[i9];
                            sb.append(j4);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i6++;
                            if (i6 < this.f۸۶۲۱e) {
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
