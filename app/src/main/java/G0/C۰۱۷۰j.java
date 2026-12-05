package G0;

/* JADX INFO: renamed from: G0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۷۰j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f۲۴۳۳a;

    public C۰۱۷۰j(F f3) {
        this.f۲۴۳۳a = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C۰۱۷۰j) {
            return p۰۴۵m2.j.a(this.f۲۴۳۳a, ((C۰۱۷۰j) obj).f۲۴۳۳a) && p۰۴۵m2.j.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۲۴۳۳a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.f۲۴۳۳a + ", loaderKey=null)";
    }
}
