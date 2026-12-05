package androidx.datastore.preferences.protobuf;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements ListIterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ListIterator f۷۳۷۶h;

    public j0(l0 l0Var, int i3) {
        this.f۷۳۷۶h = l0Var.f۷۳۸۶h.listIterator(i3);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f۷۳۷۶h.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f۷۳۷۶h.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.f۷۳۷۶h.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f۷۳۷۶h.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.f۷۳۷۶h.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f۷۳۷۶h.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
