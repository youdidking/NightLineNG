package K1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f۴۲۶۷a;

    public b(f fVar) {
        this.f۴۲۶۷a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && p۰۴۵m2.j.a(this.f۴۲۶۷a, ((b) obj).f۴۲۶۷a);
    }

    public final int hashCode() {
        return this.f۴۲۶۷a.hashCode();
    }

    public final String toString() {
        return "Fragment(vector=" + this.f۴۲۶۷a + ")";
    }
}
