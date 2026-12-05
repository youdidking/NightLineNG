package F2;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b, w, WritableByteChannel, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f۲۰۹۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f۲۰۹۸i;

    public final t A(int i3) {
        if (i3 < 1 || i3 > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        t tVar = this.f۲۰۹۷h;
        if (tVar == null) {
            t tVarB = u.b();
            this.f۲۰۹۷h = tVarB;
            tVarB.f۲۱۴۵g = tVarB;
            tVarB.f۲۱۴۴f = tVarB;
            return tVarB;
        }
        t tVar2 = tVar.f۲۱۴۵g;
        p۰۴۵m2.j.c(tVar2);
        if (tVar2.f۲۱۴۱c + i3 <= 8192 && tVar2.f۲۱۴۳e) {
            return tVar2;
        }
        t tVarB2 = u.b();
        tVar2.b(tVarB2);
        return tVarB2;
    }

    public final void B(c cVar) {
        p۰۴۵m2.j.f(cVar, "byteString");
        cVar.o(this, cVar.b());
    }

    public final void C(byte[] bArr, int i3, int i4) {
        p۰۴۵m2.j.f(bArr, "source");
        long j3 = i4;
        p۰۳۶k0.c.K(bArr.length, i3, j3);
        int i5 = i4 + i3;
        while (i3 < i5) {
            t tVarA = A(1);
            int iMin = Math.min(i5 - i3, 8192 - tVarA.f۲۱۴۱c);
            int i6 = i3 + iMin;
            Z1.m.X(tVarA.f۲۱۴۱c, i3, i6, bArr, tVarA.f۲۱۳۹a);
            tVarA.f۲۱۴۱c += iMin;
            i3 = i6;
        }
        this.f۲۰۹۸i += j3;
    }

    public final void G(int i3) {
        t tVarA = A(1);
        int i4 = tVarA.f۲۱۴۱c;
        tVarA.f۲۱۴۱c = i4 + 1;
        tVarA.f۲۱۳۹a[i4] = (byte) i3;
        this.f۲۰۹۸i++;
    }

    @Override // F2.b
    public final int H() throws EOFException {
        int iJ = j();
        return ((iJ & 255) << 24) | (((-16777216) & iJ) >>> 24) | ((16711680 & iJ) >>> 8) | ((65280 & iJ) << 8);
    }

    @Override // F2.b
    public final boolean J() {
        return this.f۲۰۹۸i == 0;
    }

    public final void L(String str) {
        char cCharAt;
        long j3;
        long j4;
        p۰۴۵m2.j.f(str, "string");
        int length = str.length();
        if (length < 0) {
            throw new IllegalArgumentException(A.k.e(length, "endIndex < beginIndex: ", " < 0").toString());
        }
        if (length > str.length()) {
            StringBuilder sbL = A.k.l(length, "endIndex > string.length: ", " > ");
            sbL.append(str.length());
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        int i3 = 0;
        while (i3 < length) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 128) {
                t tVarA = A(1);
                int i4 = tVarA.f۲۱۴۱c - i3;
                int iMin = Math.min(length, 8192 - i4);
                int i5 = i3 + 1;
                byte[] bArr = tVarA.f۲۱۳۹a;
                bArr[i3 + i4] = (byte) cCharAt2;
                while (true) {
                    i3 = i5;
                    if (i3 >= iMin || (cCharAt = str.charAt(i3)) >= 128) {
                        break;
                    }
                    i5 = i3 + 1;
                    bArr[i3 + i4] = (byte) cCharAt;
                }
                int i6 = tVarA.f۲۱۴۱c;
                int i7 = (i4 + i3) - i6;
                tVarA.f۲۱۴۱c = i6 + i7;
                this.f۲۰۹۸i += (long) i7;
            } else {
                if (cCharAt2 < 2048) {
                    t tVarA2 = A(2);
                    int i8 = tVarA2.f۲۱۴۱c;
                    byte[] bArr2 = tVarA2.f۲۱۳۹a;
                    bArr2[i8] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i8 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    tVarA2.f۲۱۴۱c = i8 + 2;
                    j3 = this.f۲۰۹۸i;
                    j4 = 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    t tVarA3 = A(3);
                    int i9 = tVarA3.f۲۱۴۱c;
                    byte[] bArr3 = tVarA3.f۲۱۳۹a;
                    bArr3[i9] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i9 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i9 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    tVarA3.f۲۱۴۱c = i9 + 3;
                    j3 = this.f۲۰۹۸i;
                    j4 = 3;
                } else {
                    int i10 = i3 + 1;
                    char cCharAt3 = i10 < length ? str.charAt(i10) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        G(63);
                        i3 = i10;
                    } else {
                        int i11 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        t tVarA4 = A(4);
                        int i12 = tVarA4.f۲۱۴۱c;
                        byte[] bArr4 = tVarA4.f۲۱۳۹a;
                        bArr4[i12] = (byte) ((i11 >> 18) | 240);
                        bArr4[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                        bArr4[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                        bArr4[i12 + 3] = (byte) ((i11 & 63) | 128);
                        tVarA4.f۲۱۴۱c = i12 + 4;
                        this.f۲۰۹۸i += 4;
                        i3 += 2;
                    }
                }
                this.f۲۰۹۸i = j3 + j4;
                i3++;
            }
        }
    }

    @Override // F2.b
    public final byte P() throws EOFException {
        if (this.f۲۰۹۸i == 0) {
            throw new EOFException();
        }
        t tVar = this.f۲۰۹۷h;
        p۰۴۵m2.j.c(tVar);
        int i3 = tVar.f۲۱۴۰b;
        int i4 = tVar.f۲۱۴۱c;
        int i5 = i3 + 1;
        byte b3 = tVar.f۲۱۳۹a[i3];
        this.f۲۰۹۸i--;
        if (i5 == i4) {
            this.f۲۰۹۷h = tVar.a();
            u.a(tVar);
        } else {
            tVar.f۲۱۴۰b = i5;
        }
        return b3;
    }

    public final byte a(long j3) {
        p۰۳۶k0.c.K(this.f۲۰۹۸i, j3, 1L);
        t tVar = this.f۲۰۹۷h;
        if (tVar == null) {
            p۰۴۵m2.j.c(null);
            throw null;
        }
        long j4 = this.f۲۰۹۸i;
        if (j4 - j3 < j3) {
            while (j4 > j3) {
                tVar = tVar.f۲۱۴۵g;
                p۰۴۵m2.j.c(tVar);
                j4 -= (long) (tVar.f۲۱۴۱c - tVar.f۲۱۴۰b);
            }
            return tVar.f۲۱۳۹a[(int) ((((long) tVar.f۲۱۴۰b) + j3) - j4)];
        }
        long j5 = 0;
        while (true) {
            int i3 = tVar.f۲۱۴۱c;
            int i4 = tVar.f۲۱۴۰b;
            long j6 = ((long) (i3 - i4)) + j5;
            if (j6 > j3) {
                return tVar.f۲۱۳۹a[(int) ((((long) i4) + j3) - j5)];
            }
            tVar = tVar.f۲۱۴۴f;
            p۰۴۵m2.j.c(tVar);
            j5 = j6;
        }
    }

    public final long b(c cVar) {
        int i3;
        p۰۴۵m2.j.f(cVar, "targetBytes");
        t tVar = this.f۲۰۹۷h;
        if (tVar == null) {
            return -1L;
        }
        long j3 = this.f۲۰۹۸i;
        long j4 = 0;
        byte[] bArr = cVar.f۲۱۰۰h;
        if (j3 < 0) {
            while (j3 > 0) {
                tVar = tVar.f۲۱۴۵g;
                p۰۴۵m2.j.c(tVar);
                j3 -= (long) (tVar.f۲۱۴۱c - tVar.f۲۱۴۰b);
            }
            if (bArr.length == 2) {
                byte b3 = bArr[0];
                byte b4 = bArr[1];
                while (j3 < this.f۲۰۹۸i) {
                    i3 = (int) ((((long) tVar.f۲۱۴۰b) + j4) - j3);
                    int i4 = tVar.f۲۱۴۱c;
                    while (i3 < i4) {
                        byte b5 = tVar.f۲۱۳۹a[i3];
                        if (b5 != b3 && b5 != b4) {
                            i3++;
                        }
                    }
                    j4 = ((long) (tVar.f۲۱۴۱c - tVar.f۲۱۴۰b)) + j3;
                    tVar = tVar.f۲۱۴۴f;
                    p۰۴۵m2.j.c(tVar);
                    j3 = j4;
                }
                return -1L;
            }
            while (j3 < this.f۲۰۹۸i) {
                i3 = (int) ((((long) tVar.f۲۱۴۰b) + j4) - j3);
                int i5 = tVar.f۲۱۴۱c;
                while (i3 < i5) {
                    byte b6 = tVar.f۲۱۳۹a[i3];
                    for (byte b7 : bArr) {
                        if (b6 != b7) {
                        }
                    }
                    i3++;
                }
                j4 = ((long) (tVar.f۲۱۴۱c - tVar.f۲۱۴۰b)) + j3;
                tVar = tVar.f۲۱۴۴f;
                p۰۴۵m2.j.c(tVar);
                j3 = j4;
            }
            return -1L;
        }
        j3 = 0;
        while (true) {
            long j5 = ((long) (tVar.f۲۱۴۱c - tVar.f۲۱۴۰b)) + j3;
            if (j5 > 0) {
                break;
            }
            tVar = tVar.f۲۱۴۴f;
            p۰۴۵m2.j.c(tVar);
            j3 = j5;
        }
        if (bArr.length == 2) {
            byte b8 = bArr[0];
            byte b9 = bArr[1];
            while (j3 < this.f۲۰۹۸i) {
                i3 = (int) ((((long) tVar.f۲۱۴۰b) + j4) - j3);
                int i6 = tVar.f۲۱۴۱c;
                while (i3 < i6) {
                    byte b10 = tVar.f۲۱۳۹a[i3];
                    if (b10 != b8 && b10 != b9) {
                        i3++;
                    }
                }
                j4 = ((long) (tVar.f۲۱۴۱c - tVar.f۲۱۴۰b)) + j3;
                tVar = tVar.f۲۱۴۴f;
                p۰۴۵m2.j.c(tVar);
                j3 = j4;
            }
            return -1L;
        }
        while (j3 < this.f۲۰۹۸i) {
            i3 = (int) ((((long) tVar.f۲۱۴۰b) + j4) - j3);
            int i7 = tVar.f۲۱۴۱c;
            while (i3 < i7) {
                byte b11 = tVar.f۲۱۳۹a[i3];
                for (byte b12 : bArr) {
                    if (b11 != b12) {
                    }
                }
                i3++;
            }
            j4 = ((long) (tVar.f۲۱۴۱c - tVar.f۲۱۴۰b)) + j3;
            tVar = tVar.f۲۱۴۴f;
            p۰۴۵m2.j.c(tVar);
            j3 = j4;
        }
        return -1L;
        return ((long) (i3 - tVar.f۲۱۴۰b)) + j3;
    }

    public final Object clone() {
        a aVar = new a();
        if (this.f۲۰۹۸i != 0) {
            t tVar = this.f۲۰۹۷h;
            p۰۴۵m2.j.c(tVar);
            t tVarC = tVar.c();
            aVar.f۲۰۹۷h = tVarC;
            tVarC.f۲۱۴۵g = tVarC;
            tVarC.f۲۱۴۴f = tVarC;
            for (t tVar2 = tVar.f۲۱۴۴f; tVar2 != tVar; tVar2 = tVar2.f۲۱۴۴f) {
                t tVar3 = tVarC.f۲۱۴۵g;
                p۰۴۵m2.j.c(tVar3);
                p۰۴۵m2.j.c(tVar2);
                tVar3.b(tVar2.c());
            }
            aVar.f۲۰۹۸i = this.f۲۰۹۸i;
        }
        return aVar;
    }

    public final boolean e(c cVar) {
        p۰۴۵m2.j.f(cVar, "bytes");
        byte[] bArr = cVar.f۲۱۰۰h;
        int length = bArr.length;
        if (length < 0 || this.f۲۰۹۸i < length || bArr.length < length) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (a(i3) != bArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                long j3 = this.f۲۰۹۸i;
                a aVar = (a) obj;
                if (j3 == aVar.f۲۰۹۸i) {
                    if (j3 != 0) {
                        t tVar = this.f۲۰۹۷h;
                        p۰۴۵m2.j.c(tVar);
                        t tVar2 = aVar.f۲۰۹۷h;
                        p۰۴۵m2.j.c(tVar2);
                        int i3 = tVar.f۲۱۴۰b;
                        int i4 = tVar2.f۲۱۴۰b;
                        long j4 = 0;
                        while (j4 < this.f۲۰۹۸i) {
                            long jMin = Math.min(tVar.f۲۱۴۱c - i3, tVar2.f۲۱۴۱c - i4);
                            long j5 = 0;
                            while (j5 < jMin) {
                                int i5 = i3 + 1;
                                byte b3 = tVar.f۲۱۳۹a[i3];
                                int i6 = i4 + 1;
                                if (b3 == tVar2.f۲۱۳۹a[i4]) {
                                    j5++;
                                    i4 = i6;
                                    i3 = i5;
                                }
                            }
                            if (i3 == tVar.f۲۱۴۱c) {
                                t tVar3 = tVar.f۲۱۴۴f;
                                p۰۴۵m2.j.c(tVar3);
                                i3 = tVar3.f۲۱۴۰b;
                                tVar = tVar3;
                            }
                            if (i4 == tVar2.f۲۱۴۱c) {
                                tVar2 = tVar2.f۲۱۴۴f;
                                p۰۴۵m2.j.c(tVar2);
                                i4 = tVar2.f۲۱۴۰b;
                            }
                            j4 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int f(byte[] bArr, int i3, int i4) {
        p۰۴۵m2.j.f(bArr, "sink");
        p۰۳۶k0.c.K(bArr.length, i3, i4);
        t tVar = this.f۲۰۹۷h;
        if (tVar == null) {
            return -1;
        }
        int iMin = Math.min(i4, tVar.f۲۱۴۱c - tVar.f۲۱۴۰b);
        int i5 = tVar.f۲۱۴۰b;
        Z1.m.X(i3, i5, i5 + iMin, tVar.f۲۱۳۹a, bArr);
        int i6 = tVar.f۲۱۴۰b + iMin;
        tVar.f۲۱۴۰b = i6;
        this.f۲۰۹۸i -= (long) iMin;
        if (i6 == tVar.f۲۱۴۱c) {
            this.f۲۰۹۷h = tVar.a();
            u.a(tVar);
        }
        return iMin;
    }

    public final byte[] g(long j3) throws EOFException {
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (this.f۲۰۹۸i < j3) {
            throw new EOFException();
        }
        int i3 = (int) j3;
        byte[] bArr = new byte[i3];
        int i4 = 0;
        while (i4 < i3) {
            int iF = f(bArr, i4, i3 - i4);
            if (iF == -1) {
                throw new EOFException();
            }
            i4 += iF;
        }
        return bArr;
    }

    public final int hashCode() {
        t tVar = this.f۲۰۹۷h;
        if (tVar == null) {
            return 0;
        }
        int i3 = 1;
        do {
            int i4 = tVar.f۲۱۴۱c;
            for (int i5 = tVar.f۲۱۴۰b; i5 < i4; i5++) {
                i3 = (i3 * 31) + tVar.f۲۱۳۹a[i5];
            }
            tVar = tVar.f۲۱۴۴f;
            p۰۴۵m2.j.c(tVar);
        } while (tVar != this.f۲۰۹۷h);
        return i3;
    }

    public final c i(long j3) throws EOFException {
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (this.f۲۰۹۸i < j3) {
            throw new EOFException();
        }
        if (j3 < 4096) {
            return new c(g(j3));
        }
        c cVarZ = z((int) j3);
        r(j3);
        return cVarZ;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final int j() throws EOFException {
        if (this.f۲۰۹۸i < 4) {
            throw new EOFException();
        }
        t tVar = this.f۲۰۹۷h;
        p۰۴۵m2.j.c(tVar);
        int i3 = tVar.f۲۱۴۰b;
        int i4 = tVar.f۲۱۴۱c;
        if (i4 - i3 < 4) {
            return ((P() & 255) << 24) | ((P() & 255) << 16) | ((P() & 255) << 8) | (P() & 255);
        }
        byte[] bArr = tVar.f۲۱۳۹a;
        int i5 = i3 + 3;
        int i6 = ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 2] & 255) << 8);
        int i7 = i3 + 4;
        int i8 = i6 | (bArr[i5] & 255);
        this.f۲۰۹۸i -= 4;
        if (i7 == i4) {
            this.f۲۰۹۷h = tVar.a();
            u.a(tVar);
        } else {
            tVar.f۲۱۴۰b = i7;
        }
        return i8;
    }

    public final short k() throws EOFException {
        short sP;
        if (this.f۲۰۹۸i < 2) {
            throw new EOFException();
        }
        t tVar = this.f۲۰۹۷h;
        p۰۴۵m2.j.c(tVar);
        int i3 = tVar.f۲۱۴۰b;
        int i4 = tVar.f۲۱۴۱c;
        if (i4 - i3 < 2) {
            sP = (short) (((P() & 255) << 8) | (P() & 255));
        } else {
            int i5 = i3 + 1;
            byte[] bArr = tVar.f۲۱۳۹a;
            int i6 = (bArr[i3] & 255) << 8;
            int i7 = i3 + 2;
            int i8 = (bArr[i5] & 255) | i6;
            this.f۲۰۹۸i -= 2;
            if (i7 == i4) {
                this.f۲۰۹۷h = tVar.a();
                u.a(tVar);
            } else {
                tVar.f۲۱۴۰b = i7;
            }
            sP = (short) i8;
        }
        return (short) (((sP & 255) << 8) | ((65280 & sP) >>> 8));
    }

    @Override // F2.b
    public final long l() throws EOFException {
        long j3;
        if (this.f۲۰۹۸i < 8) {
            throw new EOFException();
        }
        t tVar = this.f۲۰۹۷h;
        p۰۴۵m2.j.c(tVar);
        int i3 = tVar.f۲۱۴۰b;
        int i4 = tVar.f۲۱۴۱c;
        if (i4 - i3 < 8) {
            j3 = ((((long) j()) & 4294967295L) << 32) | (4294967295L & ((long) j()));
        } else {
            byte[] bArr = tVar.f۲۱۳۹a;
            int i5 = i3 + 7;
            long j4 = ((((long) bArr[i3]) & 255) << 56) | ((((long) bArr[i3 + 1]) & 255) << 48) | ((((long) bArr[i3 + 2]) & 255) << 40) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 24) | ((((long) bArr[i3 + 5]) & 255) << 16) | ((((long) bArr[i3 + 6]) & 255) << 8);
            int i6 = i3 + 8;
            long j5 = j4 | (((long) bArr[i5]) & 255);
            this.f۲۰۹۸i -= 8;
            if (i6 == i4) {
                this.f۲۰۹۷h = tVar.a();
                u.a(tVar);
            } else {
                tVar.f۲۱۴۰b = i6;
            }
            j3 = j5;
        }
        return ((j3 & 255) << 56) | (((-72057594037927936L) & j3) >>> 56) | ((71776119061217280L & j3) >>> 40) | ((280375465082880L & j3) >>> 24) | ((1095216660480L & j3) >>> 8) | ((4278190080L & j3) << 8) | ((16711680 & j3) << 24) | ((65280 & j3) << 40);
    }

    public final String m(long j3) throws EOFException {
        Charset charset = p۰۷۱u2.a.f۱۱۶۰۰a;
        p۰۴۵m2.j.f(charset, "charset");
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (this.f۲۰۹۸i < j3) {
            throw new EOFException();
        }
        if (j3 == 0) {
            return "";
        }
        t tVar = this.f۲۰۹۷h;
        p۰۴۵m2.j.c(tVar);
        int i3 = tVar.f۲۱۴۰b;
        if (((long) i3) + j3 > tVar.f۲۱۴۱c) {
            return new String(g(j3), charset);
        }
        int i4 = (int) j3;
        String str = new String(tVar.f۲۱۳۹a, i3, i4, charset);
        int i5 = tVar.f۲۱۴۰b + i4;
        tVar.f۲۱۴۰b = i5;
        this.f۲۰۹۸i -= j3;
        if (i5 == tVar.f۲۱۴۱c) {
            this.f۲۰۹۷h = tVar.a();
            u.a(tVar);
        }
        return str;
    }

    @Override // F2.x
    public final long n(a aVar, long j3) {
        p۰۴۵m2.j.f(aVar, "sink");
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        long j4 = this.f۲۰۹۸i;
        if (j4 == 0) {
            return -1L;
        }
        if (j3 > j4) {
            j3 = j4;
        }
        aVar.q(this, j3);
        return j3;
    }

    @Override // F2.w
    public final void q(a aVar, long j3) {
        t tVarB;
        p۰۴۵m2.j.f(aVar, "source");
        if (aVar == this) {
            throw new IllegalArgumentException("source == this".toString());
        }
        p۰۳۶k0.c.K(aVar.f۲۰۹۸i, 0L, j3);
        while (j3 > 0) {
            t tVar = aVar.f۲۰۹۷h;
            p۰۴۵m2.j.c(tVar);
            int i3 = tVar.f۲۱۴۱c;
            t tVar2 = aVar.f۲۰۹۷h;
            p۰۴۵m2.j.c(tVar2);
            long j4 = i3 - tVar2.f۲۱۴۰b;
            int i4 = 0;
            if (j3 < j4) {
                t tVar3 = this.f۲۰۹۷h;
                t tVar4 = tVar3 != null ? tVar3.f۲۱۴۵g : null;
                if (tVar4 != null && tVar4.f۲۱۴۳e) {
                    if ((((long) tVar4.f۲۱۴۱c) + j3) - ((long) (tVar4.f۲۱۴۲d ? 0 : tVar4.f۲۱۴۰b)) <= 8192) {
                        t tVar5 = aVar.f۲۰۹۷h;
                        p۰۴۵m2.j.c(tVar5);
                        tVar5.d(tVar4, (int) j3);
                        aVar.f۲۰۹۸i -= j3;
                        this.f۲۰۹۸i += j3;
                        return;
                    }
                }
                t tVar6 = aVar.f۲۰۹۷h;
                p۰۴۵m2.j.c(tVar6);
                int i5 = (int) j3;
                if (i5 <= 0 || i5 > tVar6.f۲۱۴۱c - tVar6.f۲۱۴۰b) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i5 >= 1024) {
                    tVarB = tVar6.c();
                } else {
                    tVarB = u.b();
                    int i6 = tVar6.f۲۱۴۰b;
                    Z1.m.X(0, i6, i6 + i5, tVar6.f۲۱۳۹a, tVarB.f۲۱۳۹a);
                }
                tVarB.f۲۱۴۱c = tVarB.f۲۱۴۰b + i5;
                tVar6.f۲۱۴۰b += i5;
                t tVar7 = tVar6.f۲۱۴۵g;
                p۰۴۵m2.j.c(tVar7);
                tVar7.b(tVarB);
                aVar.f۲۰۹۷h = tVarB;
            }
            t tVar8 = aVar.f۲۰۹۷h;
            p۰۴۵m2.j.c(tVar8);
            long j5 = tVar8.f۲۱۴۱c - tVar8.f۲۱۴۰b;
            aVar.f۲۰۹۷h = tVar8.a();
            t tVar9 = this.f۲۰۹۷h;
            if (tVar9 == null) {
                this.f۲۰۹۷h = tVar8;
                tVar8.f۲۱۴۵g = tVar8;
                tVar8.f۲۱۴۴f = tVar8;
            } else {
                t tVar10 = tVar9.f۲۱۴۵g;
                p۰۴۵m2.j.c(tVar10);
                tVar10.b(tVar8);
                t tVar11 = tVar8.f۲۱۴۵g;
                if (tVar11 == tVar8) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                p۰۴۵m2.j.c(tVar11);
                if (tVar11.f۲۱۴۳e) {
                    int i7 = tVar8.f۲۱۴۱c - tVar8.f۲۱۴۰b;
                    t tVar12 = tVar8.f۲۱۴۵g;
                    p۰۴۵m2.j.c(tVar12);
                    int i8 = 8192 - tVar12.f۲۱۴۱c;
                    t tVar13 = tVar8.f۲۱۴۵g;
                    p۰۴۵m2.j.c(tVar13);
                    if (!tVar13.f۲۱۴۲d) {
                        t tVar14 = tVar8.f۲۱۴۵g;
                        p۰۴۵m2.j.c(tVar14);
                        i4 = tVar14.f۲۱۴۰b;
                    }
                    if (i7 <= i8 + i4) {
                        t tVar15 = tVar8.f۲۱۴۵g;
                        p۰۴۵m2.j.c(tVar15);
                        tVar8.d(tVar15, i7);
                        tVar8.a();
                        u.a(tVar8);
                    }
                }
            }
            aVar.f۲۰۹۸i -= j5;
            this.f۲۰۹۸i += j5;
            j3 -= j5;
        }
    }

    @Override // F2.b
    public final void r(long j3) throws EOFException {
        while (j3 > 0) {
            t tVar = this.f۲۰۹۷h;
            if (tVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j3, tVar.f۲۱۴۱c - tVar.f۲۱۴۰b);
            long j4 = iMin;
            this.f۲۰۹۸i -= j4;
            j3 -= j4;
            int i3 = tVar.f۲۱۴۰b + iMin;
            tVar.f۲۱۴۰b = i3;
            if (i3 == tVar.f۲۱۴۱c) {
                this.f۲۰۹۷h = tVar.a();
                u.a(tVar);
            }
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        p۰۴۵m2.j.f(byteBuffer, "sink");
        t tVar = this.f۲۰۹۷h;
        if (tVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), tVar.f۲۱۴۱c - tVar.f۲۱۴۰b);
        byteBuffer.put(tVar.f۲۱۳۹a, tVar.f۲۱۴۰b, iMin);
        int i3 = tVar.f۲۱۴۰b + iMin;
        tVar.f۲۱۴۰b = i3;
        this.f۲۰۹۸i -= (long) iMin;
        if (i3 == tVar.f۲۱۴۱c) {
            this.f۲۰۹۷h = tVar.a();
            u.a(tVar);
        }
        return iMin;
    }

    public final String toString() {
        long j3 = this.f۲۰۹۸i;
        if (j3 <= 2147483647L) {
            return z((int) j3).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f۲۰۹۸i).toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        p۰۴۵m2.j.f(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i3 = iRemaining;
        while (i3 > 0) {
            t tVarA = A(1);
            int iMin = Math.min(i3, 8192 - tVarA.f۲۱۴۱c);
            byteBuffer.get(tVarA.f۲۱۳۹a, tVarA.f۲۱۴۱c, iMin);
            i3 -= iMin;
            tVarA.f۲۱۴۱c += iMin;
        }
        this.f۲۰۹۸i += (long) iRemaining;
        return iRemaining;
    }

    public final c z(int i3) {
        if (i3 == 0) {
            return c.f۲۰۹۹k;
        }
        p۰۳۶k0.c.K(this.f۲۰۹۸i, 0L, i3);
        t tVar = this.f۲۰۹۷h;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            p۰۴۵m2.j.c(tVar);
            int i7 = tVar.f۲۱۴۱c;
            int i8 = tVar.f۲۱۴۰b;
            if (i7 == i8) {
                throw new AssertionError("s.limit == s.pos");
            }
            i5 += i7 - i8;
            i6++;
            tVar = tVar.f۲۱۴۴f;
        }
        byte[][] bArr = new byte[i6][];
        int[] iArr = new int[i6 * 2];
        t tVar2 = this.f۲۰۹۷h;
        int i9 = 0;
        while (i4 < i3) {
            p۰۴۵m2.j.c(tVar2);
            bArr[i9] = tVar2.f۲۱۳۹a;
            i4 += tVar2.f۲۱۴۱c - tVar2.f۲۱۴۰b;
            iArr[i9] = Math.min(i4, i3);
            iArr[i9 + i6] = tVar2.f۲۱۴۰b;
            tVar2.f۲۱۴۲d = true;
            i9++;
            tVar2 = tVar2.f۲۱۴۴f;
        }
        return new v(bArr, iArr);
    }

    @Override // F2.b
    public final a I() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, F2.w
    public final void close() {
    }

    @Override // F2.w, java.io.Flushable
    public final void flush() {
    }
}
