package p۰۳۱j;

import A.k;
import Z1.m;
import java.util.Arrays;
import p۰۳۵k.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ boolean f۸۵۸۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ long[] f۸۵۸۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object[] f۸۵۸۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ int f۸۵۸۹k;

    public l(int i3) {
        if (i3 == 0) {
            this.f۸۵۸۷i = a.f۸۶۹۷b;
            this.f۸۵۸۸j = a.f۸۶۹۸c;
            return;
        }
        int i4 = i3 * 8;
        for (int i5 = 4; i5 < 32; i5++) {
            int i6 = (1 << i5) - 12;
            if (i4 <= i6) {
                i4 = i6;
                break;
            }
        }
        int i7 = i4 / 8;
        this.f۸۵۸۷i = new long[i7];
        this.f۸۵۸۸j = new Object[i7];
    }

    public final long a(int i3) {
        int i4;
        if (i3 < 0 || i3 >= (i4 = this.f۸۵۸۹k)) {
            throw new IllegalArgumentException(k.d(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f۸۵۸۶h) {
            long[] jArr = this.f۸۵۸۷i;
            Object[] objArr = this.f۸۵۸۸j;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                Object obj = objArr[i6];
                if (obj != m.f۸۵۹۰a) {
                    if (i6 != i5) {
                        jArr[i5] = jArr[i6];
                        objArr[i5] = obj;
                        objArr[i6] = null;
                    }
                    i5++;
                }
            }
            this.f۸۵۸۶h = false;
            this.f۸۵۸۹k = i5;
        }
        return this.f۸۵۸۷i[i3];
    }

    public final void b(long j3, Object obj) {
        int iB = a.b(this.f۸۵۸۷i, this.f۸۵۸۹k, j3);
        if (iB >= 0) {
            this.f۸۵۸۸j[iB] = obj;
            return;
        }
        int i3 = ~iB;
        int i4 = this.f۸۵۸۹k;
        Object obj2 = m.f۸۵۹۰a;
        if (i3 < i4) {
            Object[] objArr = this.f۸۵۸۸j;
            if (objArr[i3] == obj2) {
                this.f۸۵۸۷i[i3] = j3;
                objArr[i3] = obj;
                return;
            }
        }
        if (this.f۸۵۸۶h) {
            long[] jArr = this.f۸۵۸۷i;
            if (i4 >= jArr.length) {
                Object[] objArr2 = this.f۸۵۸۸j;
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    Object obj3 = objArr2[i6];
                    if (obj3 != obj2) {
                        if (i6 != i5) {
                            jArr[i5] = jArr[i6];
                            objArr2[i5] = obj3;
                            objArr2[i6] = null;
                        }
                        i5++;
                    }
                }
                this.f۸۵۸۶h = false;
                this.f۸۵۸۹k = i5;
                i3 = ~a.b(this.f۸۵۸۷i, i5, j3);
            }
        }
        int i7 = this.f۸۵۸۹k;
        if (i7 >= this.f۸۵۸۷i.length) {
            int i8 = (i7 + 1) * 8;
            for (int i9 = 4; i9 < 32; i9++) {
                int i10 = (1 << i9) - 12;
                if (i8 <= i10) {
                    i8 = i10;
                    break;
                }
            }
            int i11 = i8 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f۸۵۸۷i, i11);
            j.e(jArrCopyOf, "copyOf(this, newSize)");
            this.f۸۵۸۷i = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f۸۵۸۸j, i11);
            j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f۸۵۸۸j = objArrCopyOf;
        }
        int i12 = this.f۸۵۸۹k - i3;
        if (i12 != 0) {
            long[] jArr2 = this.f۸۵۸۷i;
            int i13 = i3 + 1;
            j.f(jArr2, "<this>");
            System.arraycopy(jArr2, i3, jArr2, i13, i12);
            Object[] objArr3 = this.f۸۵۸۸j;
            m.a0(objArr3, objArr3, i13, i3, this.f۸۵۸۹k);
        }
        this.f۸۵۸۷i[i3] = j3;
        this.f۸۵۸۸j[i3] = obj;
        this.f۸۵۸۹k++;
    }

    public final int c() {
        if (this.f۸۵۸۶h) {
            int i3 = this.f۸۵۸۹k;
            long[] jArr = this.f۸۵۸۷i;
            Object[] objArr = this.f۸۵۸۸j;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != m.f۸۵۹۰a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f۸۵۸۶h = false;
            this.f۸۵۸۹k = i4;
        }
        return this.f۸۵۸۹k;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        j.d(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        l lVar = (l) objClone;
        lVar.f۸۵۸۷i = (long[]) this.f۸۵۸۷i.clone();
        lVar.f۸۵۸۸j = (Object[]) this.f۸۵۸۸j.clone();
        return lVar;
    }

    public final Object d(int i3) {
        int i4;
        if (i3 < 0 || i3 >= (i4 = this.f۸۵۸۹k)) {
            throw new IllegalArgumentException(k.d(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f۸۵۸۶h) {
            long[] jArr = this.f۸۵۸۷i;
            Object[] objArr = this.f۸۵۸۸j;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                Object obj = objArr[i6];
                if (obj != m.f۸۵۹۰a) {
                    if (i6 != i5) {
                        jArr[i5] = jArr[i6];
                        objArr[i5] = obj;
                        objArr[i6] = null;
                    }
                    i5++;
                }
            }
            this.f۸۵۸۶h = false;
            this.f۸۵۸۹k = i5;
        }
        return this.f۸۵۸۸j[i3];
    }

    public final String toString() {
        if (c() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f۸۵۸۹k * 28);
        sb.append('{');
        int i3 = this.f۸۵۸۹k;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(a(i4));
            sb.append('=');
            Object objD = d(i4);
            if (objD != sb) {
                sb.append(objD);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
