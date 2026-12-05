package p۰۳۱j;

import X.k;
import java.util.Arrays;
import p۰۴۵m2.j;
import p۰۶۰r2.d;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f۸۶۴۰a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۸۶۴۱b;

    public final void a(Object obj) {
        int i3 = this.f۸۶۴۱b + 1;
        Object[] objArr = this.f۸۶۴۰a;
        if (objArr.length < i3) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i3, (objArr.length * 3) / 2));
            j.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f۸۶۴۰a = objArrCopyOf;
        }
        Object[] objArr2 = this.f۸۶۴۰a;
        int i4 = this.f۸۶۴۱b;
        objArr2[i4] = obj;
        this.f۸۶۴۱b = i4 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            w wVar = (w) obj;
            int i3 = wVar.f۸۶۴۱b;
            int i4 = this.f۸۶۴۱b;
            if (i3 == i4) {
                Object[] objArr = this.f۸۶۴۰a;
                Object[] objArr2 = wVar.f۸۶۴۰a;
                d dVarP = k.P(0, i4);
                int i5 = dVarP.f۱۰۳۰۱h;
                int i6 = dVarP.f۱۰۳۰۲i;
                if (i5 > i6) {
                    return true;
                }
                while (j.a(objArr[i5], objArr2[i5])) {
                    if (i5 == i6) {
                        return true;
                    }
                    i5++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = this.f۸۶۴۰a;
        int i3 = this.f۸۶۴۱b;
        int iHashCode = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            Object obj = objArr[i4];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f۸۶۴۰a;
        int i3 = this.f۸۶۴۱b;
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                str = "]";
                break;
            }
            Object obj = objArr[i4];
            if (i4 == -1) {
                str = "...";
                break;
            }
            if (i4 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
            i4++;
        }
        sb.append((CharSequence) str);
        String string = sb.toString();
        j.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
