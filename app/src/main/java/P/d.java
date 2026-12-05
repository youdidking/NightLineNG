package P;

import H.AbstractC۰۲۰۹r0;
import H.b1;
import M.i;
import M.n;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractMap implements Map, p۰۴۹n2.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public O.b f۶۱۱۹h = new O.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f۶۱۲۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f۶۱۲۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۶۱۲۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۶۱۲۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f۶۱۲۴m;

    public d(e eVar) {
        this.f۶۱۲۰i = eVar.f۴۴۴۵h;
        this.f۶۱۲۳l = eVar.f۴۴۴۶i;
        this.f۶۱۲۴m = eVar;
    }

    public final e a() {
        n nVar = this.f۶۱۲۰i;
        e eVar = this.f۶۱۲۴m;
        if (nVar != eVar.f۴۴۴۵h) {
            this.f۶۱۱۹h = new O.b();
            eVar = new e(this.f۶۱۲۰i, this.f۶۱۲۳l);
        }
        this.f۶۱۲۴m = eVar;
        return eVar;
    }

    public final boolean b(Object obj) {
        return this.f۶۱۲۰i.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object c(Object obj) {
        return this.f۶۱۲۰i.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f۶۱۲۰i = n.f۴۴۶۶e;
        e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC۰۲۰۹r0) {
            return b((AbstractC۰۲۰۹r0) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof b1) {
            return super.containsValue((b1) obj);
        }
        return false;
    }

    public final Object d(Object obj) {
        this.f۶۱۲۱j = null;
        n nVarN = this.f۶۱۲۰i.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (nVarN == null) {
            nVarN = n.f۴۴۶۶e;
        }
        this.f۶۱۲۰i = nVarN;
        return this.f۶۱۲۱j;
    }

    public final void e(int i3) {
        this.f۶۱۲۳l = i3;
        this.f۶۱۲۲k++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new M.f(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC۰۲۰۹r0) {
            return (b1) c((AbstractC۰۲۰۹r0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC۰۲۰۹r0) ? obj2 : (b1) super.getOrDefault((AbstractC۰۲۰۹r0) obj, (b1) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new M.f(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f۶۱۲۱j = null;
        this.f۶۱۲۰i = this.f۶۱۲۰i.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f۶۱۲۱j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        M.c cVarA = null;
        M.c cVar = map instanceof M.c ? (M.c) map : null;
        if (cVar == null) {
            d dVar = map instanceof d ? (d) map : null;
            if (dVar != null) {
                cVarA = dVar.a();
            }
        } else {
            cVarA = cVar;
        }
        if (cVarA == null) {
            super.putAll(map);
            return;
        }
        O.a aVar = new O.a();
        aVar.f۴۷۰۶a = 0;
        int i3 = this.f۶۱۲۳l;
        n nVar = this.f۶۱۲۰i;
        n nVar2 = cVarA.f۴۴۴۵h;
        j.d(nVar2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f۶۱۲۰i = nVar.m(nVar2, 0, aVar, this);
        int i4 = (cVarA.f۴۴۴۶i + i3) - aVar.f۴۷۰۶a;
        if (i3 != i4) {
            e(i4);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC۰۲۰۹r0) {
            return (b1) d((AbstractC۰۲۰۹r0) obj);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f۶۱۲۳l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new i(this);
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i3 = this.f۶۱۲۳l;
        n nVarO = this.f۶۱۲۰i.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (nVarO == null) {
            nVarO = n.f۴۴۶۶e;
        }
        this.f۶۱۲۰i = nVarO;
        return i3 != this.f۶۱۲۳l;
    }
}
