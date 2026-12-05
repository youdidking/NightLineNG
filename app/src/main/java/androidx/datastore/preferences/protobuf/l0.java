package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends AbstractList implements B, RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B f۷۳۸۶h;

    public l0(B b3) {
        this.f۷۳۸۶h = b3;
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final B a() {
        return this;
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final Object d(int i3) {
        return this.f۷۳۸۶h.d(i3);
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final List f() {
        return this.f۷۳۸۶h.f();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        return (String) this.f۷۳۸۶h.get(i3);
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final void h(C۰۴۶۹g r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new k0(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        return new j0(this, i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f۷۳۸۶h.size();
    }
}
