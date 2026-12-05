package L2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۴۴۳۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۴۴۳۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۴۴۳۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f۴۴۳۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f۴۴۳۹l;

    public a(String str, int i3, int i4, int[] iArr, int i5) {
        this.f۴۴۳۵h = str;
        this.f۴۴۳۶i = i3;
        this.f۴۴۳۷j = i4;
        this.f۴۴۳۸k = iArr;
        this.f۴۴۳۹l = i5;
    }

    public final String toString() {
        String str;
        int[] iArr;
        String str2;
        float f3 = (75 / 2.0f) - 1.0f;
        int i3 = this.f۴۴۳۹l;
        int i4 = i3;
        while (true) {
            str = " ... ";
            iArr = this.f۴۴۳۸k;
            if (i4 > 0) {
                if (!X2.a.f۶۶۸۱e.a(iArr[i4 - 1])) {
                    int i5 = i4 - 1;
                    if (i3 - i5 > f3) {
                        i4 += 4;
                        str2 = " ... ";
                        break;
                    }
                    i4 = i5;
                }
            }
            str2 = "";
            break;
        }
        int i6 = i3;
        while (true) {
            if (i6 < iArr.length) {
                if (!X2.a.f۶۶۸۱e.a(iArr[i6])) {
                    int i7 = i6 + 1;
                    if (i7 - i3 > f3) {
                        i6 -= 4;
                        break;
                    }
                    i6 = i7;
                }
            }
            str = "";
            break;
        }
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < 4; i8++) {
            sb.append(" ");
        }
        sb.append(str2);
        for (int i9 = i4; i9 < i6; i9++) {
            sb.appendCodePoint(iArr[i9]);
        }
        sb.append(str);
        sb.append("\n");
        for (int i10 = 0; i10 < str2.length() + ((4 + i3) - i4); i10++) {
            sb.append(" ");
        }
        sb.append("^");
        return " in " + this.f۴۴۳۵h + ", line " + (this.f۴۴۳۶i + 1) + ", column " + (this.f۴۴۳۷j + 1) + ":\n" + sb.toString();
    }
}
