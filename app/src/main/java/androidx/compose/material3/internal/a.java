package androidx.compose.material3.internal;

import F.C۰۱۴۰c;
import F.C۰۱۴۱d;
import F.C۰۱۴۲e;
import F.C۰۱۴۵h;
import F.C۰۱۵۵s;
import T.q;
import Y1.n;
import c2.d;
import p۰۴۱l2.e;
import p۰۴۶n.Z;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p۰۴۱l2.a aVar, e eVar, d dVar) throws Throwable {
        C۰۱۴۲e r3;
        if (dVar instanceof C۰۱۴۲e) {
            r3 = (C۰۱۴۲e) dVar;
            int i3 = r3.f۱۹۹۲i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۱۹۹۲i = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۱۴۲e(dVar);
            }
        } else {
            r3 = new C۰۱۴۲e(dVar);
        }
        Object obj = r3.f۱۹۹۱h;
        p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۱۹۹۲i;
        try {
            if (i4 == 0) {
                Y0.d.T(obj);
                C۰۱۴۵h r6 = new C۰۱۴۵h(aVar, eVar, null);
                r3.f۱۹۹۲i = 1;
                if (AbstractC۰۸۸۳z.e(r6, r3) == aVar2) {
                    return aVar2;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
        } catch (C۰۱۴۰c unused) {
        }
        return n.f۶۷۷۲a;
    }

    public static final Object b(C۰۱۵۵s r3, Object obj, float f3, d dVar) throws Throwable {
        Object objA = r3.a(obj, Z.f۹۳۸۵h, new C۰۱۴۱d(r3, f3, null), dVar);
        return objA == p۰۱۱d2.a.f۸۰۵۰h ? objA : n.f۶۷۷۲a;
    }

    public static final q c(q qVar, C۰۱۵۵s r3, e eVar) {
        return qVar.j(new DraggableAnchorsElement(r3, eVar));
    }
}
