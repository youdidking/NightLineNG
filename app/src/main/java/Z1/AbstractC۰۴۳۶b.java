package Z1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Z1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۴۳۶b implements Iterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۶۸۵۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۶۸۶۰i;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3 = this.f۶۸۵۹h;
        if (i3 == 0) {
            this.f۶۸۵۹h = 3;
            a();
            if (this.f۶۸۵۹h != 1) {
                return false;
            }
        } else if (i3 != 1) {
            if (i3 == 2) {
                return false;
            }
            throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.f۶۸۵۹h;
        if (i3 == 1) {
            this.f۶۸۵۹h = 0;
            return this.f۶۸۶۰i;
        }
        if (i3 != 2) {
            this.f۶۸۵۹h = 3;
            a();
            if (this.f۶۸۵۹h == 1) {
                this.f۶۸۵۹h = 0;
                return this.f۶۸۶۰i;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
