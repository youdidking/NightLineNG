package androidx.datastore.preferences.protobuf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Iterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Iterator f۷۳۸۴h;

    public k0(l0 l0Var) {
        this.f۷۳۸۴h = l0Var.f۷۳۸۶h.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۷۳۸۴h.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f۷۳۸۴h.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
