package p۰۳۷k1;

import Y1.g;
import Z1.D;
import Z1.n;
import Z1.p;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p۰۲۹i1.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f۸۷۱۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f۸۷۲۰b;

    public b(Map map, boolean z3) {
        j.f(map, "preferencesMap");
        this.f۸۷۱۹a = map;
        this.f۸۷۲۰b = new a(z3);
    }

    public final Map a() {
        g gVar;
        Set<Map.Entry> setEntrySet = this.f۸۷۱۹a.entrySet();
        int iR = D.R(p.W(setEntrySet));
        if (iR < 16) {
            iR = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iR);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                j.e(bArrCopyOf, "copyOf(this, size)");
                gVar = new g(key, bArrCopyOf);
            } else {
                gVar = new g(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(gVar.f۶۷۶۱h, gVar.f۶۷۶۲i);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        j.e(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }

    public final void b() {
        if (!(!this.f۸۷۲۰b.f۸۴۹۸a.get())) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
        }
    }

    public final Object c(d dVar) {
        j.f(dVar, "key");
        Object obj = this.f۸۷۱۹a.get(dVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        j.e(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    public final void d(d dVar, Object obj) {
        j.f(dVar, "key");
        e(dVar, obj);
    }

    public final void e(d dVar, Object obj) {
        j.f(dVar, "key");
        b();
        Map map = this.f۸۷۱۹a;
        if (obj == null) {
            b();
            map.remove(dVar);
            return;
        }
        if (obj instanceof Set) {
            obj = Collections.unmodifiableSet(n.C0((Set) obj));
            j.e(obj, "unmodifiableSet(set.toSet())");
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            j.e(bArrCopyOf, "copyOf(this, size)");
            map.put(dVar, bArrCopyOf);
            return;
        }
        map.put(dVar, obj);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public final boolean equals(Object obj) {
        boolean zA;
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        Map map = bVar.f۸۷۱۹a;
        Map map2 = this.f۸۷۱۹a;
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        Map map3 = bVar.f۸۷۱۹a;
        if (!map3.isEmpty()) {
            for (Map.Entry entry : map3.entrySet()) {
                Object obj2 = map2.get(entry.getKey());
                if (obj2 != null) {
                    Object value = entry.getValue();
                    if (!(value instanceof byte[])) {
                        zA = j.a(value, obj2);
                    } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                        zA = true;
                    } else {
                        zA = false;
                    }
                } else {
                    zA = false;
                }
                if (!zA) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator it = this.f۸۷۱۹a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return n.k0(this.f۸۷۱۹a.entrySet(), ",\n", "{\n", "\n}", a.f۸۷۱۸i, 24);
    }

    public /* synthetic */ b(boolean z3) {
        this(new LinkedHashMap(), z3);
    }
}
