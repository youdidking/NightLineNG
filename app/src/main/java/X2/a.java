package X2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f۶۶۸۰d = new a("\n\u0085\u2028\u2029");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f۶۶۸۱e = new a("\u0000\r\n\u0085\u2028\u2029");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f۶۶۸۲f = new a(" \u0000\r\n\u0085\u2028\u2029");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f۶۶۸۳g = new a("\t \u0000\r\n\u0085\u2028\u2029");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f۶۶۸۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f۶۶۸۵i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۶۶۸۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f۶۶۸۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۶۶۸۸c;

    static {
        new a("\u0000 \t");
        f۶۶۸۴h = new a("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_-;/?:@&=+$,_.!~*'()[]%");
        f۶۶۸۵i = new a("abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-_");
    }

    public a(String str) {
        boolean[] zArr = new boolean[128];
        this.f۶۶۸۷b = zArr;
        this.f۶۶۸۸c = false;
        Arrays.fill(zArr, false);
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < str.length(); i3++) {
            int iCodePointAt = str.codePointAt(i3);
            if (iCodePointAt < 128) {
                this.f۶۶۸۷b[iCodePointAt] = true;
            } else {
                sb.appendCodePoint(iCodePointAt);
            }
        }
        if (sb.length() > 0) {
            this.f۶۶۸۸c = true;
            this.f۶۶۸۶a = sb.toString();
        }
    }

    public final boolean a(int i3) {
        if (i3 < 128) {
            return this.f۶۶۸۷b[i3];
        }
        return this.f۶۶۸۸c && this.f۶۶۸۶a.indexOf(i3) != -1;
    }

    public final boolean b(int i3, String str) {
        return a(i3) || str.indexOf(i3) != -1;
    }

    public final boolean c(int i3) {
        return !a(i3);
    }
}
