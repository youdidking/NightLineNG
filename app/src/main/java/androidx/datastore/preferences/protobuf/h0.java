package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h0 f۷۳۶۲f = new h0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f۷۳۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f۷۳۶۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f۷۳۶۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۷۳۶۶d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۷۳۶۷e;

    public h0(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.f۷۳۶۳a = i3;
        this.f۷۳۶۴b = iArr;
        this.f۷۳۶۵c = objArr;
        this.f۷۳۶۷e = z3;
    }

    public final void a(int i3) {
        int[] iArr = this.f۷۳۶۴b;
        if (i3 > iArr.length) {
            int i4 = this.f۷۳۶۳a;
            int i5 = (i4 / 2) + i4;
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.f۷۳۶۴b = Arrays.copyOf(iArr, i3);
            this.f۷۳۶۵c = Arrays.copyOf(this.f۷۳۶۵c, i3);
        }
    }

    public final int b() {
        int iG;
        int i3 = this.f۷۳۶۶d;
        if (i3 != -1) {
            return i3;
        }
        int iB = 0;
        for (int i4 = 0; i4 < this.f۷۳۶۳a; i4++) {
            int i5 = this.f۷۳۶۴b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                iG = C۰۴۷۳k.G(i6, ((Long) this.f۷۳۶۵c[i4]).longValue());
            } else if (i7 == 1) {
                ((Long) this.f۷۳۶۵c[i4]).getClass();
                iG = C۰۴۷۳k.r(i6);
            } else if (i7 != 2) {
                if (i7 == 3) {
                    iB = ((h0) this.f۷۳۶۵c[i4]).b() + (C۰۴۷۳k.D(i6) * 2) + iB;
                } else {
                    if (i7 != 5) {
                        throw new IllegalStateException(C۰۴۸۶y.b());
                    }
                    ((Integer) this.f۷۳۶۵c[i4]).getClass();
                    iG = C۰۴۷۳k.q(i6);
                }
            } else {
                iG = C۰۴۷۳k.m(i6, (C۰۴۶۹g) this.f۷۳۶۵c[i4]);
            }
            iB = iG + iB;
        }
        this.f۷۳۶۶d = iB;
        return iB;
    }

    public final void c(int i3, Object obj) {
        if (!this.f۷۳۶۷e) {
            throw new UnsupportedOperationException();
        }
        a(this.f۷۳۶۳a + 1);
        int[] iArr = this.f۷۳۶۴b;
        int i4 = this.f۷۳۶۳a;
        iArr[i4] = i3;
        this.f۷۳۶۵c[i4] = obj;
        this.f۷۳۶۳a = i4 + 1;
    }

    public final void d(G g3) throws IOException {
        if (this.f۷۳۶۳a == 0) {
            return;
        }
        g3.getClass();
        for (int i3 = 0; i3 < this.f۷۳۶۳a; i3++) {
            int i4 = this.f۷۳۶۴b[i3];
            Object obj = this.f۷۳۶۵c[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                g3.j(i5, ((Long) obj).longValue());
            } else if (i6 == 1) {
                g3.f(i5, ((Long) obj).longValue());
            } else if (i6 == 2) {
                g3.b(i5, (C۰۴۶۹g) obj);
            } else if (i6 == 3) {
                C۰۴۷۳k r3 = (C۰۴۷۳k) g3.f۷۲۸۰a;
                r3.b0(i5, 3);
                ((h0) obj).d(g3);
                r3.b0(i5, 4);
            } else {
                if (i6 != 5) {
                    throw new RuntimeException(C۰۴۸۶y.b());
                }
                g3.e(i5, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        int i3 = this.f۷۳۶۳a;
        if (i3 == h0Var.f۷۳۶۳a) {
            int[] iArr = this.f۷۳۶۴b;
            int[] iArr2 = h0Var.f۷۳۶۴b;
            for (int i4 = 0; i4 < i3; i4++) {
                if (iArr[i4] == iArr2[i4]) {
                }
            }
            Object[] objArr = this.f۷۳۶۵c;
            Object[] objArr2 = h0Var.f۷۳۶۵c;
            int i5 = this.f۷۳۶۳a;
            for (int i6 = 0; i6 < i5; i6++) {
                if (objArr[i6].equals(objArr2[i6])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.f۷۳۶۳a;
        int i4 = (527 + i3) * 31;
        int[] iArr = this.f۷۳۶۴b;
        int iHashCode = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = (i4 + i5) * 31;
        Object[] objArr = this.f۷۳۶۵c;
        int i8 = this.f۷۳۶۳a;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return i7 + iHashCode;
    }
}
