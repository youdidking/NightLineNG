package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۷۰h extends p۰۰۲a2.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f۷۳۵۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۷۳۵۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۷۳۵۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۷۳۵۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f۷۳۵۹p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f۷۳۶۰q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f۷۳۶۱r;

    public C۰۴۷۰h(byte[] bArr, int i3, int i4, boolean z3) {
        super(1);
        this.f۷۳۶۱r = Integer.MAX_VALUE;
        this.f۷۳۵۵l = bArr;
        this.f۷۳۵۶m = i4 + i3;
        this.f۷۳۵۸o = i3;
        this.f۷۳۵۹p = i3;
    }

    @Override // p۰۰۲a2.e
    public final boolean A(int i3) throws C۰۴۸۶y {
        int iD;
        int iX;
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 == 0) {
            int i6 = this.f۷۳۵۶m - this.f۷۳۵۸o;
            byte[] bArr = this.f۷۳۵۵l;
            if (i6 >= 10) {
                while (i5 < 10) {
                    int i7 = this.f۷۳۵۸o;
                    this.f۷۳۵۸o = i7 + 1;
                    if (bArr[i7] < 0) {
                        i5++;
                    }
                }
                throw C۰۴۸۶y.c();
            }
            while (i5 < 10) {
                int i8 = this.f۷۳۵۸o;
                if (i8 == this.f۷۳۵۶m) {
                    throw C۰۴۸۶y.e();
                }
                this.f۷۳۵۸o = i8 + 1;
                if (bArr[i8] < 0) {
                    i5++;
                }
            }
            throw C۰۴۸۶y.c();
            return true;
        }
        if (i4 == 1) {
            iD = 8;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 == 4) {
                        return false;
                    }
                    if (i4 != 5) {
                        throw C۰۴۸۶y.b();
                    }
                    H(4);
                    return true;
                }
                do {
                    iX = x();
                    if (iX == 0) {
                        break;
                    }
                } while (A(iX));
                c(((i3 >>> 3) << 3) | 4);
                return true;
            }
            iD = D();
        }
        H(iD);
        return true;
    }

    public final int B() throws C۰۴۸۶y {
        int i3 = this.f۷۳۵۸o;
        if (this.f۷۳۵۶m - i3 < 4) {
            throw C۰۴۸۶y.e();
        }
        this.f۷۳۵۸o = i3 + 4;
        byte[] bArr = this.f۷۳۵۵l;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public final long C() throws C۰۴۸۶y {
        int i3 = this.f۷۳۵۸o;
        if (this.f۷۳۵۶m - i3 < 8) {
            throw C۰۴۸۶y.e();
        }
        this.f۷۳۵۸o = i3 + 8;
        byte[] bArr = this.f۷۳۵۵l;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    public final int D() {
        int i3;
        int i4 = this.f۷۳۵۸o;
        int i5 = this.f۷۳۵۶m;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f۷۳۵۵l;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f۷۳۵۸o = i6;
                return b3;
            }
            if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b3;
                if (i8 < 0) {
                    i3 = i8 ^ (-128);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << 14) ^ i8;
                    if (i10 >= 0) {
                        i3 = i10 ^ 16256;
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << 21);
                        if (i12 < 0) {
                            i3 = (-2080896) ^ i12;
                        } else {
                            i9 = i4 + 5;
                            byte b4 = bArr[i11];
                            int i13 = (i12 ^ (b4 << 28)) ^ 266354560;
                            if (b4 < 0) {
                                i11 = i4 + 6;
                                if (bArr[i9] < 0) {
                                    i9 = i4 + 7;
                                    if (bArr[i11] < 0) {
                                        i11 = i4 + 8;
                                        if (bArr[i9] < 0) {
                                            i9 = i4 + 9;
                                            if (bArr[i11] < 0) {
                                                int i14 = i4 + 10;
                                                if (bArr[i9] >= 0) {
                                                    i7 = i14;
                                                    i3 = i13;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i13;
                            }
                            i3 = i13;
                        }
                        i7 = i11;
                    }
                    i7 = i9;
                }
                this.f۷۳۵۸o = i7;
                return i3;
            }
        }
        return (int) F();
    }

    public final long E() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f۷۳۵۸o;
        int i4 = this.f۷۳۵۶m;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f۷۳۵۵l;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f۷۳۵۸o = i5;
                return b3;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b3;
                if (i7 < 0) {
                    j3 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        j3 = i9 ^ 16256;
                        i6 = i8;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            j6 = (-2080896) ^ i11;
                        } else {
                            long j7 = i11;
                            i6 = i3 + 5;
                            long j8 = j7 ^ (((long) bArr[i10]) << 28);
                            if (j8 >= 0) {
                                j5 = 266354560;
                            } else {
                                i10 = i3 + 6;
                                long j9 = j8 ^ (((long) bArr[i6]) << 35);
                                if (j9 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    i6 = i3 + 7;
                                    j8 = j9 ^ (((long) bArr[i10]) << 42);
                                    if (j8 >= 0) {
                                        j5 = 4363953127296L;
                                    } else {
                                        i10 = i3 + 8;
                                        j9 = j8 ^ (((long) bArr[i6]) << 49);
                                        if (j9 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            i6 = i3 + 9;
                                            long j10 = (j9 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                            if (j10 < 0) {
                                                int i12 = i3 + 10;
                                                if (bArr[i6] >= 0) {
                                                    i6 = i12;
                                                }
                                            }
                                            j3 = j10;
                                        }
                                    }
                                }
                                j6 = j4 ^ j9;
                            }
                            j3 = j5 ^ j8;
                        }
                        i6 = i10;
                        j3 = j6;
                    }
                }
                this.f۷۳۵۸o = i6;
                return j3;
            }
        }
        return F();
    }

    public final long F() throws C۰۴۸۶y {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            int i4 = this.f۷۳۵۸o;
            if (i4 == this.f۷۳۵۶m) {
                throw C۰۴۸۶y.e();
            }
            this.f۷۳۵۸o = i4 + 1;
            byte b3 = this.f۷۳۵۵l[i4];
            j3 |= ((long) (b3 & 127)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw C۰۴۸۶y.c();
    }

    public final void G() {
        int i3 = this.f۷۳۵۶m + this.f۷۳۵۷n;
        this.f۷۳۵۶m = i3;
        int i4 = i3 - this.f۷۳۵۹p;
        int i5 = this.f۷۳۶۱r;
        if (i4 <= i5) {
            this.f۷۳۵۷n = 0;
            return;
        }
        int i6 = i4 - i5;
        this.f۷۳۵۷n = i6;
        this.f۷۳۵۶m = i3 - i6;
    }

    public final void H(int i3) throws C۰۴۸۶y {
        if (i3 >= 0) {
            int i4 = this.f۷۳۵۶m;
            int i5 = this.f۷۳۵۸o;
            if (i3 <= i4 - i5) {
                this.f۷۳۵۸o = i5 + i3;
                return;
            }
        }
        if (i3 >= 0) {
            throw C۰۴۸۶y.e();
        }
        throw C۰۴۸۶y.d();
    }

    @Override // p۰۰۲a2.e
    public final void c(int i3) throws C۰۴۸۶y {
        if (this.f۷۳۶۰q != i3) {
            throw new C۰۴۸۶y("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p۰۰۲a2.e
    public final int d() {
        return this.f۷۳۵۸o - this.f۷۳۵۹p;
    }

    @Override // p۰۰۲a2.e
    public final boolean f() {
        return this.f۷۳۵۸o == this.f۷۳۵۶m;
    }

    @Override // p۰۰۲a2.e
    public final void g(int i3) {
        this.f۷۳۶۱r = i3;
        G();
    }

    @Override // p۰۰۲a2.e
    public final int h(int i3) throws C۰۴۸۶y {
        if (i3 < 0) {
            throw C۰۴۸۶y.d();
        }
        int iD = d() + i3;
        if (iD < 0) {
            throw new C۰۴۸۶y("Failed to parse the message.");
        }
        int i4 = this.f۷۳۶۱r;
        if (iD > i4) {
            throw C۰۴۸۶y.e();
        }
        this.f۷۳۶۱r = iD;
        G();
        return i4;
    }

    @Override // p۰۰۲a2.e
    public final boolean i() {
        return E() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // p۰۰۲a2.e
    public final C۰۴۶۹g j() throws C۰۴۸۶y {
        byte[] bArrCopyOfRange;
        int iD = D();
        byte[] bArr = this.f۷۳۵۵l;
        if (iD > 0) {
            int i3 = this.f۷۳۵۶m;
            int i4 = this.f۷۳۵۸o;
            if (iD <= i3 - i4) {
                C۰۴۶۹g r3 = C۰۴۶۹g.g(bArr, i4, iD);
                this.f۷۳۵۸o += iD;
                return r3;
            }
        }
        if (iD == 0) {
            return C۰۴۶۹g.f۷۳۵۱j;
        }
        if (iD > 0) {
            int i5 = this.f۷۳۵۶m;
            int i6 = this.f۷۳۵۸o;
            if (iD <= i5 - i6) {
                int i7 = iD + i6;
                this.f۷۳۵۸o = i7;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i6, i7);
            } else {
                if (iD <= 0) {
                    throw C۰۴۸۶y.e();
                }
                if (iD == 0) {
                    throw C۰۴۸۶y.d();
                }
                bArrCopyOfRange = AbstractC۰۴۸۴w.f۷۴۱۵b;
            }
        } else {
            if (iD <= 0) {
                throw C۰۴۸۶y.e();
            }
            if (iD == 0) {
                throw C۰۴۸۶y.d();
            }
            bArrCopyOfRange = AbstractC۰۴۸۴w.f۷۴۱۵b;
        }
        C۰۴۶۹g r4 = C۰۴۶۹g.f۷۳۵۱j;
        return new C۰۴۶۹g(bArrCopyOfRange);
    }

    @Override // p۰۰۲a2.e
    public final double k() {
        return Double.longBitsToDouble(C());
    }

    @Override // p۰۰۲a2.e
    public final int l() {
        return D();
    }

    @Override // p۰۰۲a2.e
    public final int m() {
        return B();
    }

    @Override // p۰۰۲a2.e
    public final long n() {
        return C();
    }

    @Override // p۰۰۲a2.e
    public final float o() {
        return Float.intBitsToFloat(B());
    }

    @Override // p۰۰۲a2.e
    public final int p() {
        return D();
    }

    @Override // p۰۰۲a2.e
    public final long q() {
        return E();
    }

    @Override // p۰۰۲a2.e
    public final int r() {
        return B();
    }

    @Override // p۰۰۲a2.e
    public final long s() {
        return C();
    }

    @Override // p۰۰۲a2.e
    public final int t() {
        int iD = D();
        return (-(iD & 1)) ^ (iD >>> 1);
    }

    @Override // p۰۰۲a2.e
    public final long u() {
        long jE = E();
        return (-(jE & 1)) ^ (jE >>> 1);
    }

    @Override // p۰۰۲a2.e
    public final String v() throws C۰۴۸۶y {
        int iD = D();
        if (iD > 0) {
            int i3 = this.f۷۳۵۶m;
            int i4 = this.f۷۳۵۸o;
            if (iD <= i3 - i4) {
                String str = new String(this.f۷۳۵۵l, i4, iD, AbstractC۰۴۸۴w.f۷۴۱۴a);
                this.f۷۳۵۸o += iD;
                return str;
            }
        }
        if (iD == 0) {
            return "";
        }
        if (iD < 0) {
            throw C۰۴۸۶y.d();
        }
        throw C۰۴۸۶y.e();
    }

    @Override // p۰۰۲a2.e
    public final String w() throws C۰۴۸۶y {
        int iD = D();
        if (iD > 0) {
            int i3 = this.f۷۳۵۶m;
            int i4 = this.f۷۳۵۸o;
            if (iD <= i3 - i4) {
                String strA = t0.f۷۴۱۳a.a(this.f۷۳۵۵l, i4, iD);
                this.f۷۳۵۸o += iD;
                return strA;
            }
        }
        if (iD == 0) {
            return "";
        }
        if (iD <= 0) {
            throw C۰۴۸۶y.d();
        }
        throw C۰۴۸۶y.e();
    }

    @Override // p۰۰۲a2.e
    public final int x() throws C۰۴۸۶y {
        if (f()) {
            this.f۷۳۶۰q = 0;
            return 0;
        }
        int iD = D();
        this.f۷۳۶۰q = iD;
        if ((iD >>> 3) != 0) {
            return iD;
        }
        throw new C۰۴۸۶y("Protocol message contained an invalid tag (zero).");
    }

    @Override // p۰۰۲a2.e
    public final int y() {
        return D();
    }

    @Override // p۰۰۲a2.e
    public final long z() {
        return E();
    }
}
