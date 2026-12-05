package Z1;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AbstractC۰۴۴۲h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object[] f۶۸۷۰k = new Object[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۶۸۷۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f۶۸۷۲i = f۶۸۷۰k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۸۷۳j;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int length;
        int i4 = this.f۶۸۷۳j;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i3, "index: ", ", size: ", i4));
        }
        if (i3 == i4) {
            i(obj);
            return;
        }
        if (i3 == 0) {
            g(obj);
            return;
        }
        q();
        k(this.f۶۸۷۳j + 1);
        int iP = p(this.f۶۸۷۱h + i3);
        int i5 = this.f۶۸۷۳j;
        if (i3 < ((i5 + 1) >> 1)) {
            if (iP == 0) {
                Object[] objArr = this.f۶۸۷۲i;
                p۰۴۵m2.j.f(objArr, "<this>");
                iP = objArr.length;
            }
            int i6 = iP - 1;
            int i7 = this.f۶۸۷۱h;
            if (i7 == 0) {
                Object[] objArr2 = this.f۶۸۷۲i;
                p۰۴۵m2.j.f(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i7 - 1;
            }
            int i8 = this.f۶۸۷۱h;
            Object[] objArr3 = this.f۶۸۷۲i;
            if (i6 >= i8) {
                objArr3[length] = objArr3[i8];
                m.a0(objArr3, objArr3, i8, i8 + 1, i6 + 1);
            } else {
                m.a0(objArr3, objArr3, i8 - 1, i8, objArr3.length);
                Object[] objArr4 = this.f۶۸۷۲i;
                objArr4[objArr4.length - 1] = objArr4[0];
                m.a0(objArr4, objArr4, 0, 1, i6 + 1);
            }
            this.f۶۸۷۲i[i6] = obj;
            this.f۶۸۷۱h = length;
        } else {
            int iP2 = p(i5 + this.f۶۸۷۱h);
            Object[] objArr5 = this.f۶۸۷۲i;
            if (iP < iP2) {
                m.a0(objArr5, objArr5, iP + 1, iP, iP2);
            } else {
                m.a0(objArr5, objArr5, 1, 0, iP2);
                Object[] objArr6 = this.f۶۸۷۲i;
                objArr6[0] = objArr6[objArr6.length - 1];
                m.a0(objArr6, objArr6, iP + 1, iP, objArr6.length - 1);
            }
            this.f۶۸۷۲i[iP] = obj;
        }
        this.f۶۸۷۳j++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        p۰۴۵m2.j.f(collection, "elements");
        int i4 = this.f۶۸۷۳j;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i3, "index: ", ", size: ", i4));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i3 == this.f۶۸۷۳j) {
            return addAll(collection);
        }
        q();
        k(collection.size() + this.f۶۸۷۳j);
        int iP = p(this.f۶۸۷۳j + this.f۶۸۷۱h);
        int iP2 = p(this.f۶۸۷۱h + i3);
        int size = collection.size();
        if (i3 < ((this.f۶۸۷۳j + 1) >> 1)) {
            int i5 = this.f۶۸۷۱h;
            int length = i5 - size;
            if (iP2 < i5) {
                Object[] objArr = this.f۶۸۷۲i;
                m.a0(objArr, objArr, length, i5, objArr.length);
                Object[] objArr2 = this.f۶۸۷۲i;
                if (size >= iP2) {
                    m.a0(objArr2, objArr2, objArr2.length - size, 0, iP2);
                } else {
                    m.a0(objArr2, objArr2, objArr2.length - size, 0, size);
                    Object[] objArr3 = this.f۶۸۷۲i;
                    m.a0(objArr3, objArr3, 0, size, iP2);
                }
            } else if (length >= 0) {
                Object[] objArr4 = this.f۶۸۷۲i;
                m.a0(objArr4, objArr4, length, i5, iP2);
            } else {
                Object[] objArr5 = this.f۶۸۷۲i;
                length += objArr5.length;
                int i6 = iP2 - i5;
                int length2 = objArr5.length - length;
                if (length2 >= i6) {
                    m.a0(objArr5, objArr5, length, i5, iP2);
                } else {
                    m.a0(objArr5, objArr5, length, i5, i5 + length2);
                    Object[] objArr6 = this.f۶۸۷۲i;
                    m.a0(objArr6, objArr6, 0, this.f۶۸۷۱h + length2, iP2);
                }
            }
            this.f۶۸۷۱h = length;
            j(n(iP2 - size), collection);
        } else {
            int length3 = iP2 + size;
            if (iP2 < iP) {
                int i7 = size + iP;
                Object[] objArr7 = this.f۶۸۷۲i;
                if (i7 <= objArr7.length) {
                    m.a0(objArr7, objArr7, length3, iP2, iP);
                } else if (length3 >= objArr7.length) {
                    length3 -= objArr7.length;
                    m.a0(objArr7, objArr7, length3, iP2, iP);
                } else {
                    int length4 = iP - (i7 - objArr7.length);
                    m.a0(objArr7, objArr7, 0, length4, iP);
                    Object[] objArr8 = this.f۶۸۷۲i;
                    m.a0(objArr8, objArr8, length3, iP2, length4);
                }
            } else {
                Object[] objArr9 = this.f۶۸۷۲i;
                m.a0(objArr9, objArr9, size, 0, iP);
                Object[] objArr10 = this.f۶۸۷۲i;
                if (length3 >= objArr10.length) {
                    m.a0(objArr10, objArr10, length3 - objArr10.length, iP2, objArr10.length);
                } else {
                    m.a0(objArr10, objArr10, 0, objArr10.length - size, objArr10.length);
                    Object[] objArr11 = this.f۶۸۷۲i;
                    m.a0(objArr11, objArr11, length3, iP2, objArr11.length - size);
                }
            }
            j(iP2, collection);
        }
        return true;
    }

    @Override // Z1.AbstractC۰۴۴۲h
    public final int b() {
        return this.f۶۸۷۳j;
    }

    @Override // Z1.AbstractC۰۴۴۲h
    public final Object c(int i3) {
        int i4 = this.f۶۸۷۳j;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i3, "index: ", ", size: ", i4));
        }
        if (i3 == o.R(this)) {
            return s();
        }
        if (i3 == 0) {
            return r();
        }
        q();
        int iP = p(this.f۶۸۷۱h + i3);
        Object[] objArr = this.f۶۸۷۲i;
        Object obj = objArr[iP];
        if (i3 < (this.f۶۸۷۳j >> 1)) {
            int i5 = this.f۶۸۷۱h;
            if (iP >= i5) {
                m.a0(objArr, objArr, i5 + 1, i5, iP);
            } else {
                m.a0(objArr, objArr, 1, 0, iP);
                Object[] objArr2 = this.f۶۸۷۲i;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i6 = this.f۶۸۷۱h;
                m.a0(objArr2, objArr2, i6 + 1, i6, objArr2.length - 1);
            }
            Object[] objArr3 = this.f۶۸۷۲i;
            int i7 = this.f۶۸۷۱h;
            objArr3[i7] = null;
            this.f۶۸۷۱h = l(i7);
        } else {
            int iP2 = p(o.R(this) + this.f۶۸۷۱h);
            Object[] objArr4 = this.f۶۸۷۲i;
            int i8 = iP + 1;
            if (iP <= iP2) {
                m.a0(objArr4, objArr4, iP, i8, iP2 + 1);
            } else {
                m.a0(objArr4, objArr4, iP, i8, objArr4.length);
                Object[] objArr5 = this.f۶۸۷۲i;
                objArr5[objArr5.length - 1] = objArr5[0];
                m.a0(objArr5, objArr5, 0, 1, iP2 + 1);
            }
            this.f۶۸۷۲i[iP2] = null;
        }
        this.f۶۸۷۳j--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            q();
            o(this.f۶۸۷۱h, p(b() + this.f۶۸۷۱h));
        }
        this.f۶۸۷۱h = 0;
        this.f۶۸۷۳j = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f۶۸۷۲i[this.f۶۸۷۱h];
    }

    public final void g(Object obj) {
        q();
        k(this.f۶۸۷۳j + 1);
        int length = this.f۶۸۷۱h;
        if (length == 0) {
            Object[] objArr = this.f۶۸۷۲i;
            p۰۴۵m2.j.f(objArr, "<this>");
            length = objArr.length;
        }
        int i3 = length - 1;
        this.f۶۸۷۱h = i3;
        this.f۶۸۷۲i[i3] = obj;
        this.f۶۸۷۳j++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        int iB = b();
        if (i3 < 0 || i3 >= iB) {
            throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i3, "index: ", ", size: ", iB));
        }
        return this.f۶۸۷۲i[p(this.f۶۸۷۱h + i3)];
    }

    public final void i(Object obj) {
        q();
        k(b() + 1);
        this.f۶۸۷۲i[p(b() + this.f۶۸۷۱h)] = obj;
        this.f۶۸۷۳j = b() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int iP = p(b() + this.f۶۸۷۱h);
        int length = this.f۶۸۷۱h;
        if (length < iP) {
            while (length < iP) {
                if (!p۰۴۵m2.j.a(obj, this.f۶۸۷۲i[length])) {
                    length++;
                }
            }
            return -1;
        }
        if (length < iP) {
            return -1;
        }
        int length2 = this.f۶۸۷۲i.length;
        while (length < length2) {
            if (!p۰۴۵m2.j.a(obj, this.f۶۸۷۲i[length])) {
                length++;
            }
        }
        for (int i3 = 0; i3 < iP; i3++) {
            if (p۰۴۵m2.j.a(obj, this.f۶۸۷۲i[i3])) {
                length = i3 + this.f۶۸۷۲i.length;
            }
        }
        return -1;
        return length - this.f۶۸۷۱h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return b() == 0;
    }

    public final void j(int i3, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f۶۸۷۲i.length;
        while (i3 < length && it.hasNext()) {
            this.f۶۸۷۲i[i3] = it.next();
            i3++;
        }
        int i4 = this.f۶۸۷۱h;
        for (int i5 = 0; i5 < i4 && it.hasNext(); i5++) {
            this.f۶۸۷۲i[i5] = it.next();
        }
        this.f۶۸۷۳j = collection.size() + b();
    }

    public final void k(int i3) {
        if (i3 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f۶۸۷۲i;
        if (i3 <= objArr.length) {
            return;
        }
        if (objArr == f۶۸۷۰k) {
            if (i3 < 10) {
                i3 = 10;
            }
            this.f۶۸۷۲i = new Object[i3];
            return;
        }
        int length = objArr.length;
        int i4 = length + (length >> 1);
        if (i4 - i3 < 0) {
            i4 = i3;
        }
        if (i4 - 2147483639 > 0) {
            i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i4];
        m.a0(objArr, objArr2, 0, this.f۶۸۷۱h, objArr.length);
        Object[] objArr3 = this.f۶۸۷۲i;
        int length2 = objArr3.length;
        int i5 = this.f۶۸۷۱h;
        m.a0(objArr3, objArr2, length2 - i5, 0, i5);
        this.f۶۸۷۱h = 0;
        this.f۶۸۷۲i = objArr2;
    }

    public final int l(int i3) {
        Object[] objArr = this.f۶۸۷۲i;
        p۰۴۵m2.j.f(objArr, "<this>");
        if (i3 == objArr.length - 1) {
            return 0;
        }
        return i3 + 1;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f۶۸۷۲i[p(o.R(this) + this.f۶۸۷۱h)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int iP = p(this.f۶۸۷۳j + this.f۶۸۷۱h);
        int i3 = this.f۶۸۷۱h;
        if (i3 < iP) {
            length = iP - 1;
            if (i3 <= length) {
                while (!p۰۴۵m2.j.a(obj, this.f۶۸۷۲i[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                return length - this.f۶۸۷۱h;
            }
            return -1;
        }
        if (i3 > iP) {
            for (int i4 = iP - 1; -1 < i4; i4--) {
                if (p۰۴۵m2.j.a(obj, this.f۶۸۷۲i[i4])) {
                    length = i4 + this.f۶۸۷۲i.length;
                    return length - this.f۶۸۷۱h;
                }
            }
            Object[] objArr = this.f۶۸۷۲i;
            p۰۴۵m2.j.f(objArr, "<this>");
            length = objArr.length - 1;
            int i5 = this.f۶۸۷۱h;
            if (i5 <= length) {
                while (!p۰۴۵m2.j.a(obj, this.f۶۸۷۲i[length])) {
                    if (length != i5) {
                        length--;
                    }
                }
                return length - this.f۶۸۷۱h;
            }
        }
        return -1;
    }

    public final Object m() {
        if (isEmpty()) {
            return null;
        }
        return this.f۶۸۷۲i[p(o.R(this) + this.f۶۸۷۱h)];
    }

    public final int n(int i3) {
        return i3 < 0 ? i3 + this.f۶۸۷۲i.length : i3;
    }

    public final void o(int i3, int i4) {
        Object[] objArr = this.f۶۸۷۲i;
        if (i3 < i4) {
            m.f0(objArr, i3, i4);
        } else {
            m.f0(objArr, i3, objArr.length);
            m.f0(this.f۶۸۷۲i, 0, i4);
        }
    }

    public final int p(int i3) {
        Object[] objArr = this.f۶۸۷۲i;
        return i3 >= objArr.length ? i3 - objArr.length : i3;
    }

    public final void q() {
        ((AbstractList) this).modCount++;
    }

    public final Object r() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        q();
        Object[] objArr = this.f۶۸۷۲i;
        int i3 = this.f۶۸۷۱h;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.f۶۸۷۱h = l(i3);
        this.f۶۸۷۳j = b() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iP;
        p۰۴۵m2.j.f(collection, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f۶۸۷۲i.length != 0) {
            int iP2 = p(this.f۶۸۷۳j + this.f۶۸۷۱h);
            int i3 = this.f۶۸۷۱h;
            if (i3 < iP2) {
                iP = i3;
                while (i3 < iP2) {
                    Object obj = this.f۶۸۷۲i[i3];
                    if (!collection.contains(obj)) {
                        this.f۶۸۷۲i[iP] = obj;
                        iP++;
                    } else {
                        z3 = true;
                    }
                    i3++;
                }
                m.f0(this.f۶۸۷۲i, iP, iP2);
            } else {
                int length = this.f۶۸۷۲i.length;
                boolean z4 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr = this.f۶۸۷۲i;
                    Object obj2 = objArr[i3];
                    objArr[i3] = null;
                    if (!collection.contains(obj2)) {
                        this.f۶۸۷۲i[i4] = obj2;
                        i4++;
                    } else {
                        z4 = true;
                    }
                    i3++;
                }
                iP = p(i4);
                for (int i5 = 0; i5 < iP2; i5++) {
                    Object[] objArr2 = this.f۶۸۷۲i;
                    Object obj3 = objArr2[i5];
                    objArr2[i5] = null;
                    if (!collection.contains(obj3)) {
                        this.f۶۸۷۲i[iP] = obj3;
                        iP = l(iP);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                q();
                this.f۶۸۷۳j = n(iP - this.f۶۸۷۱h);
            }
        }
        return z3;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i4) {
        X.k.n(i3, i4, this.f۶۸۷۳j);
        int i5 = i4 - i3;
        if (i5 == 0) {
            return;
        }
        if (i5 == this.f۶۸۷۳j) {
            clear();
            return;
        }
        if (i5 == 1) {
            c(i3);
            return;
        }
        q();
        if (i3 < this.f۶۸۷۳j - i4) {
            int iP = p((i3 - 1) + this.f۶۸۷۱h);
            int iP2 = p((i4 - 1) + this.f۶۸۷۱h);
            while (i3 > 0) {
                int i6 = iP + 1;
                int iMin = Math.min(i3, Math.min(i6, iP2 + 1));
                Object[] objArr = this.f۶۸۷۲i;
                int i7 = iP2 - iMin;
                int i8 = iP - iMin;
                m.a0(objArr, objArr, i7 + 1, i8 + 1, i6);
                iP = n(i8);
                iP2 = n(i7);
                i3 -= iMin;
            }
            int iP3 = p(this.f۶۸۷۱h + i5);
            o(this.f۶۸۷۱h, iP3);
            this.f۶۸۷۱h = iP3;
        } else {
            int iP4 = p(this.f۶۸۷۱h + i4);
            int iP5 = p(this.f۶۸۷۱h + i3);
            int i9 = this.f۶۸۷۳j;
            while (true) {
                i9 -= i4;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f۶۸۷۲i;
                i4 = Math.min(i9, Math.min(objArr2.length - iP4, objArr2.length - iP5));
                Object[] objArr3 = this.f۶۸۷۲i;
                int i10 = iP4 + i4;
                m.a0(objArr3, objArr3, iP5, iP4, i10);
                iP4 = p(i10);
                iP5 = p(iP5 + i4);
            }
            int iP6 = p(this.f۶۸۷۳j + this.f۶۸۷۱h);
            o(n(iP6 - i5), iP6);
        }
        this.f۶۸۷۳j -= i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iP;
        p۰۴۵m2.j.f(collection, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f۶۸۷۲i.length != 0) {
            int iP2 = p(this.f۶۸۷۳j + this.f۶۸۷۱h);
            int i3 = this.f۶۸۷۱h;
            if (i3 < iP2) {
                iP = i3;
                while (i3 < iP2) {
                    Object obj = this.f۶۸۷۲i[i3];
                    if (collection.contains(obj)) {
                        this.f۶۸۷۲i[iP] = obj;
                        iP++;
                    } else {
                        z3 = true;
                    }
                    i3++;
                }
                m.f0(this.f۶۸۷۲i, iP, iP2);
            } else {
                int length = this.f۶۸۷۲i.length;
                boolean z4 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr = this.f۶۸۷۲i;
                    Object obj2 = objArr[i3];
                    objArr[i3] = null;
                    if (collection.contains(obj2)) {
                        this.f۶۸۷۲i[i4] = obj2;
                        i4++;
                    } else {
                        z4 = true;
                    }
                    i3++;
                }
                iP = p(i4);
                for (int i5 = 0; i5 < iP2; i5++) {
                    Object[] objArr2 = this.f۶۸۷۲i;
                    Object obj3 = objArr2[i5];
                    objArr2[i5] = null;
                    if (collection.contains(obj3)) {
                        this.f۶۸۷۲i[iP] = obj3;
                        iP = l(iP);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                q();
                this.f۶۸۷۳j = n(iP - this.f۶۸۷۱h);
            }
        }
        return z3;
    }

    public final Object s() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        q();
        int iP = p(o.R(this) + this.f۶۸۷۱h);
        Object[] objArr = this.f۶۸۷۲i;
        Object obj = objArr[iP];
        objArr[iP] = null;
        this.f۶۸۷۳j = b() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        int iB = b();
        if (i3 < 0 || i3 >= iB) {
            throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i3, "index: ", ", size: ", iB));
        }
        int iP = p(this.f۶۸۷۱h + i3);
        Object[] objArr = this.f۶۸۷۲i;
        Object obj2 = objArr[iP];
        objArr[iP] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        p۰۴۵m2.j.f(objArr, "array");
        int length = objArr.length;
        int i3 = this.f۶۸۷۳j;
        if (length < i3) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i3);
            p۰۴۵m2.j.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iP = p(this.f۶۸۷۳j + this.f۶۸۷۱h);
        int i4 = this.f۶۸۷۱h;
        if (i4 < iP) {
            m.c0(this.f۶۸۷۲i, objArr, i4, iP, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f۶۸۷۲i;
            m.a0(objArr2, objArr, 0, this.f۶۸۷۱h, objArr2.length);
            Object[] objArr3 = this.f۶۸۷۲i;
            m.a0(objArr3, objArr, objArr3.length - this.f۶۸۷۱h, 0, iP);
        }
        X.d.N(this.f۶۸۷۳j, objArr);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        p۰۴۵m2.j.f(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        q();
        k(collection.size() + b());
        j(p(b() + this.f۶۸۷۱h), collection);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        i(obj);
        return true;
    }
}
