package p۰۶۵t0;

import p۰۴۵m2.j;

/* JADX INFO: renamed from: t0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۸۱۰b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f۱۱۲۰۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f۱۱۲۰۶b = new int[2];

    public abstract int[] a(int i3);

    public final int[] b(int i3, int i4) {
        if (i3 < 0 || i4 < 0 || i3 == i4) {
            return null;
        }
        int[] iArr = this.f۱۱۲۰۶b;
        iArr[0] = i3;
        iArr[1] = i4;
        return iArr;
    }

    public final String c() {
        String str = this.f۱۱۲۰۵a;
        if (str != null) {
            return str;
        }
        j.j("text");
        throw null;
    }

    public abstract int[] d(int i3);
}
