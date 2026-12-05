package Y;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۶۷۱۱a;

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public static String b(int i3) {
        if (a(i3, 1)) {
            return "Next";
        }
        if (a(i3, 2)) {
            return "Previous";
        }
        if (a(i3, 3)) {
            return "Left";
        }
        if (a(i3, 4)) {
            return "Right";
        }
        if (a(i3, 5)) {
            return "Up";
        }
        if (a(i3, 6)) {
            return "Down";
        }
        if (a(i3, 7)) {
            return "Enter";
        }
        return a(i3, 8) ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f۶۷۱۱a == ((b) obj).f۶۷۱۱a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۶۷۱۱a);
    }

    public final String toString() {
        return b(this.f۶۷۱۱a);
    }
}
