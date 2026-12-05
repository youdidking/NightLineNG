package p۰۳۱j;

import Z1.m;
import java.util.Arrays;
import p۰۳۵k.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ boolean f۸۵۵۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ int[] f۸۵۵۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object[] f۸۵۶۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ int f۸۵۶۱k;

    public I(int i3) {
        int i4;
        int i5 = 4;
        while (true) {
            i4 = 40;
            if (i5 >= 32) {
                break;
            }
            int i6 = (1 << i5) - 12;
            if (40 <= i6) {
                i4 = i6;
                break;
            }
            i5++;
        }
        int i7 = i4 / 4;
        this.f۸۵۵۹i = new int[i7];
        this.f۸۵۶۰j = new Object[i7];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final I clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        j.d(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        I i3 = (I) objClone;
        i3.f۸۵۵۹i = (int[]) this.f۸۵۵۹i.clone();
        i3.f۸۵۶۰j = (Object[]) this.f۸۵۶۰j.clone();
        return i3;
    }

    public final boolean b(int i3) {
        if (this.f۸۵۵۸h) {
            m.a(this);
        }
        return a.a(this.f۸۵۵۹i, this.f۸۵۶۱k, i3) >= 0;
    }

    public final Object c(int i3) {
        Object obj;
        int iA = a.a(this.f۸۵۵۹i, this.f۸۵۶۱k, i3);
        if (iA < 0 || (obj = this.f۸۵۶۰j[iA]) == m.f۸۵۹۲c) {
            return null;
        }
        return obj;
    }

    public final int d(int i3) {
        if (this.f۸۵۵۸h) {
            m.a(this);
        }
        return this.f۸۵۵۹i[i3];
    }

    public final void e(int i3, Object obj) {
        int iA = a.a(this.f۸۵۵۹i, this.f۸۵۶۱k, i3);
        if (iA >= 0) {
            this.f۸۵۶۰j[iA] = obj;
            return;
        }
        int i4 = ~iA;
        int i5 = this.f۸۵۶۱k;
        if (i4 < i5) {
            Object[] objArr = this.f۸۵۶۰j;
            if (objArr[i4] == m.f۸۵۹۲c) {
                this.f۸۵۵۹i[i4] = i3;
                objArr[i4] = obj;
                return;
            }
        }
        if (this.f۸۵۵۸h && i5 >= this.f۸۵۵۹i.length) {
            m.a(this);
            i4 = ~a.a(this.f۸۵۵۹i, this.f۸۵۶۱k, i3);
        }
        int i6 = this.f۸۵۶۱k;
        if (i6 >= this.f۸۵۵۹i.length) {
            int i7 = (i6 + 1) * 4;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f۸۵۵۹i, i10);
            j.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f۸۵۵۹i = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f۸۵۶۰j, i10);
            j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f۸۵۶۰j = objArrCopyOf;
        }
        int i11 = this.f۸۵۶۱k;
        if (i11 - i4 != 0) {
            int[] iArr = this.f۸۵۵۹i;
            int i12 = i4 + 1;
            m.Z(iArr, iArr, i12, i4, i11);
            Object[] objArr2 = this.f۸۵۶۰j;
            m.a0(objArr2, objArr2, i12, i4, this.f۸۵۶۱k);
        }
        this.f۸۵۵۹i[i4] = i3;
        this.f۸۵۶۰j[i4] = obj;
        this.f۸۵۶۱k++;
    }

    public final int f() {
        if (this.f۸۵۵۸h) {
            m.a(this);
        }
        return this.f۸۵۶۱k;
    }

    public final Object g(int i3) {
        if (this.f۸۵۵۸h) {
            m.a(this);
        }
        return this.f۸۵۶۰j[i3];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f۸۵۶۱k * 28);
        sb.append('{');
        int i3 = this.f۸۵۶۱k;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(d(i4));
            sb.append('=');
            Object objG = g(i4);
            if (objG != this) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.e(string, "buffer.toString()");
        return string;
    }
}
