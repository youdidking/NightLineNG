package I1;

/* JADX INFO: renamed from: I1.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۷۵h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۳۷۳۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۳۷۳۱b;

    public C۰۲۷۵h1(int i3, int i4) {
        this.f۳۷۳۰a = i3;
        this.f۳۷۳۱b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۷۵h1)) {
            return false;
        }
        C۰۲۷۵h1 r5 = (C۰۲۷۵h1) obj;
        return this.f۳۷۳۰a == r5.f۳۷۳۰a && this.f۳۷۳۱b == r5.f۳۷۳۱b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۳۷۳۱b) + (Integer.hashCode(this.f۳۷۳۰a) * 31);
    }

    public final String toString() {
        return "SessionPorts(socksPort=" + this.f۳۷۳۰a + ", httpPort=" + this.f۳۷۳۱b + ")";
    }
}
