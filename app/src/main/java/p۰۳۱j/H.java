package p۰۳۱j;

import A.k;
import Z1.m;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p۰۳۵k.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public class H {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f۸۵۵۵h = a.f۸۶۹۶a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f۸۵۵۶i = a.f۸۶۹۸c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۸۵۵۷j;

    public final int a(Object obj) {
        int i3 = this.f۸۵۵۷j * 2;
        Object[] objArr = this.f۸۵۵۶i;
        if (obj == null) {
            for (int i4 = 1; i4 < i3; i4 += 2) {
                if (objArr[i4] == null) {
                    return i4 >> 1;
                }
            }
            return -1;
        }
        for (int i5 = 1; i5 < i3; i5 += 2) {
            if (obj.equals(objArr[i5])) {
                return i5 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i3, Object obj) {
        int i4 = this.f۸۵۵۷j;
        if (i4 == 0) {
            return -1;
        }
        int iA = a.a(this.f۸۵۵۵h, i4, i3);
        if (iA < 0 || j.a(obj, this.f۸۵۵۶i[iA << 1])) {
            return iA;
        }
        int i5 = iA + 1;
        while (i5 < i4 && this.f۸۵۵۵h[i5] == i3) {
            if (j.a(obj, this.f۸۵۵۶i[i5 << 1])) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iA - 1; i6 >= 0 && this.f۸۵۵۵h[i6] == i3; i6--) {
            if (j.a(obj, this.f۸۵۵۶i[i6 << 1])) {
                return i6;
            }
        }
        return ~i5;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.f۸۵۵۷j > 0) {
            this.f۸۵۵۵h = a.f۸۶۹۶a;
            this.f۸۵۵۶i = a.f۸۶۹۸c;
            this.f۸۵۵۷j = 0;
        }
        if (this.f۸۵۵۷j > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i3 = this.f۸۵۵۷j;
        if (i3 == 0) {
            return -1;
        }
        int iA = a.a(this.f۸۵۵۵h, i3, 0);
        if (iA < 0 || this.f۸۵۵۶i[iA << 1] == null) {
            return iA;
        }
        int i4 = iA + 1;
        while (i4 < i3 && this.f۸۵۵۵h[i4] == 0) {
            if (this.f۸۵۵۶i[i4 << 1] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iA - 1; i5 >= 0 && this.f۸۵۵۵h[i5] == 0; i5--) {
            if (this.f۸۵۵۶i[i5 << 1] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    public final Object e(int i3) {
        if (i3 < 0 || i3 >= this.f۸۵۵۷j) {
            throw new IllegalArgumentException(k.d(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f۸۵۵۶i[i3 << 1];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof H) {
                int i3 = this.f۸۵۵۷j;
                if (i3 != ((H) obj).f۸۵۵۷j) {
                    return false;
                }
                H h3 = (H) obj;
                for (int i4 = 0; i4 < i3; i4++) {
                    Object objE = e(i4);
                    Object objH = h(i4);
                    Object obj2 = h3.get(objE);
                    if (objH == null) {
                        if (obj2 != null || !h3.containsKey(objE)) {
                            return false;
                        }
                    } else if (!objH.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f۸۵۵۷j != ((Map) obj).size()) {
                return false;
            }
            int i5 = this.f۸۵۵۷j;
            for (int i6 = 0; i6 < i5; i6++) {
                Object objE2 = e(i6);
                Object objH2 = h(i6);
                Object obj3 = ((Map) obj).get(objE2);
                if (objH2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objE2)) {
                        return false;
                    }
                } else if (!objH2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i3) {
        int i4;
        if (i3 < 0 || i3 >= (i4 = this.f۸۵۵۷j)) {
            throw new IllegalArgumentException(k.d(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        Object[] objArr = this.f۸۵۵۶i;
        int i5 = i3 << 1;
        Object obj = objArr[i5 + 1];
        if (i4 <= 1) {
            clear();
        } else {
            int i6 = i4 - 1;
            int[] iArr = this.f۸۵۵۵h;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i3 < i6) {
                    int i7 = i3 + 1;
                    m.Z(iArr, iArr, i3, i7, i4);
                    Object[] objArr2 = this.f۸۵۵۶i;
                    m.a0(objArr2, objArr2, i5, i7 << 1, i4 << 1);
                }
                Object[] objArr3 = this.f۸۵۵۶i;
                int i8 = i6 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                int i9 = i4 > 8 ? i4 + (i4 >> 1) : 8;
                int[] iArrCopyOf = Arrays.copyOf(iArr, i9);
                j.e(iArrCopyOf, "copyOf(this, newSize)");
                this.f۸۵۵۵h = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.f۸۵۵۶i, i9 << 1);
                j.e(objArrCopyOf, "copyOf(this, newSize)");
                this.f۸۵۵۶i = objArrCopyOf;
                if (i4 != this.f۸۵۵۷j) {
                    throw new ConcurrentModificationException();
                }
                if (i3 > 0) {
                    m.Z(iArr, this.f۸۵۵۵h, 0, 0, i3);
                    m.a0(objArr, this.f۸۵۵۶i, 0, 0, i5);
                }
                if (i3 < i6) {
                    int i10 = i3 + 1;
                    m.Z(iArr, this.f۸۵۵۵h, i3, i10, i4);
                    m.a0(objArr, this.f۸۵۵۶i, i5, i10 << 1, i4 << 1);
                }
            }
            if (i4 != this.f۸۵۵۷j) {
                throw new ConcurrentModificationException();
            }
            this.f۸۵۵۷j = i6;
        }
        return obj;
    }

    public final Object g(int i3, Object obj) {
        if (i3 < 0 || i3 >= this.f۸۵۵۷j) {
            throw new IllegalArgumentException(k.d(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        int i4 = (i3 << 1) + 1;
        Object[] objArr = this.f۸۵۵۶i;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    public Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.f۸۵۵۶i[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.f۸۵۵۶i[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i3) {
        if (i3 < 0 || i3 >= this.f۸۵۵۷j) {
            throw new IllegalArgumentException(k.d(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f۸۵۵۶i[(i3 << 1) + 1];
    }

    public final int hashCode() {
        int[] iArr = this.f۸۵۵۵h;
        Object[] objArr = this.f۸۵۵۶i;
        int i3 = this.f۸۵۵۷j;
        int i4 = 1;
        int i5 = 0;
        int iHashCode = 0;
        while (i5 < i3) {
            Object obj = objArr[i4];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i5];
            i5++;
            i4 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.f۸۵۵۷j <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i3 = this.f۸۵۵۷j;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iB = obj != null ? b(iHashCode, obj) : d();
        if (iB >= 0) {
            int i4 = (iB << 1) + 1;
            Object[] objArr = this.f۸۵۵۶i;
            Object obj3 = objArr[i4];
            objArr[i4] = obj2;
            return obj3;
        }
        int i5 = ~iB;
        int[] iArr = this.f۸۵۵۵h;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i6);
            j.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f۸۵۵۵h = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f۸۵۵۶i, i6 << 1);
            j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f۸۵۵۶i = objArrCopyOf;
            if (i3 != this.f۸۵۵۷j) {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr2 = this.f۸۵۵۵h;
            int i7 = i5 + 1;
            m.Z(iArr2, iArr2, i7, i5, i3);
            Object[] objArr2 = this.f۸۵۵۶i;
            m.a0(objArr2, objArr2, i7 << 1, i5 << 1, this.f۸۵۵۷j << 1);
        }
        int i8 = this.f۸۵۵۷j;
        if (i3 == i8) {
            int[] iArr3 = this.f۸۵۵۵h;
            if (i5 < iArr3.length) {
                iArr3[i5] = iHashCode;
                Object[] objArr3 = this.f۸۵۵۶i;
                int i9 = i5 << 1;
                objArr3[i9] = obj;
                objArr3[i9 + 1] = obj2;
                this.f۸۵۵۷j = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return f(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return g(iC, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f۸۵۵۷j;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f۸۵۵۷j * 28);
        sb.append('{');
        int i3 = this.f۸۵۵۷j;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object objE = e(i4);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objH = h(i4);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !j.a(obj2, h(iC))) {
            return false;
        }
        f(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !j.a(obj2, h(iC))) {
            return false;
        }
        g(iC, obj3);
        return true;
    }
}
