package Y1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۶۷۶۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۶۷۶۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۶۷۷۰j;

    public l(Object obj, Object obj2, Object obj3) {
        this.f۶۷۶۸h = obj;
        this.f۶۷۶۹i = obj2;
        this.f۶۷۷۰j = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return p۰۴۵m2.j.a(this.f۶۷۶۸h, lVar.f۶۷۶۸h) && p۰۴۵m2.j.a(this.f۶۷۶۹i, lVar.f۶۷۶۹i) && p۰۴۵m2.j.a(this.f۶۷۷۰j, lVar.f۶۷۷۰j);
    }

    public final int hashCode() {
        Object obj = this.f۶۷۶۸h;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f۶۷۶۹i;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f۶۷۷۰j;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f۶۷۶۸h + ", " + this.f۶۷۶۹i + ", " + this.f۶۷۷۰j + ')';
    }
}
