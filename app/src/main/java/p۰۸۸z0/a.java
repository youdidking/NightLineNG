package p۰۸۸z0;

import Y1.c;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۱۲۳۴۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۱۲۳۴۸b;

    public a(String str, c cVar) {
        this.f۱۲۳۴۷a = str;
        this.f۱۲۳۴۸b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.f۱۲۳۴۷a, aVar.f۱۲۳۴۷a) && j.a(this.f۱۲۳۴۸b, aVar.f۱۲۳۴۸b);
    }

    public final int hashCode() {
        String str = this.f۱۲۳۴۷a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        c cVar = this.f۱۲۳۴۸b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f۱۲۳۴۷a + ", action=" + this.f۱۲۳۴۸b + ')';
    }
}
