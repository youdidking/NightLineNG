package H;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class N implements Iterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۲۶۶۶h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final H0 f۲۶۶۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۲۶۶۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۲۶۶۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۲۶۷۰l;

    public N(H0 h1, int i3, int i4) {
        this.f۲۶۶۷i = h1;
        this.f۲۶۶۸j = i4;
        this.f۲۶۶۹k = i3;
        this.f۲۶۷۰l = h1.f۲۶۲۷n;
        if (h1.f۲۶۲۶m) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f۲۶۶۶h) {
            case 0:
                return this.f۲۶۶۹k < this.f۲۶۶۸j;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f۲۶۶۶h) {
            case 0:
                H0 h1 = this.f۲۶۶۷i;
                int i3 = h1.f۲۶۲۷n;
                int i4 = this.f۲۶۷۰l;
                if (i3 != i4) {
                    throw new ConcurrentModificationException();
                }
                int i5 = this.f۲۶۶۹k;
                this.f۲۶۶۹k = C۰۱۸۱d.j(h1.f۲۶۲۱h, i5) + i5;
                return new I0(h1, i5, i4);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f۲۶۶۶h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public N(H0 h1, int i3, O o3, C۰۱۸۱d r4) {
        this.f۲۶۶۷i = h1;
        this.f۲۶۶۸j = i3;
        this.f۲۶۶۹k = h1.f۲۶۲۷n;
    }
}
