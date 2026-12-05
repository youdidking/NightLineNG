package M0;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۴۹۲a;

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public static String b(int i3) {
        if (a(i3, 1)) {
            return "Left";
        }
        if (a(i3, 2)) {
            return "Right";
        }
        if (a(i3, 3)) {
            return "Center";
        }
        if (a(i3, 4)) {
            return "Justify";
        }
        if (a(i3, 5)) {
            return "Start";
        }
        if (a(i3, 6)) {
            return "End";
        }
        return a(i3, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f۴۴۹۲a == ((i) obj).f۴۴۹۲a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۴۹۲a);
    }

    public final String toString() {
        return b(this.f۴۴۹۲a);
    }
}
