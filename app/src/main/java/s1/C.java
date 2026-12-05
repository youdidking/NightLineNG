package s1;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۱۰۷۵۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۱۰۷۵۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۰۷۵۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۱۰۷۵۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۱۰۷۵۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۱۰۷۵۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۱۰۷۵۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۰۷۶۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۱۰۷۶۱i;

    public C(boolean z3, boolean z4, int i3, boolean z5, boolean z6, int i4, int i5, int i6, int i7) {
        this.f۱۰۷۵۳a = z3;
        this.f۱۰۷۵۴b = z4;
        this.f۱۰۷۵۵c = i3;
        this.f۱۰۷۵۶d = z5;
        this.f۱۰۷۵۷e = z6;
        this.f۱۰۷۵۸f = i4;
        this.f۱۰۷۵۹g = i5;
        this.f۱۰۷۶۰h = i6;
        this.f۱۰۷۶۱i = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C)) {
            return false;
        }
        C c3 = (C) obj;
        if (this.f۱۰۷۵۳a == c3.f۱۰۷۵۳a && this.f۱۰۷۵۴b == c3.f۱۰۷۵۴b && this.f۱۰۷۵۵c == c3.f۱۰۷۵۵c) {
            c3.getClass();
            if (p۰۴۵m2.j.a(null, null) && this.f۱۰۷۵۶d == c3.f۱۰۷۵۶d && this.f۱۰۷۵۷e == c3.f۱۰۷۵۷e && this.f۱۰۷۵۸f == c3.f۱۰۷۵۸f && this.f۱۰۷۵۹g == c3.f۱۰۷۵۹g && this.f۱۰۷۶۰h == c3.f۱۰۷۶۰h && this.f۱۰۷۶۱i == c3.f۱۰۷۶۱i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f۱۰۷۵۳a ? 1 : 0) * 31) + (this.f۱۰۷۵۴b ? 1 : 0)) * 31) + this.f۱۰۷۵۵c) * 31) + 0) * 31) + (this.f۱۰۷۵۶d ? 1 : 0)) * 31) + (this.f۱۰۷۵۷e ? 1 : 0)) * 31) + this.f۱۰۷۵۸f) * 31) + this.f۱۰۷۵۹g) * 31) + this.f۱۰۷۶۰h) * 31) + this.f۱۰۷۶۱i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C.class.getSimpleName());
        sb.append("(");
        if (this.f۱۰۷۵۳a) {
            sb.append("launchSingleTop ");
        }
        if (this.f۱۰۷۵۴b) {
            sb.append("restoreState ");
        }
        int i3 = this.f۱۰۷۶۱i;
        int i4 = this.f۱۰۷۶۰h;
        int i5 = this.f۱۰۷۵۹g;
        int i6 = this.f۱۰۷۵۸f;
        if (i6 != -1 || i5 != -1 || i4 != -1 || i3 != -1) {
            sb.append("anim(enterAnim=0x");
            sb.append(Integer.toHexString(i6));
            sb.append(" exitAnim=0x");
            sb.append(Integer.toHexString(i5));
            sb.append(" popEnterAnim=0x");
            sb.append(Integer.toHexString(i4));
            sb.append(" popExitAnim=0x");
            sb.append(Integer.toHexString(i3));
            sb.append(")");
        }
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "sb.toString()");
        return string;
    }
}
