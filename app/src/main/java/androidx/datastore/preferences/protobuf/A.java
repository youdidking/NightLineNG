package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC۰۴۶۴b implements B, RandomAccess {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f۷۲۷۴i;

    static {
        new A(10).f۷۳۳۱h = false;
    }

    public A(int i3) {
        this(new ArrayList(i3));
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final B a() {
        return this.f۷۳۳۱h ? new l0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        b();
        this.f۷۲۷۴i.add(i3, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۶۴b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        b();
        if (collection instanceof B) {
            collection = ((B) collection).f();
        }
        boolean zAddAll = this.f۷۲۷۴i.addAll(i3, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۶۴b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.f۷۲۷۴i.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final Object d(int i3) {
        return this.f۷۲۷۴i.get(i3);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC۰۴۸۳v
    public final InterfaceC۰۴۸۳v e(int i3) {
        ArrayList arrayList = this.f۷۲۷۴i;
        if (i3 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i3);
        arrayList2.addAll(arrayList);
        return new A(arrayList2);
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final List f() {
        return Collections.unmodifiableList(this.f۷۲۷۴i);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044 A[PHI: r2
  0x0044: PHI (r2v4 java.lang.String) = (r2v2 java.lang.String), (r2v7 java.lang.String) binds: [B:16:0x005c, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        String str;
        ArrayList arrayList = this.f۷۲۷۴i;
        Object obj = arrayList.get(i3);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof C۰۴۶۹g) {
            C۰۴۶۹g r3 = (C۰۴۶۹g) obj;
            r3.getClass();
            Charset charset = AbstractC۰۴۸۴w.f۷۴۱۴a;
            if (r3.size() == 0) {
                str = "";
            } else {
                str = new String(r3.f۷۳۵۴i, r3.j(), r3.size(), charset);
            }
            int iJ = r3.j();
            if (t0.f۷۴۱۳a.e(r3.f۷۳۵۴i, iJ, r3.size() + iJ) == 0) {
                arrayList.set(i3, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC۰۴۸۴w.f۷۴۱۴a);
            c0 c0Var = t0.f۷۴۱۳a;
            if (t0.f۷۴۱۳a.e(bArr, 0, bArr.length) == 0) {
                arrayList.set(i3, str);
            }
        }
        return str;
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final void h(C۰۴۶۹g r3) {
        b();
        this.f۷۲۷۴i.add(r3);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۶۴b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        b();
        Object objRemove = this.f۷۲۷۴i.remove(i3);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof C۰۴۶۹g)) {
            return new String((byte[]) objRemove, AbstractC۰۴۸۴w.f۷۴۱۴a);
        }
        C۰۴۶۹g r5 = (C۰۴۶۹g) objRemove;
        r5.getClass();
        Charset charset = AbstractC۰۴۸۴w.f۷۴۱۴a;
        if (r5.size() == 0) {
            return "";
        }
        return new String(r5.f۷۳۵۴i, r5.j(), r5.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        b();
        Object obj2 = this.f۷۲۷۴i.set(i3, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof C۰۴۶۹g)) {
            return new String((byte[]) obj2, AbstractC۰۴۸۴w.f۷۴۱۴a);
        }
        C۰۴۶۹g r4 = (C۰۴۶۹g) obj2;
        r4.getClass();
        Charset charset = AbstractC۰۴۸۴w.f۷۴۱۴a;
        if (r4.size() == 0) {
            return "";
        }
        return new String(r4.f۷۳۵۴i, r4.j(), r4.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f۷۲۷۴i.size();
    }

    public A(ArrayList arrayList) {
        this.f۷۲۷۴i = arrayList;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۶۴b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f۷۲۷۴i.size(), collection);
    }
}
