package H0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۹۹۵a;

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
            return "Characters";
        }
        if (a(i3, 2)) {
            return "Words";
        }
        return a(i3, 3) ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f۲۹۹۵a == ((n) obj).f۲۹۹۵a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۲۹۹۵a);
    }

    public final String toString() {
        return b(this.f۲۹۹۵a);
    }
}
