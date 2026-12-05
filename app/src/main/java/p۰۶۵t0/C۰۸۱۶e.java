package p۰۶۵t0;

/* JADX INFO: renamed from: t0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۱۶e extends AbstractC۰۸۱۰b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C۰۸۱۶e f۱۱۲۲۲c;

    @Override // p۰۶۵t0.AbstractC۰۸۱۰b
    public final int[] a(int i3) {
        int length = c().length();
        if (length <= 0 || i3 >= length) {
            return null;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        while (i3 < length && c().charAt(i3) == '\n' && !f(i3)) {
            i3++;
        }
        if (i3 >= length) {
            return null;
        }
        int i4 = i3 + 1;
        while (i4 < length && !e(i4)) {
            i4++;
        }
        return b(i3, i4);
    }

    @Override // p۰۶۵t0.AbstractC۰۸۱۰b
    public final int[] d(int i3) {
        int length = c().length();
        if (length <= 0 || i3 <= 0) {
            return null;
        }
        if (i3 > length) {
            i3 = length;
        }
        while (i3 > 0 && c().charAt(i3 - 1) == '\n' && !e(i3)) {
            i3--;
        }
        if (i3 <= 0) {
            return null;
        }
        int i4 = i3 - 1;
        while (i4 > 0 && !f(i4)) {
            i4--;
        }
        return b(i4, i3);
    }

    public final boolean e(int i3) {
        return i3 > 0 && c().charAt(i3 + (-1)) != '\n' && (i3 == c().length() || c().charAt(i3) == '\n');
    }

    public final boolean f(int i3) {
        return c().charAt(i3) != '\n' && (i3 == 0 || c().charAt(i3 - 1) == '\n');
    }
}
