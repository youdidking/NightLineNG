package p۰۷۹x;

import H0.l;
import H0.n;
import H0.o;
import I0.b;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final N f۱۱۸۰۹g = new N();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۱۸۱۰a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f۱۱۸۱۱b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۱۸۱۲c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۱۱۸۱۳d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f۱۱۸۱۴e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f۱۱۸۱۵f = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n3 = (N) obj;
        if (!n.a(this.f۱۱۸۱۰a, n3.f۱۱۸۱۰a) || !j.a(this.f۱۱۸۱۱b, n3.f۱۱۸۱۱b) || !o.a(this.f۱۱۸۱۲c, n3.f۱۱۸۱۲c) || !l.a(this.f۱۱۸۱۳d, n3.f۱۱۸۱۳d)) {
            return false;
        }
        n3.getClass();
        return j.a(null, null) && j.a(this.f۱۱۸۱۴e, n3.f۱۱۸۱۴e) && j.a(this.f۱۱۸۱۵f, n3.f۱۱۸۱۵f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f۱۱۸۱۰a) * 31;
        Boolean bool = this.f۱۱۸۱۱b;
        int iA = AbstractC۰۶۲۱j.a(this.f۱۱۸۱۳d, AbstractC۰۶۲۱j.a(this.f۱۱۸۱۲c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.f۱۱۸۱۴e;
        int iHashCode2 = (iA + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        b bVar = this.f۱۱۸۱۵f;
        return iHashCode2 + (bVar != null ? bVar.f۳۳۹۸h.hashCode() : 0);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) n.b(this.f۱۱۸۱۰a)) + ", autoCorrectEnabled=" + this.f۱۱۸۱۱b + ", keyboardType=" + ((Object) o.b(this.f۱۱۸۱۲c)) + ", imeAction=" + ((Object) l.b(this.f۱۱۸۱۳d)) + ", platformImeOptions=nullshowKeyboardOnFocus=" + this.f۱۱۸۱۴e + ", hintLocales=" + this.f۱۱۸۱۵f + ')';
    }
}
