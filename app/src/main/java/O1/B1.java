package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۹۰m1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class B1 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۷۴۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۴۷۵۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۷۵۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۴۷۵۲k;

    public B1(C۰۲۹۰m1 r3, H.Y0 y3, InterfaceC۰۱۸۲d0 r4) {
        this.f۴۷۴۹h = 2;
        this.f۴۷۵۱j = r3;
        this.f۴۷۵۲k = y3;
        this.f۴۷۵۰i = r4;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۴۷۴۹h) {
            case 0:
                p۰۴۱l2.c cVar = I1.E.f۳۴۳۵a;
                List list = (List) ((InterfaceC۰۱۸۲d0) this.f۴۷۵۰i).getValue();
                p۰۴۵m2.j.f(list, "ordered");
                ArrayList arrayList = new ArrayList(Z1.p.W(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C۰۲۹۰m1) it.next()).f۳۷۸۹a);
                }
                Set setC0 = Z1.n.C0(arrayList);
                p۰۹۰z2.V v3 = I1.E.f۳۴۳۶b;
                Iterable iterable = (Iterable) v3.getValue();
                ArrayList arrayList2 = new ArrayList(Z1.p.W(iterable));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((C۰۲۹۰m1) it2.next()).f۳۷۸۹a);
                }
                if (setC0.equals(Z1.n.C0(arrayList2))) {
                    List list2 = (List) v3.getValue();
                    p۰۹۰z2.V v4 = I1.E.f۳۴۳۹e;
                    C۰۲۹۰m1 r3 = (C۰۲۹۰m1) Z1.n.g0(((Number) v4.getValue()).intValue(), list2);
                    String str = r3 != null ? r3.f۳۷۸۹a : null;
                    v3.l(null, list);
                    if (str != null) {
                        Iterator it3 = list.iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it3.hasNext()) {
                                i3 = -1;
                            } else if (!p۰۴۵m2.j.a(((C۰۲۹۰m1) it3.next()).f۳۷۸۹a, str)) {
                                i3++;
                            }
                        }
                        if (i3 >= 0) {
                            v4.l(null, Integer.valueOf(i3));
                        }
                    }
                    I1.E.g();
                }
                ((InterfaceC۰۱۸۲d0) this.f۴۷۵۱j).setValue(null);
                p۰۳۶k0.c.w(0.0f, (InterfaceC۰۱۸۲d0) this.f۴۷۵۲k);
                break;
            case 1:
                p۰۳۶k0.c.s((p۰۴۱l2.a) this.f۴۷۵۱j, (p۰۴۱l2.a) this.f۴۷۵۲k, (C۰۲۹۰m1) this.f۴۷۵۰i);
                break;
            default:
                boolean z3 = ((H1.o) ((H.Y0) this.f۴۷۵۲k).getValue()).f۳۲۱۸c0;
                C۰۲۹۰m1 r4 = (C۰۲۹۰m1) this.f۴۷۵۱j;
                if (z3) {
                    ((InterfaceC۰۱۸۲d0) this.f۴۷۵۰i).setValue(r4);
                } else {
                    p۰۳۶k0.c.t(r4);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ B1(Object obj, Object obj2, Object obj3, int i3) {
        this.f۴۷۴۹h = i3;
        this.f۴۷۵۰i = obj;
        this.f۴۷۵۱j = obj2;
        this.f۴۷۵۲k = obj3;
    }
}
