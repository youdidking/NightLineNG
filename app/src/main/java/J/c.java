package J;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ListIterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f۴۰۱۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۴۰۱۲i;

    public c(int i3, List list) {
        this.f۴۰۱۱h = list;
        this.f۴۰۱۲i = i3;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f۴۰۱۱h.add(this.f۴۰۱۲i, obj);
        this.f۴۰۱۲i++;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f۴۰۱۲i < this.f۴۰۱۱h.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f۴۰۱۲i > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i3 = this.f۴۰۱۲i;
        this.f۴۰۱۲i = i3 + 1;
        return this.f۴۰۱۱h.get(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f۴۰۱۲i;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i3 = this.f۴۰۱۲i - 1;
        this.f۴۰۱۲i = i3;
        return this.f۴۰۱۱h.get(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f۴۰۱۲i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i3 = this.f۴۰۱۲i - 1;
        this.f۴۰۱۲i = i3;
        this.f۴۰۱۱h.remove(i3);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f۴۰۱۱h.set(this.f۴۰۱۲i, obj);
    }
}
