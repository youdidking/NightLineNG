package p۰۳۱j;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: j.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۸۷b implements Set {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۵۹۰e f۸۵۶۹h;

    public C۰۵۸۷b(C۰۵۹۰e r3) {
        this.f۸۵۶۹h = r3;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f۸۵۶۹h.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f۸۵۶۹h.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f۸۵۶۹h.i(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C۰۵۹۰e r3 = this.f۸۵۶۹h;
        int iHashCode = 0;
        for (int i3 = r3.f۸۵۵۷j - 1; i3 >= 0; i3--) {
            Object objE = r3.e(i3);
            iHashCode += objE == null ? 0 : objE.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f۸۵۶۹h.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C۰۵۸۶a(this.f۸۵۶۹h, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C۰۵۹۰e r3 = this.f۸۵۶۹h;
        int iC = r3.c(obj);
        if (iC < 0) {
            return false;
        }
        r3.f(iC);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f۸۵۶۹h.j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C۰۵۹۰e r3 = this.f۸۵۶۹h;
        int i3 = r3.f۸۵۵۷j;
        for (int i4 = i3 - 1; i4 >= 0; i4--) {
            if (!collection.contains(r3.e(i4))) {
                r3.f(i4);
            }
        }
        return i3 != r3.f۸۵۵۷j;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f۸۵۶۹h.f۸۵۵۷j;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C۰۵۹۰e r3 = this.f۸۵۶۹h;
        int i3 = r3.f۸۵۵۷j;
        Object[] objArr = new Object[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = r3.e(i4);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C۰۵۹۰e r3 = this.f۸۵۶۹h;
        int i3 = r3.f۸۵۵۷j;
        if (objArr.length < i3) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i3);
        }
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = r3.e(i4);
        }
        if (objArr.length > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }
}
