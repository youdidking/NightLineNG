package M0;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۴۹۷a;

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public static String b(int i3) {
        if (a(i3, 1)) {
            return "Ltr";
        }
        if (a(i3, 2)) {
            return "Rtl";
        }
        if (a(i3, 3)) {
            return "Content";
        }
        if (a(i3, 4)) {
            return "ContentOrLtr";
        }
        if (a(i3, 5)) {
            return "ContentOrRtl";
        }
        return a(i3, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f۴۴۹۷a == ((k) obj).f۴۴۹۷a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۴۹۷a);
    }

    public final String toString() {
        return b(this.f۴۴۹۷a);
    }
}
