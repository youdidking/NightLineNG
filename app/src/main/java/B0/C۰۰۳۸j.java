package B0;

/* JADX INFO: renamed from: B0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۳۸j extends AbstractC۰۰۴۰l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۷۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f۴۷۸b;

    public C۰۰۳۸j(String str, H h3) {
        this.f۴۷۷a = str;
        this.f۴۷۸b = h3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۰۳۸j)) {
            return false;
        }
        C۰۰۳۸j r5 = (C۰۰۳۸j) obj;
        if (!p۰۴۵m2.j.a(this.f۴۷۷a, r5.f۴۷۷a)) {
            return false;
        }
        if (!p۰۴۵m2.j.a(this.f۴۷۸b, r5.f۴۷۸b)) {
            return false;
        }
        r5.getClass();
        return p۰۴۵m2.j.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.f۴۷۷a.hashCode() * 31;
        H h3 = this.f۴۷۸b;
        return (iHashCode + (h3 != null ? h3.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Clickable(tag=" + this.f۴۷۷a + ')';
    }
}
