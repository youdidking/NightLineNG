package K2;

import B.X;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f۴۳۴۹n = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public R2.a f۴۳۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۴۳۵۸i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f۴۳۶۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final X f۴۳۶۲m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f۴۳۵۰a = new EnumMap(S2.e.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f۴۳۵۱b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f۴۳۵۲c = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۴۳۵۹j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۴۳۶۰k = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f۴۳۵۳d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f۴۳۵۴e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f۴۳۵۵f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f۴۳۵۶g = new ArrayList();

    public c(X x3) {
        HashMap map = new HashMap();
        this.f۴۳۶۱l = map;
        new HashMap();
        this.f۴۳۵۸i = false;
        map.put(SortedMap.class, new H2.d(SortedMap.class, S2.i.f۶۴۲۱g, TreeMap.class));
        map.put(SortedSet.class, new H2.d(SortedSet.class, S2.i.f۶۴۱۹e, TreeSet.class));
        this.f۴۳۶۲m = x3;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    public final Object a(S2.d dVar) {
        boolean zContains;
        d dVar2;
        Object obj;
        Object objB;
        Class cls;
        HashMap map;
        HashMap map2 = this.f۴۳۵۳d;
        if (map2.containsKey(dVar)) {
            return map2.get(dVar);
        }
        HashSet hashSet = this.f۴۳۵۴e;
        if (hashSet.contains(dVar)) {
            throw new J2.b(null, null, "found unconstructable recursive node", dVar.f۶۴۰۳b, null);
        }
        hashSet.add(dVar);
        if (dVar.f۶۴۰۲a.f۶۴۳۵b || !dVar.f۶۴۰۷f || Object.class.equals(dVar.f۶۴۰۵d) || dVar.f۶۴۰۲a.equals(S2.i.f۶۴۲۷m)) {
            S2.i iVar = dVar.f۶۴۰۲a;
            Class cls2 = dVar.f۶۴۰۵d;
            iVar.getClass();
            Set set = (Set) S2.i.f۶۴۳۳s.get(iVar);
            zContains = set != null ? set.contains(cls2) : false;
        } else {
            zContains = true;
        }
        if (!zContains) {
            S2.i iVar2 = dVar.f۶۴۰۲a;
            HashMap map3 = this.f۴۳۵۱b;
            d dVar3 = (d) map3.get(iVar2);
            if (dVar3 == null) {
                HashMap map4 = this.f۴۳۵۲c;
                Iterator it = map4.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = map3.get(null);
                        break;
                    }
                    String str = (String) it.next();
                    if (iVar2.f۶۴۳۴a.startsWith(str)) {
                        obj = map4.get(str);
                        break;
                    }
                }
            } else {
                dVar2 = dVar3;
            }
            if (map2.containsKey(dVar)) {
                objB = map2.get(dVar);
            } else {
                objB = dVar2.b(dVar);
            }
            cls = dVar.f۶۴۰۵d;
            map = this.f۴۳۶۱l;
            if (map.containsKey(cls)) {
                ((H2.d) map.get(cls)).getClass();
            }
            map2.put(dVar, objB);
            hashSet.remove(dVar);
            if (dVar.f۶۴۰۶e) {
                dVar2.a(dVar, objB);
            }
            return objB;
        }
        obj = this.f۴۳۵۰a.get(dVar.a());
        dVar2 = (d) obj;
        if (map2.containsKey(dVar)) {
            objB = map2.get(dVar);
        } else {
            objB = dVar2.b(dVar);
        }
        cls = dVar.f۶۴۰۵d;
        map = this.f۴۳۶۱l;
        if (map.containsKey(cls)) {
            ((H2.d) map.get(cls)).getClass();
        }
        map2.put(dVar, objB);
        hashSet.remove(dVar);
        if (dVar.f۶۴۰۶e) {
            dVar2.a(dVar, objB);
        }
        return objB;
    }

    public final void b() {
        ArrayList<b> arrayList = this.f۴۳۵۵f;
        if (!arrayList.isEmpty()) {
            for (b bVar : arrayList) {
                b bVar2 = (b) bVar.f۴۳۴۸b;
                ((Map) bVar.f۴۳۴۷a).put(bVar2.f۴۳۴۷a, bVar2.f۴۳۴۸b);
            }
            arrayList.clear();
        }
        ArrayList<b> arrayList2 = this.f۴۳۵۶g;
        if (arrayList2.isEmpty()) {
            return;
        }
        for (b bVar3 : arrayList2) {
            ((Set) bVar3.f۴۳۴۷a).add(bVar3.f۴۳۴۸b);
        }
        arrayList2.clear();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    public final Object c(Class cls, S2.d dVar) {
        Object objNewInstance;
        try {
            Class<?> cls2 = dVar.f۶۴۰۵d;
            HashMap map = this.f۴۳۶۱l;
            if (map.containsKey(cls2)) {
                H2.d dVar2 = (H2.d) map.get(cls2);
                Class cls3 = dVar2.f۳۳۳۱b;
                if (cls3 != null) {
                    try {
                        Constructor declaredConstructor = cls3.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                        objNewInstance = declaredConstructor.newInstance(null);
                    } catch (Exception e3) {
                        String localizedMessage = e3.getLocalizedMessage();
                        X x3 = H2.d.f۳۳۲۹d;
                        x3.getClass();
                        ((Logger) x3.f۲۳۱h).log(Q2.a.f۶۲۵۸i.f۶۲۶۰h, localizedMessage);
                        dVar2.f۳۳۳۱b = null;
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        return objNewInstance;
                    }
                } else {
                    objNewInstance = null;
                    if (objNewInstance != null) {
                        return objNewInstance;
                    }
                }
            }
            if (!cls.isAssignableFrom(cls2) || Modifier.isAbstract(cls2.getModifiers())) {
                return f۴۳۴۹n;
            }
            Constructor<?> declaredConstructor2 = cls2.getDeclaredConstructor(null);
            declaredConstructor2.setAccessible(true);
            return declaredConstructor2.newInstance(null);
        } catch (Exception e4) {
            throw new L2.b(e4);
        }
    }
}
