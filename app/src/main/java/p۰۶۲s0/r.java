package p۰۶۲s0;

import R.v;
import T.p;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p۰۴۵m2.i;
import p۰۴۵m2.j;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class r implements List, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۰۷۲۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۱۰۷۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۷۸۳s f۱۰۷۲۳j;

    public r(C۰۷۸۳s r3, int i3, int i4) {
        this.f۱۰۷۲۳j = r3;
        this.f۱۰۷۲۱h = i3;
        this.f۱۰۷۲۲i = i4;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i3, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof p) && indexOf((p) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((p) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        Object obj = this.f۱۰۷۲۳j.f۱۰۷۲۴h[i3 + this.f۱۰۷۲۱h];
        j.d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (p) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof p)) {
            return -1;
        }
        p pVar = (p) obj;
        int i3 = this.f۱۰۷۲۱h;
        int i4 = this.f۱۰۷۲۲i;
        if (i3 > i4) {
            return -1;
        }
        int i5 = i3;
        while (!j.a(this.f۱۰۷۲۳j.f۱۰۷۲۴h[i5], pVar)) {
            if (i5 == i4) {
                return -1;
            }
            i5++;
        }
        return i5 - i3;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i3 = this.f۱۰۷۲۱h;
        return new v(this.f۱۰۷۲۳j, i3, i3, this.f۱۰۷۲۲i);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof p)) {
            return -1;
        }
        p pVar = (p) obj;
        int i3 = this.f۱۰۷۲۲i;
        int i4 = this.f۱۰۷۲۱h;
        if (i4 > i3) {
            return -1;
        }
        while (!j.a(this.f۱۰۷۲۳j.f۱۰۷۲۴h[i3], pVar)) {
            if (i3 == i4) {
                return -1;
            }
            i3--;
        }
        return i3 - i4;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        int i3 = this.f۱۰۷۲۱h;
        return new v(this.f۱۰۷۲۳j, i3, i3, this.f۱۰۷۲۲i);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i3, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f۱۰۷۲۲i - this.f۱۰۷۲۱h;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i3, int i4) {
        int i5 = this.f۱۰۷۲۱h;
        return new r(this.f۱۰۷۲۳j, i3 + i5, i5 + i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return i.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        int i4 = this.f۱۰۷۲۱h;
        int i5 = this.f۱۰۷۲۲i;
        return new v(this.f۱۰۷۲۳j, i3 + i4, i4, i5);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return i.b(this, objArr);
    }
}
