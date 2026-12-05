package Z1;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Z1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۳۸d extends C۰۴۳۷c implements ListIterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AbstractC۰۴۴۰f f۶۸۶۴k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۴۳۸d(AbstractC۰۴۴۰f r4, int i3) {
        super(0, r4);
        this.f۶۸۶۴k = r4;
        int iB = r4.b();
        if (i3 < 0 || i3 > iB) {
            throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i3, "index: ", ", size: ", iB));
        }
        this.f۶۸۶۲i = i3;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f۶۸۶۲i > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f۶۸۶۲i;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f۶۸۶۲i - 1;
        this.f۶۸۶۲i = i3;
        return this.f۶۸۶۴k.get(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f۶۸۶۲i - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
