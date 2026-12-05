package p۰۳۱j;

import Z1.m;
import java.util.NoSuchElementException;
import p۰۳۵k.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f۸۶۳۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f۸۶۳۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f۸۶۳۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۸۶۳۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۸۶۳۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۸۶۳۹f;

    public /* synthetic */ v() {
        this(6);
    }

    public final int a(int i3) {
        int i4 = this.f۸۶۳۷d;
        int i5 = i3 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f۸۶۳۴a;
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
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.f۸۶۳۷d;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f۸۶۳۴a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = i5;
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                if (j.a(this.f۸۶۳۵b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iA = a(i4);
                if (this.f۸۶۳۹f == 0 && ((this.f۸۶۳۴a[iA >> 3] >> ((iA & 7) << 3)) & 255) != 254) {
                    int i12 = this.f۸۶۳۷d;
                    if (i12 > 8) {
                        Long.compare((((long) this.f۸۶۳۸e) * 32) ^ Long.MIN_VALUE, (((long) i12) * 25) ^ Long.MIN_VALUE);
                    }
                    f(E.b(this.f۸۶۳۷d));
                    iA = a(i4);
                }
                this.f۸۶۳۸e++;
                int i13 = this.f۸۶۳۹f;
                long[] jArr2 = this.f۸۶۳۴a;
                int i14 = iA >> 3;
                long j7 = jArr2[i14];
                int i15 = (iA & 7) << 3;
                this.f۸۶۳۹f = i13 - (((j7 >> i15) & 255) == 128 ? 1 : 0);
                jArr2[i14] = (j7 & (~(255 << i15))) | (j4 << i15);
                int i16 = this.f۸۶۳۷d;
                int i17 = ((iA - 7) & i16) + (i16 & 7);
                int i18 = i17 >> 3;
                int i19 = (i17 & 7) << 3;
                jArr2[i18] = ((~(255 << i19)) & jArr2[i18]) | (j4 << i19);
                return ~iA;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
        }
    }

    public final int c(Object obj) {
        int i3 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f۸۶۳۷d;
        int i7 = i4 >>> 7;
        while (true) {
            int i8 = i7 & i6;
            long[] jArr = this.f۸۶۳۴a;
            int i9 = i8 >> 3;
            int i10 = (i8 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i8) & i6;
                if (j.a(this.f۸۶۳۵b[iNumberOfTrailingZeros], obj)) {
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

    public final void d(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, E.c(i3)) : 0;
        this.f۸۶۳۷d = iMax;
        if (iMax == 0) {
            jArr = E.f۸۵۵۲a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            m.g0(jArr);
        }
        this.f۸۶۳۴a = jArr;
        int i4 = iMax >> 3;
        long j3 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j3)) | j3;
        this.f۸۶۳۹f = E.a(this.f۸۶۳۷d) - this.f۸۶۳۸e;
        this.f۸۶۳۵b = new Object[iMax];
        this.f۸۶۳۶c = new int[iMax];
    }

    public final void e(int i3) {
        this.f۸۶۳۸e--;
        long[] jArr = this.f۸۶۳۴a;
        int i4 = i3 >> 3;
        int i5 = (i3 & 7) << 3;
        jArr[i4] = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        int i6 = this.f۸۶۳۷d;
        int i7 = ((i3 - 7) & i6) + (i6 & 7);
        int i8 = i7 >> 3;
        int i9 = (i7 & 7) << 3;
        jArr[i8] = (jArr[i8] & (~(255 << i9))) | (254 << i9);
        this.f۸۶۳۵b[i3] = null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[LOOP:0: B:14:0x0023->B:30:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (vVar.f۸۶۳۸e != this.f۸۶۳۸e) {
            return false;
        }
        Object[] objArr = this.f۸۶۳۵b;
        int[] iArr = this.f۸۶۳۶c;
        long[] jArr = this.f۸۶۳۴a;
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
                            Object obj2 = objArr[i6];
                            int i7 = iArr[i6];
                            int iC = vVar.c(obj2);
                            if (iC < 0) {
                                throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                            }
                            if (i7 != vVar.f۸۶۳۶c[iC]) {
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
        int i4;
        long[] jArr = this.f۸۶۳۴a;
        Object[] objArr = this.f۸۶۳۵b;
        int[] iArr = this.f۸۶۳۶c;
        int i5 = this.f۸۶۳۷d;
        d(i3);
        Object[] objArr2 = this.f۸۶۳۵b;
        int[] iArr2 = this.f۸۶۳۶c;
        int i6 = 0;
        while (i6 < i5) {
            if (((jArr[i6 >> 3] >> ((i6 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i6];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int iA = a(i7 >>> 7);
                long j3 = i7 & 127;
                long[] jArr2 = this.f۸۶۳۴a;
                int i8 = iA >> 3;
                int i9 = (iA & 7) << 3;
                i4 = i6;
                jArr2[i8] = (jArr2[i8] & (~(255 << i9))) | (j3 << i9);
                int i10 = this.f۸۶۳۷d;
                int i11 = ((iA - 7) & i10) + (i10 & 7);
                int i12 = i11 >> 3;
                int i13 = (i11 & 7) << 3;
                jArr2[i12] = (jArr2[i12] & (~(255 << i13))) | (j3 << i13);
                objArr2[iA] = obj;
                iArr2[iA] = iArr[i4];
            } else {
                i4 = i6;
            }
            i6 = i4 + 1;
        }
    }

    public final void g(int i3, Object obj) {
        int iB = b(obj);
        if (iB < 0) {
            iB = ~iB;
        }
        this.f۸۶۳۵b[iB] = obj;
        this.f۸۶۳۶c[iB] = i3;
    }

    public final int hashCode() {
        Object[] objArr = this.f۸۶۳۵b;
        int[] iArr = this.f۸۶۳۶c;
        long[] jArr = this.f۸۶۳۴a;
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
                            iHashCode += Integer.hashCode(iArr[i7]) ^ (obj != null ? obj.hashCode() : 0);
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

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
  0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f۸۶۳۸e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f۸۶۳۵b;
        int[] iArr = this.f۸۶۳۶c;
        long[] jArr = this.f۸۶۳۴a;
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
                            int i8 = iArr[i7];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i8);
                            i4++;
                            if (i4 < this.f۸۶۳۸e) {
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

    public v(int i3) {
        this.f۸۶۳۴a = E.f۸۵۵۲a;
        this.f۸۶۳۵b = a.f۸۶۹۸c;
        this.f۸۶۳۶c = AbstractC۰۵۹۵j.f۸۵۸۴a;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        d(E.d(i3));
    }
}
