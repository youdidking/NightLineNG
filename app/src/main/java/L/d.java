package L;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۴۳۷۶j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۴۳۷۷k;

    public d(int i3, Object obj) {
        super(i3, 1);
        this.f۴۳۷۷k = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f۴۳۷۶j) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i3 = this.f۴۳۷۲h;
                this.f۴۳۷۲h = i3 + 1;
                return ((Object[]) this.f۴۳۷۷k)[i3];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f۴۳۷۲h++;
                return this.f۴۳۷۷k;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f۴۳۷۶j) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i3 = this.f۴۳۷۲h - 1;
                this.f۴۳۷۲h = i3;
                return ((Object[]) this.f۴۳۷۷k)[i3];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f۴۳۷۲h--;
                return this.f۴۳۷۷k;
        }
    }

    public d(Object[] objArr, int i3, int i4) {
        super(i3, i4);
        this.f۴۳۷۷k = objArr;
    }
}
