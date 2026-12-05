package Z1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class D extends X.k {
    public static Object Q(Object obj, Map map) {
        p۰۴۵m2.j.f(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int R(int i3) {
        if (i3 < 0) {
            return i3;
        }
        if (i3 < 3) {
            return i3 + 1;
        }
        if (i3 < 1073741824) {
            return (int) ((i3 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map S(Y1.g... gVarArr) {
        if (gVarArr.length <= 0) {
            return x.f۶۸۷۸h;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(R(gVarArr.length));
        T(linkedHashMap, gVarArr);
        return linkedHashMap;
    }

    public static final void T(HashMap map, Y1.g[] gVarArr) {
        for (Y1.g gVar : gVarArr) {
            map.put(gVar.f۶۷۶۱h, gVar.f۶۷۶۲i);
        }
    }

    public static Map U(ArrayList arrayList) {
        x xVar = x.f۶۸۷۸h;
        int size = arrayList.size();
        if (size == 0) {
            return xVar;
        }
        if (size == 1) {
            Y1.g gVar = (Y1.g) arrayList.get(0);
            p۰۴۵m2.j.f(gVar, "pair");
            Map mapSingletonMap = Collections.singletonMap(gVar.f۶۷۶۱h, gVar.f۶۷۶۲i);
            p۰۴۵m2.j.e(mapSingletonMap, "singletonMap(...)");
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(R(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Y1.g gVar2 = (Y1.g) it.next();
            linkedHashMap.put(gVar2.f۶۷۶۱h, gVar2.f۶۷۶۲i);
        }
        return linkedHashMap;
    }

    public static Map V(Map map) {
        p۰۴۵m2.j.f(map, "<this>");
        int size = map.size();
        if (size == 0) {
            return x.f۶۸۷۸h;
        }
        if (size != 1) {
            return W(map);
        }
        p۰۴۵m2.j.f(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        p۰۴۵m2.j.e(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    public static LinkedHashMap W(Map map) {
        p۰۴۵m2.j.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
