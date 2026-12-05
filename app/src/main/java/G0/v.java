package G0;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۴۶۰a;

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public static String b(int i3) {
        if (a(i3, 0)) {
            return "Normal";
        }
        return a(i3, 1) ? "Italic" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f۲۴۶۰a == ((v) obj).f۲۴۶۰a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۲۴۶۰a);
    }

    public final String toString() {
        return b(this.f۲۴۶۰a);
    }
}
