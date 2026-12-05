package p۰۲۷i;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class f implements Iterable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f۸۴۹۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f۸۴۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakHashMap f۸۴۹۵j = new WeakHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۸۴۹۶k = 0;

    public c b(Object obj) {
        c cVar = this.f۸۴۹۳h;
        while (cVar != null && !cVar.f۸۴۸۶h.equals(obj)) {
            cVar = cVar.f۸۴۸۸j;
        }
        return cVar;
    }

    public Object c(Object obj) {
        c cVarB = b(obj);
        if (cVarB == null) {
            return null;
        }
        this.f۸۴۹۶k--;
        WeakHashMap weakHashMap = this.f۸۴۹۵j;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(cVarB);
            }
        }
        c cVar = cVarB.f۸۴۸۹k;
        c cVar2 = cVarB.f۸۴۸۸j;
        if (cVar != null) {
            cVar.f۸۴۸۸j = cVar2;
        } else {
            this.f۸۴۹۳h = cVar2;
        }
        c cVar3 = cVarB.f۸۴۸۸j;
        if (cVar3 != null) {
            cVar3.f۸۴۸۹k = cVar;
        } else {
            this.f۸۴۹۴i = cVar;
        }
        cVarB.f۸۴۸۸j = null;
        cVarB.f۸۴۸۹k = null;
        return cVarB.f۸۴۸۷i;
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f۸۴۹۶k != fVar.f۸۴۹۶k) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = fVar.iterator();
        while (true) {
            bVar = (b) it;
            if (!bVar.hasNext()) {
                break;
            }
            b bVar2 = (b) it2;
            if (!bVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            Object next = bVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (bVar.hasNext() || ((b) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) bVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f۸۴۹۳h, this.f۸۴۹۴i, 0);
        this.f۸۴۹۵j.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) bVar.next()).toString());
            if (bVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
