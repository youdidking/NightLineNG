package p۰۳۱j;

import A.k;
import Z1.m;
import java.util.Arrays;
import p۰۴۵m2.j;
import p۰۶۰r2.d;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f۸۶۰۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۸۶۰۵b;

    public /* synthetic */ p() {
        this(16);
    }

    public final void a(int i3) {
        b(this.f۸۶۰۵b + 1);
        int[] iArr = this.f۸۶۰۴a;
        int i4 = this.f۸۶۰۵b;
        iArr[i4] = i3;
        this.f۸۶۰۵b = i4 + 1;
    }

    public final void b(int i3) {
        int[] iArr = this.f۸۶۰۴a;
        if (iArr.length < i3) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i3, (iArr.length * 3) / 2));
            j.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f۸۶۰۴a = iArrCopyOf;
        }
    }

    public final int c(int i3) {
        if (i3 >= 0 && i3 < this.f۸۶۰۵b) {
            return this.f۸۶۰۴a[i3];
        }
        StringBuilder sbL = k.l(i3, "Index ", " must be in 0..");
        sbL.append(this.f۸۶۰۵b - 1);
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public final int d(int i3) {
        int i4;
        if (i3 < 0 || i3 >= (i4 = this.f۸۶۰۵b)) {
            StringBuilder sbL = k.l(i3, "Index ", " must be in 0..");
            sbL.append(this.f۸۶۰۵b - 1);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        int[] iArr = this.f۸۶۰۴a;
        int i5 = iArr[i3];
        if (i3 != i4 - 1) {
            m.Z(iArr, iArr, i3, i3 + 1, i4);
        }
        this.f۸۶۰۵b--;
        return i5;
    }

    public final void e(int i3, int i4) {
        if (i3 < 0 || i3 >= this.f۸۶۰۵b) {
            StringBuilder sbL = k.l(i3, "set index ", " must be between 0 .. ");
            sbL.append(this.f۸۶۰۵b - 1);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        int[] iArr = this.f۸۶۰۴a;
        int i5 = iArr[i3];
        iArr[i3] = i4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            int i3 = pVar.f۸۶۰۵b;
            int i4 = this.f۸۶۰۵b;
            if (i3 == i4) {
                int[] iArr = this.f۸۶۰۴a;
                int[] iArr2 = pVar.f۸۶۰۴a;
                d dVarP = X.k.P(0, i4);
                int i5 = dVarP.f۱۰۳۰۱h;
                int i6 = dVarP.f۱۰۳۰۲i;
                if (i5 > i6) {
                    return true;
                }
                while (iArr[i5] == iArr2[i5]) {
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
        int[] iArr = this.f۸۶۰۴a;
        int i3 = this.f۸۶۰۵b;
        int iHashCode = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            iHashCode += Integer.hashCode(iArr[i4]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f۸۶۰۴a;
        int i3 = this.f۸۶۰۵b;
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                str = "]";
                break;
            }
            int i5 = iArr[i4];
            if (i4 == -1) {
                str = "...";
                break;
            }
            if (i4 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i5);
            i4++;
        }
        sb.append((CharSequence) str);
        String string = sb.toString();
        j.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public p(int i3) {
        this.f۸۶۰۴a = i3 == 0 ? AbstractC۰۵۹۵j.f۸۵۸۴a : new int[i3];
    }
}
