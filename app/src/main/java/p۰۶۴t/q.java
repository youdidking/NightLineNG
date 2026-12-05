package p۰۶۴t;

import B.H;
import E.C۰۱۰۳o;
import Q.c;
import java.util.LinkedHashMap;
import p۰۴۱l2.a;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۶۱s.i;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f۱۰۹۷۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f۱۰۹۷۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f۱۰۹۷۵c = new LinkedHashMap();

    public q(c cVar, H h3) {
        this.f۱۰۹۷۳a = cVar;
        this.f۱۰۹۷۴b = h3;
    }

    public final e a(Object obj, int i3, Object obj2) {
        P.a aVar;
        LinkedHashMap linkedHashMap = this.f۱۰۹۷۵c;
        p pVar = (p) linkedHashMap.get(obj);
        if (pVar != null && pVar.f۱۰۹۷۰c == i3 && j.a(pVar.f۱۰۹۶۹b, obj2)) {
            e eVar = pVar.f۱۰۹۷۱d;
            if (eVar != null) {
                return eVar;
            }
            aVar = new P.a(1403994769, new C۰۱۰۳o(pVar.f۱۰۹۷۲e, 9, pVar), true);
        } else {
            pVar = new p(this, i3, obj, obj2);
            linkedHashMap.put(obj, pVar);
            e eVar2 = pVar.f۱۰۹۷۱d;
            if (eVar2 != null) {
                return eVar2;
            }
            aVar = new P.a(1403994769, new C۰۱۰۳o(this, 9, pVar), true);
        }
        pVar.f۱۰۹۷۱d = aVar;
        return aVar;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        p pVar = (p) this.f۱۰۹۷۵c.get(obj);
        if (pVar != null) {
            return pVar.f۱۰۹۶۹b;
        }
        i iVar = (i) this.f۱۰۹۷۴b.invoke();
        int iC = iVar.f۱۰۳۴۱d.c(obj);
        if (iC != -1) {
            return iVar.b(iC);
        }
        return null;
    }
}
