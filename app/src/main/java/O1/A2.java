package O1;

import I1.C۰۲۹۰m1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class A2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۴۷۱۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H1.z f۴۷۲۰i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A2(H1.z zVar, c2.d dVar) {
        super(2, dVar);
        this.f۴۷۲۰i = zVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new A2(this.f۴۷۲۰i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۴۷۱۹h;
        H1.z zVar = this.f۴۷۲۰i;
        if (i3 == 0) {
            Y0.d.T(obj);
            H1.H h3 = H1.H.f۳۰۵۰a;
            String str = zVar.f۳۳۰۳a;
            this.f۴۷۱۹h = 1;
            if (h3.c(str, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        p۰۴۱l2.c cVar = I1.E.f۳۴۳۵a;
        String str2 = zVar.f۳۳۰۳a;
        p۰۴۵m2.j.f(str2, "subscriptionId");
        p۰۹۰z2.V v3 = I1.E.f۳۴۳۶b;
        List list = (List) v3.getValue();
        p۰۹۰z2.V v4 = I1.E.f۳۴۳۹e;
        C۰۲۹۰m1 r3 = (C۰۲۹۰m1) Z1.n.g0(((Number) v4.getValue()).intValue(), list);
        String str3 = r3 != null ? r3.f۳۷۸۹a : null;
        Iterable iterable = (Iterable) v3.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            if (!p۰۴۵m2.j.a(((C۰۲۹۰m1) obj2).f۳۸۳۵x0, str2)) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.size() != ((List) v3.getValue()).size()) {
            v3.l(null, arrayList);
            int iS = 0;
            if (!arrayList.isEmpty()) {
                if (str3 == null || arrayList.isEmpty()) {
                    iS = X.k.s(((Number) v4.getValue()).intValue(), 0, Z1.o.R(arrayList));
                    break;
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        iS = X.k.s(((Number) v4.getValue()).intValue(), 0, Z1.o.R(arrayList));
                        break;
                    }
                    if (p۰۴۵m2.j.a(((C۰۲۹۰m1) it.next()).f۳۷۸۹a, str3)) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                iS = -1;
                                break;
                            }
                            if (p۰۴۵m2.j.a(((C۰۲۹۰m1) it2.next()).f۳۷۸۹a, str3)) {
                                break;
                            }
                            iS++;
                        }
                    }
                }
            }
            v4.l(null, Integer.valueOf(iS));
            I1.E.g();
        }
        return Y1.n.f۶۷۷۲a;
    }
}
