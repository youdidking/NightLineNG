package p۰۸۸z0;

import Y1.c;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p۰۳۸l.H;
import p۰۴۹n2.a;
import p۰۶۵t0.M;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Iterable, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f۱۲۳۸۹h = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۱۲۳۹۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۱۲۳۹۱j;

    public final Object b(t tVar) {
        Object obj = this.f۱۲۳۸۹h.get(tVar);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + tVar + " - consider getOrElse or getOrNull");
    }

    public final void c(t tVar, Object obj) {
        boolean z3 = obj instanceof a;
        LinkedHashMap linkedHashMap = this.f۱۲۳۸۹h;
        if (!z3 || !linkedHashMap.containsKey(tVar)) {
            linkedHashMap.put(tVar, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(tVar);
        p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        a aVar = (a) obj2;
        a aVar2 = (a) obj;
        String str = aVar2.f۱۲۳۴۷a;
        if (str == null) {
            str = aVar.f۱۲۳۴۷a;
        }
        c cVar = aVar2.f۱۲۳۴۸b;
        if (cVar == null) {
            cVar = aVar.f۱۲۳۴۸b;
        }
        linkedHashMap.put(tVar, new a(str, cVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return p۰۴۵m2.j.a(this.f۱۲۳۸۹h, jVar.f۱۲۳۸۹h) && this.f۱۲۳۹۰i == jVar.f۱۲۳۹۰i && this.f۱۲۳۹۱j == jVar.f۱۲۳۹۱j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۱۲۳۹۱j) + H.c(this.f۱۲۳۸۹h.hashCode() * 31, 31, this.f۱۲۳۹۰i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f۱۲۳۸۹h.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f۱۲۳۹۰i) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f۱۲۳۹۱j) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f۱۲۳۸۹h.entrySet()) {
            t tVar = (t) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(tVar.f۱۲۴۵۰a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return M.A(this) + "{ " + ((Object) sb) + " }";
    }
}
