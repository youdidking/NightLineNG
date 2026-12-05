package p۰۳۱j;

import Z1.m;
import p۰۳۵k.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f۸۶۰۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f۸۶۰۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f۸۶۰۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۶۰۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۶۱۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۸۶۱۱f;

    public /* synthetic */ q() {
        this(6);
    }

    public final void a() {
        this.f۸۶۱۰e = 0;
        long[] jArr = this.f۸۶۰۶a;
        if (jArr != E.f۸۵۵۲a) {
            m.g0(jArr);
            long[] jArr2 = this.f۸۶۰۶a;
            int i3 = this.f۸۶۰۹d;
            int i4 = i3 >> 3;
            long j3 = 255 << ((i3 & 7) << 3);
            jArr2[i4] = (jArr2[i4] & (~j3)) | j3;
        }
        m.f0(this.f۸۶۰۸c, 0, this.f۸۶۰۹d);
        this.f۸۶۱۱f = E.a(this.f۸۶۰۹d) - this.f۸۶۱۰e;
    }

    public final boolean b(int i3) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f۸۶۰۹d;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۰۶a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                if (this.f۸۶۰۷b[iNumberOfTrailingZeros] == i3) {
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

    public final boolean c(int i3) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f۸۶۰۹d;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۰۶a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                if (this.f۸۶۰۷b[iNumberOfTrailingZeros] == i3) {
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
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.f۸۶۰۹d;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr = this.f۸۶۰۶a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j3 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j4 = i6;
            int i12 = i9;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f۸۶۰۷b[iNumberOfTrailingZeros] == i3) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iE = e(i5);
                if (this.f۸۶۱۱f == 0 && ((this.f۸۶۰۶a[iE >> 3] >> ((iE & 7) << 3)) & 255) != 254) {
                    int i13 = this.f۸۶۰۹d;
                    if (i13 > 8) {
                        Long.compare((((long) this.f۸۶۱۰e) * 32) ^ Long.MIN_VALUE, (((long) i13) * 25) ^ Long.MIN_VALUE);
                    }
                    h(E.b(this.f۸۶۰۹d));
                    iE = e(i5);
                }
                this.f۸۶۱۰e++;
                int i14 = this.f۸۶۱۱f;
                long[] jArr2 = this.f۸۶۰۶a;
                int i15 = iE >> 3;
                long j7 = jArr2[i15];
                int i16 = (iE & 7) << 3;
                this.f۸۶۱۱f = i14 - (((j7 >> i16) & 255) == 128 ? 1 : 0);
                jArr2[i15] = ((~(255 << i16)) & j7) | (j4 << i16);
                int i17 = this.f۸۶۰۹d;
                int i18 = ((iE - 7) & i17) + (i17 & 7);
                int i19 = i18 >> 3;
                int i20 = (i18 & 7) << 3;
                jArr2[i19] = ((~(255 << i20)) & jArr2[i19]) | (j4 << i20);
                return iE;
            }
            i9 = i12 + 8;
            i8 = (i8 + i9) & i7;
        }
    }

    public final int e(int i3) {
        int i4 = this.f۸۶۰۹d;
        int i5 = i3 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f۸۶۰۶a;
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

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (qVar.f۸۶۱۰e != this.f۸۶۱۰e) {
            return false;
        }
        int[] iArr = this.f۸۶۰۷b;
        Object[] objArr = this.f۸۶۰۸c;
        long[] jArr = this.f۸۶۰۶a;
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
                            int i7 = iArr[i6];
                            Object obj2 = objArr[i6];
                            if (obj2 == null) {
                                if (qVar.f(i7) != null || !qVar.c(i7)) {
                                    return false;
                                }
                            } else if (!obj2.equals(qVar.f(i7))) {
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

    public final Object f(int i3) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f۸۶۰۹d;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f۸۶۰۶a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                if (this.f۸۶۰۷b[iNumberOfTrailingZeros] == i3) {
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
        if (iNumberOfTrailingZeros >= 0) {
            return this.f۸۶۰۸c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void g(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, E.c(i3)) : 0;
        this.f۸۶۰۹d = iMax;
        if (iMax == 0) {
            jArr = E.f۸۵۵۲a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        this.f۸۶۰۶a = jArr;
        int i4 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j3)) | j3;
        this.f۸۶۱۱f = E.a(this.f۸۶۰۹d) - this.f۸۶۱۰e;
        this.f۸۶۰۷b = new int[iMax];
        this.f۸۶۰۸c = new Object[iMax];
    }

    public final void h(int i3) {
        long[] jArr = this.f۸۶۰۶a;
        int[] iArr = this.f۸۶۰۷b;
        Object[] objArr = this.f۸۶۰۸c;
        int i4 = this.f۸۶۰۹d;
        g(i3);
        int[] iArr2 = this.f۸۶۰۷b;
        Object[] objArr2 = this.f۸۶۰۸c;
        int i5 = 0;
        while (i5 < i4) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                int i6 = iArr[i5];
                int iHashCode = Integer.hashCode(i6) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int iE = e(i7 >>> 7);
                long j3 = i7 & 127;
                long[] jArr2 = this.f۸۶۰۶a;
                int i8 = iE >> 3;
                int i9 = (iE & 7) << 3;
                jArr2[i8] = (jArr2[i8] & (~(255 << i9))) | (j3 << i9);
                int i10 = this.f۸۶۰۹d;
                int i11 = ((iE - 7) & i10) + (i10 & 7);
                int i12 = i11 >> 3;
                int i13 = (i11 & 7) << 3;
                jArr2[i12] = ((~(255 << i13)) & jArr2[i12]) | (j3 << i13);
                iArr2[iE] = i6;
                objArr2[iE] = objArr[i5];
            }
            i5++;
            jArr = jArr;
            iArr = iArr;
        }
    }

    public final int hashCode() {
        int[] iArr = this.f۸۶۰۷b;
        Object[] objArr = this.f۸۶۰۸c;
        long[] jArr = this.f۸۶۰۶a;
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
                            Object obj = objArr[i7];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i8);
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

    public final void i(int i3, Object obj) {
        int iD = d(i3);
        this.f۸۶۰۷b[iD] = i3;
        this.f۸۶۰۸c[iD] = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
  0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f۸۶۱۰e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f۸۶۰۷b;
        Object[] objArr = this.f۸۶۰۸c;
        long[] jArr = this.f۸۶۰۶a;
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
                            Object obj = objArr[i7];
                            sb.append(i8);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i4++;
                            if (i4 < this.f۸۶۱۰e) {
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

    public q(int i3) {
        this.f۸۶۰۶a = E.f۸۵۵۲a;
        this.f۸۶۰۷b = AbstractC۰۵۹۵j.f۸۵۸۴a;
        this.f۸۶۰۸c = a.f۸۶۹۸c;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        g(E.d(i3));
    }
}
