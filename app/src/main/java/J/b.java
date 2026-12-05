package J;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p۰۴۵m2.i;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements List, p۰۴۹n2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f۴۰۰۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۴۰۰۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۴۰۱۰j;

    public b(List list, int i3, int i4) {
        this.f۴۰۰۸h = list;
        this.f۴۰۰۹i = i3;
        this.f۴۰۱۰j = i4;
    }

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        this.f۴۰۰۸h.add(i3 + this.f۴۰۰۹i, obj);
        this.f۴۰۱۰j++;
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        this.f۴۰۰۸h.addAll(i3 + this.f۴۰۰۹i, collection);
        this.f۴۰۱۰j = collection.size() + this.f۴۰۱۰j;
        return collection.size() > 0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i3 = this.f۴۰۱۰j - 1;
        int i4 = this.f۴۰۰۹i;
        if (i4 <= i3) {
            while (true) {
                this.f۴۰۰۸h.remove(i3);
                if (i3 == i4) {
                    break;
                } else {
                    i3--;
                }
            }
        }
        this.f۴۰۱۰j = i4;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i3 = this.f۴۰۱۰j;
        for (int i4 = this.f۴۰۰۹i; i4 < i3; i4++) {
            if (j.a(this.f۴۰۰۸h.get(i4), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        p۰۵۳o2.a.z(i3, this);
        return this.f۴۰۰۸h.get(i3 + this.f۴۰۰۹i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i3 = this.f۴۰۱۰j;
        int i4 = this.f۴۰۰۹i;
        for (int i5 = i4; i5 < i3; i5++) {
            if (j.a(this.f۴۰۰۸h.get(i5), obj)) {
                return i5 - i4;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f۴۰۱۰j == this.f۴۰۰۹i;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i3 = this.f۴۰۱۰j - 1;
        int i4 = this.f۴۰۰۹i;
        if (i4 > i3) {
            return -1;
        }
        while (!j.a(this.f۴۰۰۸h.get(i3), obj)) {
            if (i3 == i4) {
                return -1;
            }
            i3--;
        }
        return i3 - i4;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(0, this);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        p۰۵۳o2.a.z(i3, this);
        Object objRemove = this.f۴۰۰۸h.remove(i3 + this.f۴۰۰۹i);
        this.f۴۰۱۰j--;
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i3 = this.f۴۰۱۰j;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i3 != this.f۴۰۱۰j;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i3 = this.f۴۰۱۰j;
        int i4 = i3 - 1;
        int i5 = this.f۴۰۰۹i;
        if (i5 <= i4) {
            while (true) {
                List list = this.f۴۰۰۸h;
                if (!collection.contains(list.get(i4))) {
                    list.remove(i4);
                    this.f۴۰۱۰j--;
                }
                if (i4 == i5) {
                    break;
                }
                i4--;
            }
        }
        return i3 != this.f۴۰۱۰j;
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        p۰۵۳o2.a.z(i3, this);
        return this.f۴۰۰۸h.set(i3 + this.f۴۰۰۹i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f۴۰۱۰j - this.f۴۰۰۹i;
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
        int i3 = this.f۴۰۱۰j;
        this.f۴۰۱۰j = i3 + 1;
        this.f۴۰۰۸h.add(i3, obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f۴۰۰۸h.addAll(this.f۴۰۱۰j, collection);
        this.f۴۰۱۰j = collection.size() + this.f۴۰۱۰j;
        return collection.size() > 0;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        return new c(i3, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i3 = this.f۴۰۱۰j;
        for (int i4 = this.f۴۰۰۹i; i4 < i3; i4++) {
            List list = this.f۴۰۰۸h;
            if (j.a(list.get(i4), obj)) {
                list.remove(i4);
                this.f۴۰۱۰j--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return i.b(this, objArr);
    }
}
