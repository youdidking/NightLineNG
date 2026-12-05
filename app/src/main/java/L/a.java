package L;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ListIterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۴۳۷۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۴۳۷۳i;

    public a(int i3, int i4) {
        this.f۴۳۷۲h = i3;
        this.f۴۳۷۳i = i4;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f۴۳۷۲h < this.f۴۳۷۳i;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f۴۳۷۲h > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f۴۳۷۲h;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f۴۳۷۲h - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
