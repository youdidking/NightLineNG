package Z1;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class H extends Y0.d {
    public static LinkedHashSet V(Set set, Object obj) {
        p۰۴۵m2.j.f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(D.R(set.size()));
        boolean z3 = false;
        for (Object obj2 : set) {
            boolean z4 = true;
            if (!z3 && p۰۴۵m2.j.a(obj2, obj)) {
                z3 = true;
                z4 = false;
            }
            if (z4) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static LinkedHashSet W(Set set, Object obj) {
        p۰۴۵m2.j.f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(D.R(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    public static Set X(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return y.f۶۸۷۹h;
        }
        if (length == 1) {
            return Y0.d.N(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(D.R(objArr.length));
        m.l0(objArr, linkedHashSet);
        return linkedHashSet;
    }
}
