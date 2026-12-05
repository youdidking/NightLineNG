package F2;

import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class v extends c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final transient byte[][] f۲۱۴۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final transient int[] f۲۱۵۰m;

    public v(byte[][] bArr, int[] iArr) {
        super(c.f۲۰۹۹k.f۲۱۰۰h);
        this.f۲۱۴۹l = bArr;
        this.f۲۱۵۰m = iArr;
    }

    @Override // F2.c
    public final int b() {
        return this.f۲۱۵۰m[this.f۲۱۴۹l.length - 1];
    }

    @Override // F2.c
    public final String c() {
        return new c(p()).c();
    }

    @Override // F2.c
    public final int d(int i3, byte[] bArr) {
        p۰۴۵m2.j.f(bArr, "other");
        return new c(p()).d(i3, bArr);
    }

    @Override // F2.c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.b() == b() && j(0, cVar, b())) {
                return true;
            }
        }
        return false;
    }

    @Override // F2.c
    public final byte[] f() {
        return p();
    }

    @Override // F2.c
    public final byte g(int i3) {
        byte[][] bArr = this.f۲۱۴۹l;
        int length = bArr.length - 1;
        int[] iArr = this.f۲۱۵۰m;
        p۰۳۶k0.c.K(iArr[length], i3, 1L);
        int iF = G2.a.f(this, i3);
        return bArr[iF][(i3 - (iF == 0 ? 0 : iArr[iF - 1])) + iArr[bArr.length + iF]];
    }

    @Override // F2.c
    public final int h(int i3, byte[] bArr) {
        p۰۴۵m2.j.f(bArr, "other");
        return new c(p()).h(i3, bArr);
    }

    @Override // F2.c
    public final int hashCode() {
        int i3 = this.f۲۱۰۱i;
        if (i3 != 0) {
            return i3;
        }
        byte[][] bArr = this.f۲۱۴۹l;
        int length = bArr.length;
        int i4 = 0;
        int i5 = 1;
        int i6 = 0;
        while (i4 < length) {
            int[] iArr = this.f۲۱۵۰m;
            int i7 = iArr[length + i4];
            int i8 = iArr[i4];
            byte[] bArr2 = bArr[i4];
            int i9 = (i8 - i6) + i7;
            while (i7 < i9) {
                i5 = (i5 * 31) + bArr2[i7];
                i7++;
            }
            i4++;
            i6 = i8;
        }
        this.f۲۱۰۱i = i5;
        return i5;
    }

    @Override // F2.c
    public final boolean j(int i3, c cVar, int i4) {
        p۰۴۵m2.j.f(cVar, "other");
        if (i3 < 0 || i3 > b() - i4) {
            return false;
        }
        int i5 = i4 + i3;
        int iF = G2.a.f(this, i3);
        int i6 = 0;
        while (i3 < i5) {
            int[] iArr = this.f۲۱۵۰m;
            int i7 = iF == 0 ? 0 : iArr[iF - 1];
            int i8 = iArr[iF] - i7;
            byte[][] bArr = this.f۲۱۴۹l;
            int i9 = iArr[bArr.length + iF];
            int iMin = Math.min(i5, i8 + i7) - i3;
            if (!cVar.k(i6, bArr[iF], (i3 - i7) + i9, iMin)) {
                return false;
            }
            i6 += iMin;
            i3 += iMin;
            iF++;
        }
        return true;
    }

    @Override // F2.c
    public final boolean k(int i3, byte[] bArr, int i4, int i5) {
        p۰۴۵m2.j.f(bArr, "other");
        if (i3 < 0 || i3 > b() - i5 || i4 < 0 || i4 > bArr.length - i5) {
            return false;
        }
        int i6 = i5 + i3;
        int iF = G2.a.f(this, i3);
        while (i3 < i6) {
            int[] iArr = this.f۲۱۵۰m;
            int i7 = iF == 0 ? 0 : iArr[iF - 1];
            int i8 = iArr[iF] - i7;
            byte[][] bArr2 = this.f۲۱۴۹l;
            int i9 = iArr[bArr2.length + iF];
            int iMin = Math.min(i6, i8 + i7) - i3;
            if (!p۰۳۶k0.c.G((i3 - i7) + i9, i4, iMin, bArr2[iF], bArr)) {
                return false;
            }
            i4 += iMin;
            i3 += iMin;
            iF++;
        }
        return true;
    }

    @Override // F2.c
    public final c l(int i3, int i4) {
        if (i4 == -1234567890) {
            i4 = b();
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(A.k.e(i3, "beginIndex=", " < 0").toString());
        }
        if (i4 > b()) {
            StringBuilder sbL = A.k.l(i4, "endIndex=", " > length(");
            sbL.append(b());
            sbL.append(')');
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        int i5 = i4 - i3;
        if (i5 < 0) {
            throw new IllegalArgumentException(H.d(i4, "endIndex=", " < beginIndex=", i3).toString());
        }
        if (i3 == 0 && i4 == b()) {
            return this;
        }
        if (i3 == i4) {
            return c.f۲۰۹۹k;
        }
        int iF = G2.a.f(this, i3);
        int iF2 = G2.a.f(this, i4 - 1);
        byte[][] bArr = this.f۲۱۴۹l;
        byte[][] bArr2 = (byte[][]) Z1.m.e0(bArr, iF, iF2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f۲۱۵۰m;
        if (iF <= iF2) {
            int i6 = iF;
            int i7 = 0;
            while (true) {
                iArr[i7] = Math.min(iArr2[i6] - i3, i5);
                int i8 = i7 + 1;
                iArr[i7 + bArr2.length] = iArr2[bArr.length + i6];
                if (i6 == iF2) {
                    break;
                }
                i6++;
                i7 = i8;
            }
        }
        int i9 = iF != 0 ? iArr2[iF - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i3 - i9) + iArr[length];
        return new v(bArr2, iArr);
    }

    @Override // F2.c
    public final void o(a aVar, int i3) {
        p۰۴۵m2.j.f(aVar, "buffer");
        int iF = G2.a.f(this, 0);
        int i4 = 0;
        while (i4 < i3) {
            int[] iArr = this.f۲۱۵۰m;
            int i5 = iF == 0 ? 0 : iArr[iF - 1];
            int i6 = iArr[iF] - i5;
            byte[][] bArr = this.f۲۱۴۹l;
            int i7 = iArr[bArr.length + iF];
            int iMin = Math.min(i3, i6 + i5) - i4;
            int i8 = (i4 - i5) + i7;
            t tVar = new t(bArr[iF], i8, i8 + iMin, true);
            t tVar2 = aVar.f۲۰۹۷h;
            if (tVar2 == null) {
                tVar.f۲۱۴۵g = tVar;
                tVar.f۲۱۴۴f = tVar;
                aVar.f۲۰۹۷h = tVar;
            } else {
                t tVar3 = tVar2.f۲۱۴۵g;
                p۰۴۵m2.j.c(tVar3);
                tVar3.b(tVar);
            }
            i4 += iMin;
            iF++;
        }
        aVar.f۲۰۹۸i += (long) i3;
    }

    public final byte[] p() {
        byte[] bArr = new byte[b()];
        byte[][] bArr2 = this.f۲۱۴۹l;
        int length = bArr2.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            int[] iArr = this.f۲۱۵۰m;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            int i8 = i7 - i4;
            Z1.m.X(i5, i6, i6 + i8, bArr2[i3], bArr);
            i5 += i8;
            i3++;
            i4 = i7;
        }
        return bArr;
    }

    @Override // F2.c
    public final String toString() {
        return new c(p()).toString();
    }
}
