package Z1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Iterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۸۳۷h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۶۸۳۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Iterator f۶۸۳۹j;

    public B(Iterator it) {
        p۰۴۵m2.j.f(it, "iterator");
        this.f۶۸۳۹j = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f۶۸۳۷h) {
            case 0:
                return this.f۶۸۳۹j.hasNext();
            default:
                return this.f۶۸۳۸i > 0 && this.f۶۸۳۹j.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f۶۸۳۷h) {
            case 0:
                int i3 = this.f۶۸۳۸i;
                this.f۶۸۳۸i = i3 + 1;
                if (i3 >= 0) {
                    return new z(i3, this.f۶۸۳۹j.next());
                }
                o.V();
                throw null;
            default:
                int i4 = this.f۶۸۳۸i;
                if (i4 == 0) {
                    throw new NoSuchElementException();
                }
                this.f۶۸۳۸i = i4 - 1;
                return this.f۶۸۳۹j.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f۶۸۳۷h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public B(p۰۶۷t2.l lVar) {
        this.f۶۸۳۸i = lVar.f۱۱۵۳۰b;
        this.f۶۸۳۹j = lVar.f۱۱۵۲۹a.iterator();
    }
}
