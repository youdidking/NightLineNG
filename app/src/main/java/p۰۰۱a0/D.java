package p۰۰۱a0;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۶۸۹۱a;

    public static final boolean a(int i3, int i4) {
        return i3 == i4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof D) {
            return this.f۶۸۹۱a == ((D) obj).f۶۸۹۱a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۶۸۹۱a);
    }

    public final String toString() {
        int i3 = this.f۶۸۹۱a;
        if (a(i3, 0)) {
            return "Argb8888";
        }
        if (a(i3, 1)) {
            return "Alpha8";
        }
        if (a(i3, 2)) {
            return "Rgb565";
        }
        if (a(i3, 3)) {
            return "F16";
        }
        return a(i3, 4) ? "Gpu" : "Unknown";
    }
}
