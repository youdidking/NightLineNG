package I1;

/* JADX INFO: renamed from: I1.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۱۹x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۹۶۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۹۶۸b;

    public C۰۳۱۹x(String str, String str2) {
        this.f۳۹۶۷a = str;
        this.f۳۹۶۸b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۳۱۹x)) {
            return false;
        }
        C۰۳۱۹x r5 = (C۰۳۱۹x) obj;
        return p۰۴۵m2.j.a(this.f۳۹۶۷a, r5.f۳۹۶۷a) && p۰۴۵m2.j.a(this.f۳۹۶۸b, r5.f۳۹۶۸b);
    }

    public final int hashCode() {
        return this.f۳۹۶۸b.hashCode() + (this.f۳۹۶۷a.hashCode() * 31);
    }

    public final String toString() {
        return "Provider(behavior=" + this.f۳۹۶۷a + ", url=" + this.f۳۹۶۸b + ")";
    }
}
