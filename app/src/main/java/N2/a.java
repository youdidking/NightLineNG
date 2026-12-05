package N2;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f۴۷۰۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f۴۷۰۵b;

    static {
        System.getProperty("line.separator");
        f۴۷۰۴a = new char[64];
        char c3 = 'A';
        int i3 = 0;
        while (c3 <= 'Z') {
            f۴۷۰۴a[i3] = c3;
            c3 = (char) (c3 + 1);
            i3++;
        }
        char c4 = 'a';
        while (c4 <= 'z') {
            f۴۷۰۴a[i3] = c4;
            c4 = (char) (c4 + 1);
            i3++;
        }
        char c5 = '0';
        while (c5 <= '9') {
            f۴۷۰۴a[i3] = c5;
            c5 = (char) (c5 + 1);
            i3++;
        }
        char[] cArr = f۴۷۰۴a;
        cArr[i3] = '+';
        cArr[i3 + 1] = '/';
        f۴۷۰۵b = new byte[128];
        int i4 = 0;
        while (true) {
            byte[] bArr = f۴۷۰۵b;
            if (i4 >= bArr.length) {
                break;
            }
            bArr[i4] = -1;
            i4++;
        }
        for (int i5 = 0; i5 < 64; i5++) {
            f۴۷۰۵b[f۴۷۰۴a[i5]] = (byte) i5;
        }
    }
}
