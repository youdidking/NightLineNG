package p2;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f۹۹۹۵h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f۹۹۹۶i;

    static {
        Integer num = p۰۳۰i2.a.f۸۵۴۳a;
        f۹۹۹۶i = (num == null || num.intValue() >= 34) ? new p۰۵۷q2.a() : new b();
    }

    public abstract int a(int i3);

    public abstract int b();

    public int c(int i3, int i4) {
        int iB;
        int i5;
        int iA;
        if (i4 <= i3) {
            throw new IllegalArgumentException(("Random range is empty: [" + Integer.valueOf(i3) + ", " + Integer.valueOf(i4) + ").").toString());
        }
        int i6 = i4 - i3;
        if (i6 > 0 || i6 == Integer.MIN_VALUE) {
            if (((-i6) & i6) == i6) {
                iA = a(31 - Integer.numberOfLeadingZeros(i6));
            } else {
                do {
                    iB = b() >>> 1;
                    i5 = iB % i6;
                } while ((i6 - 1) + (iB - i5) < 0);
                iA = i5;
            }
            return i3 + iA;
        }
        while (true) {
            int iB2 = b();
            if (i3 <= iB2 && iB2 < i4) {
                return iB2;
            }
        }
    }
}
