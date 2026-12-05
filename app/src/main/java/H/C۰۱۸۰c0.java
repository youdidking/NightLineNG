package H;

/* JADX INFO: renamed from: H.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۸۰c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۳۱j.y f۲۷۳۹a;

    public final boolean equals(Object obj) {
        if (obj instanceof C۰۱۸۰c0) {
            return p۰۴۵m2.j.a(this.f۲۷۳۹a, ((C۰۱۸۰c0) obj).f۲۷۳۹a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۲۷۳۹a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.f۲۷۳۹a + ')';
    }
}
