package p۰۶۲s0;

import R.v;
import T.p;
import Z1.o;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p۰۴۵m2.i;
import p۰۴۵m2.j;
import p۰۴۹n2.a;

/* JADX INFO: renamed from: s0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۸۳s implements List, a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۱۰۷۲۷k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f۱۰۷۲۴h = new Object[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long[] f۱۰۷۲۵i = new long[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۰۷۲۶j = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۱۰۷۲۸l = true;

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i3, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final long b() {
        long jA = AbstractC۰۷۷۲g.a(Float.POSITIVE_INFINITY, false);
        int i3 = this.f۱۰۷۲۶j + 1;
        int iR = o.R(this);
        if (i3 <= iR) {
            while (true) {
                long j3 = this.f۱۰۷۲۵i[i3];
                if (AbstractC۰۷۷۲g.h(j3, jA) < 0) {
                    jA = j3;
                }
                if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (4294967295L & jA)) != 0) {
                    return jA;
                }
                if (i3 != iR) {
                    i3++;
                }
            }
        }
        return jA;
    }

    public final void c(p pVar, float f3, boolean z3, p۰۴۱l2.a aVar) {
        int i3 = this.f۱۰۷۲۶j;
        int i4 = i3 + 1;
        this.f۱۰۷۲۶j = i4;
        Object[] objArr = this.f۱۰۷۲۴h;
        if (i4 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f۱۰۷۲۴h = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f۱۰۷۲۵i, length);
            j.e(jArrCopyOf, "copyOf(this, newSize)");
            this.f۱۰۷۲۵i = jArrCopyOf;
        }
        Object[] objArr2 = this.f۱۰۷۲۴h;
        int i5 = this.f۱۰۷۲۶j;
        objArr2[i5] = pVar;
        this.f۱۰۷۲۵i[i5] = AbstractC۰۷۷۲g.a(f3, z3);
        g();
        aVar.invoke();
        this.f۱۰۷۲۶j = i3;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f۱۰۷۲۶j = -1;
        g();
        this.f۱۰۷۲۸l = true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof p) && indexOf((p) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((p) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void g() {
        int i3 = this.f۱۰۷۲۶j + 1;
        int iR = o.R(this);
        if (i3 <= iR) {
            while (true) {
                this.f۱۰۷۲۴h[i3] = null;
                if (i3 == iR) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        this.f۱۰۷۲۷k = this.f۱۰۷۲۶j + 1;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        Object obj = this.f۱۰۷۲۴h[i3];
        j.d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (p) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof p)) {
            return -1;
        }
        p pVar = (p) obj;
        int iR = o.R(this);
        if (iR < 0) {
            return -1;
        }
        int i3 = 0;
        while (!j.a(this.f۱۰۷۲۴h[i3], pVar)) {
            if (i3 == iR) {
                return -1;
            }
            i3++;
        }
        return i3;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f۱۰۷۲۷k == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new v(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof p)) {
            return -1;
        }
        p pVar = (p) obj;
        for (int iR = o.R(this); -1 < iR; iR--) {
            if (j.a(this.f۱۰۷۲۴h[iR], pVar)) {
                return iR;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new v(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i3, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f۱۰۷۲۷k;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i3, int i4) {
        return new r(this, i3, i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return i.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        return new v(this, i3, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return i.b(this, objArr);
    }
}
