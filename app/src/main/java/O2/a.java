package O2;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f۶۱۰۵d = {'+'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f۶۱۰۶e = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۶۱۰۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f۶۱۰۸c;

    public a() {
        if ("-_.!~*'()@:$&,;=[]/".matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        }
        this.f۶۱۰۷b = false;
        char[] charArray = "-_.!~*'()@:$&,;=[]/".toCharArray();
        int iMax = 122;
        for (char c3 : charArray) {
            iMax = Math.max((int) c3, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (int i3 = 48; i3 <= 57; i3++) {
            zArr[i3] = true;
        }
        for (int i4 = 65; i4 <= 90; i4++) {
            zArr[i4] = true;
        }
        for (int i5 = 97; i5 <= 122; i5++) {
            zArr[i5] = true;
        }
        for (char c4 : charArray) {
            zArr[c4] = true;
        }
        this.f۶۱۰۸c = zArr;
    }
}
