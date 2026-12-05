package R;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f۶۳۰۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۶۳۰۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f۶۳۰۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f۶۳۰۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f۶۳۰۴e;

    public int a(int i3) {
        int i4 = this.f۶۳۰۰a + 1;
        int[] iArr = (int[]) this.f۶۳۰۲c;
        int length = iArr.length;
        if (i4 > length) {
            int i5 = length * 2;
            int[] iArr2 = new int[i5];
            int[] iArr3 = new int[i5];
            Z1.m.b0(iArr, iArr2, 0, 0, 14);
            Z1.m.b0((int[]) this.f۶۳۰۳d, iArr3, 0, 0, 14);
            this.f۶۳۰۲c = iArr2;
            this.f۶۳۰۳d = iArr3;
        }
        int i6 = this.f۶۳۰۰a;
        this.f۶۳۰۰a = i6 + 1;
        int length2 = ((int[]) this.f۶۳۰۴e).length;
        if (this.f۶۳۰۱b >= length2) {
            int i7 = length2 * 2;
            int[] iArr4 = new int[i7];
            int i8 = 0;
            while (i8 < i7) {
                int i9 = i8 + 1;
                iArr4[i8] = i9;
                i8 = i9;
            }
            Z1.m.b0((int[]) this.f۶۳۰۴e, iArr4, 0, 0, 14);
            this.f۶۳۰۴e = iArr4;
        }
        int i10 = this.f۶۳۰۱b;
        int[] iArr5 = (int[]) this.f۶۳۰۴e;
        this.f۶۳۰۱b = iArr5[i10];
        int[] iArr6 = (int[]) this.f۶۳۰۲c;
        iArr6[i6] = i3;
        ((int[]) this.f۶۳۰۳d)[i6] = i10;
        iArr5[i10] = i6;
        int i11 = iArr6[i6];
        while (i6 > 0) {
            int i12 = ((i6 + 1) >> 1) - 1;
            if (iArr6[i12] <= i11) {
                break;
            }
            b(i12, i6);
            i6 = i12;
        }
        return i10;
    }

    public void b(int i3, int i4) {
        int[] iArr = (int[]) this.f۶۳۰۲c;
        int[] iArr2 = (int[]) this.f۶۳۰۳d;
        int[] iArr3 = (int[]) this.f۶۳۰۴e;
        int i5 = iArr[i3];
        iArr[i3] = iArr[i4];
        iArr[i4] = i5;
        int i6 = iArr2[i3];
        iArr2[i3] = iArr2[i4];
        iArr2[i4] = i6;
        iArr3[iArr2[i3]] = i3;
        iArr3[iArr2[i4]] = i4;
    }
}
