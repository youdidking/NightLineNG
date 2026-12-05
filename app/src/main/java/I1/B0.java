package I1;

/* JADX INFO: loaded from: classes.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۴۰۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۴۰۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۳۴۰۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۳۴۰۹d;

    public B0(String str, String str2, String str3, String str4) {
        this.f۳۴۰۶a = str;
        this.f۳۴۰۷b = str2;
        this.f۳۴۰۸c = str3;
        this.f۳۴۰۹d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B0)) {
            return false;
        }
        B0 b3 = (B0) obj;
        return p۰۴۵m2.j.a(this.f۳۴۰۶a, b3.f۳۴۰۶a) && p۰۴۵m2.j.a(this.f۳۴۰۷b, b3.f۳۴۰۷b) && p۰۴۵m2.j.a(this.f۳۴۰۸c, b3.f۳۴۰۸c) && p۰۴۵m2.j.a(this.f۳۴۰۹d, b3.f۳۴۰۹d);
    }

    public final int hashCode() {
        String str = this.f۳۴۰۶a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f۳۴۰۷b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f۳۴۰۸c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f۳۴۰۹d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClientLocation(city=");
        sb.append(this.f۳۴۰۶a);
        sb.append(", country=");
        sb.append(this.f۳۴۰۷b);
        sb.append(", isp=");
        sb.append(this.f۳۴۰۸c);
        sb.append(", ip=");
        return A.k.k(sb, this.f۳۴۰۹d, ")");
    }
}
