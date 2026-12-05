package p۰۶۷t2;

import X.d;
import Z1.u;
import Z1.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p۰۳۴j2.i;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.M;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends j {
    public static f k(Iterator it) {
        j.f(it, "<this>");
        return l(new u(2, it));
    }

    public static f l(f fVar) {
        return fVar instanceof a ? fVar : new a(fVar);
    }

    public static Object m(e eVar) {
        d dVar = new d(eVar);
        if (dVar.hasNext()) {
            return dVar.next();
        }
        return null;
    }

    public static f n(Object obj, c cVar) {
        j.f(cVar, "nextFunction");
        return obj == null ? c.f۱۱۵۱۶a : new i(new M(7, obj), cVar);
    }

    public static e o(f fVar, c cVar) {
        return new e(new e(fVar, cVar, 2));
    }

    public static List p(f fVar) {
        Iterator it = fVar.iterator();
        if (!it.hasNext()) {
            return w.f۶۸۷۷h;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return d.F(next);
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(next);
            if (!it.hasNext()) {
                return arrayList;
            }
            next = it.next();
        }
    }
}
