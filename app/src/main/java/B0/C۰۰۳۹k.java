package B0;

/* JADX INFO: renamed from: B0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۳۹k extends AbstractC۰۰۴۰l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۷۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f۴۸۰b;

    public C۰۰۳۹k(String str, H h3) {
        this.f۴۷۹a = str;
        this.f۴۸۰b = h3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۰۳۹k)) {
            return false;
        }
        C۰۰۳۹k r5 = (C۰۰۳۹k) obj;
        if (!p۰۴۵m2.j.a(this.f۴۷۹a, r5.f۴۷۹a)) {
            return false;
        }
        if (!p۰۴۵m2.j.a(this.f۴۸۰b, r5.f۴۸۰b)) {
            return false;
        }
        r5.getClass();
        return p۰۴۵m2.j.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.f۴۷۹a.hashCode() * 31;
        H h3 = this.f۴۸۰b;
        return (iHashCode + (h3 != null ? h3.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Url(url=" + this.f۴۷۹a + ')';
    }
}
