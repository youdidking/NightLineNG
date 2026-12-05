package L;

import H.C۰۱۸۱d;
import I1.C۰۲۷۴h0;
import Z1.m;
import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object[] f۴۳۷۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f۴۳۷۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۴۳۸۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f۴۳۸۱k;

    public e(Object[] objArr, Object[] objArr2, int i3, int i4) {
        this.f۴۳۷۸h = objArr;
        this.f۴۳۷۹i = objArr2;
        this.f۴۳۸۰j = i3;
        this.f۴۳۸۱k = i4;
        if (b() > 32) {
            int length = objArr2.length;
            return;
        }
        C۰۱۸۱d.X("Trie-based persistent vector should have at least 33 elements, got " + b());
        throw null;
    }

    public static Object[] o(Object[] objArr, int i3, int i4, Object obj, C۰۲۷۴h0 r9) {
        Object[] objArrCopyOf;
        int iB0 = p۰۰۰a.a.b0(i4, i3);
        if (i3 == 0) {
            if (iB0 == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
            }
            m.a0(objArr, objArrCopyOf, iB0 + 1, iB0, 31);
            r9.f۳۷۲۹h = objArr[31];
            objArrCopyOf[iB0] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        p۰۴۵m2.j.e(objArrCopyOf2, "copyOf(this, newSize)");
        int i5 = i3 - 5;
        Object obj2 = objArr[iB0];
        p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iB0] = o((Object[]) obj2, i5, i4, obj, r9);
        while (true) {
            iB0++;
            if (iB0 >= 32 || objArrCopyOf2[iB0] == null) {
                break;
            }
            Object obj3 = objArr[iB0];
            p۰۴۵m2.j.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iB0] = o((Object[]) obj3, i5, 0, r9.f۳۷۲۹h, r9);
        }
        return objArrCopyOf2;
    }

    public static Object[] q(Object[] objArr, int i3, int i4, C۰۲۷۴h0 r8) {
        Object[] objArrQ;
        int iB0 = p۰۰۰a.a.b0(i4, i3);
        if (i3 == 5) {
            r8.f۳۷۲۹h = objArr[iB0];
            objArrQ = null;
        } else {
            Object obj = objArr[iB0];
            p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrQ = q((Object[]) obj, i3 - 5, i4, r8);
        }
        if (objArrQ == null && iB0 == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iB0] = objArrQ;
        return objArrCopyOf;
    }

    public static Object[] w(Object[] objArr, int i3, int i4, Object obj) {
        int iB0 = p۰۰۰a.a.b0(i4, i3);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
        if (i3 == 0) {
            objArrCopyOf[iB0] = obj;
        } else {
            Object obj2 = objArrCopyOf[iB0];
            p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf[iB0] = w((Object[]) obj2, i3 - 5, i4, obj);
        }
        return objArrCopyOf;
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        return this.f۴۳۸۰j;
    }

    @Override // L.c
    public final c c(int i3, Object obj) {
        int i4 = this.f۴۳۸۰j;
        p۰۳۶k0.c.L(i3, i4);
        if (i3 == i4) {
            return g(obj);
        }
        int iV = v();
        Object[] objArr = this.f۴۳۷۸h;
        if (i3 >= iV) {
            return p(objArr, i3 - iV, obj);
        }
        C۰۲۷۴h0 r3 = new C۰۲۷۴h0(null);
        return p(o(objArr, this.f۴۳۸۱k, i3, obj, r3), 0, r3.f۳۷۲۹h);
    }

    @Override // L.c
    public final c g(Object obj) {
        int iV = v();
        int i3 = this.f۴۳۸۰j;
        int i4 = i3 - iV;
        Object[] objArr = this.f۴۳۷۸h;
        Object[] objArr2 = this.f۴۳۷۹i;
        if (i4 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return r(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i4] = obj;
        return new e(objArr, objArrCopyOf, i3 + 1, this.f۴۳۸۱k);
    }

    @Override // java.util.List
    public final Object get(int i3) {
        Object[] objArr;
        p۰۳۶k0.c.J(i3, b());
        if (v() <= i3) {
            objArr = this.f۴۳۷۹i;
        } else {
            objArr = this.f۴۳۷۸h;
            for (int i4 = this.f۴۳۸۱k; i4 > 0; i4 -= 5) {
                Object obj = objArr[p۰۰۰a.a.b0(i3, i4)];
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i3 & 31];
    }

    @Override // L.c
    public final c k(b bVar) {
        f fVarJ = j();
        fVarJ.D(bVar);
        return fVarJ.g();
    }

    @Override // L.c
    public final c l(int i3) {
        p۰۳۶k0.c.J(i3, this.f۴۳۸۰j);
        int iV = v();
        Object[] objArr = this.f۴۳۷۸h;
        int i4 = this.f۴۳۸۱k;
        return i3 >= iV ? u(objArr, iV, i4, i3 - iV) : u(t(objArr, i4, i3, new C۰۲۷۴h0(this.f۴۳۷۹i[0])), iV, i4, 0);
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public final ListIterator listIterator(int i3) {
        p۰۳۶k0.c.L(i3, b());
        return new g(this.f۴۳۷۸h, this.f۴۳۷۹i, i3, b(), (this.f۴۳۸۱k / 5) + 1);
    }

    @Override // L.c
    public final c m(int i3, Object obj) {
        int i4 = this.f۴۳۸۰j;
        p۰۳۶k0.c.J(i3, i4);
        int iV = v();
        Object[] objArr = this.f۴۳۷۸h;
        Object[] objArr2 = this.f۴۳۷۹i;
        int i5 = this.f۴۳۸۱k;
        if (iV > i3) {
            return new e(w(objArr, i5, i3, obj), objArr2, i4, i5);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i3 & 31] = obj;
        return new e(objArr, objArrCopyOf, i4, i5);
    }

    @Override // L.c
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final f j() {
        return new f(this, this.f۴۳۷۸h, this.f۴۳۷۹i, this.f۴۳۸۱k);
    }

    public final e p(Object[] objArr, int i3, Object obj) {
        int iV = v();
        int i4 = this.f۴۳۸۰j;
        int i5 = i4 - iV;
        Object[] objArr2 = this.f۴۳۷۹i;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
        if (i5 < 32) {
            m.a0(objArr2, objArrCopyOf, i3 + 1, i3, i5);
            objArrCopyOf[i3] = obj;
            return new e(objArr, objArrCopyOf, i4 + 1, this.f۴۳۸۱k);
        }
        Object obj2 = objArr2[31];
        m.a0(objArr2, objArrCopyOf, i3 + 1, i3, i5 - 1);
        objArrCopyOf[i3] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return r(objArr, objArrCopyOf, objArr3);
    }

    public final e r(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i3 = this.f۴۳۸۰j;
        int i4 = i3 >> 5;
        int i5 = this.f۴۳۸۱k;
        if (i4 <= (1 << i5)) {
            return new e(s(i5, objArr, objArr2), objArr3, i3 + 1, i5);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i6 = i5 + 5;
        return new e(s(i6, objArr4, objArr2), objArr3, i3 + 1, i6);
    }

    public final Object[] s(int i3, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iB0 = p۰۰۰a.a.b0(b() - 1, i3);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i3 == 5) {
            objArrCopyOf[iB0] = objArr2;
        } else {
            objArrCopyOf[iB0] = s(i3 - 5, (Object[]) objArrCopyOf[iB0], objArr2);
        }
        return objArrCopyOf;
    }

    public final Object[] t(Object[] objArr, int i3, int i4, C۰۲۷۴h0 r10) {
        Object[] objArrCopyOf;
        int iB0 = p۰۰۰a.a.b0(i4, i3);
        if (i3 == 0) {
            if (iB0 == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
            }
            m.a0(objArr, objArrCopyOf, iB0, iB0 + 1, 32);
            objArrCopyOf[31] = r10.f۳۷۲۹h;
            r10.f۳۷۲۹h = objArr[iB0];
            return objArrCopyOf;
        }
        int iB1 = objArr[31] == null ? p۰۰۰a.a.b0(v() - 1, i3) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        p۰۴۵m2.j.e(objArrCopyOf2, "copyOf(this, newSize)");
        int i5 = i3 - 5;
        int i6 = iB0 + 1;
        if (i6 <= iB1) {
            while (true) {
                Object obj = objArrCopyOf2[iB1];
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iB1] = t((Object[]) obj, i5, 0, r10);
                if (iB1 == i6) {
                    break;
                }
                iB1--;
            }
        }
        Object obj2 = objArrCopyOf2[iB0];
        p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iB0] = t((Object[]) obj2, i5, i4, r10);
        return objArrCopyOf2;
    }

    public final c u(Object[] objArr, int i3, int i4, int i5) {
        e eVar;
        int i6 = this.f۴۳۸۰j - i3;
        if (i6 != 1) {
            Object[] objArr2 = this.f۴۳۷۹i;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
            int i7 = i6 - 1;
            if (i5 < i7) {
                m.a0(objArr2, objArrCopyOf, i5, i5 + 1, i6);
            }
            objArrCopyOf[i7] = null;
            return new e(objArr, objArrCopyOf, (i3 + i6) - 1, i4);
        }
        if (i4 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                p۰۴۵m2.j.e(objArr, "copyOf(this, newSize)");
            }
            return new i(objArr);
        }
        C۰۲۷۴h0 r11 = new C۰۲۷۴h0(null);
        Object[] objArrQ = q(objArr, i4, i3 - 1, r11);
        p۰۴۵m2.j.c(objArrQ);
        Object obj = r11.f۳۷۲۹h;
        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (objArrQ[1] == null) {
            Object obj2 = objArrQ[0];
            p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            eVar = new e((Object[]) obj2, objArr3, i3, i4 - 5);
        } else {
            eVar = new e(objArrQ, objArr3, i3, i4);
        }
        return eVar;
    }

    public final int v() {
        return (this.f۴۳۸۰j - 1) & (-32);
    }
}
