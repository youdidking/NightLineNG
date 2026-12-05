package B0;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f۵۲۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f۵۲۸b;

    public x(w wVar, v vVar) {
        this.f۵۲۷a = wVar;
        this.f۵۲۸b = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return p۰۴۵m2.j.a(this.f۵۲۸b, xVar.f۵۲۸b) && p۰۴۵m2.j.a(this.f۵۲۷a, xVar.f۵۲۷a);
    }

    public final int hashCode() {
        w wVar = this.f۵۲۷a;
        int iHashCode = (wVar != null ? wVar.hashCode() : 0) * 31;
        v vVar = this.f۵۲۸b;
        return iHashCode + (vVar != null ? vVar.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f۵۲۷a + ", paragraphSyle=" + this.f۵۲۸b + ')';
    }
}
