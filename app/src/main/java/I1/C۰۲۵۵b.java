package I1;

/* JADX INFO: renamed from: I1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۵۵b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC۰۲۵۸c f۳۶۶۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۶۷۰b;

    public C۰۲۵۵b(EnumC۰۲۵۸c r3, String str) {
        this.f۳۶۶۹a = r3;
        this.f۳۶۷۰b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۵۵b)) {
            return false;
        }
        C۰۲۵۵b r5 = (C۰۲۵۵b) obj;
        return this.f۳۶۶۹a == r5.f۳۶۶۹a && p۰۴۵m2.j.a(this.f۳۶۷۰b, r5.f۳۶۷۰b);
    }

    public final int hashCode() {
        int iHashCode = this.f۳۶۶۹a.hashCode() * 31;
        String str = this.f۳۶۷۰b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(verdict=");
        sb.append(this.f۳۶۶۹a);
        sb.append(", latestVersion=");
        return A.k.k(sb, this.f۳۶۷۰b, ")");
    }
}
