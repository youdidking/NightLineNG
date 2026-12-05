package N0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۴۵۹۷h;

    public static final boolean a(float f3, float f4) {
        return Float.compare(f3, f4) == 0;
    }

    public static String b(float f3) {
        if (Float.isNaN(f3)) {
            return "Dp.Unspecified";
        }
        return f3 + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f۴۵۹۷h, ((e) obj).f۴۵۹۷h);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return Float.compare(this.f۴۵۹۷h, ((e) obj).f۴۵۹۷h) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۴۵۹۷h);
    }

    public final String toString() {
        return b(this.f۴۵۹۷h);
    }
}
