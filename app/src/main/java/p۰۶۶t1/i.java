package p۰۶۶t1;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import Z1.H;
import Z1.n;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p۰۴۵m2.j;
import p۰۹۰z2.V;
import s1.C;
import s1.E;
import s1.F;
import s1.h;
import s1.k;
import s1.u;

/* JADX INFO: loaded from: classes.dex */
@E("composable")
public final class i extends F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۱۴۶۴c = C۰۱۸۱d.O(Boolean.FALSE, X.f۲۷۲۶m);

    @Override // s1.F
    public final u a() {
        return new h(this, c.f۱۱۴۵۶a);
    }

    @Override // s1.F
    public final void d(List list, C c3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            k kVarB = b();
            j.f(hVar, "backStackEntry");
            V v3 = kVarB.f۱۰۸۰۵c;
            Iterable iterable = (Iterable) v3.getValue();
            boolean z3 = iterable instanceof Collection;
            p۰۹۰z2.C c4 = kVarB.f۱۰۸۰۷e;
            if (!z3 || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((h) it2.next()) == hVar) {
                            Iterable iterable2 = (Iterable) c4.f۱۲۴۷۸h.getValue();
                            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                Iterator it3 = iterable2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (((h) it3.next()) == hVar) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            h hVar2 = (h) n.m0((List) c4.f۱۲۴۷۸h.getValue());
            if (hVar2 != null) {
                v3.l(null, H.W((Set) v3.getValue(), hVar2));
            }
            v3.l(null, H.W((Set) v3.getValue(), hVar));
            kVarB.f(hVar);
        }
        this.f۱۱۴۶۴c.setValue(Boolean.FALSE);
    }

    @Override // s1.F
    public final void e(h hVar, boolean z3) {
        b().e(hVar, z3);
        this.f۱۱۴۶۴c.setValue(Boolean.TRUE);
    }
}
