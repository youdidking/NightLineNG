package I1;

/* JADX INFO: loaded from: classes.dex */
public final class y1 implements A1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۹۷۴a;

    public y1(String str) {
        p۰۴۵m2.j.f(str, "reason");
        this.f۳۹۷۴a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y1) && p۰۴۵m2.j.a(this.f۳۹۷۴a, ((y1) obj).f۳۹۷۴a);
    }

    public final int hashCode() {
        return this.f۳۹۷۴a.hashCode();
    }

    public final String toString() {
        return A.k.k(new StringBuilder("Failed(reason="), this.f۳۹۷۴a, ")");
    }
}
