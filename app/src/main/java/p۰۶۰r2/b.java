package p۰۶۰r2;

import java.util.Iterator;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۰۳۰۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۱۰۳۰۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۱۰۳۰۳j;

    public b(int i3, int i4, int i5) {
        if (i5 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i5 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f۱۰۳۰۱h = i3;
        if (i5 > 0) {
            if (i3 < i4) {
                int i6 = i4 % i5;
                int i7 = i3 % i5;
                int i8 = ((i6 < 0 ? i6 + i5 : i6) - (i7 < 0 ? i7 + i5 : i7)) % i5;
                i4 -= i8 < 0 ? i8 + i5 : i8;
            }
        } else {
            if (i5 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i3 > i4) {
                int i9 = -i5;
                int i10 = i3 % i9;
                int i11 = i4 % i9;
                int i12 = ((i10 < 0 ? i10 + i9 : i10) - (i11 < 0 ? i11 + i9 : i11)) % i9;
                i4 += i12 < 0 ? i12 + i9 : i12;
            }
        }
        this.f۱۰۳۰۲i = i4;
        this.f۱۰۳۰۳j = i5;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            if (!isEmpty() || !((b) obj).isEmpty()) {
                b bVar = (b) obj;
                if (this.f۱۰۳۰۱h != bVar.f۱۰۳۰۱h || this.f۱۰۳۰۲i != bVar.f۱۰۳۰۲i || this.f۱۰۳۰۳j != bVar.f۱۰۳۰۳j) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f۱۰۳۰۱h * 31) + this.f۱۰۳۰۲i) * 31) + this.f۱۰۳۰۳j;
    }

    public boolean isEmpty() {
        int i3 = this.f۱۰۳۰۳j;
        int i4 = this.f۱۰۳۰۲i;
        int i5 = this.f۱۰۳۰۱h;
        if (i3 > 0) {
            if (i5 <= i4) {
                return false;
            }
        } else if (i5 >= i4) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.f۱۰۳۰۱h, this.f۱۰۳۰۲i, this.f۱۰۳۰۳j);
    }

    public String toString() {
        StringBuilder sb;
        int i3 = this.f۱۰۳۰۲i;
        int i4 = this.f۱۰۳۰۱h;
        int i5 = this.f۱۰۳۰۳j;
        if (i5 > 0) {
            sb = new StringBuilder();
            sb.append(i4);
            sb.append("..");
            sb.append(i3);
            sb.append(" step ");
            sb.append(i5);
        } else {
            sb = new StringBuilder();
            sb.append(i4);
            sb.append(" downTo ");
            sb.append(i3);
            sb.append(" step ");
            sb.append(-i5);
        }
        return sb.toString();
    }
}
