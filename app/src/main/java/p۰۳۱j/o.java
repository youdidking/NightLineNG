package p۰۳۱j;

import A.k;
import Z1.m;
import java.util.NoSuchElementException;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f۸۵۹۸a = E.f۸۵۵۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f۸۵۹۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f۸۶۰۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۶۰۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۶۰۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۸۶۰۳f;

    public o() {
        int[] iArr = AbstractC۰۵۹۵j.f۸۵۸۴a;
        this.f۸۵۹۹b = iArr;
        this.f۸۶۰۰c = iArr;
        e(E.d(6));
    }

    public final void a() {
        this.f۸۶۰۲e = 0;
        long[] jArr = this.f۸۵۹۸a;
        if (jArr != E.f۸۵۵۲a) {
            m.g0(jArr);
            long[] jArr2 = this.f۸۵۹۸a;
            int i3 = this.f۸۶۰۱d;
            int i4 = i3 >> 3;
            long j3 = 255 << ((i3 & 7) << 3);
            jArr2[i4] = (jArr2[i4] & (~j3)) | j3;
        }
        this.f۸۶۰۳f = E.a(this.f۸۶۰۱d) - this.f۸۶۰۲e;
    }

    public final int b(int i3) {
        int i4 = this.f۸۶۰۱d;
        int i5 = i3 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f۸۵۹۸a;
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

    public final int c(int i3) {
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f۸۶۰۱d;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f۸۵۹۸a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                if (this.f۸۵۹۹b[iNumberOfTrailingZeros] == i3) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
    }

    public final int d(int i3) {
        int iC = c(i3);
        if (iC >= 0) {
            return this.f۸۶۰۰c[iC];
        }
        throw new NoSuchElementException(k.d(i3, "Cannot find value for key "));
    }

    public final void e(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, E.c(i3)) : 0;
        this.f۸۶۰۱d = iMax;
        if (iMax == 0) {
            jArr = E.f۸۵۵۲a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        this.f۸۵۹۸a = jArr;
        int i4 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j3)) | j3;
        this.f۸۶۰۳f = E.a(this.f۸۶۰۱d) - this.f۸۶۰۲e;
        this.f۸۵۹۹b = new int[iMax];
        this.f۸۶۰۰c = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e A[LOOP:0: B:14:0x0023->B:26:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (oVar.f۸۶۰۲e != this.f۸۶۰۲e) {
            return false;
        }
        int[] iArr = this.f۸۵۹۹b;
        int[] iArr2 = this.f۸۶۰۰c;
        long[] jArr = this.f۸۵۹۸a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            int i6 = (i3 << 3) + i5;
                            if (iArr2[i6] != oVar.d(iArr[i6])) {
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

    public final void f(int i3) {
        long[] jArr = this.f۸۵۹۸a;
        int[] iArr = this.f۸۵۹۹b;
        int[] iArr2 = this.f۸۶۰۰c;
        int i4 = this.f۸۶۰۱d;
        e(i3);
        int[] iArr3 = this.f۸۵۹۹b;
        int[] iArr4 = this.f۸۶۰۰c;
        int i5 = 0;
        while (i5 < i4) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                int i6 = iArr[i5];
                int iHashCode = Integer.hashCode(i6) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int iB = b(i7 >>> 7);
                long j3 = i7 & 127;
                long[] jArr2 = this.f۸۵۹۸a;
                int i8 = iB >> 3;
                int i9 = (iB & 7) << 3;
                jArr2[i8] = (jArr2[i8] & (~(255 << i9))) | (j3 << i9);
                int i10 = this.f۸۶۰۱d;
                int i11 = ((iB - 7) & i10) + (i10 & 7);
                int i12 = i11 >> 3;
                int i13 = (i11 & 7) << 3;
                jArr2[i12] = ((~(255 << i13)) & jArr2[i12]) | (j3 << i13);
                iArr3[iB] = i6;
                iArr4[iB] = iArr2[i5];
            }
            i5++;
            jArr = jArr;
            iArr = iArr;
        }
    }

    public final void g(int i3, int i4) {
        int i5;
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f۸۶۰۱d;
        int i10 = i7 & i9;
        int i11 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۵۹۸a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j3 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j4 = i8;
            int i14 = i11;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j6) >> 3)) & i9;
                if (this.f۸۵۹۹b[iNumberOfTrailingZeros] == i3) {
                    i5 = iNumberOfTrailingZeros;
                    break loop0;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iB = b(i7);
                if (this.f۸۶۰۳f == 0 && ((this.f۸۵۹۸a[iB >> 3] >> ((iB & 7) << 3)) & 255) != 254) {
                    int i15 = this.f۸۶۰۱d;
                    if (i15 > 8) {
                        Long.compare((((long) this.f۸۶۰۲e) * 32) ^ Long.MIN_VALUE, (((long) i15) * 25) ^ Long.MIN_VALUE);
                    }
                    f(E.b(this.f۸۶۰۱d));
                    iB = b(i7);
                }
                this.f۸۶۰۲e++;
                int i16 = this.f۸۶۰۳f;
                long[] jArr2 = this.f۸۵۹۸a;
                int i17 = iB >> 3;
                long j7 = jArr2[i17];
                int i18 = (iB & 7) << 3;
                this.f۸۶۰۳f = i16 - (((j7 >> i18) & 255) != 128 ? 0 : 1);
                jArr2[i17] = (j7 & (~(255 << i18))) | (j4 << i18);
                int i19 = this.f۸۶۰۱d;
                int i20 = ((iB - 7) & i19) + (i19 & 7);
                int i21 = i20 >> 3;
                int i22 = (i20 & 7) << 3;
                jArr2[i21] = ((~(255 << i22)) & jArr2[i21]) | (j4 << i22);
                i5 = ~iB;
                break;
            }
            i11 = i14 + 8;
            i10 = (i10 + i11) & i9;
        }
        if (i5 < 0) {
            i5 = ~i5;
        }
        this.f۸۵۹۹b[i5] = i3;
        this.f۸۶۰۰c[i5] = i4;
    }

    public final int hashCode() {
        int[] iArr = this.f۸۵۹۹b;
        int[] iArr2 = this.f۸۶۰۰c;
        long[] jArr = this.f۸۵۹۸a;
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
                            int i8 = iArr[i7];
                            iHashCode += Integer.hashCode(iArr2[i7]) ^ Integer.hashCode(i8);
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

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[DONT_INVERT, PHI: r8
  0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:19:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[LOOP:0: B:9:0x001e->B:21:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:22:0x006b BREAK  A[LOOP:0: B:9:0x001e->B:21:0x0068], SYNTHETIC] */
    public final String toString() {
        if (this.f۸۶۰۲e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f۸۵۹۹b;
        int[] iArr2 = this.f۸۶۰۰c;
        long[] jArr = this.f۸۵۹۸a;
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
                            int i8 = iArr[i7];
                            int i9 = iArr2[i7];
                            sb.append(i8);
                            sb.append("=");
                            sb.append(i9);
                            i4++;
                            if (i4 < this.f۸۶۰۲e) {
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
}
