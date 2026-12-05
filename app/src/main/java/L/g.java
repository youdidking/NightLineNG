package L;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object[] f۴۳۹۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f۴۳۹۱k;

    public g(Object[] objArr, Object[] objArr2, int i3, int i4, int i5) {
        super(i3, i4);
        this.f۴۳۹۰j = objArr2;
        int i6 = (i4 - 1) & (-32);
        this.f۴۳۹۱k = new j(objArr, i3 > i6 ? i6 : i3, i6, i5);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        j jVar = this.f۴۳۹۱k;
        if (jVar.hasNext()) {
            this.f۴۳۷۲h++;
            return jVar.next();
        }
        int i3 = this.f۴۳۷۲h;
        this.f۴۳۷۲h = i3 + 1;
        return this.f۴۳۹۰j[i3 - jVar.f۴۳۷۳i];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f۴۳۷۲h;
        j jVar = this.f۴۳۹۱k;
        int i4 = jVar.f۴۳۷۳i;
        if (i3 <= i4) {
            this.f۴۳۷۲h = i3 - 1;
            return jVar.previous();
        }
        int i5 = i3 - 1;
        this.f۴۳۷۲h = i5;
        return this.f۴۳۹۰j[i5 - i4];
    }
}
