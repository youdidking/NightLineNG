package I1;

/* JADX INFO: renamed from: I1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۲۳z implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۹۷۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f۳۹۷۶b;

    public C۰۳۲۳z(String str, K k2) {
        this.f۳۹۷۵a = str;
        this.f۳۹۷۶b = k2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۳۲۳z)) {
            return false;
        }
        C۰۳۲۳z r5 = (C۰۳۲۳z) obj;
        return p۰۴۵m2.j.a(this.f۳۹۷۵a, r5.f۳۹۷۵a) && this.f۳۹۷۶b == r5.f۳۹۷۶b;
    }

    public final int hashCode() {
        return this.f۳۹۷۶b.hashCode() + (this.f۳۹۷۵a.hashCode() * 31);
    }

    public final String toString() {
        return "Connected(serverName=" + this.f۳۹۷۵a + ", engine=" + this.f۳۹۷۶b + ")";
    }
}
