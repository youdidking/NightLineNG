package H0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۹۸۷a;

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public static String b(int i3) {
        if (a(i3, -1)) {
            return "Unspecified";
        }
        if (a(i3, 0)) {
            return "None";
        }
        if (a(i3, 1)) {
            return "Default";
        }
        if (a(i3, 2)) {
            return "Go";
        }
        if (a(i3, 3)) {
            return "Search";
        }
        if (a(i3, 4)) {
            return "Send";
        }
        if (a(i3, 5)) {
            return "Previous";
        }
        if (a(i3, 6)) {
            return "Next";
        }
        return a(i3, 7) ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f۲۹۸۷a == ((l) obj).f۲۹۸۷a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۲۹۸۷a);
    }

    public final String toString() {
        return b(this.f۲۹۸۷a);
    }
}
