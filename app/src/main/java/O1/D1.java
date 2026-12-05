package O1;

import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۹۰m1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class D1 implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p۰۶۱s.v f۴۷۸۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۷۸۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۷۹۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۲۹۰m1 f۴۷۹۱k;

    public D1(p۰۶۱s.v vVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, C۰۲۹۰m1 r5) {
        this.f۴۷۸۸h = vVar;
        this.f۴۷۸۹i = r3;
        this.f۴۷۹۰j = r4;
        this.f۴۷۹۱k = r5;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۹۰m1 r3;
        Object next;
        float fFloatValue;
        p۰۴۳m0.r rVar = (p۰۴۳m0.r) obj;
        long j3 = ((Z.c) obj2).f۶۷۹۴a;
        p۰۴۵m2.j.f(rVar, "change");
        rVar.a();
        InterfaceC۰۱۸۲d0 r7 = this.f۴۷۸۹i;
        r7.setValue(Float.valueOf(Z.c.e(j3) + p۰۳۶k0.c.v(r7)));
        InterfaceC۰۱۸۲d0 r8 = this.f۴۷۹۰j;
        Iterator it = ((List) r8.getValue()).iterator();
        int i3 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            r3 = this.f۴۷۹۱k;
            if (!zHasNext) {
                i3 = -1;
                break;
            }
            if (p۰۴۵m2.j.a(((C۰۲۹۰m1) it.next()).f۳۷۸۹a, r3.f۳۷۸۹a)) {
                break;
            }
            i3++;
        }
        Iterator it2 = this.f۴۷۸۸h.g().f۱۰۳۹۵j.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!p۰۴۵m2.j.a(((p۰۶۱s.o) next).f۱۰۴۱۲j, r3.f۳۷۸۹a));
        p۰۶۱s.o oVar = (p۰۶۱s.o) next;
        if (i3 >= 0 && oVar != null) {
            float f3 = oVar.f۱۰۴۱۶n;
            float f4 = 2;
            if (((Number) r7.getValue()).floatValue() > f3 / f4 && i3 < Z1.o.R((List) r8.getValue())) {
                ArrayList arrayListA0 = Z1.n.A0((List) r8.getValue());
                int i4 = i3 + 1;
                arrayListA0.set(i3, arrayListA0.get(i4));
                arrayListA0.set(i4, r3);
                r8.setValue(arrayListA0);
                fFloatValue = ((Number) r7.getValue()).floatValue() - f3;
            } else if (((Number) r7.getValue()).floatValue() < (-f3) / f4 && i3 > 0) {
                ArrayList arrayListA1 = Z1.n.A0((List) r8.getValue());
                int i5 = i3 - 1;
                arrayListA1.set(i3, arrayListA1.get(i5));
                arrayListA1.set(i5, r3);
                r8.setValue(arrayListA1);
                fFloatValue = ((Number) r7.getValue()).floatValue() + f3;
            }
            r7.setValue(Float.valueOf(fFloatValue));
        }
        return Y1.n.f۶۷۷۲a;
    }
}
