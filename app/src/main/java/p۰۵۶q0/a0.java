package p۰۵۶q0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;
import p۰۴۵m2.i;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Collection, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set f۱۰۰۶۶h = new LinkedHashSet();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.f۱۰۰۶۶h.add(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f۱۰۰۶۶h.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f۱۰۰۶۶h.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f۱۰۰۶۶h.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f۱۰۰۶۶h.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f۱۰۰۶۶h.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.f۱۰۰۶۶h.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f۱۰۰۶۶h.remove(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f۱۰۰۶۶h.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f۱۰۰۶۶h.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return i.a(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return i.b(this, objArr);
    }
}
