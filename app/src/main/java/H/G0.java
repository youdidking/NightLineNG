package H;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0 f۲۶۰۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f۲۶۰۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۲۶۰۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f۲۶۰۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۲۶۰۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۲۶۰۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۲۶۱۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۶۱۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۲۶۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final P f۲۶۱۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۲۶۱۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۲۶۱۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۲۶۱۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۲۶۱۷n;

    public G0(H0 h1) {
        this.f۲۶۰۴a = h1;
        this.f۲۶۰۵b = h1.f۲۶۲۱h;
        int i3 = h1.f۲۶۲۲i;
        this.f۲۶۰۶c = i3;
        this.f۲۶۰۷d = h1.f۲۶۲۳j;
        this.f۲۶۰۸e = h1.f۲۶۲۴k;
        this.f۲۶۱۱h = i3;
        this.f۲۶۱۲i = -1;
        this.f۲۶۱۳j = new P();
    }

    public final C۰۱۷۹c a(int i3) {
        ArrayList arrayList = this.f۲۶۰۴a.f۲۶۲۸o;
        int iU = C۰۱۸۱d.U(arrayList, i3, this.f۲۶۰۶c);
        if (iU >= 0) {
            return (C۰۱۷۹c) arrayList.get(iU);
        }
        C۰۱۷۹c r3 = new C۰۱۷۹c(i3);
        arrayList.add(-(iU + 1), r3);
        return r3;
    }

    public final Object b(int[] iArr, int i3) {
        int iA;
        if (!C۰۱۸۱d.k(iArr, i3)) {
            return C۰۱۹۹m.f۲۷۷۱a;
        }
        int i4 = i3 * 5;
        if (i4 >= iArr.length) {
            iA = iArr.length;
        } else {
            iA = C۰۱۸۱d.A(iArr[i4 + 1] >> 29) + iArr[i4 + 4];
        }
        return this.f۲۶۰۷d[iA];
    }

    public final void c() {
        int i3;
        this.f۲۶۰۹f = true;
        H0 h1 = this.f۲۶۰۴a;
        h1.getClass();
        if (this.f۲۶۰۴a != h1 || (i3 = h1.f۲۶۲۵l) <= 0) {
            C۰۱۸۱d.y("Unexpected reader close()");
            throw null;
        }
        h1.f۲۶۲۵l = i3 - 1;
    }

    public final void d() {
        if (this.f۲۶۱۴k == 0) {
            if (!(this.f۲۶۱۰g == this.f۲۶۱۱h)) {
                C۰۱۸۱d.y("endGroup() not called at the end of a group");
                throw null;
            }
            int i3 = this.f۲۶۱۲i;
            int[] iArr = this.f۲۶۰۵b;
            int iP = C۰۱۸۱d.p(iArr, i3);
            this.f۲۶۱۲i = iP;
            int i4 = this.f۲۶۰۶c;
            this.f۲۶۱۱h = iP < 0 ? i4 : C۰۱۸۱d.j(iArr, iP) + iP;
            int iA = this.f۲۶۱۳j.a();
            if (iA < 0) {
                this.f۲۶۱۵l = 0;
                this.f۲۶۱۶m = 0;
            } else {
                this.f۲۶۱۵l = iA;
                this.f۲۶۱۶m = iP >= i4 - 1 ? this.f۲۶۰۸e : C۰۱۸۱d.i(iArr, iP + 1);
            }
        }
    }

    public final Object e() {
        int i3 = this.f۲۶۱۰g;
        if (i3 < this.f۲۶۱۱h) {
            return b(this.f۲۶۰۵b, i3);
        }
        return 0;
    }

    public final int f() {
        int i3 = this.f۲۶۱۰g;
        if (i3 >= this.f۲۶۱۱h) {
            return 0;
        }
        return this.f۲۶۰۵b[i3 * 5];
    }

    public final Object g(int i3, int i4) {
        int[] iArr = this.f۲۶۰۵b;
        int iR = C۰۱۸۱d.r(iArr, i3);
        int i5 = i3 + 1;
        int i6 = iR + i4;
        return i6 < (i5 < this.f۲۶۰۶c ? iArr[(i5 * 5) + 4] : this.f۲۶۰۸e) ? this.f۲۶۰۷d[i6] : C۰۱۹۹m.f۲۷۷۱a;
    }

    public final Object h() {
        int i3;
        if (this.f۲۶۱۴k > 0 || (i3 = this.f۲۶۱۵l) >= this.f۲۶۱۶m) {
            this.f۲۶۱۷n = false;
            return C۰۱۹۹m.f۲۷۷۱a;
        }
        this.f۲۶۱۷n = true;
        this.f۲۶۱۵l = i3 + 1;
        return this.f۲۶۰۷d[i3];
    }

    public final Object i(int i3) {
        int[] iArr = this.f۲۶۰۵b;
        if (!C۰۱۸۱d.m(iArr, i3)) {
            return null;
        }
        if (!C۰۱۸۱d.m(iArr, i3)) {
            return C۰۱۹۹m.f۲۷۷۱a;
        }
        return this.f۲۶۰۷d[iArr[(i3 * 5) + 4]];
    }

    public final Object j(int[] iArr, int i3) {
        if (!C۰۱۸۱d.l(iArr, i3)) {
            return null;
        }
        int i4 = i3 * 5;
        return this.f۲۶۰۷d[C۰۱۸۱d.A(iArr[i4 + 1] >> 30) + iArr[i4 + 4]];
    }

    public final void k(int i3) {
        if (!(this.f۲۶۱۴k == 0)) {
            C۰۱۸۱d.y("Cannot reposition while in an empty region");
            throw null;
        }
        this.f۲۶۱۰g = i3;
        int[] iArr = this.f۲۶۰۵b;
        int i4 = this.f۲۶۰۶c;
        int iP = i3 < i4 ? C۰۱۸۱d.p(iArr, i3) : -1;
        this.f۲۶۱۲i = iP;
        if (iP < 0) {
            this.f۲۶۱۱h = i4;
        } else {
            this.f۲۶۱۱h = C۰۱۸۱d.j(iArr, iP) + iP;
        }
        this.f۲۶۱۵l = 0;
        this.f۲۶۱۶m = 0;
    }

    public final int l() {
        if (!(this.f۲۶۱۴k == 0)) {
            C۰۱۸۱d.y("Cannot skip while in an empty region");
            throw null;
        }
        int i3 = this.f۲۶۱۰g;
        int[] iArr = this.f۲۶۰۵b;
        int iO = C۰۱۸۱d.m(iArr, i3) ? 1 : C۰۱۸۱d.o(iArr, this.f۲۶۱۰g);
        int i4 = this.f۲۶۱۰g;
        this.f۲۶۱۰g = C۰۱۸۱d.j(iArr, i4) + i4;
        return iO;
    }

    public final void m() {
        if (!(this.f۲۶۱۴k == 0)) {
            C۰۱۸۱d.y("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.f۲۶۱۰g = this.f۲۶۱۱h;
        this.f۲۶۱۵l = 0;
        this.f۲۶۱۶m = 0;
    }

    public final void n() {
        if (this.f۲۶۱۴k <= 0) {
            int i3 = this.f۲۶۱۲i;
            int i4 = this.f۲۶۱۰g;
            int[] iArr = this.f۲۶۰۵b;
            if (!(C۰۱۸۱d.p(iArr, i4) == i3)) {
                C۰۱۸۱d.X("Invalid slot table detected");
                throw null;
            }
            int i5 = this.f۲۶۱۵l;
            int i6 = this.f۲۶۱۶m;
            P p3 = this.f۲۶۱۳j;
            if (i5 == 0 && i6 == 0) {
                i5 = -1;
            }
            p3.b(i5);
            this.f۲۶۱۲i = i4;
            this.f۲۶۱۱h = C۰۱۸۱d.j(iArr, i4) + i4;
            int i7 = i4 + 1;
            this.f۲۶۱۰g = i7;
            this.f۲۶۱۵l = C۰۱۸۱d.r(iArr, i4);
            this.f۲۶۱۶m = i4 >= this.f۲۶۰۶c - 1 ? this.f۲۶۰۸e : C۰۱۸۱d.i(iArr, i7);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.f۲۶۱۰g);
        sb.append(", key=");
        sb.append(f());
        sb.append(", parent=");
        sb.append(this.f۲۶۱۲i);
        sb.append(", end=");
        return A.k.j(sb, this.f۲۶۱۱h, ')');
    }
}
