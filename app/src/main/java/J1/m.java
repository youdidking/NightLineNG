package J1;

/* JADX INFO: loaded from: classes.dex */
public final class m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۱۷۲a;

    public m(String str) {
        this.f۴۱۷۲a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && p۰۴۵m2.j.a(this.f۴۱۷۲a, ((m) obj).f۴۱۷۲a);
    }

    public final int hashCode() {
        return this.f۴۱۷۲a.hashCode();
    }

    public final String toString() {
        return A.k.k(new StringBuilder("Upstream(url="), this.f۴۱۷۲a, ")");
    }
}
