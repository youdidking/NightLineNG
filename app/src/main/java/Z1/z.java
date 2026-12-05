package Z1;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۶۸۸۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۶۸۸۱b;

    public z(int i3, Object obj) {
        this.f۶۸۸۰a = i3;
        this.f۶۸۸۱b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f۶۸۸۰a == zVar.f۶۸۸۰a && p۰۴۵m2.j.a(this.f۶۸۸۱b, zVar.f۶۸۸۱b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f۶۸۸۰a) * 31;
        Object obj = this.f۶۸۸۱b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f۶۸۸۰a + ", value=" + this.f۶۸۸۱b + ')';
    }
}
