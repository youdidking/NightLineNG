package p۰۰۲a2;

import java.util.Map;
import p۰۴۵m2.j;
import p۰۴۹n2.a;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Map.Entry, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f۶۹۹۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۷۰۰۰i;

    public d(f fVar, int i3) {
        j.f(fVar, "map");
        this.f۶۹۹۹h = fVar;
        this.f۷۰۰۰i = i3;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (j.a(entry.getKey(), getKey()) && j.a(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f۶۹۹۹h.f۷۰۰۶h[this.f۷۰۰۰i];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.f۶۹۹۹h.f۷۰۰۷i;
        j.c(objArr);
        return objArr[this.f۷۰۰۰i];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        f fVar = this.f۶۹۹۹h;
        fVar.c();
        Object[] objArr = fVar.f۷۰۰۷i;
        if (objArr == null) {
            int length = fVar.f۷۰۰۶h.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            objArr = new Object[length];
            fVar.f۷۰۰۷i = objArr;
        }
        int i3 = this.f۷۰۰۰i;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
