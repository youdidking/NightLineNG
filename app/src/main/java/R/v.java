package R;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p۰۶۲s0.C۰۷۸۳s;

/* JADX INFO: loaded from: classes.dex */
public final class v implements ListIterator, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۳۶۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۶۳۶۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۳۶۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۶۳۶۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f۶۳۶۴l;

    public v(r rVar, int i3) {
        this.f۶۳۶۰h = 0;
        this.f۶۳۶۴l = rVar;
        this.f۶۳۶۱i = i3 - 1;
        this.f۶۳۶۲j = -1;
        this.f۶۳۶۳k = rVar.j();
    }

    public void a() {
        if (((AbstractList) ((p۰۰۲a2.a) this.f۶۳۶۴l).f۶۹۹۳l).modCount != this.f۶۳۶۳k) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f۶۳۶۰h) {
            case 0:
                c();
                int i3 = this.f۶۳۶۱i + 1;
                r rVar = (r) this.f۶۳۶۴l;
                rVar.add(i3, obj);
                this.f۶۳۶۲j = -1;
                this.f۶۳۶۱i++;
                this.f۶۳۶۳k = rVar.j();
                return;
            case 1:
                a();
                int i4 = this.f۶۳۶۱i;
                this.f۶۳۶۱i = i4 + 1;
                p۰۰۲a2.a aVar = (p۰۰۲a2.a) this.f۶۳۶۴l;
                aVar.add(i4, obj);
                this.f۶۳۶۲j = -1;
                this.f۶۳۶۳k = ((AbstractList) aVar).modCount;
                return;
            case 2:
                b();
                int i5 = this.f۶۳۶۱i;
                this.f۶۳۶۱i = i5 + 1;
                p۰۰۲a2.b bVar = (p۰۰۲a2.b) this.f۶۳۶۴l;
                bVar.add(i5, obj);
                this.f۶۳۶۲j = -1;
                this.f۶۳۶۳k = ((AbstractList) bVar).modCount;
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public void b() {
        if (((AbstractList) ((p۰۰۲a2.b) this.f۶۳۶۴l)).modCount != this.f۶۳۶۳k) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        if (((r) this.f۶۳۶۴l).j() != this.f۶۳۶۳k) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f۶۳۶۰h) {
            case 0:
                return this.f۶۳۶۱i < ((r) this.f۶۳۶۴l).size() - 1;
            case 1:
                return this.f۶۳۶۱i < ((p۰۰۲a2.a) this.f۶۳۶۴l).f۶۹۹۱j;
            case 2:
                return this.f۶۳۶۱i < ((p۰۰۲a2.b) this.f۶۳۶۴l).f۶۹۹۶i;
            default:
                return this.f۶۳۶۱i < this.f۶۳۶۳k;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f۶۳۶۰h) {
            case 0:
                return this.f۶۳۶۱i >= 0;
            case 1:
                return this.f۶۳۶۱i > 0;
            case 2:
                return this.f۶۳۶۱i > 0;
            default:
                return this.f۶۳۶۱i > this.f۶۳۶۲j;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f۶۳۶۰h) {
            case 0:
                c();
                int i3 = this.f۶۳۶۱i + 1;
                this.f۶۳۶۲j = i3;
                r rVar = (r) this.f۶۳۶۴l;
                s.a(i3, rVar.size());
                Object obj = rVar.get(i3);
                this.f۶۳۶۱i = i3;
                return obj;
            case 1:
                a();
                int i4 = this.f۶۳۶۱i;
                p۰۰۲a2.a aVar = (p۰۰۲a2.a) this.f۶۳۶۴l;
                if (i4 >= aVar.f۶۹۹۱j) {
                    throw new NoSuchElementException();
                }
                this.f۶۳۶۱i = i4 + 1;
                this.f۶۳۶۲j = i4;
                return aVar.f۶۹۸۹h[aVar.f۶۹۹۰i + i4];
            case 2:
                b();
                int i5 = this.f۶۳۶۱i;
                p۰۰۲a2.b bVar = (p۰۰۲a2.b) this.f۶۳۶۴l;
                if (i5 >= bVar.f۶۹۹۶i) {
                    throw new NoSuchElementException();
                }
                this.f۶۳۶۱i = i5 + 1;
                this.f۶۳۶۲j = i5;
                return bVar.f۶۹۹۵h[i5];
            default:
                Object[] objArr = ((C۰۷۸۳s) this.f۶۳۶۴l).f۱۰۷۲۴h;
                int i6 = this.f۶۳۶۱i;
                this.f۶۳۶۱i = i6 + 1;
                Object obj2 = objArr[i6];
                p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (T.p) obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f۶۳۶۰h) {
            case 0:
                return this.f۶۳۶۱i + 1;
            case 1:
                return this.f۶۳۶۱i;
            case 2:
                return this.f۶۳۶۱i;
            default:
                return this.f۶۳۶۱i - this.f۶۳۶۲j;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f۶۳۶۰h) {
            case 0:
                c();
                int i3 = this.f۶۳۶۱i;
                r rVar = (r) this.f۶۳۶۴l;
                s.a(i3, rVar.size());
                int i4 = this.f۶۳۶۱i;
                this.f۶۳۶۲j = i4;
                Object obj = rVar.get(i4);
                this.f۶۳۶۱i--;
                return obj;
            case 1:
                a();
                int i5 = this.f۶۳۶۱i;
                if (i5 <= 0) {
                    throw new NoSuchElementException();
                }
                int i6 = i5 - 1;
                this.f۶۳۶۱i = i6;
                this.f۶۳۶۲j = i6;
                p۰۰۲a2.a aVar = (p۰۰۲a2.a) this.f۶۳۶۴l;
                return aVar.f۶۹۸۹h[aVar.f۶۹۹۰i + i6];
            case 2:
                b();
                int i7 = this.f۶۳۶۱i;
                if (i7 <= 0) {
                    throw new NoSuchElementException();
                }
                int i8 = i7 - 1;
                this.f۶۳۶۱i = i8;
                this.f۶۳۶۲j = i8;
                return ((p۰۰۲a2.b) this.f۶۳۶۴l).f۶۹۹۵h[i8];
            default:
                Object[] objArr = ((C۰۷۸۳s) this.f۶۳۶۴l).f۱۰۷۲۴h;
                int i9 = this.f۶۳۶۱i - 1;
                this.f۶۳۶۱i = i9;
                Object obj2 = objArr[i9];
                p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (T.p) obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f۶۳۶۰h) {
            case 0:
                return this.f۶۳۶۱i;
            case 1:
                return this.f۶۳۶۱i - 1;
            case 2:
                return this.f۶۳۶۱i - 1;
            default:
                return (this.f۶۳۶۱i - this.f۶۳۶۲j) - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f۶۳۶۰h) {
            case 0:
                c();
                int i3 = this.f۶۳۶۱i;
                r rVar = (r) this.f۶۳۶۴l;
                rVar.remove(i3);
                this.f۶۳۶۱i--;
                this.f۶۳۶۲j = -1;
                this.f۶۳۶۳k = rVar.j();
                return;
            case 1:
                a();
                int i4 = this.f۶۳۶۲j;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                p۰۰۲a2.a aVar = (p۰۰۲a2.a) this.f۶۳۶۴l;
                aVar.c(i4);
                this.f۶۳۶۱i = this.f۶۳۶۲j;
                this.f۶۳۶۲j = -1;
                this.f۶۳۶۳k = ((AbstractList) aVar).modCount;
                return;
            case 2:
                b();
                int i5 = this.f۶۳۶۲j;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                p۰۰۲a2.b bVar = (p۰۰۲a2.b) this.f۶۳۶۴l;
                bVar.c(i5);
                this.f۶۳۶۱i = this.f۶۳۶۲j;
                this.f۶۳۶۲j = -1;
                this.f۶۳۶۳k = ((AbstractList) bVar).modCount;
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f۶۳۶۰h) {
            case 0:
                c();
                int i3 = this.f۶۳۶۲j;
                if (i3 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()".toString());
                }
                r rVar = (r) this.f۶۳۶۴l;
                rVar.set(i3, obj);
                this.f۶۳۶۳k = rVar.j();
                return;
            case 1:
                a();
                int i4 = this.f۶۳۶۲j;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                ((p۰۰۲a2.a) this.f۶۳۶۴l).set(i4, obj);
                return;
            case 2:
                b();
                int i5 = this.f۶۳۶۲j;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                ((p۰۰۲a2.b) this.f۶۳۶۴l).set(i5, obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public v(p۰۰۲a2.a aVar, int i3) {
        this.f۶۳۶۰h = 1;
        p۰۴۵m2.j.f(aVar, "list");
        this.f۶۳۶۴l = aVar;
        this.f۶۳۶۱i = i3;
        this.f۶۳۶۲j = -1;
        this.f۶۳۶۳k = ((AbstractList) aVar).modCount;
    }

    public v(p۰۰۲a2.b bVar, int i3) {
        this.f۶۳۶۰h = 2;
        p۰۴۵m2.j.f(bVar, "list");
        this.f۶۳۶۴l = bVar;
        this.f۶۳۶۱i = i3;
        this.f۶۳۶۲j = -1;
        this.f۶۳۶۳k = ((AbstractList) bVar).modCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(C۰۷۸۳s r3, int i3, int i4) {
        this(r3, (i4 & 1) != 0 ? 0 : i3, 0, r3.f۱۰۷۲۷k);
        this.f۶۳۶۰h = 3;
    }

    public v(C۰۷۸۳s r3, int i3, int i4, int i5) {
        this.f۶۳۶۰h = 3;
        this.f۶۳۶۴l = r3;
        this.f۶۳۶۱i = i3;
        this.f۶۳۶۲j = i4;
        this.f۶۳۶۳k = i5;
    }
}
