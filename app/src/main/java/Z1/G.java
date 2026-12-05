package Z1;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class G extends AbstractC۰۴۴۰f implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object[] f۶۸۴۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۶۸۴۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۸۴۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۶۸۴۸k;

    public G(int i3, Object[] objArr) {
        this.f۶۸۴۵h = objArr;
        if (i3 < 0) {
            throw new IllegalArgumentException(A.k.d(i3, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i3 <= objArr.length) {
            this.f۶۸۴۶i = objArr.length;
            this.f۶۸۴۸k = i3;
        } else {
            StringBuilder sbL = A.k.l(i3, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbL.append(objArr.length);
            throw new IllegalArgumentException(sbL.toString().toString());
        }
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        return this.f۶۸۴۸k;
    }

    public final void c(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(A.k.d(i3, "n shouldn't be negative but it is ").toString());
        }
        if (i3 > this.f۶۸۴۸k) {
            StringBuilder sbL = A.k.l(i3, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbL.append(this.f۶۸۴۸k);
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        if (i3 > 0) {
            int i4 = this.f۶۸۴۷j;
            int i5 = this.f۶۸۴۶i;
            int i6 = (i4 + i3) % i5;
            Object[] objArr = this.f۶۸۴۵h;
            if (i4 > i6) {
                m.f0(objArr, i4, i5);
                i4 = 0;
            }
            m.f0(objArr, i4, i6);
            this.f۶۸۴۷j = i6;
            this.f۶۸۴۸k -= i3;
        }
    }

    @Override // java.util.List
    public final Object get(int i3) {
        int iB = b();
        if (i3 < 0 || i3 >= iB) {
            throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i3, "index: ", ", size: ", iB));
        }
        return this.f۶۸۴۵h[(this.f۶۸۴۷j + i3) % this.f۶۸۴۶i];
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new F(this);
    }

    @Override // Z1.AbstractC۰۴۳۵a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @Override // Z1.AbstractC۰۴۳۵a, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        p۰۴۵m2.j.f(objArr, "array");
        int length = objArr.length;
        int i3 = this.f۶۸۴۸k;
        if (length < i3) {
            objArr = Arrays.copyOf(objArr, i3);
            p۰۴۵m2.j.e(objArr, "copyOf(...)");
        }
        int i4 = this.f۶۸۴۸k;
        int i5 = this.f۶۸۴۷j;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            objArr2 = this.f۶۸۴۵h;
            if (i7 >= i4 || i5 >= this.f۶۸۴۶i) {
                break;
            }
            objArr[i7] = objArr2[i5];
            i7++;
            i5++;
        }
        while (i7 < i4) {
            objArr[i7] = objArr2[i6];
            i7++;
            i6++;
        }
        X.d.N(i4, objArr);
        return objArr;
    }
}
