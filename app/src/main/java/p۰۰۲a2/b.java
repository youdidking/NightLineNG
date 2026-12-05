package p۰۰۲a2;

import R.v;
import X.d;
import X.k;
import Z1.AbstractC۰۴۴۲h;
import Z1.m;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p۰۳۸l.H;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC۰۴۴۲h implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f۶۹۹۴k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f۶۹۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۶۹۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۶۹۹۷j;

    static {
        b bVar = new b(0);
        bVar.f۶۹۹۷j = true;
        f۶۹۹۴k = bVar;
    }

    public b(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.".toString());
        }
        this.f۶۹۹۵h = new Object[i3];
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        k();
        int i4 = this.f۶۹۹۶i;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        ((AbstractList) this).modCount++;
        l(i3, 1);
        this.f۶۹۹۵h[i3] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        j.f(collection, "elements");
        k();
        int i4 = this.f۶۹۹۶i;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        int size = collection.size();
        i(i3, collection, size);
        return size > 0;
    }

    @Override // Z1.AbstractC۰۴۴۲h
    public final int b() {
        return this.f۶۹۹۶i;
    }

    @Override // Z1.AbstractC۰۴۴۲h
    public final Object c(int i3) {
        k();
        int i4 = this.f۶۹۹۶i;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        return m(i3);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        k();
        n(0, this.f۶۹۹۶i);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            if (!k.j(this.f۶۹۹۵h, 0, this.f۶۹۹۶i, (List) obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        int i4 = this.f۶۹۹۶i;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        return this.f۶۹۹۵h[i3];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f۶۹۹۵h;
        int i3 = this.f۶۹۹۶i;
        int iHashCode = 1;
        for (int i4 = 0; i4 < i3; i4++) {
            Object obj = objArr[i4];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i3, Collection collection, int i4) {
        ((AbstractList) this).modCount++;
        l(i3, i4);
        Iterator it = collection.iterator();
        for (int i5 = 0; i5 < i4; i5++) {
            this.f۶۹۹۵h[i3 + i5] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i3 = 0; i3 < this.f۶۹۹۶i; i3++) {
            if (j.a(this.f۶۹۹۵h[i3], obj)) {
                return i3;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f۶۹۹۶i == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i3, Object obj) {
        ((AbstractList) this).modCount++;
        l(i3, 1);
        this.f۶۹۹۵h[i3] = obj;
    }

    public final void k() {
        if (this.f۶۹۹۷j) {
            throw new UnsupportedOperationException();
        }
    }

    public final void l(int i3, int i4) {
        int i5 = this.f۶۹۹۶i + i4;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f۶۹۹۵h;
        if (i5 > objArr.length) {
            int length = objArr.length;
            int i6 = length + (length >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i6);
            j.e(objArrCopyOf, "copyOf(...)");
            this.f۶۹۹۵h = objArrCopyOf;
        }
        Object[] objArr2 = this.f۶۹۹۵h;
        m.a0(objArr2, objArr2, i3 + i4, i3, this.f۶۹۹۶i);
        this.f۶۹۹۶i += i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i3 = this.f۶۹۹۶i - 1; i3 >= 0; i3--) {
            if (j.a(this.f۶۹۹۵h[i3], obj)) {
                return i3;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object m(int i3) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f۶۹۹۵h;
        Object obj = objArr[i3];
        m.a0(objArr, objArr, i3, i3 + 1, this.f۶۹۹۶i);
        Object[] objArr2 = this.f۶۹۹۵h;
        int i4 = this.f۶۹۹۶i - 1;
        j.f(objArr2, "<this>");
        objArr2[i4] = null;
        this.f۶۹۹۶i--;
        return obj;
    }

    public final void n(int i3, int i4) {
        if (i4 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f۶۹۹۵h;
        m.a0(objArr, objArr, i3, i3 + i4, this.f۶۹۹۶i);
        Object[] objArr2 = this.f۶۹۹۵h;
        int i5 = this.f۶۹۹۶i;
        k.L(objArr2, i5 - i4, i5);
        this.f۶۹۹۶i -= i4;
    }

    public final int o(int i3, int i4, Collection collection, boolean z3) {
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            int i7 = i3 + i5;
            if (collection.contains(this.f۶۹۹۵h[i7]) == z3) {
                Object[] objArr = this.f۶۹۹۵h;
                i5++;
                objArr[i6 + i3] = objArr[i7];
                i6++;
            } else {
                i5++;
            }
        }
        int i8 = i4 - i6;
        Object[] objArr2 = this.f۶۹۹۵h;
        m.a0(objArr2, objArr2, i3 + i6, i4 + i3, this.f۶۹۹۶i);
        Object[] objArr3 = this.f۶۹۹۵h;
        int i9 = this.f۶۹۹۶i;
        k.L(objArr3, i9 - i8, i9);
        if (i8 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f۶۹۹۶i -= i8;
        return i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        k();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            c(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        j.f(collection, "elements");
        k();
        return o(0, this.f۶۹۹۶i, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        j.f(collection, "elements");
        k();
        return o(0, this.f۶۹۹۶i, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        k();
        int i4 = this.f۶۹۹۶i;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        Object[] objArr = this.f۶۹۹۵h;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i3, int i4) {
        k.n(i3, i4, this.f۶۹۹۶i);
        return new a(this.f۶۹۹۵h, i3, i4 - i3, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return m.e0(this.f۶۹۹۵h, 0, this.f۶۹۹۶i);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return k.k(this.f۶۹۹۵h, 0, this.f۶۹۹۶i, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        int i4 = this.f۶۹۹۶i;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        return new v(this, i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        j.f(objArr, "array");
        int length = objArr.length;
        int i3 = this.f۶۹۹۶i;
        if (length < i3) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f۶۹۹۵h, 0, i3, objArr.getClass());
            j.e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        m.a0(this.f۶۹۹۵h, objArr, 0, 0, i3);
        d.N(this.f۶۹۹۶i, objArr);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        j.f(collection, "elements");
        k();
        int size = collection.size();
        i(this.f۶۹۹۶i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        k();
        int i3 = this.f۶۹۹۶i;
        ((AbstractList) this).modCount++;
        l(i3, 1);
        this.f۶۹۹۵h[i3] = obj;
        return true;
    }
}
