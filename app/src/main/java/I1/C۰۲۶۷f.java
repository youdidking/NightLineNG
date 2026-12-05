package I1;

/* JADX INFO: renamed from: I1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۶۷f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC۰۲۷۳h f۳۷۰۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f۳۷۰۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f۳۷۰۷c;

    public C۰۲۶۷f(EnumC۰۲۷۳h r3, Long l3, Long l4) {
        p۰۴۵m2.j.f(r3, "origin");
        this.f۳۷۰۵a = r3;
        this.f۳۷۰۶b = l3;
        this.f۳۷۰۷c = l4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۶۷f)) {
            return false;
        }
        C۰۲۶۷f r5 = (C۰۲۶۷f) obj;
        return this.f۳۷۰۵a == r5.f۳۷۰۵a && p۰۴۵m2.j.a(this.f۳۷۰۶b, r5.f۳۷۰۶b) && p۰۴۵m2.j.a(this.f۳۷۰۷c, r5.f۳۷۰۷c);
    }

    public final int hashCode() {
        int iHashCode = this.f۳۷۰۵a.hashCode() * 31;
        Long l3 = this.f۳۷۰۶b;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f۳۷۰۷c;
        return iHashCode2 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        return "AssetState(origin=" + this.f۳۷۰۵a + ", dateMillis=" + this.f۳۷۰۶b + ", sizeBytes=" + this.f۳۷۰۷c + ")";
    }
}
