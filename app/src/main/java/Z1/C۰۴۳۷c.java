package Z1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Z1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C۰۴۳۷c implements Iterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۸۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۶۸۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۶۸۶۳j;

    public /* synthetic */ C۰۴۳۷c(int i3, Object obj) {
        this.f۶۸۶۱h = i3;
        this.f۶۸۶۳j = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f۶۸۶۱h) {
            case 0:
                return this.f۶۸۶۲i < ((AbstractC۰۴۴۰f) this.f۶۸۶۳j).b();
            case 1:
                return this.f۶۸۶۲i < ((p۰۳۱j.I) this.f۶۸۶۳j).f();
            default:
                return this.f۶۸۶۲i < ((Object[]) this.f۶۸۶۳j).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f۶۸۶۱h) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i3 = this.f۶۸۶۲i;
                this.f۶۸۶۲i = i3 + 1;
                return ((AbstractC۰۴۴۰f) this.f۶۸۶۳j).get(i3);
            case 1:
                int i4 = this.f۶۸۶۲i;
                this.f۶۸۶۲i = i4 + 1;
                return ((p۰۳۱j.I) this.f۶۸۶۳j).g(i4);
            default:
                try {
                    Object[] objArr = (Object[]) this.f۶۸۶۳j;
                    int i5 = this.f۶۸۶۲i;
                    this.f۶۸۶۲i = i5 + 1;
                    return objArr[i5];
                } catch (ArrayIndexOutOfBoundsException e3) {
                    this.f۶۸۶۲i--;
                    throw new NoSuchElementException(e3.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f۶۸۶۱h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C۰۴۳۷c(Object[] objArr) {
        this.f۶۸۶۱h = 2;
        p۰۴۵m2.j.f(objArr, "array");
        this.f۶۸۶۳j = objArr;
    }
}
