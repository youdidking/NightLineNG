package G0;

/* JADX INFO: renamed from: G0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۶۹i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۲۴۳۲a;

    public final boolean equals(Object obj) {
        if (obj instanceof C۰۱۶۹i) {
            return p۰۴۵m2.j.a(this.f۲۴۳۲a, ((C۰۱۶۹i) obj).f۲۴۳۲a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f۲۴۳۲a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "AsyncTypefaceResult(result=" + this.f۲۴۳۲a + ')';
    }
}
