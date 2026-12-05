package Y1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۶۷۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۶۷۶۲i;

    public g(Object obj, Object obj2) {
        this.f۶۷۶۱h = obj;
        this.f۶۷۶۲i = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return p۰۴۵m2.j.a(this.f۶۷۶۱h, gVar.f۶۷۶۱h) && p۰۴۵m2.j.a(this.f۶۷۶۲i, gVar.f۶۷۶۲i);
    }

    public final int hashCode() {
        Object obj = this.f۶۷۶۱h;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f۶۷۶۲i;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f۶۷۶۱h + ", " + this.f۶۷۶۲i + ')';
    }
}
