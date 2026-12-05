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
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p۰۳۸l.H;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC۰۴۴۲h implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f۶۹۸۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۶۹۹۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۹۹۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f۶۹۹۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f۶۹۹۳l;

    public a(Object[] objArr, int i3, int i4, a aVar, b bVar) {
        j.f(objArr, "backing");
        j.f(bVar, "root");
        this.f۶۹۸۹h = objArr;
        this.f۶۹۹۰i = i3;
        this.f۶۹۹۱j = i4;
        this.f۶۹۹۲k = aVar;
        this.f۶۹۹۳l = bVar;
        ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        l();
        k();
        int i4 = this.f۶۹۹۱j;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        j(this.f۶۹۹۰i + i3, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        j.f(collection, "elements");
        l();
        k();
        int i4 = this.f۶۹۹۱j;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        int size = collection.size();
        i(this.f۶۹۹۰i + i3, collection, size);
        return size > 0;
    }

    @Override // Z1.AbstractC۰۴۴۲h
    public final int b() {
        k();
        return this.f۶۹۹۱j;
    }

    @Override // Z1.AbstractC۰۴۴۲h
    public final Object c(int i3) {
        l();
        k();
        int i4 = this.f۶۹۹۱j;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        return m(this.f۶۹۹۰i + i3);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        l();
        k();
        n(this.f۶۹۹۰i, this.f۶۹۹۱j);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        k();
        if (obj != this) {
            if (obj instanceof List) {
                if (k.j(this.f۶۹۸۹h, this.f۶۹۹۰i, this.f۶۹۹۱j, (List) obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        k();
        int i4 = this.f۶۹۹۱j;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        return this.f۶۹۸۹h[this.f۶۹۹۰i + i3];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        k();
        Object[] objArr = this.f۶۹۸۹h;
        int i3 = this.f۶۹۹۱j;
        int iHashCode = 1;
        for (int i4 = 0; i4 < i3; i4++) {
            Object obj = objArr[this.f۶۹۹۰i + i4];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i3, Collection collection, int i4) {
        ((AbstractList) this).modCount++;
        b bVar = this.f۶۹۹۳l;
        a aVar = this.f۶۹۹۲k;
        if (aVar != null) {
            aVar.i(i3, collection, i4);
        } else {
            b bVar2 = b.f۶۹۹۴k;
            bVar.i(i3, collection, i4);
        }
        this.f۶۹۸۹h = bVar.f۶۹۹۵h;
        this.f۶۹۹۱j += i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        k();
        for (int i3 = 0; i3 < this.f۶۹۹۱j; i3++) {
            if (j.a(this.f۶۹۸۹h[this.f۶۹۹۰i + i3], obj)) {
                return i3;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        k();
        return this.f۶۹۹۱j == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i3, Object obj) {
        ((AbstractList) this).modCount++;
        b bVar = this.f۶۹۹۳l;
        a aVar = this.f۶۹۹۲k;
        if (aVar != null) {
            aVar.j(i3, obj);
        } else {
            b bVar2 = b.f۶۹۹۴k;
            bVar.j(i3, obj);
        }
        this.f۶۹۸۹h = bVar.f۶۹۹۵h;
        this.f۶۹۹۱j++;
    }

    public final void k() {
        if (((AbstractList) this.f۶۹۹۳l).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void l() {
        if (this.f۶۹۹۳l.f۶۹۹۷j) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        k();
        for (int i3 = this.f۶۹۹۱j - 1; i3 >= 0; i3--) {
            if (j.a(this.f۶۹۸۹h[this.f۶۹۹۰i + i3], obj)) {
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
        Object objM;
        ((AbstractList) this).modCount++;
        a aVar = this.f۶۹۹۲k;
        if (aVar != null) {
            objM = aVar.m(i3);
        } else {
            b bVar = b.f۶۹۹۴k;
            objM = this.f۶۹۹۳l.m(i3);
        }
        this.f۶۹۹۱j--;
        return objM;
    }

    public final void n(int i3, int i4) {
        if (i4 > 0) {
            ((AbstractList) this).modCount++;
        }
        a aVar = this.f۶۹۹۲k;
        if (aVar != null) {
            aVar.n(i3, i4);
        } else {
            b bVar = b.f۶۹۹۴k;
            this.f۶۹۹۳l.n(i3, i4);
        }
        this.f۶۹۹۱j -= i4;
    }

    public final int o(int i3, int i4, Collection collection, boolean z3) {
        int iO;
        a aVar = this.f۶۹۹۲k;
        if (aVar != null) {
            iO = aVar.o(i3, i4, collection, z3);
        } else {
            b bVar = b.f۶۹۹۴k;
            iO = this.f۶۹۹۳l.o(i3, i4, collection, z3);
        }
        if (iO > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f۶۹۹۱j -= iO;
        return iO;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        l();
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
        l();
        k();
        return o(this.f۶۹۹۰i, this.f۶۹۹۱j, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        j.f(collection, "elements");
        l();
        k();
        return o(this.f۶۹۹۰i, this.f۶۹۹۱j, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        l();
        k();
        int i4 = this.f۶۹۹۱j;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        Object[] objArr = this.f۶۹۸۹h;
        int i5 = this.f۶۹۹۰i;
        Object obj2 = objArr[i5 + i3];
        objArr[i5 + i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i3, int i4) {
        k.n(i3, i4, this.f۶۹۹۱j);
        return new a(this.f۶۹۸۹h, this.f۶۹۹۰i + i3, i4 - i3, this, this.f۶۹۹۳l);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        k();
        Object[] objArr = this.f۶۹۸۹h;
        int i3 = this.f۶۹۹۱j;
        int i4 = this.f۶۹۹۰i;
        return m.e0(objArr, i4, i3 + i4);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        k();
        return k.k(this.f۶۹۸۹h, this.f۶۹۹۰i, this.f۶۹۹۱j, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        k();
        int i4 = this.f۶۹۹۱j;
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", i4));
        }
        return new v(this, i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        j.f(objArr, "array");
        k();
        int length = objArr.length;
        int i3 = this.f۶۹۹۱j;
        int i4 = this.f۶۹۹۰i;
        if (length < i3) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f۶۹۸۹h, i4, i3 + i4, objArr.getClass());
            j.e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        m.a0(this.f۶۹۸۹h, objArr, 0, i4, i3 + i4);
        d.N(this.f۶۹۹۱j, objArr);
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        l();
        k();
        j(this.f۶۹۹۰i + this.f۶۹۹۱j, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        j.f(collection, "elements");
        l();
        k();
        int size = collection.size();
        i(this.f۶۹۹۰i + this.f۶۹۹۱j, collection, size);
        return size > 0;
    }
}
