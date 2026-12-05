package p۰۳۸l;

import X.k;
import java.util.LinkedHashMap;
import java.util.Map;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final E f۸۷۵۱b = new E(new P(null, null, null, false, null, 63));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f۸۷۵۲a;

    public E(P p3) {
        this.f۸۷۵۲a = p3;
    }

    public final E a(E e3) {
        k kVar = null;
        P p3 = e3.f۸۷۵۲a;
        G g3 = p3.f۸۷۶۹a;
        P p4 = this.f۸۷۵۲a;
        if (g3 == null) {
            g3 = p4.f۸۷۶۹a;
        }
        N n3 = p3.f۸۷۷۰b;
        if (n3 == null) {
            n3 = p4.f۸۷۷۰b;
        }
        p4.getClass();
        P p5 = e3.f۸۷۵۲a;
        p5.getClass();
        p4.getClass();
        Map map = p4.f۸۷۷۲d;
        j.f(map, "<this>");
        Map map2 = p5.f۸۷۷۲d;
        j.f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new E(new P(g3, n3, kVar, false, linkedHashMap, 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof E) && j.a(((E) obj).f۸۷۵۲a, this.f۸۷۵۲a);
    }

    public final int hashCode() {
        return this.f۸۷۵۲a.hashCode();
    }

    public final String toString() {
        if (equals(f۸۷۵۱b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        P p3 = this.f۸۷۵۲a;
        G g3 = p3.f۸۷۶۹a;
        sb.append(g3 != null ? g3.toString() : null);
        sb.append(",\nSlide - ");
        N n3 = p3.f۸۷۷۰b;
        A.k.s(sb, n3 != null ? n3.toString() : null, ",\nShrink - ", null, ",\nScale - ");
        p3.getClass();
        sb.append((String) null);
        return sb.toString();
    }
}
