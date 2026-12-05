package L;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f۴۳۹۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۴۳۹۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f۴۳۹۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۴۳۹۵m;

    public h(f fVar, int i3) {
        super(i3, fVar.b());
        this.f۴۳۹۲j = fVar;
        this.f۴۳۹۳k = fVar.j();
        this.f۴۳۹۵m = -1;
        b();
    }

    public final void a() {
        if (this.f۴۳۹۳k != this.f۴۳۹۲j.j()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // L.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i3 = this.f۴۳۷۲h;
        f fVar = this.f۴۳۹۲j;
        fVar.add(i3, obj);
        this.f۴۳۷۲h++;
        this.f۴۳۷۳i = fVar.b();
        this.f۴۳۹۳k = fVar.j();
        this.f۴۳۹۵m = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        f fVar = this.f۴۳۹۲j;
        Object[] objArr = fVar.f۴۳۸۷m;
        if (objArr == null) {
            this.f۴۳۹۴l = null;
            return;
        }
        int i3 = (fVar.f۴۳۸۹o - 1) & (-32);
        int i4 = this.f۴۳۷۲h;
        if (i4 > i3) {
            i4 = i3;
        }
        int i5 = (fVar.f۴۳۸۵k / 5) + 1;
        j jVar = this.f۴۳۹۴l;
        if (jVar == null) {
            this.f۴۳۹۴l = new j(objArr, i4, i3, i5);
            return;
        }
        jVar.f۴۳۷۲h = i4;
        jVar.f۴۳۷۳i = i3;
        jVar.f۴۳۹۸j = i5;
        if (jVar.f۴۳۹۹k.length < i5) {
            jVar.f۴۳۹۹k = new Object[i5];
        }
        jVar.f۴۳۹۹k[0] = objArr;
        ?? r6 = i4 == i3 ? 1 : 0;
        jVar.f۴۴۰۰l = r6;
        jVar.b(i4 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f۴۳۷۲h;
        this.f۴۳۹۵m = i3;
        j jVar = this.f۴۳۹۴l;
        f fVar = this.f۴۳۹۲j;
        if (jVar == null) {
            Object[] objArr = fVar.f۴۳۸۸n;
            this.f۴۳۷۲h = i3 + 1;
            return objArr[i3];
        }
        if (jVar.hasNext()) {
            this.f۴۳۷۲h++;
            return jVar.next();
        }
        Object[] objArr2 = fVar.f۴۳۸۸n;
        int i4 = this.f۴۳۷۲h;
        this.f۴۳۷۲h = i4 + 1;
        return objArr2[i4 - jVar.f۴۳۷۳i];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f۴۳۷۲h;
        this.f۴۳۹۵m = i3 - 1;
        j jVar = this.f۴۳۹۴l;
        f fVar = this.f۴۳۹۲j;
        if (jVar == null) {
            Object[] objArr = fVar.f۴۳۸۸n;
            int i4 = i3 - 1;
            this.f۴۳۷۲h = i4;
            return objArr[i4];
        }
        int i5 = jVar.f۴۳۷۳i;
        if (i3 <= i5) {
            this.f۴۳۷۲h = i3 - 1;
            return jVar.previous();
        }
        Object[] objArr2 = fVar.f۴۳۸۸n;
        int i6 = i3 - 1;
        this.f۴۳۷۲h = i6;
        return objArr2[i6 - i5];
    }

    @Override // L.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i3 = this.f۴۳۹۵m;
        if (i3 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f۴۳۹۲j;
        fVar.c(i3);
        int i4 = this.f۴۳۹۵m;
        if (i4 < this.f۴۳۷۲h) {
            this.f۴۳۷۲h = i4;
        }
        this.f۴۳۷۳i = fVar.b();
        this.f۴۳۹۳k = fVar.j();
        this.f۴۳۹۵m = -1;
        b();
    }

    @Override // L.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i3 = this.f۴۳۹۵m;
        if (i3 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f۴۳۹۲j;
        fVar.set(i3, obj);
        this.f۴۳۹۳k = fVar.j();
        b();
    }
}
