package J;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p۰۴۵m2.i;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements List, p۰۴۹n2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f۴۰۰۷h;

    public a(d dVar) {
        this.f۴۰۰۷h = dVar;
    }

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        this.f۴۰۰۷h.a(i3, obj);
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        return this.f۴۰۰۷h.f(i3, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f۴۰۰۷h.h();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f۴۰۰۷h.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        d dVar = this.f۴۰۰۷h;
        dVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!dVar.i(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        p۰۵۳o2.a.z(i3, this);
        return this.f۴۰۰۷h.f۴۰۱۳h[i3];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f۴۰۰۷h.k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f۴۰۰۷h.l();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d dVar = this.f۴۰۰۷h;
        int i3 = dVar.f۴۰۱۵j;
        if (i3 > 0) {
            int i4 = i3 - 1;
            Object[] objArr = dVar.f۴۰۱۳h;
            while (!j.a(obj, objArr[i4])) {
                i4--;
                if (i4 < 0) {
                }
            }
            return i4;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(0, this);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        p۰۵۳o2.a.z(i3, this);
        return this.f۴۰۰۷h.o(i3);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        d dVar = this.f۴۰۰۷h;
        dVar.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i3 = dVar.f۴۰۱۵j;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            dVar.n(it.next());
        }
        return i3 != dVar.f۴۰۱۵j;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        d dVar = this.f۴۰۰۷h;
        int i3 = dVar.f۴۰۱۵j;
        for (int i4 = i3 - 1; -1 < i4; i4--) {
            if (!collection.contains(dVar.f۴۰۱۳h[i4])) {
                dVar.o(i4);
            }
        }
        return i3 != dVar.f۴۰۱۵j;
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        p۰۵۳o2.a.z(i3, this);
        Object[] objArr = this.f۴۰۰۷h.f۴۰۱۳h;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f۴۰۰۷h.f۴۰۱۵j;
    }

    @Override // java.util.List
    public final List subList(int i3, int i4) {
        p۰۵۳o2.a.A(this, i3, i4);
        return new b(this, i3, i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return i.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f۴۰۰۷h.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        d dVar = this.f۴۰۰۷h;
        return dVar.f(dVar.f۴۰۱۵j, collection);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        return new c(i3, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f۴۰۰۷h.n(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return i.b(this, objArr);
    }
}
