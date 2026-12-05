package M;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements Map.Entry, p۰۴۹n2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۴۴۴۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۴۴۴۱i;

    public a(Object obj, Object obj2) {
        this.f۴۴۴۰h = obj;
        this.f۴۴۴۱i = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && p۰۴۵m2.j.a(entry.getKey(), this.f۴۴۴۰h) && p۰۴۵m2.j.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f۴۴۴۰h;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f۴۴۴۱i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f۴۴۴۰h;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f۴۴۴۰h);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
