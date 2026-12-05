package p۰۳۸l;

import X.k;
import java.util.LinkedHashMap;
import java.util.Map;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F f۸۷۵۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F f۸۷۵۴c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f۸۷۵۵a;

    static {
        LinkedHashMap linkedHashMap = null;
        G g3 = null;
        N n3 = null;
        k kVar = null;
        f۸۷۵۳b = new F(new P(g3, n3, kVar, false, linkedHashMap, 63));
        f۸۷۵۴c = new F(new P(g3, n3, kVar, true, linkedHashMap, 47));
    }

    public F(P p3) {
        this.f۸۷۵۵a = p3;
    }

    public final F a(F f3) {
        P p3 = f3.f۸۷۵۵a;
        G g3 = p3.f۸۷۶۹a;
        P p4 = this.f۸۷۵۵a;
        if (g3 == null) {
            g3 = p4.f۸۷۶۹a;
        }
        N n3 = p3.f۸۷۷۰b;
        if (n3 == null) {
            n3 = p4.f۸۷۷۰b;
        }
        N n4 = n3;
        p4.getClass();
        P p5 = f3.f۸۷۵۵a;
        p5.getClass();
        p4.getClass();
        boolean z3 = p5.f۸۷۷۱c || p4.f۸۷۷۱c;
        Map map = p4.f۸۷۷۲d;
        j.f(map, "<this>");
        Map map2 = p5.f۸۷۷۲d;
        j.f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new F(new P(g3, n4, null, z3, linkedHashMap));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof F) && j.a(((F) obj).f۸۷۵۵a, this.f۸۷۵۵a);
    }

    public final int hashCode() {
        return this.f۸۷۵۵a.hashCode();
    }

    public final String toString() {
        if (equals(f۸۷۵۳b)) {
            return "ExitTransition.None";
        }
        if (equals(f۸۷۵۴c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        P p3 = this.f۸۷۵۵a;
        G g3 = p3.f۸۷۶۹a;
        sb.append(g3 != null ? g3.toString() : null);
        sb.append(",\nSlide - ");
        N n3 = p3.f۸۷۷۰b;
        A.k.s(sb, n3 != null ? n3.toString() : null, ",\nShrink - ", null, ",\nScale - ");
        p3.getClass();
        sb.append((String) null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(p3.f۸۷۷۱c);
        return sb.toString();
    }
}
