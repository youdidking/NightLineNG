package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۷۱i extends p۰۰۲a2.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InputStream f۷۳۶۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final byte[] f۷۳۶۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۷۳۷۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۷۳۷۱o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f۷۳۷۲p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f۷۳۷۳q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f۷۳۷۴r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f۷۳۷۵s;

    public C۰۴۷۱i(InputStream inputStream) {
        super(1);
        this.f۷۳۷۵s = Integer.MAX_VALUE;
        Charset charset = AbstractC۰۴۸۴w.f۷۴۱۴a;
        this.f۷۳۶۸l = inputStream;
        this.f۷۳۶۹m = new byte[4096];
        this.f۷۳۷۰n = 0;
        this.f۷۳۷۲p = 0;
        this.f۷۳۷۴r = 0;
    }

    @Override // p۰۰۲a2.e
    public final boolean A(int i3) throws C۰۴۸۶y {
        int iG;
        int iX;
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 == 0) {
            int i6 = this.f۷۳۷۰n - this.f۷۳۷۲p;
            byte[] bArr = this.f۷۳۶۹m;
            if (i6 >= 10) {
                while (i5 < 10) {
                    int i7 = this.f۷۳۷۲p;
                    this.f۷۳۷۲p = i7 + 1;
                    if (bArr[i7] < 0) {
                        i5++;
                    }
                }
                throw C۰۴۸۶y.c();
            }
            while (i5 < 10) {
                if (this.f۷۳۷۲p == this.f۷۳۷۰n) {
                    K(1);
                }
                int i8 = this.f۷۳۷۲p;
                this.f۷۳۷۲p = i8 + 1;
                if (bArr[i8] < 0) {
                    i5++;
                }
            }
            throw C۰۴۸۶y.c();
            return true;
        }
        if (i4 == 1) {
            iG = 8;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 == 4) {
                        return false;
                    }
                    if (i4 != 5) {
                        throw C۰۴۸۶y.b();
                    }
                    L(4);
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
            iG = G();
        }
        L(iG);
        return true;
    }

    public final byte[] B(int i3) throws IOException {
        byte[] bArrC = C(i3);
        if (bArrC != null) {
            return bArrC;
        }
        int i4 = this.f۷۳۷۲p;
        int i5 = this.f۷۳۷۰n;
        int length = i5 - i4;
        this.f۷۳۷۴r += i5;
        this.f۷۳۷۲p = 0;
        this.f۷۳۷۰n = 0;
        ArrayList<byte[]> arrayListD = D(i3 - length);
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f۷۳۶۹m, i4, bArr, 0, length);
        for (byte[] bArr2 : arrayListD) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] C(int i3) throws IOException {
        if (i3 == 0) {
            return AbstractC۰۴۸۴w.f۷۴۱۵b;
        }
        if (i3 < 0) {
            throw C۰۴۸۶y.d();
        }
        int i4 = this.f۷۳۷۴r;
        int i5 = this.f۷۳۷۲p;
        int i6 = i4 + i5 + i3;
        if (i6 - this.f۷۰۰۳j > 0) {
            throw new C۰۴۸۶y("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i7 = this.f۷۳۷۵s;
        if (i6 > i7) {
            L((i7 - i4) - i5);
            throw C۰۴۸۶y.e();
        }
        int i8 = this.f۷۳۷۰n - i5;
        int i9 = i3 - i8;
        InputStream inputStream = this.f۷۳۶۸l;
        if (i9 >= 4096) {
            try {
                if (i9 > inputStream.available()) {
                    return null;
                }
            } catch (C۰۴۸۶y e3) {
                e3.f۷۴۱۶h = true;
                throw e3;
            }
        }
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f۷۳۶۹m, this.f۷۳۷۲p, bArr, 0, i8);
        this.f۷۳۷۴r += this.f۷۳۷۰n;
        this.f۷۳۷۲p = 0;
        this.f۷۳۷۰n = 0;
        while (i8 < i3) {
            try {
                int i10 = inputStream.read(bArr, i8, i3 - i8);
                if (i10 == -1) {
                    throw C۰۴۸۶y.e();
                }
                this.f۷۳۷۴r += i10;
                i8 += i10;
            } catch (C۰۴۸۶y e4) {
                e4.f۷۴۱۶h = true;
                throw e4;
            }
        }
        return bArr;
    }

    public final ArrayList D(int i3) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i3 > 0) {
            int iMin = Math.min(i3, 4096);
            byte[] bArr = new byte[iMin];
            int i4 = 0;
            while (i4 < iMin) {
                int i5 = this.f۷۳۶۸l.read(bArr, i4, iMin - i4);
                if (i5 == -1) {
                    throw C۰۴۸۶y.e();
                }
                this.f۷۳۷۴r += i5;
                i4 += i5;
            }
            i3 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int E() throws C۰۴۸۶y {
        int i3 = this.f۷۳۷۲p;
        if (this.f۷۳۷۰n - i3 < 4) {
            K(4);
            i3 = this.f۷۳۷۲p;
        }
        this.f۷۳۷۲p = i3 + 4;
        byte[] bArr = this.f۷۳۶۹m;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public final long F() throws C۰۴۸۶y {
        int i3 = this.f۷۳۷۲p;
        if (this.f۷۳۷۰n - i3 < 8) {
            K(8);
            i3 = this.f۷۳۷۲p;
        }
        this.f۷۳۷۲p = i3 + 8;
        byte[] bArr = this.f۷۳۶۹m;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    public final int G() {
        int i3;
        int i4 = this.f۷۳۷۲p;
        int i5 = this.f۷۳۷۰n;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f۷۳۶۹m;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f۷۳۷۲p = i6;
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
                this.f۷۳۷۲p = i7;
                return i3;
            }
        }
        return (int) I();
    }

    public final long H() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f۷۳۷۲p;
        int i4 = this.f۷۳۷۰n;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f۷۳۶۹m;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f۷۳۷۲p = i5;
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
                this.f۷۳۷۲p = i6;
                return j3;
            }
        }
        return I();
    }

    public final long I() throws C۰۴۸۶y {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            if (this.f۷۳۷۲p == this.f۷۳۷۰n) {
                K(1);
            }
            int i4 = this.f۷۳۷۲p;
            this.f۷۳۷۲p = i4 + 1;
            byte b3 = this.f۷۳۶۹m[i4];
            j3 |= ((long) (b3 & 127)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw C۰۴۸۶y.c();
    }

    public final void J() {
        int i3 = this.f۷۳۷۰n + this.f۷۳۷۱o;
        this.f۷۳۷۰n = i3;
        int i4 = this.f۷۳۷۴r + i3;
        int i5 = this.f۷۳۷۵s;
        if (i4 <= i5) {
            this.f۷۳۷۱o = 0;
            return;
        }
        int i6 = i4 - i5;
        this.f۷۳۷۱o = i6;
        this.f۷۳۷۰n = i3 - i6;
    }

    public final void K(int i3) throws C۰۴۸۶y {
        if (M(i3)) {
            return;
        }
        if (i3 <= (this.f۷۰۰۳j - this.f۷۳۷۴r) - this.f۷۳۷۲p) {
            throw C۰۴۸۶y.e();
        }
        throw new C۰۴۸۶y("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void L(int i3) throws C۰۴۸۶y {
        int i4 = this.f۷۳۷۰n;
        int i5 = this.f۷۳۷۲p;
        if (i3 <= i4 - i5 && i3 >= 0) {
            this.f۷۳۷۲p = i5 + i3;
            return;
        }
        InputStream inputStream = this.f۷۳۶۸l;
        if (i3 < 0) {
            throw C۰۴۸۶y.d();
        }
        int i6 = this.f۷۳۷۴r;
        int i7 = i6 + i5;
        int i8 = i7 + i3;
        int i9 = this.f۷۳۷۵s;
        if (i8 > i9) {
            L((i9 - i6) - i5);
            throw C۰۴۸۶y.e();
        }
        this.f۷۳۷۴r = i7;
        int i10 = i4 - i5;
        this.f۷۳۷۰n = 0;
        this.f۷۳۷۲p = 0;
        while (i10 < i3) {
            long j3 = i3 - i10;
            try {
                try {
                    long jSkip = inputStream.skip(j3);
                    if (jSkip < 0 || jSkip > j3) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i10 += (int) jSkip;
                    }
                } catch (C۰۴۸۶y e3) {
                    e3.f۷۴۱۶h = true;
                    throw e3;
                }
            } catch (Throwable th) {
                this.f۷۳۷۴r += i10;
                J();
                throw th;
            }
        }
        this.f۷۳۷۴r += i10;
        J();
        if (i10 >= i3) {
            return;
        }
        int i11 = this.f۷۳۷۰n;
        int i12 = i11 - this.f۷۳۷۲p;
        this.f۷۳۷۲p = i11;
        while (true) {
            K(1);
            int i13 = i3 - i12;
            int i14 = this.f۷۳۷۰n;
            if (i13 <= i14) {
                this.f۷۳۷۲p = i13;
                return;
            } else {
                i12 += i14;
                this.f۷۳۷۲p = i14;
            }
        }
    }

    public final boolean M(int i3) throws IOException {
        int i4 = this.f۷۳۷۲p;
        int i5 = i4 + i3;
        int i6 = this.f۷۳۷۰n;
        if (i5 <= i6) {
            throw new IllegalStateException(A.k.e(i3, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i7 = this.f۷۳۷۴r;
        int i8 = this.f۷۰۰۳j;
        if (i3 > (i8 - i7) - i4 || i7 + i4 + i3 > this.f۷۳۷۵s) {
            return false;
        }
        byte[] bArr = this.f۷۳۶۹m;
        if (i4 > 0) {
            if (i6 > i4) {
                System.arraycopy(bArr, i4, bArr, 0, i6 - i4);
            }
            this.f۷۳۷۴r += i4;
            this.f۷۳۷۰n -= i4;
            this.f۷۳۷۲p = 0;
        }
        int i9 = this.f۷۳۷۰n;
        int iMin = Math.min(bArr.length - i9, (i8 - this.f۷۳۷۴r) - i9);
        InputStream inputStream = this.f۷۳۶۸l;
        try {
            int i10 = inputStream.read(bArr, i9, iMin);
            if (i10 == 0 || i10 < -1 || i10 > bArr.length) {
                throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i10 + "\nThe InputStream implementation is buggy.");
            }
            if (i10 <= 0) {
                return false;
            }
            this.f۷۳۷۰n += i10;
            J();
            if (this.f۷۳۷۰n >= i3) {
                return true;
            }
            return M(i3);
        } catch (C۰۴۸۶y e3) {
            e3.f۷۴۱۶h = true;
            throw e3;
        }
    }

    @Override // p۰۰۲a2.e
    public final void c(int i3) throws C۰۴۸۶y {
        if (this.f۷۳۷۳q != i3) {
            throw new C۰۴۸۶y("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p۰۰۲a2.e
    public final int d() {
        return this.f۷۳۷۴r + this.f۷۳۷۲p;
    }

    @Override // p۰۰۲a2.e
    public final boolean f() {
        return this.f۷۳۷۲p == this.f۷۳۷۰n && !M(1);
    }

    @Override // p۰۰۲a2.e
    public final void g(int i3) {
        this.f۷۳۷۵s = i3;
        J();
    }

    @Override // p۰۰۲a2.e
    public final int h(int i3) throws C۰۴۸۶y {
        if (i3 < 0) {
            throw C۰۴۸۶y.d();
        }
        int i4 = this.f۷۳۷۴r + this.f۷۳۷۲p + i3;
        int i5 = this.f۷۳۷۵s;
        if (i4 > i5) {
            throw C۰۴۸۶y.e();
        }
        this.f۷۳۷۵s = i4;
        J();
        return i5;
    }

    @Override // p۰۰۲a2.e
    public final boolean i() {
        return H() != 0;
    }

    @Override // p۰۰۲a2.e
    public final C۰۴۶۹g j() throws IOException {
        int iG = G();
        int i3 = this.f۷۳۷۰n;
        int i4 = this.f۷۳۷۲p;
        int i5 = i3 - i4;
        byte[] bArr = this.f۷۳۶۹m;
        if (iG <= i5 && iG > 0) {
            C۰۴۶۹g r3 = C۰۴۶۹g.g(bArr, i4, iG);
            this.f۷۳۷۲p += iG;
            return r3;
        }
        if (iG == 0) {
            return C۰۴۶۹g.f۷۳۵۱j;
        }
        byte[] bArrC = C(iG);
        if (bArrC != null) {
            return C۰۴۶۹g.g(bArrC, 0, bArrC.length);
        }
        int i6 = this.f۷۳۷۲p;
        int i7 = this.f۷۳۷۰n;
        int length = i7 - i6;
        this.f۷۳۷۴r += i7;
        this.f۷۳۷۲p = 0;
        this.f۷۳۷۰n = 0;
        ArrayList<byte[]> arrayListD = D(iG - length);
        byte[] bArr2 = new byte[iG];
        System.arraycopy(bArr, i6, bArr2, 0, length);
        for (byte[] bArr3 : arrayListD) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C۰۴۶۹g r4 = C۰۴۶۹g.f۷۳۵۱j;
        return new C۰۴۶۹g(bArr2);
    }

    @Override // p۰۰۲a2.e
    public final double k() {
        return Double.longBitsToDouble(F());
    }

    @Override // p۰۰۲a2.e
    public final int l() {
        return G();
    }

    @Override // p۰۰۲a2.e
    public final int m() {
        return E();
    }

    @Override // p۰۰۲a2.e
    public final long n() {
        return F();
    }

    @Override // p۰۰۲a2.e
    public final float o() {
        return Float.intBitsToFloat(E());
    }

    @Override // p۰۰۲a2.e
    public final int p() {
        return G();
    }

    @Override // p۰۰۲a2.e
    public final long q() {
        return H();
    }

    @Override // p۰۰۲a2.e
    public final int r() {
        return E();
    }

    @Override // p۰۰۲a2.e
    public final long s() {
        return F();
    }

    @Override // p۰۰۲a2.e
    public final int t() {
        int iG = G();
        return (-(iG & 1)) ^ (iG >>> 1);
    }

    @Override // p۰۰۲a2.e
    public final long u() {
        long jH = H();
        return (-(jH & 1)) ^ (jH >>> 1);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c A[DONT_INVERT] */
    @Override // p۰۰۲a2.e
    public final String v() throws C۰۴۸۶y {
        String str;
        int iG = G();
        byte[] bArr = this.f۷۳۶۹m;
        if (iG > 0) {
            int i3 = this.f۷۳۷۰n;
            int i4 = this.f۷۳۷۲p;
            if (iG <= i3 - i4) {
                str = new String(bArr, i4, iG, AbstractC۰۴۸۴w.f۷۴۱۴a);
            } else {
                if (iG == 0) {
                    return "";
                }
                if (iG <= this.f۷۳۷۰n) {
                    return new String(B(iG), AbstractC۰۴۸۴w.f۷۴۱۴a);
                }
                K(iG);
                str = new String(bArr, this.f۷۳۷۲p, iG, AbstractC۰۴۸۴w.f۷۴۱۴a);
            }
        } else {
            if (iG == 0) {
                return "";
            }
            if (iG <= this.f۷۳۷۰n) {
                return new String(B(iG), AbstractC۰۴۸۴w.f۷۴۱۴a);
            }
            K(iG);
            str = new String(bArr, this.f۷۳۷۲p, iG, AbstractC۰۴۸۴w.f۷۴۱۴a);
        }
        this.f۷۳۷۲p += iG;
        return str;
    }

    @Override // p۰۰۲a2.e
    public final String w() throws IOException {
        int iG = G();
        int i3 = this.f۷۳۷۲p;
        int i4 = this.f۷۳۷۰n;
        int i5 = i4 - i3;
        byte[] bArrB = this.f۷۳۶۹m;
        if (iG <= i5 && iG > 0) {
            this.f۷۳۷۲p = i3 + iG;
        } else {
            if (iG == 0) {
                return "";
            }
            i3 = 0;
            if (iG <= i4) {
                K(iG);
                this.f۷۳۷۲p = iG;
            } else {
                bArrB = B(iG);
            }
        }
        return t0.f۷۴۱۳a.a(bArrB, i3, iG);
    }

    @Override // p۰۰۲a2.e
    public final int x() throws C۰۴۸۶y {
        if (f()) {
            this.f۷۳۷۳q = 0;
            return 0;
        }
        int iG = G();
        this.f۷۳۷۳q = iG;
        if ((iG >>> 3) != 0) {
            return iG;
        }
        throw new C۰۴۸۶y("Protocol message contained an invalid tag (zero).");
    }

    @Override // p۰۰۲a2.e
    public final int y() {
        return G();
    }

    @Override // p۰۰۲a2.e
    public final long z() {
        return H();
    }
}
