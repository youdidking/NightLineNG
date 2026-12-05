package p۰۳۸l;

import X.k;
import Z1.x;
import java.util.LinkedHashMap;
import java.util.Map;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f۸۷۶۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f۸۷۷۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۸۷۷۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f۸۷۷۲d;

    public /* synthetic */ P(G g3, N n3, k kVar, boolean z3, LinkedHashMap linkedHashMap, int i3) {
        this((i3 & 1) != 0 ? null : g3, (i3 & 2) != 0 ? null : n3, (i3 & 8) == 0 ? kVar : null, (i3 & 16) != 0 ? false : z3, (i3 & 32) != 0 ? x.f۶۸۷۸h : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p3 = (P) obj;
        if (!j.a(this.f۸۷۶۹a, p3.f۸۷۶۹a) || !j.a(this.f۸۷۷۰b, p3.f۸۷۷۰b) || !j.a(null, null)) {
            return false;
        }
        p3.getClass();
        return j.a(null, null) && this.f۸۷۷۱c == p3.f۸۷۷۱c && j.a(this.f۸۷۷۲d, p3.f۸۷۷۲d);
    }

    public final int hashCode() {
        G g3 = this.f۸۷۶۹a;
        int iHashCode = (g3 == null ? 0 : g3.hashCode()) * 31;
        N n3 = this.f۸۷۷۰b;
        return this.f۸۷۷۲d.hashCode() + H.c((((iHashCode + (n3 == null ? 0 : n3.hashCode())) * 961) + 0) * 31, 31, this.f۸۷۷۱c);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f۸۷۶۹a + ", slide=" + this.f۸۷۷۰b + ", changeSize=null, scale=" + ((Object) null) + ", hold=" + this.f۸۷۷۱c + ", effectsMap=" + this.f۸۷۷۲d + ')';
    }

    public P(G g3, N n3, k kVar, boolean z3, Map map) {
        this.f۸۷۶۹a = g3;
        this.f۸۷۷۰b = n3;
        this.f۸۷۷۱c = z3;
        this.f۸۷۷۲d = map;
    }
}
