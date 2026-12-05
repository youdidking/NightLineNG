package M;

import H.C۰۱۸۱d;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f۴۴۶۶e = new n(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f۴۴۶۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۴۴۶۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.b f۴۴۶۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f۴۴۷۰d;

    public n(int i3, int i4, Object[] objArr, O.b bVar) {
        this.f۴۴۶۷a = i3;
        this.f۴۴۶۸b = i4;
        this.f۴۴۶۹c = bVar;
        this.f۴۴۷۰d = objArr;
    }

    public static n j(int i3, Object obj, Object obj2, int i4, Object obj3, Object obj4, int i5, O.b bVar) {
        if (i5 > 30) {
            return new n(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iJ0 = p۰۳۶k0.c.j0(i3, i5);
        int iJ1 = p۰۳۶k0.c.j0(i4, i5);
        if (iJ0 == iJ1) {
            return new n(0, 1 << iJ0, new Object[]{j(i3, obj, obj2, i4, obj3, obj4, i5 + 5, bVar)}, bVar);
        }
        Object[] objArr = new Object[4];
        if (iJ0 < iJ1) {
            objArr[0] = obj;
            objArr[1] = obj2;
            objArr[2] = obj3;
            objArr[3] = obj4;
        } else {
            objArr[0] = obj3;
            objArr[1] = obj4;
            objArr[2] = obj;
            objArr[3] = obj2;
        }
        return new n((1 << iJ0) | (1 << iJ1), 0, objArr, bVar);
    }

    public final Object[] a(int i3, int i4, int i5, Object obj, Object obj2, int i6, O.b bVar) {
        Object obj3 = this.f۴۴۷۰d[i3];
        n nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i3), i5, obj, obj2, i6 + 5, bVar);
        int iT = t(i4);
        int i7 = iT + 1;
        Object[] objArr = this.f۴۴۷۰d;
        Object[] objArr2 = new Object[objArr.length - 1];
        Z1.m.c0(objArr, objArr2, 0, i3, 6);
        Z1.m.a0(objArr, objArr2, i3, i3 + 2, i7);
        objArr2[iT - 1] = nVarJ;
        Z1.m.a0(objArr, objArr2, iT, i7, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.f۴۴۶۸b == 0) {
            return this.f۴۴۷۰d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f۴۴۶۷a);
        int length = this.f۴۴۷۰d.length;
        for (int i3 = iBitCount * 2; i3 < length; i3++) {
            iBitCount += s(i3).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        p۰۶۰r2.b bVarO = X.k.O(X.k.P(0, this.f۴۴۷۰d.length));
        int i3 = bVarO.f۱۰۳۰۱h;
        int i4 = bVarO.f۱۰۳۰۲i;
        int i5 = bVarO.f۱۰۳۰۳j;
        if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
            while (!p۰۴۵m2.j.a(obj, this.f۴۴۷۰d[i3])) {
                if (i3 != i4) {
                    i3 += i5;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i3, int i4, Object obj) {
        int iJ0 = 1 << p۰۳۶k0.c.j0(i3, i4);
        if (h(iJ0)) {
            return p۰۴۵m2.j.a(obj, this.f۴۴۷۰d[f(iJ0)]);
        }
        if (!i(iJ0)) {
            return false;
        }
        n nVarS = s(t(iJ0));
        return i4 == 30 ? nVarS.c(obj) : nVarS.d(i3, i4 + 5, obj);
    }

    public final boolean e(n nVar) {
        if (this == nVar) {
            return true;
        }
        if (this.f۴۴۶۸b != nVar.f۴۴۶۸b || this.f۴۴۶۷a != nVar.f۴۴۶۷a) {
            return false;
        }
        int length = this.f۴۴۷۰d.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.f۴۴۷۰d[i3] != nVar.f۴۴۷۰d[i3]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i3) {
        return Integer.bitCount((i3 - 1) & this.f۴۴۶۷a) * 2;
    }

    public final Object g(int i3, int i4, Object obj) {
        int iJ0 = 1 << p۰۳۶k0.c.j0(i3, i4);
        if (h(iJ0)) {
            int iF = f(iJ0);
            if (p۰۴۵m2.j.a(obj, this.f۴۴۷۰d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iJ0)) {
            return null;
        }
        n nVarS = s(t(iJ0));
        if (i4 != 30) {
            return nVarS.g(i3, i4 + 5, obj);
        }
        p۰۶۰r2.b bVarO = X.k.O(X.k.P(0, nVarS.f۴۴۷۰d.length));
        int i5 = bVarO.f۱۰۳۰۱h;
        int i6 = bVarO.f۱۰۳۰۲i;
        int i7 = bVarO.f۱۰۳۰۳j;
        if ((i7 <= 0 || i5 > i6) && (i7 >= 0 || i6 > i5)) {
            return null;
        }
        while (!p۰۴۵m2.j.a(obj, nVarS.f۴۴۷۰d[i5])) {
            if (i5 == i6) {
                return null;
            }
            i5 += i7;
        }
        return nVarS.x(i5);
    }

    public final boolean h(int i3) {
        return (i3 & this.f۴۴۶۷a) != 0;
    }

    public final boolean i(int i3) {
        return (i3 & this.f۴۴۶۸b) != 0;
    }

    public final n k(int i3, P.d dVar) {
        dVar.getClass();
        dVar.e(dVar.f۶۱۲۳l - 1);
        dVar.f۶۱۲۱j = x(i3);
        Object[] objArr = this.f۴۴۷۰d;
        if (objArr.length == 2) {
            return null;
        }
        O.b bVar = dVar.f۶۱۱۹h;
        O.b bVar2 = this.f۴۴۶۹c;
        Object[] objArrC = p۰۳۶k0.c.C(i3, objArr);
        if (bVar2 != bVar) {
            return new n(0, 0, objArrC, dVar.f۶۱۱۹h);
        }
        this.f۴۴۷۰d = objArrC;
        return this;
    }

    public final n l(int i3, Object obj, Object obj2, int i4, P.d dVar) {
        n nVarL;
        int iJ0 = 1 << p۰۳۶k0.c.j0(i3, i4);
        boolean zH = h(iJ0);
        O.b bVar = this.f۴۴۶۹c;
        if (zH) {
            int iF = f(iJ0);
            if (!p۰۴۵m2.j.a(obj, this.f۴۴۷۰d[iF])) {
                dVar.getClass();
                dVar.e(dVar.f۶۱۲۳l + 1);
                O.b bVar2 = dVar.f۶۱۱۹h;
                if (bVar != bVar2) {
                    return new n(this.f۴۴۶۷a ^ iJ0, this.f۴۴۶۸b | iJ0, a(iF, iJ0, i3, obj, obj2, i4, bVar2), bVar2);
                }
                this.f۴۴۷۰d = a(iF, iJ0, i3, obj, obj2, i4, bVar2);
                this.f۴۴۶۷a ^= iJ0;
                this.f۴۴۶۸b |= iJ0;
                return this;
            }
            dVar.f۶۱۲۱j = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (bVar == dVar.f۶۱۱۹h) {
                this.f۴۴۷۰d[iF + 1] = obj2;
                return this;
            }
            dVar.f۶۱۲۲k++;
            Object[] objArr = this.f۴۴۷۰d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new n(this.f۴۴۶۷a, this.f۴۴۶۸b, objArrCopyOf, dVar.f۶۱۱۹h);
        }
        if (!i(iJ0)) {
            dVar.getClass();
            dVar.e(dVar.f۶۱۲۳l + 1);
            O.b bVar3 = dVar.f۶۱۱۹h;
            int iF2 = f(iJ0);
            if (bVar != bVar3) {
                return new n(this.f۴۴۶۷a | iJ0, this.f۴۴۶۸b, p۰۳۶k0.c.z(this.f۴۴۷۰d, iF2, obj, obj2), bVar3);
            }
            this.f۴۴۷۰d = p۰۳۶k0.c.z(this.f۴۴۷۰d, iF2, obj, obj2);
            this.f۴۴۶۷a |= iJ0;
            return this;
        }
        int iT = t(iJ0);
        n nVarS = s(iT);
        if (i4 == 30) {
            p۰۶۰r2.b bVarO = X.k.O(X.k.P(0, nVarS.f۴۴۷۰d.length));
            int i5 = bVarO.f۱۰۳۰۱h;
            int i6 = bVarO.f۱۰۳۰۲i;
            int i7 = bVarO.f۱۰۳۰۳j;
            if ((i7 <= 0 || i5 > i6) && (i7 >= 0 || i6 > i5)) {
                dVar.getClass();
                dVar.e(dVar.f۶۱۲۳l + 1);
                nVarL = new n(0, 0, p۰۳۶k0.c.z(nVarS.f۴۴۷۰d, 0, obj, obj2), dVar.f۶۱۱۹h);
            } else {
                while (true) {
                    if (!p۰۴۵m2.j.a(obj, nVarS.f۴۴۷۰d[i5])) {
                        if (i5 == i6) {
                            break;
                        }
                        i5 += i7;
                    } else {
                        dVar.f۶۱۲۱j = nVarS.x(i5);
                        if (nVarS.f۴۴۶۹c == dVar.f۶۱۱۹h) {
                            nVarS.f۴۴۷۰d[i5 + 1] = obj2;
                            nVarL = nVarS;
                        } else {
                            dVar.f۶۱۲۲k++;
                            Object[] objArr2 = nVarS.f۴۴۷۰d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            p۰۴۵m2.j.e(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i5 + 1] = obj2;
                            nVarL = new n(0, 0, objArrCopyOf2, dVar.f۶۱۱۹h);
                        }
                    }
                }
                dVar.getClass();
                dVar.e(dVar.f۶۱۲۳l + 1);
                nVarL = new n(0, 0, p۰۳۶k0.c.z(nVarS.f۴۴۷۰d, 0, obj, obj2), dVar.f۶۱۱۹h);
            }
        } else {
            nVarL = nVarS.l(i3, obj, obj2, i4 + 5, dVar);
        }
        return nVarS == nVarL ? this : r(iT, nVarL, dVar.f۶۱۱۹h);
    }

    public final n m(n nVar, int i3, O.a aVar, P.d dVar) {
        n nVar2;
        Object[] objArr;
        int i4;
        n nVarJ;
        if (this == nVar) {
            aVar.f۴۷۰۶a += b();
            return this;
        }
        int i5 = 0;
        if (i3 > 30) {
            O.b bVar = dVar.f۶۱۱۹h;
            int i6 = nVar.f۴۴۶۸b;
            Object[] objArr2 = this.f۴۴۷۰d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + nVar.f۴۴۷۰d.length);
            p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.f۴۴۷۰d.length;
            p۰۶۰r2.b bVarO = X.k.O(X.k.P(0, nVar.f۴۴۷۰d.length));
            int i7 = bVarO.f۱۰۳۰۱h;
            int i8 = bVarO.f۱۰۳۰۲i;
            int i9 = bVarO.f۱۰۳۰۳j;
            if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                while (true) {
                    if (c(nVar.f۴۴۷۰d[i7])) {
                        aVar.f۴۷۰۶a++;
                    } else {
                        Object[] objArr3 = nVar.f۴۴۷۰d;
                        objArrCopyOf[length] = objArr3[i7];
                        objArrCopyOf[length + 1] = objArr3[i7 + 1];
                        length += 2;
                    }
                    if (i7 == i8) {
                        break;
                    }
                    i7 += i9;
                }
            }
            if (length == this.f۴۴۷۰d.length) {
                return this;
            }
            if (length == nVar.f۴۴۷۰d.length) {
                return nVar;
            }
            if (length == objArrCopyOf.length) {
                return new n(0, 0, objArrCopyOf, bVar);
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
            p۰۴۵m2.j.e(objArrCopyOf2, "copyOf(this, newSize)");
            return new n(0, 0, objArrCopyOf2, bVar);
        }
        int i10 = this.f۴۴۶۸b | nVar.f۴۴۶۸b;
        int i11 = this.f۴۴۶۷a;
        int i12 = nVar.f۴۴۶۷a;
        int i13 = (i11 ^ i12) & (~i10);
        int i14 = i11 & i12;
        int i15 = i13;
        while (i14 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i14);
            if (p۰۴۵m2.j.a(this.f۴۴۷۰d[f(iLowestOneBit)], nVar.f۴۴۷۰d[nVar.f(iLowestOneBit)])) {
                i15 |= iLowestOneBit;
            } else {
                i10 |= iLowestOneBit;
            }
            i14 ^= iLowestOneBit;
        }
        if (!((i10 & i15) == 0)) {
            C۰۱۸۱d.Y("Check failed.");
            throw null;
        }
        if (p۰۴۵m2.j.a(this.f۴۴۶۹c, dVar.f۶۱۱۹h) && this.f۴۴۶۷a == i15 && this.f۴۴۶۸b == i10) {
            nVar2 = this;
        } else {
            nVar2 = new n(i15, i10, new Object[Integer.bitCount(i10) + (Integer.bitCount(i15) * 2)], null);
        }
        int i16 = i10;
        int i17 = 0;
        while (i16 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i16);
            Object[] objArr4 = nVar2.f۴۴۷۰d;
            int length2 = (objArr4.length - 1) - i17;
            if (i(iLowestOneBit2)) {
                nVarJ = s(t(iLowestOneBit2));
                if (nVar.i(iLowestOneBit2)) {
                    nVarJ = nVarJ.m(nVar.s(nVar.t(iLowestOneBit2)), i3 + 5, aVar, dVar);
                } else if (nVar.h(iLowestOneBit2)) {
                    int iF = nVar.f(iLowestOneBit2);
                    Object obj = nVar.f۴۴۷۰d[iF];
                    Object objX = nVar.x(iF);
                    int i18 = dVar.f۶۱۲۳l;
                    objArr = objArr4;
                    nVarJ = nVarJ.l(obj != null ? obj.hashCode() : i5, obj, objX, i3 + 5, dVar);
                    if (dVar.f۶۱۲۳l == i18) {
                        aVar.f۴۷۰۶a++;
                    }
                    i4 = iLowestOneBit2;
                }
                objArr = objArr4;
                i4 = iLowestOneBit2;
            } else {
                objArr = objArr4;
                i4 = iLowestOneBit2;
                if (nVar.i(i4)) {
                    nVarJ = nVar.s(nVar.t(i4));
                    if (h(i4)) {
                        int iF2 = f(i4);
                        Object obj2 = this.f۴۴۷۰d[iF2];
                        int i19 = i3 + 5;
                        if (nVarJ.d(obj2 != null ? obj2.hashCode() : 0, i19, obj2)) {
                            aVar.f۴۷۰۶a++;
                        } else {
                            nVarJ = nVarJ.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i19, dVar);
                        }
                    }
                } else {
                    int iF3 = f(i4);
                    Object obj3 = this.f۴۴۷۰d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = nVar.f(i4);
                    Object obj4 = nVar.f۴۴۷۰d[iF4];
                    nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, nVar.x(iF4), i3 + 5, dVar.f۶۱۱۹h);
                }
            }
            objArr[length2] = nVarJ;
            i17++;
            i16 ^= i4;
            i5 = 0;
        }
        int i20 = 0;
        while (i15 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i15);
            int i21 = i20 * 2;
            if (nVar.h(iLowestOneBit3)) {
                int iF5 = nVar.f(iLowestOneBit3);
                Object[] objArr5 = nVar2.f۴۴۷۰d;
                objArr5[i21] = nVar.f۴۴۷۰d[iF5];
                objArr5[i21 + 1] = nVar.x(iF5);
                if (h(iLowestOneBit3)) {
                    aVar.f۴۷۰۶a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = nVar2.f۴۴۷۰d;
                objArr6[i21] = this.f۴۴۷۰d[iF6];
                objArr6[i21 + 1] = x(iF6);
            }
            i20++;
            i15 ^= iLowestOneBit3;
        }
        if (e(nVar2)) {
            return this;
        }
        return nVar.e(nVar2) ? nVar : nVar2;
    }

    public final n n(int i3, Object obj, int i4, P.d dVar) {
        n nVarN;
        int iJ0 = 1 << p۰۳۶k0.c.j0(i3, i4);
        if (h(iJ0)) {
            int iF = f(iJ0);
            return p۰۴۵m2.j.a(obj, this.f۴۴۷۰d[iF]) ? p(iF, iJ0, dVar) : this;
        }
        if (!i(iJ0)) {
            return this;
        }
        int iT = t(iJ0);
        n nVarS = s(iT);
        if (i4 == 30) {
            p۰۶۰r2.b bVarO = X.k.O(X.k.P(0, nVarS.f۴۴۷۰d.length));
            int i5 = bVarO.f۱۰۳۰۱h;
            int i6 = bVarO.f۱۰۳۰۲i;
            int i7 = bVarO.f۱۰۳۰۳j;
            if ((i7 > 0 && i5 <= i6) || (i7 < 0 && i6 <= i5)) {
                while (true) {
                    if (!p۰۴۵m2.j.a(obj, nVarS.f۴۴۷۰d[i5])) {
                        if (i5 == i6) {
                            nVarN = nVarS;
                            break;
                        }
                        i5 += i7;
                    } else {
                        nVarN = nVarS.k(i5, dVar);
                        break;
                    }
                }
            } else {
                nVarN = nVarS;
                break;
            }
        } else {
            nVarN = nVarS.n(i3, obj, i4 + 5, dVar);
        }
        return q(nVarS, nVarN, iT, iJ0, dVar.f۶۱۱۹h);
    }

    public final n o(int i3, Object obj, Object obj2, int i4, P.d dVar) {
        n nVarO;
        int iJ0 = 1 << p۰۳۶k0.c.j0(i3, i4);
        if (h(iJ0)) {
            int iF = f(iJ0);
            return (p۰۴۵m2.j.a(obj, this.f۴۴۷۰d[iF]) && p۰۴۵m2.j.a(obj2, x(iF))) ? p(iF, iJ0, dVar) : this;
        }
        if (!i(iJ0)) {
            return this;
        }
        int iT = t(iJ0);
        n nVarS = s(iT);
        if (i4 == 30) {
            p۰۶۰r2.b bVarO = X.k.O(X.k.P(0, nVarS.f۴۴۷۰d.length));
            int i5 = bVarO.f۱۰۳۰۱h;
            int i6 = bVarO.f۱۰۳۰۲i;
            int i7 = bVarO.f۱۰۳۰۳j;
            if ((i7 > 0 && i5 <= i6) || (i7 < 0 && i6 <= i5)) {
                while (true) {
                    if (!p۰۴۵m2.j.a(obj, nVarS.f۴۴۷۰d[i5]) || !p۰۴۵m2.j.a(obj2, nVarS.x(i5))) {
                        if (i5 == i6) {
                            nVarO = nVarS;
                            break;
                        }
                        i5 += i7;
                    } else {
                        nVarO = nVarS.k(i5, dVar);
                        break;
                    }
                }
            } else {
                nVarO = nVarS;
                break;
            }
        } else {
            nVarO = nVarS.o(i3, obj, obj2, i4 + 5, dVar);
        }
        return q(nVarS, nVarO, iT, iJ0, dVar.f۶۱۱۹h);
    }

    public final n p(int i3, int i4, P.d dVar) {
        dVar.getClass();
        dVar.e(dVar.f۶۱۲۳l - 1);
        dVar.f۶۱۲۱j = x(i3);
        Object[] objArr = this.f۴۴۷۰d;
        if (objArr.length == 2) {
            return null;
        }
        O.b bVar = dVar.f۶۱۱۹h;
        O.b bVar2 = this.f۴۴۶۹c;
        Object[] objArrC = p۰۳۶k0.c.C(i3, objArr);
        if (bVar2 != bVar) {
            return new n(i4 ^ this.f۴۴۶۷a, this.f۴۴۶۸b, objArrC, dVar.f۶۱۱۹h);
        }
        this.f۴۴۷۰d = objArrC;
        this.f۴۴۶۷a ^= i4;
        return this;
    }

    public final n q(n nVar, n nVar2, int i3, int i4, O.b bVar) {
        O.b bVar2 = this.f۴۴۶۹c;
        if (nVar2 == null) {
            Object[] objArr = this.f۴۴۷۰d;
            if (objArr.length == 1) {
                return null;
            }
            Object[] objArrD = p۰۳۶k0.c.D(i3, objArr);
            if (bVar2 != bVar) {
                return new n(this.f۴۴۶۷a, i4 ^ this.f۴۴۶۸b, objArrD, bVar);
            }
            this.f۴۴۷۰d = objArrD;
            this.f۴۴۶۸b ^= i4;
        } else if (bVar2 == bVar || nVar != nVar2) {
            return r(i3, nVar2, bVar);
        }
        return this;
    }

    public final n r(int i3, n nVar, O.b bVar) {
        Object[] objArr = this.f۴۴۷۰d;
        if (objArr.length == 1 && nVar.f۴۴۷۰d.length == 2 && nVar.f۴۴۶۸b == 0) {
            nVar.f۴۴۶۷a = this.f۴۴۶۸b;
            return nVar;
        }
        if (this.f۴۴۶۹c == bVar) {
            objArr[i3] = nVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i3] = nVar;
        return new n(this.f۴۴۶۷a, this.f۴۴۶۸b, objArrCopyOf, bVar);
    }

    public final n s(int i3) {
        Object obj = this.f۴۴۷۰d[i3];
        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (n) obj;
    }

    public final int t(int i3) {
        return (this.f۴۴۷۰d.length - 1) - Integer.bitCount((i3 - 1) & this.f۴۴۶۸b);
    }

    public final m u(int i3, int i4, Object obj, Object obj2) {
        m mVarU;
        int i5 = 1;
        int iJ0 = 1 << p۰۳۶k0.c.j0(i3, i4);
        int i6 = 0;
        if (h(iJ0)) {
            int iF = f(iJ0);
            if (!p۰۴۵m2.j.a(obj, this.f۴۴۷۰d[iF])) {
                return new m(i5, 0, new n(this.f۴۴۶۷a ^ iJ0, this.f۴۴۶۸b | iJ0, a(iF, iJ0, i3, obj, obj2, i4, null), null));
            }
            if (x(iF) == obj2) {
                return null;
            }
            Object[] objArr = this.f۴۴۷۰d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new m(i6, 0, new n(this.f۴۴۶۷a, this.f۴۴۶۸b, objArrCopyOf, null));
        }
        if (!i(iJ0)) {
            return new m(i5, 0, new n(this.f۴۴۶۷a | iJ0, this.f۴۴۶۸b, p۰۳۶k0.c.z(this.f۴۴۷۰d, f(iJ0), obj, obj2), null));
        }
        int iT = t(iJ0);
        n nVarS = s(iT);
        if (i4 == 30) {
            p۰۶۰r2.b bVarO = X.k.O(X.k.P(0, nVarS.f۴۴۷۰d.length));
            int i7 = bVarO.f۱۰۳۰۱h;
            int i8 = bVarO.f۱۰۳۰۲i;
            int i9 = bVarO.f۱۰۳۰۳j;
            if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                while (true) {
                    if (!p۰۴۵m2.j.a(obj, nVarS.f۴۴۷۰d[i7])) {
                        if (i7 == i8) {
                            mVarU = new m(i5, 0, new n(0, 0, p۰۳۶k0.c.z(nVarS.f۴۴۷۰d, 0, obj, obj2), null));
                            break;
                        }
                        i7 += i9;
                    } else {
                        if (obj2 != nVarS.x(i7)) {
                            Object[] objArr2 = nVarS.f۴۴۷۰d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            p۰۴۵m2.j.e(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i7 + 1] = obj2;
                            mVarU = new m(i6, 0, new n(0, 0, objArrCopyOf2, null));
                            break;
                        }
                        mVarU = null;
                        break;
                    }
                }
            } else {
                mVarU = new m(i5, 0, new n(0, 0, p۰۳۶k0.c.z(nVarS.f۴۴۷۰d, 0, obj, obj2), null));
                break;
            }
            if (mVarU == null) {
                return null;
            }
        } else {
            mVarU = nVarS.u(i3, i4 + 5, obj, obj2);
            if (mVarU == null) {
                return null;
            }
        }
        mVarU.f۴۴۶۵c = w(iT, iJ0, (n) mVarU.f۴۴۶۵c);
        return mVarU;
    }

    public final n v(int i3, int i4, Object obj) {
        n nVarV;
        int iJ0 = 1 << p۰۳۶k0.c.j0(i3, i4);
        if (h(iJ0)) {
            int iF = f(iJ0);
            if (!p۰۴۵m2.j.a(obj, this.f۴۴۷۰d[iF])) {
                return this;
            }
            Object[] objArr = this.f۴۴۷۰d;
            if (objArr.length == 2) {
                return null;
            }
            return new n(this.f۴۴۶۷a ^ iJ0, this.f۴۴۶۸b, p۰۳۶k0.c.C(iF, objArr), null);
        }
        if (!i(iJ0)) {
            return this;
        }
        int iT = t(iJ0);
        n nVarS = s(iT);
        if (i4 == 30) {
            p۰۶۰r2.b bVarO = X.k.O(X.k.P(0, nVarS.f۴۴۷۰d.length));
            int i5 = bVarO.f۱۰۳۰۱h;
            int i6 = bVarO.f۱۰۳۰۲i;
            int i7 = bVarO.f۱۰۳۰۳j;
            if ((i7 > 0 && i5 <= i6) || (i7 < 0 && i6 <= i5)) {
                while (true) {
                    if (!p۰۴۵m2.j.a(obj, nVarS.f۴۴۷۰d[i5])) {
                        if (i5 == i6) {
                            nVarV = nVarS;
                            break;
                        }
                        i5 += i7;
                    } else {
                        Object[] objArr2 = nVarS.f۴۴۷۰d;
                        if (objArr2.length != 2) {
                            nVarV = new n(0, 0, p۰۳۶k0.c.C(i5, objArr2), null);
                            break;
                        }
                        nVarV = null;
                        break;
                    }
                }
            } else {
                nVarV = nVarS;
                break;
            }
        } else {
            nVarV = nVarS.v(i3, i4 + 5, obj);
        }
        if (nVarV != null) {
            return nVarS != nVarV ? w(iT, iJ0, nVarV) : this;
        }
        Object[] objArr3 = this.f۴۴۷۰d;
        if (objArr3.length == 1) {
            return null;
        }
        return new n(this.f۴۴۶۷a, iJ0 ^ this.f۴۴۶۸b, p۰۳۶k0.c.D(iT, objArr3), null);
    }

    public final n w(int i3, int i4, n nVar) {
        Object[] objArr = nVar.f۴۴۷۰d;
        if (objArr.length != 2 || nVar.f۴۴۶۸b != 0) {
            Object[] objArr2 = this.f۴۴۷۰d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i3] = nVar;
            return new n(this.f۴۴۶۷a, this.f۴۴۶۸b, objArrCopyOf, null);
        }
        if (this.f۴۴۷۰d.length == 1) {
            nVar.f۴۴۶۷a = this.f۴۴۶۸b;
            return nVar;
        }
        int iF = f(i4);
        Object[] objArr3 = this.f۴۴۷۰d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        p۰۴۵m2.j.e(objArrCopyOf2, "copyOf(this, newSize)");
        Z1.m.a0(objArrCopyOf2, objArrCopyOf2, i3 + 2, i3 + 1, objArr3.length);
        Z1.m.a0(objArrCopyOf2, objArrCopyOf2, iF + 2, iF, i3);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new n(this.f۴۴۶۷a ^ i4, i4 ^ this.f۴۴۶۸b, objArrCopyOf2, null);
    }

    public final Object x(int i3) {
        return this.f۴۴۷۰d[i3 + 1];
    }
}
