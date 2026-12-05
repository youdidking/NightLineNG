package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends AbstractMap {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f۷۳۲۴n = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۷۳۲۵h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۷۳۲۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile f0 f۷۳۲۹l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f۷۳۲۶i = Collections.emptyList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f۷۳۲۷j = Collections.emptyMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Map f۷۳۳۰m = Collections.emptyMap();

    public Z(int i3) {
        this.f۷۳۲۵h = i3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i3;
        int i4;
        int i5;
        int iCompareTo;
        int size = this.f۷۳۲۶i.size();
        int i6 = size - 1;
        if (i6 < 0) {
            i3 = 0;
            while (i3 <= i6) {
                i5 = (i3 + i6) / 2;
                iCompareTo = comparable.compareTo(((d0) this.f۷۳۲۶i.get(i5)).f۷۳۳۹h);
                if (iCompareTo < 0) {
                    i6 = i5 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i5;
                    }
                    i3 = i5 + 1;
                }
            }
            i4 = i3 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((d0) this.f۷۳۲۶i.get(i6)).f۷۳۳۹h);
            if (iCompareTo2 > 0) {
                i4 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i6;
                }
                i3 = 0;
                while (i3 <= i6) {
                    i5 = (i3 + i6) / 2;
                    iCompareTo = comparable.compareTo(((d0) this.f۷۳۲۶i.get(i5)).f۷۳۳۹h);
                    if (iCompareTo < 0) {
                        i6 = i5 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i5;
                        }
                        i3 = i5 + 1;
                    }
                }
                i4 = i3 + 1;
            }
        }
        return -i4;
    }

    public final void b() {
        if (this.f۷۳۲۸k) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i3) {
        return (Map.Entry) this.f۷۳۲۶i.get(i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f۷۳۲۶i.isEmpty()) {
            this.f۷۳۲۶i.clear();
        }
        if (this.f۷۳۲۷j.isEmpty()) {
            return;
        }
        this.f۷۳۲۷j.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f۷۳۲۷j.containsKey(comparable);
    }

    public final Iterable d() {
        return this.f۷۳۲۷j.isEmpty() ? c0.f۷۳۳۵b : this.f۷۳۲۷j.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f۷۳۲۷j.isEmpty() && !(this.f۷۳۲۷j instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f۷۳۲۷j = treeMap;
            this.f۷۳۳۰m = treeMap.descendingMap();
        }
        return (SortedMap) this.f۷۳۲۷j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f۷۳۲۹l == null) {
            this.f۷۳۲۹l = new f0(this, 0);
        }
        return this.f۷۳۲۹l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return super.equals(obj);
        }
        Z z3 = (Z) obj;
        int size = size();
        if (size != z3.size()) {
            return false;
        }
        int size2 = this.f۷۳۲۶i.size();
        if (size2 != z3.f۷۳۲۶i.size()) {
            return entrySet().equals(z3.entrySet());
        }
        for (int i3 = 0; i3 < size2; i3++) {
            if (!c(i3).equals(z3.c(i3))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.f۷۳۲۷j.equals(z3.f۷۳۲۷j);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((d0) this.f۷۳۲۶i.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.f۷۳۲۶i.isEmpty();
        int i3 = this.f۷۳۲۵h;
        if (zIsEmpty && !(this.f۷۳۲۶i instanceof ArrayList)) {
            this.f۷۳۲۶i = new ArrayList(i3);
        }
        int i4 = -(iA + 1);
        if (i4 >= i3) {
            return e().put(comparable, obj);
        }
        if (this.f۷۳۲۶i.size() == i3) {
            d0 d0Var = (d0) this.f۷۳۲۶i.remove(i3 - 1);
            e().put(d0Var.f۷۳۳۹h, d0Var.f۷۳۴۰i);
        }
        this.f۷۳۲۶i.add(i4, new d0(this, comparable, obj));
        return null;
    }

    public final Object g(int i3) {
        b();
        Object obj = ((d0) this.f۷۳۲۶i.remove(i3)).f۷۳۴۰i;
        if (!this.f۷۳۲۷j.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f۷۳۲۶i;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new d0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((d0) this.f۷۳۲۶i.get(iA)).f۷۳۴۰i : this.f۷۳۲۷j.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f۷۳۲۶i.size();
        int iHashCode = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iHashCode += ((d0) this.f۷۳۲۶i.get(i3)).hashCode();
        }
        return this.f۷۳۲۷j.size() > 0 ? iHashCode + this.f۷۳۲۷j.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return g(iA);
        }
        if (this.f۷۳۲۷j.isEmpty()) {
            return null;
        }
        return this.f۷۳۲۷j.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f۷۳۲۷j.size() + this.f۷۳۲۶i.size();
    }
}
