package L;

import H.C۰۱۸۱d;
import I1.C۰۲۷۴h0;
import Z1.AbstractC۰۴۴۲h;
import Z1.C۰۴۳۷c;
import Z1.m;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC۰۴۴۲h implements Collection, p۰۴۹n2.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f۴۳۸۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f۴۳۸۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f۴۳۸۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۴۳۸۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public O.b f۴۳۸۶l = new O.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object[] f۴۳۸۷m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object[] f۴۳۸۸n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۴۳۸۹o;

    public f(c cVar, Object[] objArr, Object[] objArr2, int i3) {
        this.f۴۳۸۲h = cVar;
        this.f۴۳۸۳i = objArr;
        this.f۴۳۸۴j = objArr2;
        this.f۴۳۸۵k = i3;
        this.f۴۳۸۷m = objArr;
        this.f۴۳۸۸n = objArr2;
        this.f۴۳۸۹o = cVar.size();
    }

    public static void i(Object[] objArr, int i3, Iterator it) {
        while (i3 < 32 && it.hasNext()) {
            objArr[i3] = it.next();
            i3++;
        }
    }

    public final int A(p۰۴۱l2.c cVar, Object[] objArr, int i3, int i4, C۰۲۷۴h0 r11, ArrayList arrayList, ArrayList arrayList2) {
        if (n(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = r11.f۳۷۲۹h;
        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrR = objArr2;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj2 = objArr[i5];
            if (!((Boolean) cVar.i(obj2)).booleanValue()) {
                if (i4 == 32) {
                    objArrR = arrayList.isEmpty() ^ true ? (Object[]) arrayList.remove(arrayList.size() - 1) : r();
                    i4 = 0;
                }
                objArrR[i4] = obj2;
                i4++;
            }
        }
        r11.f۳۷۲۹h = objArrR;
        if (objArr2 != objArrR) {
            arrayList2.add(objArr2);
        }
        return i4;
    }

    public final int B(p۰۴۱l2.c cVar, Object[] objArr, int i3, C۰۲۷۴h0 r10) {
        Object[] objArrP = objArr;
        int i4 = i3;
        boolean z3 = false;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj = objArr[i5];
            if (((Boolean) cVar.i(obj)).booleanValue()) {
                if (!z3) {
                    objArrP = p(objArr);
                    z3 = true;
                    i4 = i5;
                }
            } else if (z3) {
                objArrP[i4] = obj;
                i4++;
            }
        }
        r10.f۳۷۲۹h = objArrP;
        return i4;
    }

    public final int C(p۰۴۱l2.c cVar, int i3, C۰۲۷۴h0 r4) {
        int iB = B(cVar, this.f۴۳۸۸n, i3, r4);
        if (iB == i3) {
            return i3;
        }
        Object obj = r4.f۳۷۲۹h;
        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iB, i3, (Object) null);
        this.f۴۳۸۸n = objArr;
        this.f۴۳۸۹o -= i3 - iB;
        return iB;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    public final boolean D(p۰۴۱l2.c cVar) {
        Object[] objArrW;
        int i3;
        int iJ = J();
        Object[] objArrT = null;
        C۰۲۷۴h0 r11 = new C۰۲۷۴h0(null);
        boolean z3 = false;
        if (this.f۴۳۸۷m != null) {
            a aVarO = o(0);
            int i4 = 32;
            int iB = 32;
            while (iB == 32 && aVarO.hasNext()) {
                iB = B(cVar, (Object[]) aVarO.next(), 32, r11);
            }
            if (iB == 32) {
                int iC = C(cVar, iJ, r11);
                if (iC == 0) {
                    v(this.f۴۳۸۷m, this.f۴۳۸۹o, this.f۴۳۸۵k);
                }
                if (iC != iJ) {
                    z3 = true;
                }
            } else {
                int i5 = (aVarO.f۴۳۷۲h - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iA = iB;
                while (aVarO.hasNext()) {
                    iA = A(cVar, (Object[]) aVarO.next(), 32, iA, r11, arrayList2, arrayList);
                    i5 = i5;
                    i4 = i4;
                }
                int i6 = i5;
                int iA2 = A(cVar, this.f۴۳۸۸n, iJ, iA, r11, arrayList2, arrayList);
                Object obj = r11.f۳۷۲۹h;
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iA2, i4, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrW = this.f۴۳۸۷m;
                    p۰۴۵m2.j.c(objArrW);
                } else {
                    objArrW = w(this.f۴۳۸۷m, i6, this.f۴۳۸۵k, arrayList.iterator());
                }
                int size = i6 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    C۰۱۸۱d.X("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.f۴۳۸۵k = 0;
                } else {
                    int i7 = size - 1;
                    while (true) {
                        i3 = this.f۴۳۸۵k;
                        if ((i7 >> i3) != 0) {
                            break;
                        }
                        this.f۴۳۸۵k = i3 - 5;
                        Object[] objArr2 = objArrW[0];
                        p۰۴۵m2.j.d(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrW = objArr2;
                    }
                    objArrT = t(objArrW, i7, i3);
                }
                this.f۴۳۸۷m = objArrT;
                this.f۴۳۸۸n = objArr;
                this.f۴۳۸۹o = size + iA2;
                z3 = true;
            }
        } else if (C(cVar, iJ, r11) != iJ) {
            z3 = true;
        }
        if (z3) {
            ((AbstractList) this).modCount++;
        }
        return z3;
    }

    public final Object[] E(Object[] objArr, int i3, int i4, C۰۲۷۴h0 r10) {
        int iB0 = p۰۰۰a.a.b0(i4, i3);
        if (i3 == 0) {
            Object obj = objArr[iB0];
            Object[] objArrP = p(objArr);
            m.a0(objArr, objArrP, iB0, iB0 + 1, 32);
            objArrP[31] = r10.f۳۷۲۹h;
            r10.f۳۷۲۹h = obj;
            return objArrP;
        }
        int iB1 = objArr[31] == null ? p۰۰۰a.a.b0(G() - 1, i3) : 31;
        Object[] objArrP2 = p(objArr);
        int i5 = i3 - 5;
        int i6 = iB0 + 1;
        if (i6 <= iB1) {
            while (true) {
                Object obj2 = objArrP2[iB1];
                p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrP2[iB1] = E((Object[]) obj2, i5, 0, r10);
                if (iB1 == i6) {
                    break;
                }
                iB1--;
            }
        }
        Object obj3 = objArrP2[iB0];
        p۰۴۵m2.j.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrP2[iB0] = E((Object[]) obj3, i5, i4, r10);
        return objArrP2;
    }

    public final Object F(Object[] objArr, int i3, int i4, int i5) {
        int i6 = this.f۴۳۸۹o - i3;
        if (i6 == 1) {
            Object obj = this.f۴۳۸۸n[0];
            v(objArr, i3, i4);
            return obj;
        }
        Object[] objArr2 = this.f۴۳۸۸n;
        Object obj2 = objArr2[i5];
        Object[] objArrP = p(objArr2);
        m.a0(objArr2, objArrP, i5, i5 + 1, i6);
        objArrP[i6 - 1] = null;
        this.f۴۳۸۷m = objArr;
        this.f۴۳۸۸n = objArrP;
        this.f۴۳۸۹o = (i3 + i6) - 1;
        this.f۴۳۸۵k = i4;
        return obj2;
    }

    public final int G() {
        int i3 = this.f۴۳۸۹o;
        if (i3 <= 32) {
            return 0;
        }
        return (i3 - 1) & (-32);
    }

    public final Object[] H(Object[] objArr, int i3, int i4, Object obj, C۰۲۷۴h0 r14) {
        int iB0 = p۰۰۰a.a.b0(i4, i3);
        Object[] objArrP = p(objArr);
        if (i3 != 0) {
            Object obj2 = objArrP[iB0];
            p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrP[iB0] = H((Object[]) obj2, i3 - 5, i4, obj, r14);
            return objArrP;
        }
        if (objArrP != objArr) {
            ((AbstractList) this).modCount++;
        }
        r14.f۳۷۲۹h = objArrP[iB0];
        objArrP[iB0] = obj;
        return objArrP;
    }

    public final void I(Collection collection, int i3, Object[] objArr, int i4, Object[][] objArr2, int i5, Object[] objArr3) {
        Object[] objArrR;
        if (i5 < 1) {
            C۰۱۸۱d.X("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrP = p(objArr);
        objArr2[0] = objArrP;
        int i6 = i3 & 31;
        int size = ((collection.size() + i3) - 1) & 31;
        int i7 = (i4 - i6) + size;
        if (i7 < 32) {
            m.a0(objArrP, objArr3, size + 1, i6, i4);
        } else {
            int i8 = i7 - 31;
            if (i5 == 1) {
                objArrR = objArrP;
            } else {
                objArrR = r();
                i5--;
                objArr2[i5] = objArrR;
            }
            int i9 = i4 - i8;
            m.a0(objArrP, objArr3, 0, i9, i4);
            m.a0(objArrP, objArrR, size + 1, i6, i9);
            objArr3 = objArrR;
        }
        Iterator it = collection.iterator();
        i(objArrP, i6, it);
        for (int i10 = 1; i10 < i5; i10++) {
            Object[] objArrR2 = r();
            i(objArrR2, 0, it);
            objArr2[i10] = objArrR2;
        }
        i(objArr3, 0, it);
    }

    public final int J() {
        int i3 = this.f۴۳۸۹o;
        return i3 <= 32 ? i3 : i3 - ((i3 - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        p۰۳۶k0.c.L(i3, b());
        if (i3 == b()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iG = G();
        if (i3 >= iG) {
            m(this.f۴۳۸۷m, i3 - iG, obj);
            return;
        }
        C۰۲۷۴h0 r3 = new C۰۲۷۴h0(null);
        Object[] objArr = this.f۴۳۸۷m;
        p۰۴۵m2.j.c(objArr);
        m(l(objArr, this.f۴۳۸۵k, i3, obj, r3), 0, r3.f۳۷۲۹h);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        Object[] objArrR;
        p۰۳۶k0.c.L(i3, this.f۴۳۸۹o);
        if (i3 == this.f۴۳۸۹o) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i4 = (i3 >> 5) << 5;
        int size = ((collection.size() + (this.f۴۳۸۹o - i4)) - 1) / 32;
        if (size == 0) {
            int i5 = i3 & 31;
            int size2 = ((collection.size() + i3) - 1) & 31;
            Object[] objArr = this.f۴۳۸۸n;
            Object[] objArrP = p(objArr);
            m.a0(objArr, objArrP, size2 + 1, i5, J());
            i(objArrP, i5, collection.iterator());
            this.f۴۳۸۸n = objArrP;
        } else {
            Object[][] objArr2 = new Object[size][];
            int iJ = J();
            int size3 = collection.size() + this.f۴۳۸۹o;
            if (size3 > 32) {
                size3 -= (size3 - 1) & (-32);
            }
            if (i3 >= G()) {
                objArrR = r();
                I(collection, i3, this.f۴۳۸۸n, iJ, objArr2, size, objArrR);
            } else if (size3 > iJ) {
                int i6 = size3 - iJ;
                objArrR = q(i6, this.f۴۳۸۸n);
                k(collection, i3, i6, objArr2, size, objArrR);
            } else {
                Object[] objArr3 = this.f۴۳۸۸n;
                objArrR = r();
                int i7 = iJ - size3;
                m.a0(objArr3, objArrR, 0, i7, iJ);
                int i8 = 32 - i7;
                Object[] objArrQ = q(i8, this.f۴۳۸۸n);
                int i9 = size - 1;
                objArr2[i9] = objArrQ;
                k(collection, i3, i8, objArr2, i9, objArrQ);
            }
            this.f۴۳۸۷m = x(this.f۴۳۸۷m, i4, objArr2);
            this.f۴۳۸۸n = objArrR;
        }
        this.f۴۳۸۹o = collection.size() + this.f۴۳۸۹o;
        return true;
    }

    @Override // Z1.AbstractC۰۴۴۲h
    public final int b() {
        return this.f۴۳۸۹o;
    }

    @Override // Z1.AbstractC۰۴۴۲h
    public final Object c(int i3) {
        p۰۳۶k0.c.J(i3, b());
        ((AbstractList) this).modCount++;
        int iG = G();
        if (i3 >= iG) {
            return F(this.f۴۳۸۷m, iG, this.f۴۳۸۵k, i3 - iG);
        }
        C۰۲۷۴h0 r3 = new C۰۲۷۴h0(this.f۴۳۸۸n[0]);
        Object[] objArr = this.f۴۳۸۷m;
        p۰۴۵m2.j.c(objArr);
        F(E(objArr, this.f۴۳۸۵k, i3, r3), iG, this.f۴۳۸۵k, 0);
        return r3.f۳۷۲۹h;
    }

    public final c g() {
        c eVar;
        Object[] objArr = this.f۴۳۸۷m;
        if (objArr == this.f۴۳۸۳i && this.f۴۳۸۸n == this.f۴۳۸۴j) {
            eVar = this.f۴۳۸۲h;
        } else {
            this.f۴۳۸۶l = new O.b();
            this.f۴۳۸۳i = objArr;
            Object[] objArr2 = this.f۴۳۸۸n;
            this.f۴۳۸۴j = objArr2;
            if (objArr != null) {
                p۰۴۵m2.j.c(objArr);
                eVar = new e(objArr, this.f۴۳۸۸n, b(), this.f۴۳۸۵k);
            } else if (objArr2.length == 0) {
                eVar = i.f۴۳۹۶i;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.f۴۳۸۸n, b());
                p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
                eVar = new i(objArrCopyOf);
            }
        }
        this.f۴۳۸۲h = eVar;
        return eVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        Object[] objArr;
        p۰۳۶k0.c.J(i3, b());
        if (G() <= i3) {
            objArr = this.f۴۳۸۸n;
        } else {
            objArr = this.f۴۳۸۷m;
            p۰۴۵m2.j.c(objArr);
            for (int i4 = this.f۴۳۸۵k; i4 > 0; i4 -= 5) {
                Object obj = objArr[p۰۰۰a.a.b0(i3, i4)];
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i3 & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j() {
        return ((AbstractList) this).modCount;
    }

    public final void k(Collection collection, int i3, int i4, Object[][] objArr, int i5, Object[] objArr2) {
        if (this.f۴۳۸۷m == null) {
            throw new IllegalStateException("root is null".toString());
        }
        int i6 = i3 >> 5;
        a aVarO = o(G() >> 5);
        int i7 = i5;
        Object[] objArrQ = objArr2;
        while (aVarO.f۴۳۷۲h - 1 != i6) {
            Object[] objArr3 = (Object[]) aVarO.previous();
            m.a0(objArr3, objArrQ, 0, 32 - i4, 32);
            objArrQ = q(i4, objArr3);
            i7--;
            objArr[i7] = objArrQ;
        }
        Object[] objArr4 = (Object[]) aVarO.previous();
        int iG = i5 - (((G() >> 5) - 1) - i6);
        if (iG < i5) {
            objArr2 = objArr[iG];
            p۰۴۵m2.j.c(objArr2);
        }
        I(collection, i3, objArr4, 32, objArr, iG, objArr2);
    }

    public final Object[] l(Object[] objArr, int i3, int i4, Object obj, C۰۲۷۴h0 r12) {
        Object obj2;
        int iB0 = p۰۰۰a.a.b0(i4, i3);
        if (i3 == 0) {
            r12.f۳۷۲۹h = objArr[31];
            Object[] objArrP = p(objArr);
            m.a0(objArr, objArrP, iB0 + 1, iB0, 31);
            objArrP[iB0] = obj;
            return objArrP;
        }
        Object[] objArrP2 = p(objArr);
        int i5 = i3 - 5;
        Object obj3 = objArrP2[iB0];
        p۰۴۵m2.j.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrP2[iB0] = l((Object[]) obj3, i5, i4, obj, r12);
        while (true) {
            iB0++;
            if (iB0 >= 32 || (obj2 = objArrP2[iB0]) == null) {
                break;
            }
            objArrP2[iB0] = l((Object[]) obj2, i5, 0, r12.f۳۷۲۹h, r12);
        }
        return objArrP2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final void m(Object[] objArr, int i3, Object obj) {
        int iJ = J();
        Object[] objArrP = p(this.f۴۳۸۸n);
        if (iJ < 32) {
            m.a0(this.f۴۳۸۸n, objArrP, i3 + 1, i3, iJ);
            objArrP[i3] = obj;
            this.f۴۳۸۷m = objArr;
            this.f۴۳۸۸n = objArrP;
            this.f۴۳۸۹o++;
            return;
        }
        Object[] objArr2 = this.f۴۳۸۸n;
        Object obj2 = objArr2[31];
        m.a0(objArr2, objArrP, i3 + 1, i3, 31);
        objArrP[i3] = obj;
        y(objArr, objArrP, s(obj2));
    }

    public final boolean n(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f۴۳۸۶l;
    }

    public final a o(int i3) {
        Object[] objArr = this.f۴۳۸۷m;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root".toString());
        }
        int iG = G() >> 5;
        p۰۳۶k0.c.L(i3, iG);
        int i4 = this.f۴۳۸۵k;
        return i4 == 0 ? new d(i3, objArr) : new j(objArr, i3, iG, i4 / 5);
    }

    public final Object[] p(Object[] objArr) {
        if (objArr == null) {
            return r();
        }
        if (n(objArr)) {
            return objArr;
        }
        Object[] objArrR = r();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        m.c0(objArr, objArrR, 0, length, 6);
        return objArrR;
    }

    public final Object[] q(int i3, Object[] objArr) {
        if (n(objArr)) {
            m.a0(objArr, objArr, i3, 0, 32 - i3);
            return objArr;
        }
        Object[] objArrR = r();
        m.a0(objArr, objArrR, i3, 0, 32 - i3);
        return objArrR;
    }

    public final Object[] r() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f۴۳۸۶l;
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return D(new b(1, collection));
    }

    public final Object[] s(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f۴۳۸۶l;
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        p۰۳۶k0.c.J(i3, b());
        if (G() > i3) {
            C۰۲۷۴h0 r3 = new C۰۲۷۴h0(null);
            Object[] objArr = this.f۴۳۸۷m;
            p۰۴۵m2.j.c(objArr);
            this.f۴۳۸۷m = H(objArr, this.f۴۳۸۵k, i3, obj, r3);
            return r3.f۳۷۲۹h;
        }
        Object[] objArrP = p(this.f۴۳۸۸n);
        if (objArrP != this.f۴۳۸۸n) {
            ((AbstractList) this).modCount++;
        }
        int i4 = i3 & 31;
        Object obj2 = objArrP[i4];
        objArrP[i4] = obj;
        this.f۴۳۸۸n = objArrP;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i3, int i4) {
        if (!(i4 >= 0)) {
            C۰۱۸۱d.X("shift should be positive");
            throw null;
        }
        if (i4 == 0) {
            return objArr;
        }
        int iB0 = p۰۰۰a.a.b0(i3, i4);
        Object obj = objArr[iB0];
        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objT = t((Object[]) obj, i3, i4 - 5);
        if (iB0 < 31) {
            int i5 = iB0 + 1;
            if (objArr[i5] != null) {
                if (n(objArr)) {
                    Arrays.fill(objArr, i5, 32, (Object) null);
                }
                Object[] objArrR = r();
                m.a0(objArr, objArrR, 0, 0, i5);
                objArr = objArrR;
            }
        }
        if (objT == objArr[iB0]) {
            return objArr;
        }
        Object[] objArrP = p(objArr);
        objArrP[iB0] = objT;
        return objArrP;
    }

    public final Object[] u(Object[] objArr, int i3, int i4, C۰۲۷۴h0 r9) {
        Object[] objArrU;
        int iB0 = p۰۰۰a.a.b0(i4 - 1, i3);
        if (i3 == 5) {
            r9.f۳۷۲۹h = objArr[iB0];
            objArrU = null;
        } else {
            Object obj = objArr[iB0];
            p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrU = u((Object[]) obj, i3 - 5, i4, r9);
        }
        if (objArrU == null && iB0 == 0) {
            return null;
        }
        Object[] objArrP = p(objArr);
        objArrP[iB0] = objArrU;
        return objArrP;
    }

    public final void v(Object[] objArr, int i3, int i4) {
        if (i4 == 0) {
            this.f۴۳۸۷m = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f۴۳۸۸n = objArr;
            this.f۴۳۸۹o = i3;
            this.f۴۳۸۵k = i4;
            return;
        }
        C۰۲۷۴h0 r3 = new C۰۲۷۴h0(null);
        p۰۴۵m2.j.c(objArr);
        Object[] objArrU = u(objArr, i4, i3, r3);
        p۰۴۵m2.j.c(objArrU);
        Object obj = r3.f۳۷۲۹h;
        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f۴۳۸۸n = (Object[]) obj;
        this.f۴۳۸۹o = i3;
        if (objArrU[1] == null) {
            this.f۴۳۸۷m = (Object[]) objArrU[0];
            i4 -= 5;
        } else {
            this.f۴۳۸۷m = objArrU;
        }
        this.f۴۳۸۵k = i4;
    }

    public final Object[] w(Object[] objArr, int i3, int i4, Iterator it) {
        if (!it.hasNext()) {
            C۰۱۸۱d.X("invalid buffersIterator");
            throw null;
        }
        if (!(i4 >= 0)) {
            C۰۱۸۱d.X("negative shift");
            throw null;
        }
        if (i4 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrP = p(objArr);
        int iB0 = p۰۰۰a.a.b0(i3, i4);
        int i5 = i4 - 5;
        objArrP[iB0] = w((Object[]) objArrP[iB0], i3, i5, it);
        while (true) {
            iB0++;
            if (iB0 >= 32 || !it.hasNext()) {
                break;
            }
            objArrP[iB0] = w((Object[]) objArrP[iB0], 0, i5, it);
        }
        return objArrP;
    }

    public final Object[] x(Object[] objArr, int i3, Object[][] objArr2) {
        C۰۴۳۷c r7 = p۰۴۵m2.j.h(objArr2);
        int i4 = i3 >> 5;
        int i5 = this.f۴۳۸۵k;
        Object[] objArrW = i4 < (1 << i5) ? w(objArr, i3, i5, r7) : p(objArr);
        while (r7.hasNext()) {
            this.f۴۳۸۵k += 5;
            objArrW = s(objArrW);
            int i6 = this.f۴۳۸۵k;
            w(objArrW, 1 << i6, i6, r7);
        }
        return objArrW;
    }

    public final void y(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i3 = this.f۴۳۸۹o;
        int i4 = i3 >> 5;
        int i5 = this.f۴۳۸۵k;
        if (i4 > (1 << i5)) {
            this.f۴۳۸۷m = z(this.f۴۳۸۵k + 5, s(objArr), objArr2);
            this.f۴۳۸۸n = objArr3;
            this.f۴۳۸۵k += 5;
        } else {
            if (objArr == null) {
                this.f۴۳۸۷m = objArr2;
                this.f۴۳۸۸n = objArr3;
                this.f۴۳۸۹o = i3 + 1;
                return;
            }
            this.f۴۳۸۷m = z(i5, objArr, objArr2);
            this.f۴۳۸۸n = objArr3;
        }
        this.f۴۳۸۹o++;
    }

    public final Object[] z(int i3, Object[] objArr, Object[] objArr2) {
        int iB0 = p۰۰۰a.a.b0(b() - 1, i3);
        Object[] objArrP = p(objArr);
        if (i3 == 5) {
            objArrP[iB0] = objArr2;
        } else {
            objArrP[iB0] = z(i3 - 5, (Object[]) objArrP[iB0], objArr2);
        }
        return objArrP;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        p۰۳۶k0.c.L(i3, b());
        return new h(this, i3);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iJ = J();
        if (iJ < 32) {
            Object[] objArrP = p(this.f۴۳۸۸n);
            objArrP[iJ] = obj;
            this.f۴۳۸۸n = objArrP;
            this.f۴۳۸۹o = b() + 1;
        } else {
            y(this.f۴۳۸۷m, this.f۴۳۸۸n, s(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iJ = J();
        Iterator it = collection.iterator();
        if (32 - iJ >= collection.size()) {
            Object[] objArrP = p(this.f۴۳۸۸n);
            i(objArrP, iJ, it);
            this.f۴۳۸۸n = objArrP;
        } else {
            int size = ((collection.size() + iJ) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrP2 = p(this.f۴۳۸۸n);
            i(objArrP2, iJ, it);
            objArr[0] = objArrP2;
            for (int i3 = 1; i3 < size; i3++) {
                Object[] objArrR = r();
                i(objArrR, 0, it);
                objArr[i3] = objArrR;
            }
            this.f۴۳۸۷m = x(this.f۴۳۸۷m, G(), objArr);
            Object[] objArrR2 = r();
            i(objArrR2, 0, it);
            this.f۴۳۸۸n = objArrR2;
        }
        this.f۴۳۸۹o = collection.size() + this.f۴۳۸۹o;
        return true;
    }
}
