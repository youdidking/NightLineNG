package I;

import B.C۰۰۱۸o;
import H.C۰۱۸۱d;
import H.C۰۲۱۴u;
import H.InterfaceC۰۱۸۳e;
import H.J0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class H extends p۰۳۶k0.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۳۳۴۷k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۳۳۴۹m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۳۳۵۱o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f۳۳۵۲p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f۳۳۵۳q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public G[] f۳۳۴۶j = new G[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f۳۳۴۸l = new int[16];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object[] f۳۳۵۰n = new Object[16];

    public static final int C0(H h3, int i3) {
        h3.getClass();
        if (i3 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i3);
    }

    public final void D0() {
        this.f۳۳۴۷k = 0;
        this.f۳۳۴۹m = 0;
        Z1.m.f0(this.f۳۳۵۰n, 0, this.f۳۳۵۱o);
        this.f۳۳۵۱o = 0;
    }

    public final void E0(InterfaceC۰۱۸۳e r6, J0 j3, C۰۲۱۴u r8) {
        H h3;
        int i3;
        if (G0()) {
            C۰۰۱۸o r3 = new C۰۰۱۸o(this);
            do {
                h3 = (H) r3.f۳۳۰e;
                G g3 = h3.f۳۳۴۶j[r3.f۳۲۷b];
                p۰۴۵m2.j.c(g3);
                g3.a(r3, r6, j3, r8);
                int i4 = r3.f۳۲۷b;
                if (i4 >= h3.f۳۳۴۷k) {
                    break;
                }
                G g4 = h3.f۳۳۴۶j[i4];
                p۰۴۵m2.j.c(g4);
                r3.f۳۲۸c += g4.f۳۳۴۴a;
                r3.f۳۲۹d += g4.f۳۳۴۵b;
                i3 = r3.f۳۲۷b + 1;
                r3.f۳۲۷b = i3;
            } while (i3 < h3.f۳۳۴۷k);
        }
        D0();
    }

    public final boolean F0() {
        return this.f۳۳۴۷k == 0;
    }

    public final boolean G0() {
        return this.f۳۳۴۷k != 0;
    }

    public final G H0() {
        G g3 = this.f۳۳۴۶j[this.f۳۳۴۷k - 1];
        p۰۴۵m2.j.c(g3);
        return g3;
    }

    public final void I0(G g3) {
        int i3 = g3.f۳۳۴۴a;
        int i4 = g3.f۳۳۴۵b;
        if (i3 == 0 && i4 == 0) {
            J0(g3);
            return;
        }
        C۰۱۸۱d.X("Cannot push " + g3 + " without arguments because it expects " + i3 + " ints and " + i4 + " objects.");
        throw null;
    }

    public final void J0(G g3) {
        this.f۳۳۵۲p = 0;
        this.f۳۳۵۳q = 0;
        int i3 = this.f۳۳۴۷k;
        G[] gArr = this.f۳۳۴۶j;
        if (i3 == gArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(gArr, i3 + (i3 > 1024 ? 1024 : i3));
            p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f۳۳۴۶j = (G[]) objArrCopyOf;
        }
        int i4 = this.f۳۳۴۹m + g3.f۳۳۴۴a;
        int[] iArr = this.f۳۳۴۸l;
        int length = iArr.length;
        if (i4 > length) {
            int i5 = length + (length > 1024 ? 1024 : length);
            if (i5 >= i4) {
                i4 = i5;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            p۰۴۵m2.j.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f۳۳۴۸l = iArrCopyOf;
        }
        int i6 = this.f۳۳۵۱o;
        int i7 = g3.f۳۳۴۵b;
        int i8 = i6 + i7;
        Object[] objArr = this.f۳۳۵۰n;
        int length2 = objArr.length;
        if (i8 > length2) {
            int i9 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i9 >= i8) {
                i8 = i9;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i8);
            p۰۴۵m2.j.e(objArrCopyOf2, "copyOf(this, newSize)");
            this.f۳۳۵۰n = objArrCopyOf2;
        }
        G[] gArr2 = this.f۳۳۴۶j;
        int i10 = this.f۳۳۴۷k;
        this.f۳۳۴۷k = i10 + 1;
        gArr2[i10] = g3;
        this.f۳۳۴۹m += g3.f۳۳۴۴a;
        this.f۳۳۵۱o += i7;
    }
}
