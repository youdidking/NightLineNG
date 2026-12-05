package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۶۶d implements Iterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۳۳۶h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۷۳۳۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۴۶۹g f۷۳۳۸j;

    public C۰۴۶۶d(C۰۴۶۹g r3) {
        this.f۷۳۳۸j = r3;
        this.f۷۳۳۷i = r3.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۷۳۳۶h < this.f۷۳۳۷i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.f۷۳۳۶h;
        if (i3 >= this.f۷۳۳۷i) {
            throw new NoSuchElementException();
        }
        this.f۷۳۳۶h = i3 + 1;
        return Byte.valueOf(this.f۷۳۳۸j.k(i3));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
