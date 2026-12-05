package I1;

/* JADX INFO: renamed from: I1.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۸۴k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۲۸۴k1 f۳۷۴۷a = new C۰۲۸۴k1();

    public static int a(int i3, C۰۲۸۱j1 r4) {
        int iIntValue = ((Number) r4.invoke()).intValue();
        for (int i4 = 0; iIntValue == i3 && i4 < 8; i4++) {
            iIntValue = ((Number) r4.invoke()).intValue();
        }
        return iIntValue;
    }

    public final C۰۲۷۵h1 b(int i3, int i4) {
        int iIntValue = i3;
        int iA = i4;
        C۰۲۷۸i1 r10 = new C۰۲۷۸i1(1, this, C۰۲۸۴k1.class, "isPortFree", "isPortFree(I)Z", 0, 0);
        C۰۲۸۱j1 r3 = new C۰۲۸۱j1(0, this, C۰۲۸۴k1.class, "allocateFreePort", "allocateFreePort()I", 0, 0);
        if (1 > iIntValue || iIntValue >= 65536 || !((Boolean) r10.i(Integer.valueOf(i3))).booleanValue()) {
            iIntValue = ((Number) r3.invoke()).intValue();
        }
        if (1 > iA || iA >= 65536 || iA == iIntValue || !((Boolean) r10.i(Integer.valueOf(i4))).booleanValue()) {
            iA = a(iIntValue, r3);
        }
        return new C۰۲۷۵h1(iIntValue, iA);
    }
}
