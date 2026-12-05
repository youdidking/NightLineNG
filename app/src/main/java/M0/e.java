package M0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f۴۴۸۱b = 66305;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۴۸۲a;

    public static String a(int i3) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i4 = i3 & 255;
        String str3 = "Invalid";
        if (p۰۵۳o2.a.P(i4, 1)) {
            str = "Strategy.Simple";
        } else if (p۰۵۳o2.a.P(i4, 2)) {
            str = "Strategy.HighQuality";
        } else if (p۰۵۳o2.a.P(i4, 3)) {
            str = "Strategy.Balanced";
        } else {
            str = p۰۵۳o2.a.P(i4, 0) ? "Strategy.Unspecified" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", strictness=");
        int i5 = (i3 >> 8) & 255;
        if (p۰۰۰a.a.U(i5, 1)) {
            str2 = "Strictness.None";
        } else if (p۰۰۰a.a.U(i5, 2)) {
            str2 = "Strictness.Loose";
        } else if (p۰۰۰a.a.U(i5, 3)) {
            str2 = "Strictness.Normal";
        } else if (p۰۰۰a.a.U(i5, 4)) {
            str2 = "Strictness.Strict";
        } else {
            str2 = p۰۰۰a.a.U(i5, 0) ? "Strictness.Unspecified" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(", wordBreak=");
        int i6 = (i3 >> 16) & 255;
        if (i6 == 1) {
            str3 = "WordBreak.None";
        } else if (i6 == 2) {
            str3 = "WordBreak.Phrase";
        } else if (i6 == 0) {
            str3 = "WordBreak.Unspecified";
        }
        sb.append((Object) str3);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f۴۴۸۲a == ((e) obj).f۴۴۸۲a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۴۸۲a);
    }

    public final String toString() {
        return a(this.f۴۴۸۲a);
    }
}
