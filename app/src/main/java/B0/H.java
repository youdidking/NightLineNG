package B0;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f۴۳۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f۴۳۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f۴۳۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f۴۳۵d;

    public H(C c3, C c4, C c5, C c6) {
        this.f۴۳۲a = c3;
        this.f۴۳۳b = c4;
        this.f۴۳۴c = c5;
        this.f۴۳۵d = c6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return p۰۴۵m2.j.a(this.f۴۳۲a, h3.f۴۳۲a) && p۰۴۵m2.j.a(this.f۴۳۳b, h3.f۴۳۳b) && p۰۴۵m2.j.a(this.f۴۳۴c, h3.f۴۳۴c) && p۰۴۵m2.j.a(this.f۴۳۵d, h3.f۴۳۵d);
    }

    public final int hashCode() {
        C c3 = this.f۴۳۲a;
        int iHashCode = (c3 != null ? c3.hashCode() : 0) * 31;
        C c4 = this.f۴۳۳b;
        int iHashCode2 = (iHashCode + (c4 != null ? c4.hashCode() : 0)) * 31;
        C c5 = this.f۴۳۴c;
        int iHashCode3 = (iHashCode2 + (c5 != null ? c5.hashCode() : 0)) * 31;
        C c6 = this.f۴۳۵d;
        return iHashCode3 + (c6 != null ? c6.hashCode() : 0);
    }
}
