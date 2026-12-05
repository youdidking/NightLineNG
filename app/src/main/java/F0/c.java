package F0;

import G0.C۰۱۶۹i;
import G0.C۰۱۷۰j;
import Z1.m;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f۲۰۹۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f۲۰۹۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۲۰۹۴c;

    public final Object a(Object obj) {
        int iC = obj == null ? c() : b(obj.hashCode(), obj);
        if (iC >= 0) {
            return this.f۲۰۹۳b[(iC << 1) + 1];
        }
        return null;
    }

    public final int b(int i3, Object obj) {
        int i4 = this.f۲۰۹۴c;
        if (i4 == 0) {
            return -1;
        }
        int iA = a.a(this.f۲۰۹۲a, i4, i3);
        if (iA < 0 || j.a(obj, this.f۲۰۹۳b[iA << 1])) {
            return iA;
        }
        int i5 = iA + 1;
        while (i5 < i4 && this.f۲۰۹۲a[i5] == i3) {
            if (j.a(obj, this.f۲۰۹۳b[i5 << 1])) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iA - 1; i6 >= 0 && this.f۲۰۹۲a[i6] == i3; i6--) {
            if (j.a(obj, this.f۲۰۹۳b[i6 << 1])) {
                return i6;
            }
        }
        return ~i5;
    }

    public final int c() {
        int i3 = this.f۲۰۹۴c;
        if (i3 == 0) {
            return -1;
        }
        int iA = a.a(this.f۲۰۹۲a, i3, 0);
        if (iA < 0 || this.f۲۰۹۳b[iA << 1] == null) {
            return iA;
        }
        int i4 = iA + 1;
        while (i4 < i3 && this.f۲۰۹۲a[i4] == 0) {
            if (this.f۲۰۹۳b[i4 << 1] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iA - 1; i5 >= 0 && this.f۲۰۹۲a[i5] == 0; i5--) {
            if (this.f۲۰۹۳b[i5 << 1] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    public final Object d(C۰۱۷۰j r8, C۰۱۶۹i r9) {
        int iHashCode;
        int iB;
        int i3 = this.f۲۰۹۴c;
        if (r8 == null) {
            iB = c();
            iHashCode = 0;
        } else {
            iHashCode = r8.hashCode();
            iB = b(iHashCode, r8);
        }
        if (iB >= 0) {
            int i4 = (iB << 1) + 1;
            Object[] objArr = this.f۲۰۹۳b;
            Object obj = objArr[i4];
            objArr[i4] = r9;
            return obj;
        }
        int i5 = ~iB;
        int[] iArr = this.f۲۰۹۲a;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i6);
            j.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f۲۰۹۲a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f۲۰۹۳b, i6 << 1);
            j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f۲۰۹۳b = objArrCopyOf;
            if (i3 != this.f۲۰۹۴c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr2 = this.f۲۰۹۲a;
            int i7 = i5 + 1;
            m.Z(iArr2, iArr2, i7, i5, i3);
            Object[] objArr2 = this.f۲۰۹۳b;
            m.a0(objArr2, objArr2, i7 << 1, i5 << 1, this.f۲۰۹۴c << 1);
        }
        int i8 = this.f۲۰۹۴c;
        if (i3 == i8) {
            int[] iArr3 = this.f۲۰۹۲a;
            if (i5 < iArr3.length) {
                iArr3[i5] = iHashCode;
                Object[] objArr3 = this.f۲۰۹۳b;
                int i9 = i5 << 1;
                objArr3[i9] = r8;
                objArr3[i9 + 1] = r9;
                this.f۲۰۹۴c = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof c) {
                c cVar = (c) obj;
                int i3 = this.f۲۰۹۴c;
                if (i3 != cVar.f۲۰۹۴c) {
                    return false;
                }
                for (int i4 = 0; i4 < i3; i4++) {
                    Object[] objArr = this.f۲۰۹۳b;
                    int i5 = i4 << 1;
                    Object obj2 = objArr[i5];
                    Object obj3 = objArr[i5 + 1];
                    Object objA = cVar.a(obj2);
                    if (obj3 == null) {
                        if (objA == null) {
                            if ((obj2 == null ? cVar.c() : cVar.b(obj2.hashCode(), obj2)) >= 0) {
                            }
                        }
                        return false;
                    }
                    if (!obj3.equals(objA)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f۲۰۹۴c != ((Map) obj).size()) {
                return false;
            }
            int i6 = this.f۲۰۹۴c;
            for (int i7 = 0; i7 < i6; i7++) {
                Object[] objArr2 = this.f۲۰۹۳b;
                int i8 = i7 << 1;
                Object obj4 = objArr2[i8];
                Object obj5 = objArr2[i8 + 1];
                Object obj6 = ((Map) obj).get(obj4);
                if (obj5 == null) {
                    if (obj6 != null || !((Map) obj).containsKey(obj4)) {
                        return false;
                    }
                } else if (!obj5.equals(obj6)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f۲۰۹۲a;
        Object[] objArr = this.f۲۰۹۳b;
        int i3 = this.f۲۰۹۴c;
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

    public final String toString() {
        int i3 = this.f۲۰۹۴c;
        if (i3 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i3 * 28);
        sb.append('{');
        int i4 = this.f۲۰۹۴c;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            int i6 = i5 << 1;
            Object obj = this.f۲۰۹۳b[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f۲۰۹۳b[i6 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
