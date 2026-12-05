package M;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements Iterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f۴۴۷۱h = n.f۴۴۶۶e.f۴۴۷۰d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۴۴۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۴۴۷۳j;

    public final void a(Object[] objArr, int i3, int i4) {
        this.f۴۴۷۱h = objArr;
        this.f۴۴۷۲i = i3;
        this.f۴۴۷۳j = i4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۴۴۷۳j < this.f۴۴۷۲i;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
