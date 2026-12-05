package L;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۴۳۹۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object[] f۴۳۹۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۴۴۰۰l;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public j(Object[] objArr, int i3, int i4, int i5) {
        super(i3, i4);
        this.f۴۳۹۸j = i5;
        Object[] objArr2 = new Object[i5];
        this.f۴۳۹۹k = objArr2;
        ?? r5 = i3 == i4 ? 1 : 0;
        this.f۴۴۰۰l = r5;
        objArr2[0] = objArr;
        b(i3 - r5, 1);
    }

    public final Object a() {
        int i3 = this.f۴۳۷۲h & 31;
        Object obj = this.f۴۳۹۹k[this.f۴۳۹۸j - 1];
        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i3];
    }

    public final void b(int i3, int i4) {
        int i5 = (this.f۴۳۹۸j - i4) * 5;
        while (i4 < this.f۴۳۹۸j) {
            Object[] objArr = this.f۴۳۹۹k;
            Object obj = objArr[i4 - 1];
            p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i4] = ((Object[]) obj)[p۰۰۰a.a.b0(i3, i5)];
            i5 -= 5;
            i4++;
        }
    }

    public final void c(int i3) {
        int i4 = 0;
        while (p۰۰۰a.a.b0(this.f۴۳۷۲h, i4) == i3) {
            i4 += 5;
        }
        if (i4 > 0) {
            b(this.f۴۳۷۲h, ((this.f۴۳۹۸j - 1) - (i4 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        int i3 = this.f۴۳۷۲h + 1;
        this.f۴۳۷۲h = i3;
        if (i3 == this.f۴۳۷۳i) {
            this.f۴۴۰۰l = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f۴۳۷۲h--;
        if (this.f۴۴۰۰l) {
            this.f۴۴۰۰l = false;
        } else {
            c(31);
        }
        return a();
    }
}
