package H;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0 f۲۶۳۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f۲۶۳۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f۲۶۳۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f۲۶۳۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f۲۶۴۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p۰۳۱j.q f۲۶۴۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۲۶۴۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۶۴۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۲۶۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۲۶۴۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۲۶۴۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۲۶۴۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۲۶۴۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۲۶۴۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۲۶۵۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final P f۲۶۵۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final P f۲۶۵۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final P f۲۶۵۳r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f۲۶۵۴s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f۲۶۵۵t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f۲۶۵۶u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۲۶۵۷v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public B.X f۲۶۵۸w;

    public J0(H0 h1) {
        this.f۲۶۳۶a = h1;
        int[] iArr = h1.f۲۶۲۱h;
        this.f۲۶۳۷b = iArr;
        Object[] objArr = h1.f۲۶۲۳j;
        this.f۲۶۳۸c = objArr;
        this.f۲۶۳۹d = h1.f۲۶۲۸o;
        this.f۲۶۴۰e = h1.f۲۶۲۹p;
        this.f۲۶۴۱f = h1.f۲۶۳۰q;
        int i3 = h1.f۲۶۲۲i;
        this.f۲۶۴۲g = i3;
        this.f۲۶۴۳h = (iArr.length / 5) - i3;
        int i4 = h1.f۲۶۲۴k;
        this.f۲۶۴۶k = i4;
        this.f۲۶۴۷l = objArr.length - i4;
        this.f۲۶۴۸m = i3;
        this.f۲۶۵۱p = new P();
        this.f۲۶۵۲q = new P();
        this.f۲۶۵۳r = new P();
        this.f۲۶۵۵t = i3;
        this.f۲۶۵۶u = -1;
    }

    public static int h(int i3, int i4, int i5, int i6) {
        return i3 > i4 ? -(((i6 - i5) - i3) + 1) : i3;
    }

    public static void u(J0 j3) {
        int i3 = j3.f۲۶۵۶u;
        int iP = j3.p(i3);
        int[] iArr = j3.f۲۶۳۷b;
        int i4 = (iP * 5) + 1;
        int i5 = iArr[i4];
        if ((i5 & 134217728) != 0) {
            return;
        }
        iArr[i4] = i5 | 134217728;
        if (C۰۱۸۱d.h(iArr, iP)) {
            return;
        }
        j3.O(j3.z(j3.f۲۶۳۷b, i3));
    }

    public final void A() {
        boolean z3;
        B.X x3 = this.f۲۶۵۸w;
        if (x3 != null) {
            while (!((List) x3.f۲۳۱h).isEmpty()) {
                int iS = x3.s();
                int iP = p(iS);
                int iQ = iS + 1;
                int iQ2 = q(iS) + iS;
                while (true) {
                    if (iQ >= iQ2) {
                        z3 = false;
                        break;
                    } else {
                        if ((this.f۲۶۳۷b[(p(iQ) * 5) + 1] & 201326592) != 0) {
                            z3 = true;
                            break;
                        }
                        iQ += q(iQ);
                    }
                }
                if (C۰۱۸۱d.h(this.f۲۶۳۷b, iP) != z3) {
                    int[] iArr = this.f۲۶۳۷b;
                    int i3 = (iP * 5) + 1;
                    if (z3) {
                        iArr[i3] = iArr[i3] | 67108864;
                    } else {
                        iArr[i3] = iArr[i3] & (-67108865);
                    }
                    int iZ = z(iArr, iS);
                    if (iZ >= 0) {
                        x3.c(iZ);
                    }
                }
            }
        }
    }

    public final boolean B() {
        if (this.f۲۶۴۹n != 0) {
            C۰۱۸۱d.y("Cannot remove group while inserting");
            throw null;
        }
        int i3 = this.f۲۶۵۴s;
        int i4 = this.f۲۶۴۴i;
        int iF = f(this.f۲۶۳۷b, p(i3));
        int iE = E();
        I(this.f۲۶۵۶u);
        B.X x3 = this.f۲۶۵۸w;
        if (x3 != null) {
            while (true) {
                List list = (List) x3.f۲۳۱h;
                if (!(!list.isEmpty()) || ((Number) Z1.n.e0(list)).intValue() < i3) {
                    break;
                }
                x3.s();
            }
        }
        boolean zC = C(i3, this.f۲۶۵۴s - i3);
        D(iF, this.f۲۶۴۴i - iF, i3 - 1);
        this.f۲۶۵۴s = i3;
        this.f۲۶۴۴i = i4;
        this.f۲۶۵۰o -= iE;
        return zC;
    }

    public final boolean C(int i3, int i4) {
        boolean z3 = false;
        if (i4 > 0) {
            ArrayList arrayList = this.f۲۶۳۹d;
            w(i3);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f۲۶۴۰e;
                int i5 = i3 + i4;
                int iN = C۰۱۸۱d.n(this.f۲۶۳۹d, i5, m() - this.f۲۶۴۳h);
                if (iN >= this.f۲۶۳۹d.size()) {
                    iN--;
                }
                int i6 = iN + 1;
                int i7 = 0;
                while (iN >= 0) {
                    C۰۱۷۹c r7 = (C۰۱۷۹c) this.f۲۶۳۹d.get(iN);
                    int iC = c(r7);
                    if (iC < i3) {
                        break;
                    }
                    if (iC < i5) {
                        r7.f۲۷۳۸a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i7 == 0) {
                            i7 = iN + 1;
                        }
                        i6 = iN;
                    }
                    iN--;
                }
                z3 = i6 < i7;
                if (z3) {
                    this.f۲۶۳۹d.subList(i6, i7).clear();
                }
            }
            this.f۲۶۴۲g = i3;
            this.f۲۶۴۳h += i4;
            int i8 = this.f۲۶۴۸m;
            if (i8 > i3) {
                this.f۲۶۴۸m = Math.max(i3, i8 - i4);
            }
            int i9 = this.f۲۶۵۵t;
            if (i9 >= this.f۲۶۴۲g) {
                this.f۲۶۵۵t = i9 - i4;
            }
            int i10 = this.f۲۶۵۶u;
            if (i10 >= 0 && C۰۱۸۱d.h(this.f۲۶۳۷b, p(i10))) {
                O(i10);
            }
        }
        return z3;
    }

    public final void D(int i3, int i4, int i5) {
        if (i4 > 0) {
            int i6 = this.f۲۶۴۷l;
            int i7 = i3 + i4;
            x(i7, i5);
            this.f۲۶۴۶k = i3;
            this.f۲۶۴۷l = i6 + i4;
            Z1.m.f0(this.f۲۶۳۸c, i3, i7);
            int i8 = this.f۲۶۴۵j;
            if (i8 >= i3) {
                this.f۲۶۴۵j = i8 - i4;
            }
        }
    }

    public final int E() {
        int iP = p(this.f۲۶۵۴s);
        int iJ = C۰۱۸۱d.j(this.f۲۶۳۷b, iP) + this.f۲۶۵۴s;
        this.f۲۶۵۴s = iJ;
        this.f۲۶۴۴i = f(this.f۲۶۳۷b, p(iJ));
        if (C۰۱۸۱d.m(this.f۲۶۳۷b, iP)) {
            return 1;
        }
        return C۰۱۸۱d.o(this.f۲۶۳۷b, iP);
    }

    public final void F() {
        int i3 = this.f۲۶۵۵t;
        this.f۲۶۵۴s = i3;
        this.f۲۶۴۴i = f(this.f۲۶۳۷b, p(i3));
    }

    public final int G(int[] iArr, int i3) {
        if (i3 >= m()) {
            return this.f۲۶۳۸c.length - this.f۲۶۴۷l;
        }
        int iR = C۰۱۸۱d.r(iArr, i3);
        return iR < 0 ? (this.f۲۶۳۸c.length - this.f۲۶۴۷l) + iR + 1 : iR;
    }

    public final int H(int i3, int i4) {
        int iG = G(this.f۲۶۳۷b, p(i3));
        int i5 = iG + i4;
        if (i5 >= iG && i5 < f(this.f۲۶۳۷b, p(i3 + 1))) {
            return i5;
        }
        C۰۱۸۱d.y("Write to an invalid slot index " + i4 + " for group " + i3);
        throw null;
    }

    public final O I(int i3) {
        C۰۱۷۹c r3;
        HashMap map = this.f۲۶۴۰e;
        if (map == null || (r3 = L(i3)) == null) {
            return null;
        }
        return (O) map.get(r3);
    }

    public final void J() {
        if (this.f۲۶۴۹n != 0) {
            C۰۱۸۱d.y("Key must be supplied when inserting");
            throw null;
        }
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        K(0, x3, x3, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(int i3, Object obj, Object obj2, boolean z3) {
        int iJ;
        int i4 = this.f۲۶۵۶u;
        byte b3 = this.f۲۶۴۹n > 0;
        this.f۲۶۵۳r.b(this.f۲۶۵۰o);
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (b3 == true) {
            int i5 = this.f۲۶۵۴s;
            int iF = f(this.f۲۶۳۷b, p(i5));
            s(1);
            this.f۲۶۴۴i = iF;
            this.f۲۶۴۵j = iF;
            int iP = p(i5);
            int i6 = obj != x3 ? 1 : 0;
            int i7 = (z3 || obj2 == x3) ? 0 : 1;
            int iH = h(iF, this.f۲۶۴۶k, this.f۲۶۴۷l, this.f۲۶۳۸c.length);
            if (iH >= 0 && this.f۲۶۴۸m < i5) {
                iH = -(((this.f۲۶۳۸c.length - this.f۲۶۴۷l) - iH) + 1);
            }
            int[] iArr = this.f۲۶۳۷b;
            int i8 = this.f۲۶۵۶u;
            int i9 = z3 ? 1073741824 : 0;
            int i10 = i6 != 0 ? 536870912 : 0;
            int i11 = i7 != 0 ? 268435456 : 0;
            int i12 = iP * 5;
            iArr[i12] = i3;
            iArr[i12 + 1] = i9 | i10 | i11;
            iArr[i12 + 2] = i8;
            iArr[i12 + 3] = 0;
            iArr[i12 + 4] = iH;
            int i13 = (z3 ? 1 : 0) + i6 + i7;
            if (i13 > 0) {
                t(i13, i5);
                Object[] objArr = this.f۲۶۳۸c;
                int i14 = this.f۲۶۴۴i;
                if (z3) {
                    objArr[i14] = obj2;
                    i14++;
                }
                if (i6 != 0) {
                    objArr[i14] = obj;
                    i14++;
                }
                if (i7 != 0) {
                    objArr[i14] = obj2;
                    i14++;
                }
                this.f۲۶۴۴i = i14;
            }
            this.f۲۶۵۰o = 0;
            iJ = i5 + 1;
            this.f۲۶۵۶u = i5;
            this.f۲۶۵۴s = iJ;
            if (i4 >= 0) {
                I(i4);
            }
        } else {
            this.f۲۶۵۱p.b(i4);
            this.f۲۶۵۲q.b((m() - this.f۲۶۴۳h) - this.f۲۶۵۵t);
            int i15 = this.f۲۶۵۴s;
            int iP2 = p(i15);
            if (!p۰۴۵m2.j.a(obj2, x3)) {
                if (z3) {
                    P(this.f۲۶۵۴s, obj2);
                } else {
                    N(obj2);
                }
            }
            this.f۲۶۴۴i = G(this.f۲۶۳۷b, iP2);
            this.f۲۶۴۵j = f(this.f۲۶۳۷b, p(this.f۲۶۵۴s + 1));
            this.f۲۶۵۰o = C۰۱۸۱d.o(this.f۲۶۳۷b, iP2);
            this.f۲۶۵۶u = i15;
            this.f۲۶۵۴s = i15 + 1;
            iJ = i15 + C۰۱۸۱d.j(this.f۲۶۳۷b, iP2);
        }
        this.f۲۶۵۵t = iJ;
    }

    public final C۰۱۷۹c L(int i3) {
        ArrayList arrayList;
        int iU;
        if (i3 < 0 || i3 >= n() || (iU = C۰۱۸۱d.U((arrayList = this.f۲۶۳۹d), i3, n())) < 0) {
            return null;
        }
        return (C۰۱۷۹c) arrayList.get(iU);
    }

    public final void M(Object obj) {
        if (this.f۲۶۴۹n > 0) {
            t(1, this.f۲۶۵۶u);
        }
        Object[] objArr = this.f۲۶۳۸c;
        int i3 = this.f۲۶۴۴i;
        this.f۲۶۴۴i = i3 + 1;
        Object obj2 = objArr[g(i3)];
        int i4 = this.f۲۶۴۴i;
        if (i4 <= this.f۲۶۴۵j) {
            this.f۲۶۳۸c[g(i4 - 1)] = obj;
        } else {
            C۰۱۸۱d.y("Writing to an invalid slot");
            throw null;
        }
    }

    public final void N(Object obj) {
        int iP = p(this.f۲۶۵۴s);
        if (!C۰۱۸۱d.k(this.f۲۶۳۷b, iP)) {
            C۰۱۸۱d.y("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f۲۶۳۸c;
        int[] iArr = this.f۲۶۳۷b;
        objArr[g(C۰۱۸۱d.A(iArr[(iP * 5) + 1] >> 29) + f(iArr, iP))] = obj;
    }

    public final void O(int i3) {
        if (i3 >= 0) {
            B.X x3 = this.f۲۶۵۸w;
            if (x3 == null) {
                x3 = new B.X(3);
                this.f۲۶۵۸w = x3;
            }
            x3.c(i3);
        }
    }

    public final void P(int i3, Object obj) {
        int iP = p(i3);
        int[] iArr = this.f۲۶۳۷b;
        if (iP < iArr.length && C۰۱۸۱d.m(iArr, iP)) {
            this.f۲۶۳۸c[g(f(this.f۲۶۳۷b, iP))] = obj;
            return;
        }
        C۰۱۸۱d.y("Updating the node of a group at " + i3 + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i3) {
        boolean z3 = false;
        if (!(i3 >= 0)) {
            C۰۱۸۱d.y("Cannot seek backwards");
            throw null;
        }
        if (!(this.f۲۶۴۹n <= 0)) {
            C۰۱۸۱d.Y("Cannot call seek() while inserting");
            throw null;
        }
        if (i3 == 0) {
            return;
        }
        int i4 = this.f۲۶۵۴s + i3;
        if (i4 >= this.f۲۶۵۶u && i4 <= this.f۲۶۵۵t) {
            z3 = true;
        }
        if (z3) {
            this.f۲۶۵۴s = i4;
            int iF = f(this.f۲۶۳۷b, p(i4));
            this.f۲۶۴۴i = iF;
            this.f۲۶۴۵j = iF;
            return;
        }
        C۰۱۸۱d.y("Cannot seek outside the current group (" + this.f۲۶۵۶u + '-' + this.f۲۶۵۵t + ')');
        throw null;
    }

    public final C۰۱۷۹c b(int i3) {
        ArrayList arrayList = this.f۲۶۳۹d;
        int iU = C۰۱۸۱d.U(arrayList, i3, n());
        if (iU >= 0) {
            return (C۰۱۷۹c) arrayList.get(iU);
        }
        if (i3 > this.f۲۶۴۲g) {
            i3 = -(n() - i3);
        }
        C۰۱۷۹c r3 = new C۰۱۷۹c(i3);
        arrayList.add(-(iU + 1), r3);
        return r3;
    }

    public final int c(C۰۱۷۹c r3) {
        int i3 = r3.f۲۷۳۸a;
        return i3 < 0 ? i3 + n() : i3;
    }

    public final void d() {
        int i3 = this.f۲۶۴۹n;
        this.f۲۶۴۹n = i3 + 1;
        if (i3 == 0) {
            this.f۲۶۵۲q.b((m() - this.f۲۶۴۳h) - this.f۲۶۵۵t);
        }
    }

    public final void e(boolean z3) {
        this.f۲۶۵۷v = true;
        if (z3 && this.f۲۶۵۱p.f۲۶۷۴b == 0) {
            w(n());
            x(this.f۲۶۳۸c.length - this.f۲۶۴۷l, this.f۲۶۴۲g);
            int i3 = this.f۲۶۴۶k;
            Z1.m.f0(this.f۲۶۳۸c, i3, this.f۲۶۴۷l + i3);
            A();
        }
        int[] iArr = this.f۲۶۳۷b;
        int i4 = this.f۲۶۴۲g;
        Object[] objArr = this.f۲۶۳۸c;
        int i5 = this.f۲۶۴۶k;
        ArrayList arrayList = this.f۲۶۳۹d;
        HashMap map = this.f۲۶۴۰e;
        p۰۳۱j.q qVar = this.f۲۶۴۱f;
        H0 h1 = this.f۲۶۳۶a;
        h1.getClass();
        if (!h1.f۲۶۲۶m) {
            C۰۱۸۱d.X("Unexpected writer close()");
            throw null;
        }
        h1.f۲۶۲۶m = false;
        h1.f۲۶۲۱h = iArr;
        h1.f۲۶۲۲i = i4;
        h1.f۲۶۲۳j = objArr;
        h1.f۲۶۲۴k = i5;
        h1.f۲۶۲۸o = arrayList;
        h1.f۲۶۲۹p = map;
        h1.f۲۶۳۰q = qVar;
    }

    public final int f(int[] iArr, int i3) {
        if (i3 >= m()) {
            return this.f۲۶۳۸c.length - this.f۲۶۴۷l;
        }
        int i4 = C۰۱۸۱d.i(iArr, i3);
        return i4 < 0 ? (this.f۲۶۳۸c.length - this.f۲۶۴۷l) + i4 + 1 : i4;
    }

    public final int g(int i3) {
        return i3 < this.f۲۶۴۶k ? i3 : i3 + this.f۲۶۴۷l;
    }

    public final void i() {
        boolean z3 = this.f۲۶۴۹n > 0;
        int i3 = this.f۲۶۵۴s;
        int i4 = this.f۲۶۵۵t;
        int i5 = this.f۲۶۵۶u;
        int iP = p(i5);
        int i6 = this.f۲۶۵۰o;
        int i7 = i3 - i5;
        boolean zM = C۰۱۸۱d.m(this.f۲۶۳۷b, iP);
        P p3 = this.f۲۶۵۳r;
        if (z3) {
            C۰۱۸۱d.s(this.f۲۶۳۷b, iP, i7);
            C۰۱۸۱d.t(this.f۲۶۳۷b, iP, i6);
            int iA = p3.a();
            if (zM) {
                i6 = 1;
            }
            this.f۲۶۵۰o = iA + i6;
            int iZ = z(this.f۲۶۳۷b, i5);
            this.f۲۶۵۶u = iZ;
            int iN = iZ < 0 ? n() : p(iZ + 1);
            int iF = iN >= 0 ? f(this.f۲۶۳۷b, iN) : 0;
            this.f۲۶۴۴i = iF;
            this.f۲۶۴۵j = iF;
            return;
        }
        if (i3 != i4) {
            C۰۱۸۱d.y("Expected to be at the end of a group");
            throw null;
        }
        int iJ = C۰۱۸۱d.j(this.f۲۶۳۷b, iP);
        int iO = C۰۱۸۱d.o(this.f۲۶۳۷b, iP);
        C۰۱۸۱d.s(this.f۲۶۳۷b, iP, i7);
        C۰۱۸۱d.t(this.f۲۶۳۷b, iP, i6);
        int iA2 = this.f۲۶۵۱p.a();
        this.f۲۶۵۵t = (m() - this.f۲۶۴۳h) - this.f۲۶۵۲q.a();
        this.f۲۶۵۶u = iA2;
        int iZ2 = z(this.f۲۶۳۷b, i5);
        int iA3 = p3.a();
        this.f۲۶۵۰o = iA3;
        if (iZ2 == iA2) {
            this.f۲۶۵۰o = iA3 + (zM ? 0 : i6 - iO);
            return;
        }
        int i8 = i7 - iJ;
        int i9 = zM ? 0 : i6 - iO;
        if (i8 != 0 || i9 != 0) {
            while (iZ2 != 0 && iZ2 != iA2 && (i9 != 0 || i8 != 0)) {
                int iP2 = p(iZ2);
                if (i8 != 0) {
                    C۰۱۸۱d.s(this.f۲۶۳۷b, iP2, C۰۱۸۱d.j(this.f۲۶۳۷b, iP2) + i8);
                }
                if (i9 != 0) {
                    int[] iArr = this.f۲۶۳۷b;
                    C۰۱۸۱d.t(iArr, iP2, C۰۱۸۱d.o(iArr, iP2) + i9);
                }
                if (C۰۱۸۱d.m(this.f۲۶۳۷b, iP2)) {
                    i9 = 0;
                }
                iZ2 = z(this.f۲۶۳۷b, iZ2);
            }
        }
        this.f۲۶۵۰o += i9;
    }

    public final void j() {
        int i3 = this.f۲۶۴۹n;
        if (!(i3 > 0)) {
            C۰۱۸۱d.Y("Unbalanced begin/end insert");
            throw null;
        }
        int i4 = i3 - 1;
        this.f۲۶۴۹n = i4;
        if (i4 == 0) {
            if (this.f۲۶۵۳r.f۲۶۷۴b == this.f۲۶۵۱p.f۲۶۷۴b) {
                this.f۲۶۵۵t = (m() - this.f۲۶۴۳h) - this.f۲۶۵۲q.a();
            } else {
                C۰۱۸۱d.y("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i3) {
        boolean z3 = false;
        if (!(this.f۲۶۴۹n <= 0)) {
            C۰۱۸۱d.y("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i4 = this.f۲۶۵۶u;
        if (i4 != i3) {
            if (i3 >= i4 && i3 < this.f۲۶۵۵t) {
                z3 = true;
            }
            if (!z3) {
                C۰۱۸۱d.y("Started group at " + i3 + " must be a subgroup of the group at " + i4);
                throw null;
            }
            int i5 = this.f۲۶۵۴s;
            int i6 = this.f۲۶۴۴i;
            int i7 = this.f۲۶۴۵j;
            this.f۲۶۵۴s = i3;
            J();
            this.f۲۶۵۴s = i5;
            this.f۲۶۴۴i = i6;
            this.f۲۶۴۵j = i7;
        }
    }

    public final void l(int i3, int i4, int i5) {
        if (i3 >= this.f۲۶۴۲g) {
            i3 = -((n() - i3) + 2);
        }
        while (i5 < i4) {
            this.f۲۶۳۷b[(p(i5) * 5) + 2] = i3;
            int iJ = C۰۱۸۱d.j(this.f۲۶۳۷b, p(i5)) + i5;
            l(i5, iJ, i5 + 1);
            i5 = iJ;
        }
    }

    public final int m() {
        return this.f۲۶۳۷b.length / 5;
    }

    public final int n() {
        return m() - this.f۲۶۴۳h;
    }

    public final int o() {
        return this.f۲۶۳۸c.length - this.f۲۶۴۷l;
    }

    public final int p(int i3) {
        return i3 < this.f۲۶۴۲g ? i3 : i3 + this.f۲۶۴۳h;
    }

    public final int q(int i3) {
        return C۰۱۸۱d.j(this.f۲۶۳۷b, p(i3));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final boolean r(int i3, int i4) {
        int iM;
        if (i4 == this.f۲۶۵۶u) {
            iM = this.f۲۶۵۵t;
        } else {
            P p3 = this.f۲۶۵۱p;
            int i5 = p3.f۲۶۷۴b;
            if (i4 > (i5 > 0 ? p3.f۲۶۷۳a[i5 - 1] : 0)) {
                iM = q(i4) + i4;
            } else {
                int i6 = 0;
                while (true) {
                    if (i6 >= i5) {
                        i6 = -1;
                        break;
                    }
                    if (p3.f۲۶۷۳a[i6] == i4) {
                        break;
                    }
                    i6++;
                }
                if (i6 < 0) {
                    iM = q(i4) + i4;
                } else {
                    iM = (m() - this.f۲۶۴۳h) - this.f۲۶۵۲q.f۲۶۷۳a[i6];
                }
            }
        }
        return i3 > i4 && i3 < iM;
    }

    public final void s(int i3) {
        if (i3 > 0) {
            int i4 = this.f۲۶۵۴s;
            w(i4);
            int i5 = this.f۲۶۴۲g;
            int i6 = this.f۲۶۴۳h;
            int[] iArr = this.f۲۶۳۷b;
            int length = iArr.length / 5;
            int i7 = length - i6;
            if (i6 < i3) {
                int iMax = Math.max(Math.max(length * 2, i7 + i3), 32);
                int[] iArr2 = new int[iMax * 5];
                int i8 = iMax - i7;
                Z1.m.Z(iArr, iArr2, 0, 0, i5 * 5);
                Z1.m.Z(iArr, iArr2, (i5 + i8) * 5, (i6 + i5) * 5, length * 5);
                this.f۲۶۳۷b = iArr2;
                i6 = i8;
            }
            int i9 = this.f۲۶۵۵t;
            if (i9 >= i5) {
                this.f۲۶۵۵t = i9 + i3;
            }
            int i10 = i5 + i3;
            this.f۲۶۴۲g = i10;
            this.f۲۶۴۳h = i6 - i3;
            int iH = h(i7 > 0 ? f(this.f۲۶۳۷b, p(i4 + i3)) : 0, this.f۲۶۴۸m >= i5 ? this.f۲۶۴۶k : 0, this.f۲۶۴۷l, this.f۲۶۳۸c.length);
            for (int i11 = i5; i11 < i10; i11++) {
                this.f۲۶۳۷b[(i11 * 5) + 4] = iH;
            }
            int i12 = this.f۲۶۴۸m;
            if (i12 >= i5) {
                this.f۲۶۴۸m = i12 + i3;
            }
        }
    }

    public final void t(int i3, int i4) {
        if (i3 > 0) {
            x(this.f۲۶۴۴i, i4);
            int i5 = this.f۲۶۴۶k;
            int i6 = this.f۲۶۴۷l;
            if (i6 < i3) {
                Object[] objArr = this.f۲۶۳۸c;
                int length = objArr.length;
                int i7 = length - i6;
                int iMax = Math.max(Math.max(length * 2, i7 + i3), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i8 = 0; i8 < iMax; i8++) {
                    objArr2[i8] = null;
                }
                int i9 = iMax - i7;
                Z1.m.a0(objArr, objArr2, 0, 0, i5);
                Z1.m.a0(objArr, objArr2, i5 + i9, i6 + i5, length);
                this.f۲۶۳۸c = objArr2;
                i6 = i9;
            }
            int i10 = this.f۲۶۴۵j;
            if (i10 >= i5) {
                this.f۲۶۴۵j = i10 + i3;
            }
            this.f۲۶۴۶k = i5 + i3;
            this.f۲۶۴۷l = i6 - i3;
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f۲۶۵۴s + " end=" + this.f۲۶۵۵t + " size = " + n() + " gap=" + this.f۲۶۴۲g + '-' + (this.f۲۶۴۲g + this.f۲۶۴۳h) + ')';
    }

    public final void v(H0 h1, int i3) {
        byte b3 = 0;
        byte b4 = 0;
        boolean z3 = false;
        C۰۱۸۱d.T(this.f۲۶۴۹n > 0);
        if (i3 == 0 && this.f۲۶۵۴s == 0 && this.f۲۶۳۶a.f۲۶۲۲i == 0) {
            int iJ = C۰۱۸۱d.j(h1.f۲۶۲۱h, i3);
            int i4 = h1.f۲۶۲۲i;
            if (iJ == i4) {
                int[] iArr = this.f۲۶۳۷b;
                Object[] objArr = this.f۲۶۳۸c;
                ArrayList arrayList = this.f۲۶۳۹d;
                HashMap map = this.f۲۶۴۰e;
                p۰۳۱j.q qVar = this.f۲۶۴۱f;
                int[] iArr2 = h1.f۲۶۲۱h;
                Object[] objArr2 = h1.f۲۶۲۳j;
                int i5 = h1.f۲۶۲۴k;
                HashMap map2 = h1.f۲۶۲۹p;
                p۰۳۱j.q qVar2 = h1.f۲۶۳۰q;
                this.f۲۶۳۷b = iArr2;
                this.f۲۶۳۸c = objArr2;
                this.f۲۶۳۹d = h1.f۲۶۲۸o;
                this.f۲۶۴۲g = i4;
                this.f۲۶۴۳h = (iArr2.length / 5) - i4;
                this.f۲۶۴۶k = i5;
                this.f۲۶۴۷l = objArr2.length - i5;
                this.f۲۶۴۸m = i4;
                this.f۲۶۴۰e = map2;
                this.f۲۶۴۱f = qVar2;
                h1.f۲۶۲۱h = iArr;
                h1.f۲۶۲۲i = b4 == true ? 1 : 0;
                h1.f۲۶۲۳j = objArr;
                h1.f۲۶۲۴k = b3 == true ? 1 : 0;
                h1.f۲۶۲۸o = arrayList;
                h1.f۲۶۲۹p = map;
                h1.f۲۶۳۰q = qVar;
                return;
            }
        }
        J0 j0I = h1.i();
        try {
            C۰۱۸۱d.L(j0I, i3, this, true, true, false);
        } finally {
            j0I.e(z3);
        }
    }

    public final void w(int i3) {
        C۰۱۷۹c r5;
        int i4;
        C۰۱۷۹c r6;
        int i5;
        int i6;
        int i7 = this.f۲۶۴۳h;
        int i8 = this.f۲۶۴۲g;
        if (i8 != i3) {
            if (!this.f۲۶۳۹d.isEmpty()) {
                int iM = m() - this.f۲۶۴۳h;
                if (i8 < i3) {
                    for (int iN = C۰۱۸۱d.n(this.f۲۶۳۹d, i8, iM); iN < this.f۲۶۳۹d.size() && (i5 = (r6 = (C۰۱۷۹c) this.f۲۶۳۹d.get(iN)).f۲۷۳۸a) < 0 && (i6 = i5 + iM) < i3; iN++) {
                        r6.f۲۷۳۸a = i6;
                    }
                } else {
                    for (int iN2 = C۰۱۸۱d.n(this.f۲۶۳۹d, i3, iM); iN2 < this.f۲۶۳۹d.size() && (i4 = (r5 = (C۰۱۷۹c) this.f۲۶۳۹d.get(iN2)).f۲۷۳۸a) >= 0; iN2++) {
                        r5.f۲۷۳۸a = -(iM - i4);
                    }
                }
            }
            if (i7 > 0) {
                int[] iArr = this.f۲۶۳۷b;
                int i9 = i3 * 5;
                int i10 = i7 * 5;
                int i11 = i8 * 5;
                if (i3 < i8) {
                    Z1.m.Z(iArr, iArr, i10 + i9, i9, i11);
                } else {
                    Z1.m.Z(iArr, iArr, i11, i11 + i10, i9 + i10);
                }
            }
            if (i3 < i8) {
                i8 = i3 + i7;
            }
            int iM2 = m();
            C۰۱۸۱d.T(i8 < iM2);
            while (i8 < iM2) {
                int iP = C۰۱۸۱d.p(this.f۲۶۳۷b, i8);
                int iN3 = iP > -2 ? iP : (n() + iP) - (-2);
                if (iN3 >= i3) {
                    iN3 = -((n() - iN3) - (-2));
                }
                if (iN3 != iP) {
                    this.f۲۶۳۷b[(i8 * 5) + 2] = iN3;
                }
                i8++;
                if (i8 == i3) {
                    i8 += i7;
                }
            }
        }
        this.f۲۶۴۲g = i3;
    }

    public final void x(int i3, int i4) {
        int i5 = this.f۲۶۴۷l;
        int i6 = this.f۲۶۴۶k;
        int i7 = this.f۲۶۴۸m;
        if (i6 != i3) {
            Object[] objArr = this.f۲۶۳۸c;
            if (i3 < i6) {
                Z1.m.a0(objArr, objArr, i3 + i5, i3, i6);
            } else {
                Z1.m.a0(objArr, objArr, i6, i6 + i5, i3 + i5);
            }
        }
        int iMin = Math.min(i4 + 1, n());
        if (i7 != iMin) {
            int length = this.f۲۶۳۸c.length - i5;
            if (iMin < i7) {
                int iP = p(iMin);
                int iP2 = p(i7);
                int i8 = this.f۲۶۴۲g;
                while (iP < iP2) {
                    int i9 = C۰۱۸۱d.i(this.f۲۶۳۷b, iP);
                    if (i9 < 0) {
                        C۰۱۸۱d.y("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    this.f۲۶۳۷b[(iP * 5) + 4] = -((length - i9) + 1);
                    iP++;
                    if (iP == i8) {
                        iP += this.f۲۶۴۳h;
                    }
                }
            } else {
                int iP3 = p(i7);
                int iP4 = p(iMin);
                while (iP3 < iP4) {
                    int i10 = C۰۱۸۱d.i(this.f۲۶۳۷b, iP3);
                    if (i10 >= 0) {
                        C۰۱۸۱d.y("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    this.f۲۶۳۷b[(iP3 * 5) + 4] = i10 + length + 1;
                    iP3++;
                    if (iP3 == this.f۲۶۴۲g) {
                        iP3 += this.f۲۶۴۳h;
                    }
                }
            }
            this.f۲۶۴۸m = iMin;
        }
        this.f۲۶۴۶k = i3;
    }

    public final Object y(int i3) {
        int iP = p(i3);
        if (C۰۱۸۱d.m(this.f۲۶۳۷b, iP)) {
            return this.f۲۶۳۸c[g(f(this.f۲۶۳۷b, iP))];
        }
        return null;
    }

    public final int z(int[] iArr, int i3) {
        int iP = C۰۱۸۱d.p(iArr, p(i3));
        return iP > -2 ? iP : n() + iP + 2;
    }
}
