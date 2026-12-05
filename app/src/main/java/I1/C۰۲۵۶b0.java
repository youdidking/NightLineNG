package I1;

/* JADX INFO: renamed from: I1.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۵۶b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۶۷۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۶۷۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۳۶۷۳c;

    public C۰۲۵۶b0(String str, String str2, String str3) {
        this.f۳۶۷۱a = str;
        this.f۳۶۷۲b = str2;
        this.f۳۶۷۳c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۵۶b0)) {
            return false;
        }
        C۰۲۵۶b0 r5 = (C۰۲۵۶b0) obj;
        return p۰۴۵m2.j.a(this.f۳۶۷۱a, r5.f۳۶۷۱a) && p۰۴۵m2.j.a(this.f۳۶۷۲b, r5.f۳۶۷۲b) && p۰۴۵m2.j.a(this.f۳۶۷۳c, r5.f۳۶۷۳c);
    }

    public final int hashCode() {
        return this.f۳۶۷۳c.hashCode() + A.k.b(this.f۳۶۷۱a.hashCode() * 31, 31, this.f۳۶۷۲b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MasqueAccount(configJson=");
        sb.append(this.f۳۶۷۱a);
        sb.append(", ipv4=");
        sb.append(this.f۳۶۷۲b);
        sb.append(", ipv6=");
        return A.k.k(sb, this.f۳۶۷۳c, ")");
    }
}
