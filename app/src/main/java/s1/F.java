package s1;

import java.util.List;
import java.util.ListIterator;
import p۰۶۲s0.C۰۷۶۶a;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f۱۰۷۶۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۱۰۷۶۸b;

    public abstract u a();

    public final k b() {
        k kVar = this.f۱۰۷۶۷a;
        if (kVar != null) {
            return kVar;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public void d(List list, C c3) {
        p۰۶۷t2.d dVar = new p۰۶۷t2.d(new p۰۶۷t2.e(new p۰۶۷t2.e(new Z1.u(0, list), new C۰۷۶۶a(this, c3), 2)));
        while (dVar.hasNext()) {
            b().f((h) dVar.next());
        }
    }

    public void e(h hVar, boolean z3) {
        p۰۴۵m2.j.f(hVar, "popUpTo");
        List list = (List) b().f۱۰۸۰۷e.f۱۲۴۷۸h.getValue();
        if (!list.contains(hVar)) {
            throw new IllegalStateException(("popBackStack was called with " + hVar + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        h hVar2 = null;
        while (f()) {
            hVar2 = (h) listIterator.previous();
            if (p۰۴۵m2.j.a(hVar2, hVar)) {
                break;
            }
        }
        if (hVar2 != null) {
            b().c(hVar2, z3);
        }
    }

    public boolean f() {
        return true;
    }

    public u c(u uVar) {
        return uVar;
    }
}
