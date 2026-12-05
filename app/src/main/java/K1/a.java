package K1;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f۴۲۶۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۲۶۶b;

    public a(f fVar, int i3) {
        p۰۴۵m2.j.f(fVar, "vector");
        this.f۴۲۶۵a = fVar;
        this.f۴۲۶۶b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return p۰۴۵m2.j.a(this.f۴۲۶۵a, aVar.f۴۲۶۵a) && this.f۴۲۶۶b == aVar.f۴۲۶۶b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۲۶۶b) + (this.f۴۲۶۵a.hashCode() * 31);
    }

    public final String toString() {
        return "Bridge(vector=" + this.f۴۲۶۵a + ", stride=" + this.f۴۲۶۶b + ")";
    }
}
