package Q;

import G0.C۰۱۷۲l;
import Z1.D;
import Z1.o;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۴۱l2.c f۶۱۶۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f۶۱۶۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f۶۱۶۴c;

    public k(Map map, p۰۴۱l2.c cVar) {
        this.f۶۱۶۲a = cVar;
        this.f۶۱۶۳b = map != null ? D.W(map) : new LinkedHashMap();
        this.f۶۱۶۴c = new LinkedHashMap();
    }

    @Override // Q.j
    public final boolean c(Object obj) {
        return ((Boolean) this.f۶۱۶۲a.i(obj)).booleanValue();
    }

    @Override // Q.j
    public final C۰۱۷۲l d(String str, p۰۴۱l2.a aVar) {
        int length = str.length();
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                z3 = true;
                break;
            }
            if (!p۰۶۷t2.i.g(str.charAt(i3))) {
                break;
            }
            i3++;
        }
        if (!(!z3)) {
            throw new IllegalArgumentException("Registered key is empty or blank".toString());
        }
        LinkedHashMap linkedHashMap = this.f۶۱۶۴c;
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(aVar);
        return new C۰۱۷۲l(this, str, aVar, 7);
    }

    @Override // Q.j
    public final Map e() {
        LinkedHashMap linkedHashMapW = D.W(this.f۶۱۶۳b);
        for (Map.Entry entry : this.f۶۱۶۴c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objInvoke = ((p۰۴۱l2.a) list.get(0)).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!c(objInvoke)) {
                        throw new IllegalStateException(p۰۳۶k0.c.c0(objInvoke).toString());
                    }
                    linkedHashMapW.put(str, o.Q(objInvoke));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i3 = 0; i3 < size; i3++) {
                    Object objInvoke2 = ((p۰۴۱l2.a) list.get(i3)).invoke();
                    if (objInvoke2 != null && !c(objInvoke2)) {
                        throw new IllegalStateException(p۰۳۶k0.c.c0(objInvoke2).toString());
                    }
                    arrayList.add(objInvoke2);
                }
                linkedHashMapW.put(str, arrayList);
            }
        }
        return linkedHashMapW;
    }

    @Override // Q.j
    public final Object f(String str) {
        LinkedHashMap linkedHashMap = this.f۶۱۶۳b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }
}
