package G0;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۴۶۱a;

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public static String b(int i3) {
        if (a(i3, 0)) {
            return "None";
        }
        if (a(i3, 1)) {
            return "All";
        }
        if (a(i3, 2)) {
            return "Weight";
        }
        return a(i3, 3) ? "Style" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.f۲۴۶۱a == ((w) obj).f۲۴۶۱a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۲۴۶۱a);
    }

    public final String toString() {
        return b(this.f۲۴۶۱a);
    }
}
