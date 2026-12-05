package K2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۴۳۶۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f۴۳۶۶b;

    public /* synthetic */ h(i iVar, int i3) {
        this.f۴۳۶۵a = i3;
        this.f۴۳۶۶b = iVar;
    }

    @Override // K2.d
    public final void a(S2.d dVar, Object obj) {
        switch (this.f۴۳۶۵a) {
            case 0:
                if (dVar.f۶۴۰۶e) {
                    this.f۴۳۶۶b.e((S2.c) dVar, (Map) obj);
                    return;
                } else {
                    throw new L2.b("Unexpected recursive mapping structure. Node: " + dVar);
                }
            case 1:
                if (!dVar.f۶۴۰۶e) {
                    throw new L2.b("Unexpected recursive sequence structure. Node: " + dVar);
                }
                List list = (List) obj;
                i iVar = this.f۴۳۶۶b;
                iVar.getClass();
                Iterator it = ((S2.h) dVar).f۶۴۱۶g.iterator();
                while (it.hasNext()) {
                    list.add(iVar.a((S2.d) it.next()));
                }
                return;
            default:
                if (dVar.f۶۴۰۶e) {
                    this.f۴۳۶۶b.f((S2.c) dVar, (Set) obj);
                    return;
                } else {
                    throw new L2.b("Unexpected recursive set structure. Node: " + dVar);
                }
        }
    }

    @Override // K2.d
    public final Object b(S2.d dVar) {
        Set linkedHashSet;
        switch (this.f۴۳۶۵a) {
            case 0:
                S2.c cVar = (S2.c) dVar;
                boolean z3 = dVar.f۶۴۰۶e;
                i iVar = this.f۴۳۶۶b;
                if (z3) {
                    int size = cVar.f۶۴۰۰g.size();
                    iVar.getClass();
                    return new LinkedHashMap(size);
                }
                Object objC = iVar.c(Map.class, cVar);
                Map linkedHashMap = objC != c.f۴۳۴۹n ? (Map) objC : new LinkedHashMap(cVar.f۶۴۰۰g.size());
                iVar.e(cVar, linkedHashMap);
                return linkedHashMap;
            case 1:
                S2.h hVar = (S2.h) dVar;
                boolean z4 = dVar.f۶۴۰۶e;
                Object obj = c.f۴۳۴۹n;
                i iVar2 = this.f۴۳۶۶b;
                if (z4) {
                    Object objC2 = iVar2.c(List.class, hVar);
                    return objC2 != obj ? (List) objC2 : new ArrayList(hVar.f۶۴۱۶g.size());
                }
                Object objC3 = iVar2.c(List.class, hVar);
                List list = hVar.f۶۴۱۶g;
                List arrayList = objC3 != obj ? (List) objC3 : new ArrayList(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(iVar2.a((S2.d) it.next()));
                }
                return arrayList;
            default:
                boolean z5 = dVar.f۶۴۰۶e;
                i iVar3 = this.f۴۳۶۶b;
                if (!z5) {
                    S2.c cVar2 = (S2.c) dVar;
                    Object objC4 = iVar3.c(Set.class, cVar2);
                    linkedHashSet = objC4 != c.f۴۳۴۹n ? (Set) objC4 : new LinkedHashSet(cVar2.f۶۴۰۰g.size());
                    iVar3.f(cVar2, linkedHashSet);
                } else {
                    if (iVar3.f۴۳۵۳d.containsKey(dVar)) {
                        return iVar3.f۴۳۵۳d.get(dVar);
                    }
                    linkedHashSet = new LinkedHashSet(((S2.c) dVar).f۶۴۰۰g.size());
                }
                return linkedHashSet;
        }
    }
}
