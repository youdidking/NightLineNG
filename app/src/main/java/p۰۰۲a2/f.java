package p۰۰۲a2;

import M.i;
import X.k;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p۰۴۵m2.j;
import p۰۴۹n2.d;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Map, Serializable, d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final f f۷۰۰۵u;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f۷۰۰۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f۷۰۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f۷۰۰۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f۷۰۰۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۷۰۱۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f۷۰۱۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۷۰۱۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۷۰۱۳o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f۷۰۱۴p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f۷۰۱۵q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i f۷۰۱۶r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g f۷۰۱۷s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f۷۰۱۸t;

    static {
        f fVar = new f(0);
        fVar.f۷۰۱۸t = true;
        f۷۰۰۵u = fVar;
    }

    public f() {
        this(8);
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iJ = j(obj);
            int i3 = this.f۷۰۱۰l * 2;
            int length = this.f۷۰۰۹k.length / 2;
            if (i3 > length) {
                i3 = length;
            }
            int i4 = 0;
            while (true) {
                int[] iArr = this.f۷۰۰۹k;
                int i5 = iArr[iJ];
                if (i5 <= 0) {
                    int i6 = this.f۷۰۱۱m;
                    Object[] objArr = this.f۷۰۰۶h;
                    if (i6 >= objArr.length) {
                        g(1);
                        break;
                    }
                    int i7 = i6 + 1;
                    this.f۷۰۱۱m = i7;
                    objArr[i6] = obj;
                    this.f۷۰۰۸j[i6] = iJ;
                    iArr[iJ] = i7;
                    this.f۷۰۱۴p++;
                    this.f۷۰۱۳o++;
                    if (i4 > this.f۷۰۱۰l) {
                        this.f۷۰۱۰l = i4;
                    }
                    return i6;
                }
                if (j.a(this.f۷۰۰۶h[i5 - 1], obj)) {
                    return -i5;
                }
                i4++;
                if (i4 > i3) {
                    k(this.f۷۰۰۹k.length * 2);
                    break;
                }
                iJ = iJ == 0 ? this.f۷۰۰۹k.length - 1 : iJ - 1;
            }
        }
    }

    public final f b() {
        c();
        this.f۷۰۱۸t = true;
        if (this.f۷۰۱۴p > 0) {
            return this;
        }
        f fVar = f۷۰۰۵u;
        j.d(fVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return fVar;
    }

    public final void c() {
        if (this.f۷۰۱۸t) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i3 = this.f۷۰۱۱m - 1;
        if (i3 >= 0) {
            int i4 = 0;
            while (true) {
                int[] iArr = this.f۷۰۰۸j;
                int i5 = iArr[i4];
                if (i5 >= 0) {
                    this.f۷۰۰۹k[i5] = 0;
                    iArr[i4] = -1;
                }
                if (i4 == i3) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        k.L(this.f۷۰۰۶h, 0, this.f۷۰۱۱m);
        Object[] objArr = this.f۷۰۰۷i;
        if (objArr != null) {
            k.L(objArr, 0, this.f۷۰۱۱m);
        }
        this.f۷۰۱۴p = 0;
        this.f۷۰۱۱m = 0;
        this.f۷۰۱۳o++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public final void d(boolean z3) {
        int i3;
        Object[] objArr = this.f۷۰۰۷i;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i3 = this.f۷۰۱۱m;
            if (i4 >= i3) {
                break;
            }
            int[] iArr = this.f۷۰۰۸j;
            int i6 = iArr[i4];
            if (i6 >= 0) {
                Object[] objArr2 = this.f۷۰۰۶h;
                objArr2[i5] = objArr2[i4];
                if (objArr != null) {
                    objArr[i5] = objArr[i4];
                }
                if (z3) {
                    iArr[i5] = i6;
                    this.f۷۰۰۹k[i6] = i5 + 1;
                }
                i5++;
            }
            i4++;
        }
        k.L(this.f۷۰۰۶h, i5, i3);
        if (objArr != null) {
            k.L(objArr, i5, this.f۷۰۱۱m);
        }
        this.f۷۰۱۱m = i5;
    }

    public final boolean e(Collection collection) {
        j.f(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        g gVar = this.f۷۰۱۷s;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this, 0);
        this.f۷۰۱۷s = gVar2;
        return gVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f۷۰۱۴p != map.size() || !e(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f(Map.Entry entry) {
        j.f(entry, "entry");
        int iH = h(entry.getKey());
        if (iH < 0) {
            return false;
        }
        Object[] objArr = this.f۷۰۰۷i;
        j.c(objArr);
        return j.a(objArr[iH], entry.getValue());
    }

    public final void g(int i3) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f۷۰۰۶h;
        int length = objArr.length;
        int i4 = this.f۷۰۱۱m;
        int i5 = length - i4;
        int i6 = i4 - this.f۷۰۱۴p;
        if (i5 < i3 && i5 + i6 >= i3 && i6 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i7 = i4 + i3;
        if (i7 < 0) {
            throw new OutOfMemoryError();
        }
        if (i7 > objArr.length) {
            int length2 = objArr.length;
            int i8 = length2 + (length2 >> 1);
            if (i8 - i7 < 0) {
                i8 = i7;
            }
            if (i8 - 2147483639 > 0) {
                i8 = i7 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i8);
            j.e(objArrCopyOf2, "copyOf(...)");
            this.f۷۰۰۶h = objArrCopyOf2;
            Object[] objArr2 = this.f۷۰۰۷i;
            if (objArr2 != null) {
                objArrCopyOf = Arrays.copyOf(objArr2, i8);
                j.e(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.f۷۰۰۷i = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f۷۰۰۸j, i8);
            j.e(iArrCopyOf, "copyOf(...)");
            this.f۷۰۰۸j = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i8 >= 1 ? i8 : 1) * 3);
            if (iHighestOneBit > this.f۷۰۰۹k.length) {
                k(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.f۷۰۰۷i;
        j.c(objArr);
        return objArr[iH];
    }

    public final int h(Object obj) {
        int iJ = j(obj);
        int i3 = this.f۷۰۱۰l;
        while (true) {
            int i4 = this.f۷۰۰۹k[iJ];
            if (i4 == 0) {
                return -1;
            }
            if (i4 > 0) {
                int i5 = i4 - 1;
                if (j.a(this.f۷۰۰۶h[i5], obj)) {
                    return i5;
                }
            }
            i3--;
            if (i3 < 0) {
                return -1;
            }
            iJ = iJ == 0 ? this.f۷۰۰۹k.length - 1 : iJ - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        c cVar = new c(this, 0);
        int i3 = 0;
        while (cVar.hasNext()) {
            int i4 = cVar.f۷۰۰۱h;
            f fVar = (f) cVar.f۷۰۰۴k;
            if (i4 >= fVar.f۷۰۱۱m) {
                throw new NoSuchElementException();
            }
            cVar.f۷۰۰۱h = i4 + 1;
            cVar.f۷۰۰۲i = i4;
            Object obj = fVar.f۷۰۰۶h[i4];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = fVar.f۷۰۰۷i;
            j.c(objArr);
            Object obj2 = objArr[cVar.f۷۰۰۲i];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            cVar.e();
            i3 += iHashCode ^ iHashCode2;
        }
        return i3;
    }

    public final int i(Object obj) {
        int i3 = this.f۷۰۱۱m;
        while (true) {
            i3--;
            if (i3 < 0) {
                return -1;
            }
            if (this.f۷۰۰۸j[i3] >= 0) {
                Object[] objArr = this.f۷۰۰۷i;
                j.c(objArr);
                if (j.a(objArr[i3], obj)) {
                    return i3;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f۷۰۱۴p == 0;
    }

    public final int j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f۷۰۱۲n;
    }

    public final void k(int i3) {
        int[] iArr;
        this.f۷۰۱۳o++;
        int i4 = 0;
        if (this.f۷۰۱۱m > this.f۷۰۱۴p) {
            d(false);
        }
        this.f۷۰۰۹k = new int[i3];
        this.f۷۰۱۲n = Integer.numberOfLeadingZeros(i3) + 1;
        while (i4 < this.f۷۰۱۱m) {
            int i5 = i4 + 1;
            int iJ = j(this.f۷۰۰۶h[i4]);
            int i6 = this.f۷۰۱۰l;
            while (true) {
                iArr = this.f۷۰۰۹k;
                if (iArr[iJ] == 0) {
                    break;
                }
                i6--;
                if (i6 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iJ = iJ == 0 ? iArr.length - 1 : iJ - 1;
            }
            iArr[iJ] = i5;
            this.f۷۰۰۸j[i4] = iJ;
            i4 = i5;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        g gVar = this.f۷۰۱۵q;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this, 1);
        this.f۷۰۱۵q = gVar2;
        return gVar2;
    }

    public final void l(int i3) {
        Object[] objArr = this.f۷۰۰۶h;
        j.f(objArr, "<this>");
        objArr[i3] = null;
        Object[] objArr2 = this.f۷۰۰۷i;
        if (objArr2 != null) {
            objArr2[i3] = null;
        }
        int length = this.f۷۰۰۸j[i3];
        int i4 = this.f۷۰۱۰l * 2;
        int length2 = this.f۷۰۰۹k.length / 2;
        if (i4 > length2) {
            i4 = length2;
        }
        int i5 = i4;
        int i6 = 0;
        int i7 = length;
        do {
            length = length == 0 ? this.f۷۰۰۹k.length - 1 : length - 1;
            i6++;
            if (i6 > this.f۷۰۱۰l) {
                this.f۷۰۰۹k[i7] = 0;
            } else {
                int[] iArr = this.f۷۰۰۹k;
                int i8 = iArr[length];
                if (i8 == 0) {
                    iArr[i7] = 0;
                } else {
                    if (i8 < 0) {
                        iArr[i7] = -1;
                    } else {
                        int i9 = i8 - 1;
                        int iJ = j(this.f۷۰۰۶h[i9]) - length;
                        int[] iArr2 = this.f۷۰۰۹k;
                        if ((iJ & (iArr2.length - 1)) >= i6) {
                            iArr2[i7] = i8;
                            this.f۷۰۰۸j[i9] = i7;
                        }
                        i5--;
                    }
                    i7 = length;
                    i6 = 0;
                    i5--;
                }
            }
            this.f۷۰۰۸j[i3] = -1;
            this.f۷۰۱۴p--;
            this.f۷۰۱۳o++;
        } while (i5 >= 0);
        this.f۷۰۰۹k[i7] = -1;
        this.f۷۰۰۸j[i3] = -1;
        this.f۷۰۱۴p--;
        this.f۷۰۱۳o++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.f۷۰۰۷i;
        if (objArr == null) {
            int length = this.f۷۰۰۶h.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            objArr = new Object[length];
            this.f۷۰۰۷i = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i3 = (-iA) - 1;
        Object obj3 = objArr[i3];
        objArr[i3] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        j.f(map, "from");
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        g(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.f۷۰۰۷i;
            if (objArr == null) {
                int length = this.f۷۰۰۶h.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.".toString());
                }
                objArr = new Object[length];
                this.f۷۰۰۷i = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i3 = (-iA) - 1;
                if (!j.a(entry.getValue(), objArr[i3])) {
                    objArr[i3] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.f۷۰۰۷i;
        j.c(objArr);
        Object obj2 = objArr[iH];
        l(iH);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f۷۰۱۴p;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f۷۰۱۴p * 3) + 2);
        sb.append("{");
        c cVar = new c(this, 0);
        int i3 = 0;
        while (cVar.hasNext()) {
            if (i3 > 0) {
                sb.append(", ");
            }
            int i4 = cVar.f۷۰۰۱h;
            f fVar = (f) cVar.f۷۰۰۴k;
            if (i4 >= fVar.f۷۰۱۱m) {
                throw new NoSuchElementException();
            }
            cVar.f۷۰۰۱h = i4 + 1;
            cVar.f۷۰۰۲i = i4;
            Object obj = fVar.f۷۰۰۶h[i4];
            if (obj == fVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = fVar.f۷۰۰۷i;
            j.c(objArr);
            Object obj2 = objArr[cVar.f۷۰۰۲i];
            if (obj2 == fVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            cVar.e();
            i3++;
        }
        sb.append("}");
        String string = sb.toString();
        j.e(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        i iVar = this.f۷۰۱۶r;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this);
        this.f۷۰۱۶r = iVar2;
        return iVar2;
    }

    public f(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.".toString());
        }
        Object[] objArr = new Object[i3];
        int[] iArr = new int[i3];
        int iHighestOneBit = Integer.highestOneBit((i3 < 1 ? 1 : i3) * 3);
        this.f۷۰۰۶h = objArr;
        this.f۷۰۰۷i = null;
        this.f۷۰۰۸j = iArr;
        this.f۷۰۰۹k = new int[iHighestOneBit];
        this.f۷۰۱۰l = 2;
        this.f۷۰۱۱m = 0;
        this.f۷۰۱۲n = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
