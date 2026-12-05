package J1;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۲۰۹a;

    public v(int i3) {
        this.f۴۲۰۹a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && this.f۴۲۰۹a == ((v) obj).f۴۲۰۹a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۲۰۹a);
    }

    public final String toString() {
        return "Ready(dialPort=" + this.f۴۲۰۹a + ")";
    }
}
