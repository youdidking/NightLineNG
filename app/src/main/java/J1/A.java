package J1;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p۰۶۰r2.d f۴۰۵۷c = new p۰۶۰r2.d(1, 4096, 1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p۰۶۰r2.d f۴۰۵۸d = new p۰۶۰r2.d(0, 1000, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۰۵۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۰۶۰b;

    public A(int i3, int i4) {
        this.f۴۰۵۹a = i3;
        this.f۴۰۶۰b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        return this.f۴۰۵۹a == a3.f۴۰۵۹a && this.f۴۰۶۰b == a3.f۴۰۶۰b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۰۶۰b) + (Integer.hashCode(this.f۴۰۵۹a) * 31);
    }

    public final String toString() {
        int i3 = this.f۴۰۵۹a;
        int i4 = this.f۴۰۶۰b;
        if (i3 == i4) {
            return String.valueOf(i3);
        }
        return i3 + "-" + i4;
    }
}
