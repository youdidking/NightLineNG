package M0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۴۸۰a;

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public static String b(int i3) {
        if (a(i3, 1)) {
            return "Hyphens.None";
        }
        if (a(i3, 2)) {
            return "Hyphens.Auto";
        }
        return a(i3, Integer.MIN_VALUE) ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f۴۴۸۰a == ((d) obj).f۴۴۸۰a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۴۸۰a);
    }

    public final String toString() {
        return b(this.f۴۴۸۰a);
    }
}
