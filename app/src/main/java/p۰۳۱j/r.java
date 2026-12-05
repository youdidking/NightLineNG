package p۰۳۱j;

import Z1.m;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f۸۶۱۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f۸۶۱۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۸۶۱۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۶۱۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۶۱۶e;

    public /* synthetic */ r() {
        this(6);
    }

    public final boolean a(int i3) {
        int iNumberOfTrailingZeros;
        boolean z3;
        int i4 = this.f۸۶۱۵d;
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f۸۶۱۴c;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۱۲a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = i10;
            long j3 = (((-i12) >> 63) & (jArr[i11 + 1] << (64 - i12))) | (jArr[i11] >>> i12);
            long j4 = i7;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & i8;
                if (this.f۸۶۱۳b[iNumberOfTrailingZeros] == i3) {
                    z3 = true;
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                int iD = d(i6);
                if (this.f۸۶۱۶e == 0 && ((this.f۸۶۱۲a[iD >> 3] >> ((iD & 7) << 3)) & 255) != 254) {
                    int i14 = this.f۸۶۱۴c;
                    if (i14 > 8) {
                        Long.compare((((long) this.f۸۶۱۵d) * 32) ^ Long.MIN_VALUE, (((long) i14) * 25) ^ Long.MIN_VALUE);
                    }
                    g(E.b(this.f۸۶۱۴c));
                    iD = d(i6);
                }
                iNumberOfTrailingZeros = iD;
                z3 = true;
                this.f۸۶۱۵d++;
                int i15 = this.f۸۶۱۶e;
                long[] jArr2 = this.f۸۶۱۲a;
                int i16 = iNumberOfTrailingZeros >> 3;
                long j7 = jArr2[i16];
                int i17 = (iNumberOfTrailingZeros & 7) << 3;
                this.f۸۶۱۶e = i15 - (((j7 >> i17) & 255) == 128 ? 1 : 0);
                jArr2[i16] = (j7 & (~(255 << i17))) | (j4 << i17);
                int i18 = this.f۸۶۱۴c;
                int i19 = ((iNumberOfTrailingZeros - 7) & i18) + (i18 & 7);
                int i20 = i19 >> 3;
                int i21 = (i19 & 7) << 3;
                jArr2[i20] = ((~(255 << i21)) & jArr2[i20]) | (j4 << i21);
                break;
            }
            i10 = i13 + 8;
            i9 = (i9 + i10) & i8;
        }
        this.f۸۶۱۳b[iNumberOfTrailingZeros] = i3;
        if (this.f۸۶۱۵d != i4) {
            return z3;
        }
        return false;
    }

    public final void b() {
        this.f۸۶۱۵d = 0;
        long[] jArr = this.f۸۶۱۲a;
        if (jArr != E.f۸۵۵۲a) {
            m.g0(jArr);
            long[] jArr2 = this.f۸۶۱۲a;
            int i3 = this.f۸۶۱۴c;
            int i4 = i3 >> 3;
            long j3 = 255 << ((i3 & 7) << 3);
            jArr2[i4] = (jArr2[i4] & (~j3)) | j3;
        }
        this.f۸۶۱۶e = E.a(this.f۸۶۱۴c) - this.f۸۶۱۵d;
    }

    public final boolean c(int i3) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f۸۶۱۴c;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۱۲a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                if (this.f۸۶۱۳b[iNumberOfTrailingZeros] == i3) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int d(int i3) {
        int i4 = this.f۸۶۱۴c;
        int i5 = i3 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f۸۶۱۲a;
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

    public final void e(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, E.c(i3)) : 0;
        this.f۸۶۱۴c = iMax;
        if (iMax == 0) {
            jArr = E.f۸۵۵۲a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        this.f۸۶۱۲a = jArr;
        int i4 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j3)) | j3;
        this.f۸۶۱۶e = E.a(this.f۸۶۱۴c) - this.f۸۶۱۵d;
        this.f۸۶۱۳b = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (rVar.f۸۶۱۵d != this.f۸۶۱۵d) {
            return false;
        }
        int[] iArr = this.f۸۶۱۳b;
        long[] jArr = this.f۸۶۱۲a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128 && !rVar.c(iArr[(i3 << 3) + i5])) {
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
        this.f۸۶۱۵d--;
        long[] jArr = this.f۸۶۱۲a;
        int i4 = i3 >> 3;
        int i5 = (i3 & 7) << 3;
        jArr[i4] = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        int i6 = this.f۸۶۱۴c;
        int i7 = ((i3 - 7) & i6) + (i6 & 7);
        int i8 = i7 >> 3;
        int i9 = (i7 & 7) << 3;
        jArr[i8] = (jArr[i8] & (~(255 << i9))) | (254 << i9);
    }

    public final void g(int i3) {
        long[] jArr = this.f۸۶۱۲a;
        int[] iArr = this.f۸۶۱۳b;
        int i4 = this.f۸۶۱۴c;
        e(i3);
        int[] iArr2 = this.f۸۶۱۳b;
        int i5 = 0;
        while (i5 < i4) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                int i6 = iArr[i5];
                int iHashCode = Integer.hashCode(i6) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int iD = d(i7 >>> 7);
                long j3 = i7 & 127;
                long[] jArr2 = this.f۸۶۱۲a;
                int i8 = iD >> 3;
                int i9 = (iD & 7) << 3;
                jArr2[i8] = ((~(255 << i9)) & jArr2[i8]) | (j3 << i9);
                int i10 = this.f۸۶۱۴c;
                int i11 = ((iD - 7) & i10) + (i10 & 7);
                int i12 = i11 >> 3;
                int i13 = (i11 & 7) << 3;
                jArr2[i12] = ((~(255 << i13)) & jArr2[i12]) | (j3 << i13);
                iArr2[iD] = i6;
            }
            i5++;
            jArr = jArr;
            iArr = iArr;
        }
    }

    public final int hashCode() {
        int[] iArr = this.f۸۶۱۳b;
        long[] jArr = this.f۸۶۱۲a;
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
                            iHashCode = Integer.hashCode(iArr[(i4 << 3) + i6]) + iHashCode;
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

    /* JADX WARN: Code duplicated, block: B:20:0x005d A[DONT_INVERT, PHI: r7
  0x005d: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:19:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f A[LOOP:0: B:5:0x0018->B:21:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f۸۶۱۳b;
        long[] jArr = this.f۸۶۱۲a;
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
                        int i7 = iArr[(i3 << 3) + i6];
                        if (i4 == -1) {
                            str = "...";
                            break loop0;
                        }
                        if (i4 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(i7);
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

    public r(int i3) {
        this.f۸۶۱۲a = E.f۸۵۵۲a;
        this.f۸۶۱۳b = AbstractC۰۵۹۵j.f۸۵۸۴a;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        e(E.d(i3));
    }
}
