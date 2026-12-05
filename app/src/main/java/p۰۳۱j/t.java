package p۰۳۱j;

import Z1.m;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f۸۶۲۳a = E.f۸۵۵۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f۸۶۲۴b = k.f۸۵۸۵a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۸۶۲۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۶۲۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۶۲۷e;

    public t(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        c(E.d(i3));
    }

    public final boolean a(long j3) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j3) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f۸۶۲۵c;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۲۳a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j4 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j5 = (((long) i4) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i6) & i5;
                if (this.f۸۶۲۴b[iNumberOfTrailingZeros] == j3) {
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
        int i4 = this.f۸۶۲۵c;
        int i5 = i3 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f۸۶۲۳a;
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

    public final void c(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, E.c(i3)) : 0;
        this.f۸۶۲۵c = iMax;
        if (iMax == 0) {
            jArr = E.f۸۵۵۲a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        this.f۸۶۲۳a = jArr;
        int i4 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j3)) | j3;
        this.f۸۶۲۷e = E.a(this.f۸۶۲۵c) - this.f۸۶۲۶d;
        this.f۸۶۲۴b = new long[iMax];
    }

    public final void d(int i3) {
        long[] jArr = this.f۸۶۲۳a;
        long[] jArr2 = this.f۸۶۲۴b;
        int i4 = this.f۸۶۲۵c;
        c(i3);
        long[] jArr3 = this.f۸۶۲۴b;
        int i5 = 0;
        while (i5 < i4) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                long j3 = jArr2[i5];
                int iHashCode = Long.hashCode(j3) * (-862048943);
                int i6 = iHashCode ^ (iHashCode << 16);
                int iB = b(i6 >>> 7);
                long j4 = i6 & 127;
                long[] jArr4 = this.f۸۶۲۳a;
                int i7 = iB >> 3;
                int i8 = (iB & 7) << 3;
                jArr4[i7] = (jArr4[i7] & (~(255 << i8))) | (j4 << i8);
                int i9 = this.f۸۶۲۵c;
                int i10 = ((iB - 7) & i9) + (i9 & 7);
                int i11 = i10 >> 3;
                int i12 = (i10 & 7) << 3;
                jArr4[i11] = ((~(255 << i12)) & jArr4[i11]) | (j4 << i12);
                jArr3[iB] = j3;
            }
            i5++;
            jArr = jArr;
            jArr2 = jArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (tVar.f۸۶۲۶d != this.f۸۶۲۶d) {
            return false;
        }
        long[] jArr = this.f۸۶۲۴b;
        long[] jArr2 = this.f۸۶۲۳a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr2[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128 && !tVar.a(jArr[(i3 << 3) + i5])) {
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

    public final int hashCode() {
        long[] jArr = this.f۸۶۲۴b;
        long[] jArr2 = this.f۸۶۲۳a;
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
                            iHashCode = Long.hashCode(jArr[(i4 << 3) + i6]) + iHashCode;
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
        long[] jArr = this.f۸۶۲۴b;
        long[] jArr2 = this.f۸۶۲۳a;
        int length = jArr2.length - 2;
        if (length < 0) {
            str = "]";
            break;
        }
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            long j3 = jArr2[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j3) < 128) {
                        long j4 = jArr[(i3 << 3) + i6];
                        if (i4 == -1) {
                            str = "...";
                            break loop0;
                        }
                        if (i4 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(j4);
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
}
