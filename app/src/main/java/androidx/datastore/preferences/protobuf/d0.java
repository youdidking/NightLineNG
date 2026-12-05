package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Comparable f۷۳۳۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۷۳۴۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Z f۷۳۴۱j;

    public d0(Z z3, Comparable comparable, Object obj) {
        this.f۷۳۴۱j = z3;
        this.f۷۳۳۹h = comparable;
        this.f۷۳۴۰i = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f۷۳۳۹h.compareTo(((d0) obj).f۷۳۳۹h);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.f۷۳۳۹h;
        if (comparable == null) {
            zEquals = key == null;
        } else {
            zEquals = comparable.equals(key);
        }
        if (zEquals) {
            Object obj2 = this.f۷۳۴۰i;
            Object value = entry.getValue();
            if (obj2 == null) {
                zEquals2 = value == null;
            } else {
                zEquals2 = obj2.equals(value);
            }
            if (zEquals2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f۷۳۳۹h;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f۷۳۴۰i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f۷۳۳۹h;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f۷۳۴۰i;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f۷۳۴۱j.b();
        Object obj2 = this.f۷۳۴۰i;
        this.f۷۳۴۰i = obj;
        return obj2;
    }

    public final String toString() {
        return this.f۷۳۳۹h + "=" + this.f۷۳۴۰i;
    }
}
