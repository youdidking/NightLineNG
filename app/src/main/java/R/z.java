package R;

import Z1.E;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class z implements ListIterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۳۶۸h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۶۳۶۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۶۳۷۰j;

    public z(E e3, int i3) {
        this.f۶۳۷۰j = e3;
        List list = (List) e3.f۶۸۴۱i;
        if (i3 >= 0 && i3 <= e3.size()) {
            this.f۶۳۶۹i = list.listIterator(e3.size() - i3);
            return;
        }
        StringBuilder sbL = A.k.l(i3, "Position index ", " must be in range [");
        sbL.append(new p۰۶۰r2.d(0, e3.size(), 1));
        sbL.append("].");
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f۶۳۶۸h) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f۶۳۶۸h) {
            case 0:
                return ((p۰۴۵m2.s) this.f۶۳۶۹i).f۹۳۱۰h < ((A) this.f۶۳۷۰j).f۶۲۶۴k - 1;
            default:
                return ((ListIterator) this.f۶۳۶۹i).hasPrevious();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f۶۳۶۸h) {
            case 0:
                return ((p۰۴۵m2.s) this.f۶۳۶۹i).f۹۳۱۰h >= 0;
            default:
                return ((ListIterator) this.f۶۳۶۹i).hasNext();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f۶۳۶۸h) {
            case 0:
                p۰۴۵m2.s sVar = (p۰۴۵m2.s) this.f۶۳۶۹i;
                int i3 = sVar.f۹۳۱۰h + 1;
                A a3 = (A) this.f۶۳۷۰j;
                s.a(i3, a3.f۶۲۶۴k);
                sVar.f۹۳۱۰h = i3;
                return a3.get(i3);
            default:
                return ((ListIterator) this.f۶۳۶۹i).previous();
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f۶۳۶۸h) {
            case 0:
                return ((p۰۴۵m2.s) this.f۶۳۶۹i).f۹۳۱۰h + 1;
            default:
                return Z1.o.R((E) this.f۶۳۷۰j) - ((ListIterator) this.f۶۳۶۹i).previousIndex();
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f۶۳۶۸h) {
            case 0:
                p۰۴۵m2.s sVar = (p۰۴۵m2.s) this.f۶۳۶۹i;
                int i3 = sVar.f۹۳۱۰h;
                A a3 = (A) this.f۶۳۷۰j;
                s.a(i3, a3.f۶۲۶۴k);
                sVar.f۹۳۱۰h = i3 - 1;
                return a3.get(i3);
            default:
                return ((ListIterator) this.f۶۳۶۹i).next();
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f۶۳۶۸h) {
            case 0:
                return ((p۰۴۵m2.s) this.f۶۳۶۹i).f۹۳۱۰h;
            default:
                return Z1.o.R((E) this.f۶۳۷۰j) - ((ListIterator) this.f۶۳۶۹i).nextIndex();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f۶۳۶۸h) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f۶۳۶۸h) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public z(p۰۴۵m2.s sVar, A a3) {
        this.f۶۳۶۹i = sVar;
        this.f۶۳۷۰j = a3;
    }
}
