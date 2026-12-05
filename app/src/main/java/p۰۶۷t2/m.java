package p۰۶۷t2;

import java.util.Iterator;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Iterator, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Iterator f۱۱۵۳۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f۱۱۵۳۲i;

    public m(e eVar) {
        this.f۱۱۵۳۲i = eVar;
        this.f۱۱۵۳۱h = eVar.f۱۱۵۲۳b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۱۱۵۳۱h.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f۱۱۵۳۲i.f۱۱۵۲۴c.i(this.f۱۱۵۳۱h.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
