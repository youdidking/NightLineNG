package p۰۳۱j;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: j.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۸۹d implements Collection {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C۰۵۹۰e f۸۵۷۴h;

    public C۰۵۸۹d(C۰۵۹۰e r3) {
        this.f۸۵۷۴h = r3;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f۸۵۷۴h.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f۸۵۷۴h.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f۸۵۷۴h.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C۰۵۸۶a(this.f۸۵۷۴h, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C۰۵۹۰e r3 = this.f۸۵۷۴h;
        int iA = r3.a(obj);
        if (iA < 0) {
            return false;
        }
        r3.f(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C۰۵۹۰e r3 = this.f۸۵۷۴h;
        int i3 = r3.f۸۵۵۷j;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < i3) {
            if (collection.contains(r3.h(i4))) {
                r3.f(i4);
                i4--;
                i3--;
                z3 = true;
            }
            i4++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C۰۵۹۰e r3 = this.f۸۵۷۴h;
        int i3 = r3.f۸۵۵۷j;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < i3) {
            if (!collection.contains(r3.h(i4))) {
                r3.f(i4);
                i4--;
                i3--;
                z3 = true;
            }
            i4++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f۸۵۷۴h.f۸۵۵۷j;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C۰۵۹۰e r3 = this.f۸۵۷۴h;
        int i3 = r3.f۸۵۵۷j;
        Object[] objArr = new Object[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = r3.h(i4);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C۰۵۹۰e r3 = this.f۸۵۷۴h;
        int i3 = r3.f۸۵۵۷j;
        if (objArr.length < i3) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i3);
        }
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = r3.h(i4);
        }
        if (objArr.length > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }
}
