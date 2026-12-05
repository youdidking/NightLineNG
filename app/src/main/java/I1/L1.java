package I1;

/* JADX INFO: loaded from: classes.dex */
public final class L1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۲۹۰m1 f۳۵۳۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۵۳۵b;

    public L1(C۰۲۹۰m1 r3, String str) {
        this.f۳۵۳۴a = r3;
        this.f۳۵۳۵b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L1)) {
            return false;
        }
        L1 l3 = (L1) obj;
        return p۰۴۵m2.j.a(this.f۳۵۳۴a, l3.f۳۵۳۴a) && p۰۴۵m2.j.a(this.f۳۵۳۵b, l3.f۳۵۳۵b);
    }

    public final int hashCode() {
        int iHashCode = this.f۳۵۳۴a.hashCode() * 31;
        String str = this.f۳۵۳۵b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "WarpOutcome(server=" + this.f۳۵۳۴a + ", licenceError=" + this.f۳۵۳۵b + ")";
    }
}
