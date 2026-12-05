package G0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f۲۴۶۲a;

    public y(x... xVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (xVarArr.length > 0) {
            x xVar = xVarArr[0];
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(("'" + str + "' must be unique. Actual [ [" + Z1.n.k0(list, null, null, null, null, 63) + ']').toString());
            }
            Z1.t.Y(arrayList, list);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.f۲۴۶۲a = arrayList2;
        if (arrayList2.size() <= 0) {
            return;
        }
        p۰۳۸l.H.h(arrayList2.get(0));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && p۰۴۵m2.j.a(this.f۲۴۶۲a, ((y) obj).f۲۴۶۲a);
    }

    public final int hashCode() {
        return this.f۲۴۶۲a.hashCode();
    }
}
