package I1;

/* JADX INFO: loaded from: classes.dex */
public final class z1 implements A1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۰۰۲a;

    public z1(int i3) {
        this.f۴۰۰۲a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z1) && this.f۴۰۰۲a == ((z1) obj).f۴۰۰۲a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۰۰۲a);
    }

    public final String toString() {
        return "Passed(statusCode=" + this.f۴۰۰۲a + ")";
    }
}
