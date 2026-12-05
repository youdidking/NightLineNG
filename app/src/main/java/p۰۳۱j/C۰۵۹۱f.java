package p۰۳۱j;

import Z1.m;
import Z1.n;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p۰۳۵k.a;
import p۰۴۵m2.j;
import p۰۴۹n2.b;
import p۰۴۹n2.e;

/* JADX INFO: renamed from: j.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۹۱f implements Collection, Set, b, e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f۸۵۷۸h = a.f۸۶۹۶a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f۸۵۷۹i = a.f۸۶۹۸c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۸۵۸۰j;

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i3;
        int iC;
        int i4 = this.f۸۵۸۰j;
        if (obj == null) {
            iC = m.c(this, null, 0);
            i3 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i3 = iHashCode;
            iC = m.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i5 = ~iC;
        int[] iArr = this.f۸۵۷۸h;
        if (i4 >= iArr.length) {
            int i6 = 8;
            if (i4 >= 8) {
                i6 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i6 = 4;
            }
            Object[] objArr = this.f۸۵۷۹i;
            m.b(this, i6);
            if (i4 != this.f۸۵۸۰j) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f۸۵۷۸h;
            if (!(iArr2.length == 0)) {
                m.b0(iArr, iArr2, 0, iArr.length, 6);
                m.c0(objArr, this.f۸۵۷۹i, 0, objArr.length, 6);
            }
        }
        if (i5 < i4) {
            int[] iArr3 = this.f۸۵۷۸h;
            int i7 = i5 + 1;
            m.Z(iArr3, iArr3, i7, i5, i4);
            Object[] objArr2 = this.f۸۵۷۹i;
            m.a0(objArr2, objArr2, i7, i5, i4);
        }
        int i8 = this.f۸۵۸۰j;
        if (i4 == i8) {
            int[] iArr4 = this.f۸۵۷۸h;
            if (i5 < iArr4.length) {
                iArr4[i5] = i3;
                this.f۸۵۷۹i[i5] = obj;
                this.f۸۵۸۰j = i8 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        j.f(collection, "elements");
        int size = collection.size() + this.f۸۵۸۰j;
        int i3 = this.f۸۵۸۰j;
        int[] iArr = this.f۸۵۷۸h;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f۸۵۷۹i;
            m.b(this, size);
            int i4 = this.f۸۵۸۰j;
            if (i4 > 0) {
                m.b0(iArr, this.f۸۵۷۸h, 0, i4, 6);
                m.c0(objArr, this.f۸۵۷۹i, 0, this.f۸۵۸۰j, 6);
            }
        }
        if (this.f۸۵۸۰j != i3) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final Object b(int i3) {
        int i4 = this.f۸۵۸۰j;
        Object[] objArr = this.f۸۵۷۹i;
        Object obj = objArr[i3];
        if (i4 <= 1) {
            clear();
        } else {
            int i5 = i4 - 1;
            int[] iArr = this.f۸۵۷۸h;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i3 < i5) {
                    int i6 = i3 + 1;
                    m.Z(iArr, iArr, i3, i6, i4);
                    Object[] objArr2 = this.f۸۵۷۹i;
                    m.a0(objArr2, objArr2, i3, i6, i4);
                }
                this.f۸۵۷۹i[i5] = null;
            } else {
                m.b(this, i4 > 8 ? i4 + (i4 >> 1) : 8);
                if (i3 > 0) {
                    m.b0(iArr, this.f۸۵۷۸h, 0, i3, 6);
                    m.c0(objArr, this.f۸۵۷۹i, 0, i3, 6);
                }
                if (i3 < i5) {
                    int i7 = i3 + 1;
                    m.Z(iArr, this.f۸۵۷۸h, i3, i7, i4);
                    m.a0(objArr, this.f۸۵۷۹i, i3, i7, i4);
                }
            }
            if (i4 != this.f۸۵۸۰j) {
                throw new ConcurrentModificationException();
            }
            this.f۸۵۸۰j = i5;
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f۸۵۸۰j != 0) {
            this.f۸۵۷۸h = a.f۸۶۹۶a;
            this.f۸۵۷۹i = a.f۸۶۹۸c;
            this.f۸۵۸۰j = 0;
        }
        if (this.f۸۵۸۰j != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? m.c(this, null, 0) : m.c(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        j.f(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.f۸۵۸۰j == ((Set) obj).size()) {
            try {
                int i3 = this.f۸۵۸۰j;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (((Set) obj).contains(this.f۸۵۷۹i[i4])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f۸۵۷۸h;
        int i3 = this.f۸۵۸۰j;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 += iArr[i5];
        }
        return i4;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f۸۵۸۰j <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C۰۵۸۶a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iC = obj == null ? m.c(this, null, 0) : m.c(this, obj, obj.hashCode());
        if (iC < 0) {
            return false;
        }
        b(iC);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        j.f(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        j.f(collection, "elements");
        boolean z3 = false;
        for (int i3 = this.f۸۵۸۰j - 1; -1 < i3; i3--) {
            if (!n.b0(collection, this.f۸۵۷۹i[i3])) {
                b(i3);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f۸۵۸۰j;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return m.e0(this.f۸۵۷۹i, 0, this.f۸۵۸۰j);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f۸۵۸۰j * 14);
        sb.append('{');
        int i3 = this.f۸۵۸۰j;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = this.f۸۵۷۹i[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        j.f(objArr, "array");
        int i3 = this.f۸۵۸۰j;
        if (objArr.length < i3) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i3);
        } else if (objArr.length > i3) {
            objArr[i3] = null;
        }
        m.a0(this.f۸۵۷۹i, objArr, 0, 0, this.f۸۵۸۰j);
        return objArr;
    }
}
