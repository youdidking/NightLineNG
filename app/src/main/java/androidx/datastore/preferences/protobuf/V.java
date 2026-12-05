package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class V extends AbstractC۰۴۶۴b implements RandomAccess {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final V f۷۳۱۳k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f۷۳۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۷۳۱۵j;

    static {
        V v3 = new V(0, new Object[0]);
        f۷۳۱۳k = v3;
        v3.f۷۳۳۱h = false;
    }

    public V(int i3, Object[] objArr) {
        this.f۷۳۱۴i = objArr;
        this.f۷۳۱۵j = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        b();
        if (i3 < 0 || i3 > (i4 = this.f۷۳۱۵j)) {
            StringBuilder sbL = A.k.l(i3, "Index:", ", Size:");
            sbL.append(this.f۷۳۱۵j);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        Object[] objArr = this.f۷۳۱۴i;
        if (i4 < objArr.length) {
            System.arraycopy(objArr, i3, objArr, i3 + 1, i4 - i3);
        } else {
            Object[] objArr2 = new Object[((i4 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i3);
            System.arraycopy(this.f۷۳۱۴i, i3, objArr2, i3 + 1, this.f۷۳۱۵j - i3);
            this.f۷۳۱۴i = objArr2;
        }
        this.f۷۳۱۴i[i3] = obj;
        this.f۷۳۱۵j++;
        ((AbstractList) this).modCount++;
    }

    public final void c(int i3) {
        if (i3 < 0 || i3 >= this.f۷۳۱۵j) {
            StringBuilder sbL = A.k.l(i3, "Index:", ", Size:");
            sbL.append(this.f۷۳۱۵j);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC۰۴۸۳v
    public final InterfaceC۰۴۸۳v e(int i3) {
        if (i3 < this.f۷۳۱۵j) {
            throw new IllegalArgumentException();
        }
        return new V(this.f۷۳۱۵j, Arrays.copyOf(this.f۷۳۱۴i, i3));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        c(i3);
        return this.f۷۳۱۴i[i3];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۶۴b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        b();
        c(i3);
        Object[] objArr = this.f۷۳۱۴i;
        Object obj = objArr[i3];
        int i4 = this.f۷۳۱۵j;
        if (i3 < i4 - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (i4 - i3) - 1);
        }
        this.f۷۳۱۵j--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        b();
        c(i3);
        Object[] objArr = this.f۷۳۱۴i;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f۷۳۱۵j;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۶۴b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i3 = this.f۷۳۱۵j;
        Object[] objArr = this.f۷۳۱۴i;
        if (i3 == objArr.length) {
            this.f۷۳۱۴i = Arrays.copyOf(objArr, ((i3 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f۷۳۱۴i;
        int i4 = this.f۷۳۱۵j;
        this.f۷۳۱۵j = i4 + 1;
        objArr2[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
