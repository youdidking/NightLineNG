package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۷۳k extends c0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Logger f۷۳۷۷h = Logger.getLogger(C۰۴۷۳k.class.getName());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f۷۳۷۸i = q0.f۷۴۰۵e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G f۷۳۷۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f۷۳۸۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۷۳۸۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۷۳۸۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OutputStream f۷۳۸۳g;

    public C۰۴۷۳k(OutputStream outputStream, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i3, 20);
        this.f۷۳۸۰d = new byte[iMax];
        this.f۷۳۸۱e = iMax;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f۷۳۸۳g = outputStream;
    }

    public static int A(int i3, long j3) {
        return H((j3 >> 63) ^ (j3 << 1)) + D(i3);
    }

    public static int B(int i3, String str) {
        return C(str) + D(i3);
    }

    public static int C(String str) {
        int length;
        try {
            length = t0.b(str);
        } catch (s0 unused) {
            length = str.getBytes(AbstractC۰۴۸۴w.f۷۴۱۴a).length;
        }
        return F(length) + length;
    }

    public static int D(int i3) {
        return F(i3 << 3);
    }

    public static int E(int i3, int i4) {
        return F(i4) + D(i3);
    }

    public static int F(int i3) {
        if ((i3 & (-128)) == 0) {
            return 1;
        }
        if ((i3 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i3) == 0) {
            return 3;
        }
        return (i3 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int G(int i3, long j3) {
        return H(j3) + D(i3);
    }

    public static int H(long j3) {
        int i3;
        if (((-128) & j3) == 0) {
            return 1;
        }
        if (j3 < 0) {
            return 10;
        }
        if (((-34359738368L) & j3) != 0) {
            j3 >>>= 28;
            i3 = 6;
        } else {
            i3 = 2;
        }
        if (((-2097152) & j3) != 0) {
            i3 += 2;
            j3 >>>= 14;
        }
        return (j3 & (-16384)) != 0 ? i3 + 1 : i3;
    }

    public static int l(int i3) {
        return D(i3) + 1;
    }

    public static int m(int i3, C۰۴۶۹g r3) {
        return n(r3) + D(i3);
    }

    public static int n(C۰۴۶۹g r3) {
        int size = r3.size();
        return F(size) + size;
    }

    public static int o(int i3) {
        return D(i3) + 8;
    }

    public static int p(int i3, int i4) {
        return v(i4) + D(i3);
    }

    public static int q(int i3) {
        return D(i3) + 4;
    }

    public static int r(int i3) {
        return D(i3) + 8;
    }

    public static int s(int i3) {
        return D(i3) + 4;
    }

    public static int t(int i3, AbstractC۰۴۶۳a r3, X x3) {
        return r3.b(x3) + (D(i3) * 2);
    }

    public static int u(int i3, int i4) {
        return v(i4) + D(i3);
    }

    public static int v(int i3) {
        if (i3 >= 0) {
            return F(i3);
        }
        return 10;
    }

    public static int w(int i3, long j3) {
        return H(j3) + D(i3);
    }

    public static int x(int i3) {
        return D(i3) + 4;
    }

    public static int y(int i3) {
        return D(i3) + 8;
    }

    public static int z(int i3, int i4) {
        return F((i4 >> 31) ^ (i4 << 1)) + D(i3);
    }

    public final void I() throws IOException {
        this.f۷۳۸۳g.write(this.f۷۳۸۰d, 0, this.f۷۳۸۲f);
        this.f۷۳۸۲f = 0;
    }

    public final void J(int i3) throws IOException {
        if (this.f۷۳۸۱e - this.f۷۳۸۲f < i3) {
            I();
        }
    }

    public final void K(String str, s0 s0Var) throws IOException {
        f۷۳۷۷h.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) s0Var);
        byte[] bytes = str.getBytes(AbstractC۰۴۸۴w.f۷۴۱۴a);
        try {
            d0(bytes.length);
            f(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e3) {
            throw new C۰۴۷۲j(e3);
        }
    }

    public final void L(byte b3) throws IOException {
        if (this.f۷۳۸۲f == this.f۷۳۸۱e) {
            I();
        }
        int i3 = this.f۷۳۸۲f;
        this.f۷۳۸۲f = i3 + 1;
        this.f۷۳۸۰d[i3] = b3;
    }

    public final void M(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.f۷۳۸۲f;
        int i6 = this.f۷۳۸۱e;
        int i7 = i6 - i5;
        byte[] bArr2 = this.f۷۳۸۰d;
        if (i7 >= i4) {
            System.arraycopy(bArr, i3, bArr2, i5, i4);
            this.f۷۳۸۲f += i4;
            return;
        }
        System.arraycopy(bArr, i3, bArr2, i5, i7);
        int i8 = i3 + i7;
        int i9 = i4 - i7;
        this.f۷۳۸۲f = i6;
        I();
        if (i9 > i6) {
            this.f۷۳۸۳g.write(bArr, i8, i9);
        } else {
            System.arraycopy(bArr, i8, bArr2, 0, i9);
            this.f۷۳۸۲f = i9;
        }
    }

    public final void N(int i3, boolean z3) throws IOException {
        J(11);
        i(i3, 0);
        byte b3 = z3 ? (byte) 1 : (byte) 0;
        int i4 = this.f۷۳۸۲f;
        this.f۷۳۸۲f = i4 + 1;
        this.f۷۳۸۰d[i4] = b3;
    }

    public final void O(int i3, byte[] bArr) throws IOException {
        d0(i3);
        M(bArr, 0, i3);
    }

    public final void P(int i3, C۰۴۶۹g r3) throws IOException {
        b0(i3, 2);
        Q(r3);
    }

    public final void Q(C۰۴۶۹g r3) throws IOException {
        d0(r3.size());
        f(r3.f۷۳۵۴i, r3.j(), r3.size());
    }

    public final void R(int i3, int i4) throws IOException {
        J(14);
        i(i3, 5);
        g(i4);
    }

    public final void S(int i3) throws IOException {
        J(4);
        g(i3);
    }

    public final void T(int i3, long j3) throws IOException {
        J(18);
        i(i3, 1);
        h(j3);
    }

    public final void U(long j3) throws IOException {
        J(8);
        h(j3);
    }

    public final void V(int i3, int i4) throws IOException {
        J(20);
        i(i3, 0);
        if (i4 >= 0) {
            j(i4);
        } else {
            k(i4);
        }
    }

    public final void W(int i3) throws IOException {
        if (i3 >= 0) {
            d0(i3);
        } else {
            f0(i3);
        }
    }

    public final void X(int i3, AbstractC۰۴۶۳a r3, X x3) throws IOException {
        b0(i3, 2);
        d0(r3.b(x3));
        x3.d(r3, this.f۷۳۷۹c);
    }

    public final void Y(AbstractC۰۴۶۳a r3) throws IOException {
        d0(((AbstractC۰۴۸۲u) r3).b(null));
        r3.c(this);
    }

    public final void Z(int i3, String str) throws IOException {
        b0(i3, 2);
        a0(str);
    }

    public final void a0(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iF = F(length);
            int i3 = iF + length;
            int i4 = this.f۷۳۸۱e;
            if (i3 > i4) {
                byte[] bArr = new byte[length];
                int iB = t0.f۷۴۱۳a.b(str, bArr, 0, length);
                d0(iB);
                M(bArr, 0, iB);
                return;
            }
            if (i3 > i4 - this.f۷۳۸۲f) {
                I();
            }
            int iF2 = F(str.length());
            int i5 = this.f۷۳۸۲f;
            byte[] bArr2 = this.f۷۳۸۰d;
            try {
                if (iF2 == iF) {
                    int i6 = i5 + iF2;
                    this.f۷۳۸۲f = i6;
                    int iB2 = t0.f۷۴۱۳a.b(str, bArr2, i6, i4 - i6);
                    this.f۷۳۸۲f = i5;
                    j((iB2 - i5) - iF2);
                    this.f۷۳۸۲f = iB2;
                } else {
                    int iB3 = t0.b(str);
                    j(iB3);
                    this.f۷۳۸۲f = t0.f۷۴۱۳a.b(str, bArr2, this.f۷۳۸۲f, iB3);
                }
            } catch (s0 e3) {
                this.f۷۳۸۲f = i5;
                throw e3;
            } catch (ArrayIndexOutOfBoundsException e4) {
                throw new C۰۴۷۲j(e4);
            }
        } catch (s0 e5) {
            K(str, e5);
        }
    }

    public final void b0(int i3, int i4) throws IOException {
        d0((i3 << 3) | i4);
    }

    public final void c0(int i3, int i4) throws IOException {
        J(20);
        i(i3, 0);
        j(i4);
    }

    public final void d0(int i3) throws IOException {
        J(5);
        j(i3);
    }

    public final void e0(int i3, long j3) throws IOException {
        J(20);
        i(i3, 0);
        k(j3);
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    public final void f(byte[] bArr, int i3, int i4) throws IOException {
        M(bArr, i3, i4);
    }

    public final void f0(long j3) throws IOException {
        J(10);
        k(j3);
    }

    public final void g(int i3) {
        int i4 = this.f۷۳۸۲f;
        int i5 = i4 + 1;
        this.f۷۳۸۲f = i5;
        byte[] bArr = this.f۷۳۸۰d;
        bArr[i4] = (byte) (i3 & 255);
        int i6 = i4 + 2;
        this.f۷۳۸۲f = i6;
        bArr[i5] = (byte) ((i3 >> 8) & 255);
        int i7 = i4 + 3;
        this.f۷۳۸۲f = i7;
        bArr[i6] = (byte) ((i3 >> 16) & 255);
        this.f۷۳۸۲f = i4 + 4;
        bArr[i7] = (byte) ((i3 >> 24) & 255);
    }

    public final void h(long j3) {
        int i3 = this.f۷۳۸۲f;
        int i4 = i3 + 1;
        this.f۷۳۸۲f = i4;
        byte[] bArr = this.f۷۳۸۰d;
        bArr[i3] = (byte) (j3 & 255);
        int i5 = i3 + 2;
        this.f۷۳۸۲f = i5;
        bArr[i4] = (byte) ((j3 >> 8) & 255);
        int i6 = i3 + 3;
        this.f۷۳۸۲f = i6;
        bArr[i5] = (byte) ((j3 >> 16) & 255);
        int i7 = i3 + 4;
        this.f۷۳۸۲f = i7;
        bArr[i6] = (byte) (255 & (j3 >> 24));
        int i8 = i3 + 5;
        this.f۷۳۸۲f = i8;
        bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
        int i9 = i3 + 6;
        this.f۷۳۸۲f = i9;
        bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
        int i10 = i3 + 7;
        this.f۷۳۸۲f = i10;
        bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
        this.f۷۳۸۲f = i3 + 8;
        bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
    }

    public final void i(int i3, int i4) {
        j((i3 << 3) | i4);
    }

    public final void j(int i3) {
        boolean z3 = f۷۳۷۸i;
        byte[] bArr = this.f۷۳۸۰d;
        if (z3) {
            while ((i3 & (-128)) != 0) {
                int i4 = this.f۷۳۸۲f;
                this.f۷۳۸۲f = i4 + 1;
                q0.n(bArr, i4, (byte) ((i3 & 127) | 128));
                i3 >>>= 7;
            }
            int i5 = this.f۷۳۸۲f;
            this.f۷۳۸۲f = i5 + 1;
            q0.n(bArr, i5, (byte) i3);
            return;
        }
        while ((i3 & (-128)) != 0) {
            int i6 = this.f۷۳۸۲f;
            this.f۷۳۸۲f = i6 + 1;
            bArr[i6] = (byte) ((i3 & 127) | 128);
            i3 >>>= 7;
        }
        int i7 = this.f۷۳۸۲f;
        this.f۷۳۸۲f = i7 + 1;
        bArr[i7] = (byte) i3;
    }

    public final void k(long j3) {
        boolean z3 = f۷۳۷۸i;
        byte[] bArr = this.f۷۳۸۰d;
        if (z3) {
            while ((j3 & (-128)) != 0) {
                int i3 = this.f۷۳۸۲f;
                this.f۷۳۸۲f = i3 + 1;
                q0.n(bArr, i3, (byte) ((((int) j3) & 127) | 128));
                j3 >>>= 7;
            }
            int i4 = this.f۷۳۸۲f;
            this.f۷۳۸۲f = i4 + 1;
            q0.n(bArr, i4, (byte) j3);
            return;
        }
        while ((j3 & (-128)) != 0) {
            int i5 = this.f۷۳۸۲f;
            this.f۷۳۸۲f = i5 + 1;
            bArr[i5] = (byte) ((((int) j3) & 127) | 128);
            j3 >>>= 7;
        }
        int i6 = this.f۷۳۸۲f;
        this.f۷۳۸۲f = i6 + 1;
        bArr[i6] = (byte) j3;
    }
}
