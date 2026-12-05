package p۰۶۶t1;

import Z1.n;
import java.util.Iterator;
import java.util.List;
import s1.C;
import s1.E;
import s1.F;
import s1.h;
import s1.u;

/* JADX INFO: loaded from: classes.dex */
@E("dialog")
public final class o extends F {
    @Override // s1.F
    public final u a() {
        return new n(this, e.f۱۱۴۵۸a);
    }

    @Override // s1.F
    public final void d(List list, C c3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().f((h) it.next());
        }
    }

    @Override // s1.F
    public final void e(h hVar, boolean z3) {
        b().e(hVar, z3);
        int iH0 = n.h0((Iterable) b().f۱۰۸۰۸f.f۱۲۴۷۸h.getValue(), hVar);
        int i3 = 0;
        for (Object obj : (Iterable) b().f۱۰۸۰۸f.f۱۲۴۷۸h.getValue()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                Z1.o.V();
                throw null;
            }
            h hVar2 = (h) obj;
            if (i3 > iH0) {
                b().b(hVar2);
            }
            i3 = i4;
        }
    }
}
