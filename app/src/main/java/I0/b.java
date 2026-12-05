package I0;

import Z1.w;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import p۰۴۵m2.i;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Collection, p۰۴۹n2.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f۳۳۹۷j = new b(w.f۶۸۷۷h);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f۳۳۹۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۳۳۹۹i;

    public b(List list) {
        this.f۳۳۹۸h = list;
        this.f۳۳۹۹i = list.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f۳۳۹۸h.contains((a) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f۳۳۹۸h.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return j.a(this.f۳۳۹۸h, ((b) obj).f۳۳۹۸h);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f۳۳۹۸h.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f۳۳۹۸h.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f۳۳۹۸h.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f۳۳۹۹i;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return i.a(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.f۳۳۹۸h + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return i.b(this, objArr);
    }
}
