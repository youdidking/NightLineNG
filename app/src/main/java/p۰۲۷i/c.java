package p۰۲۷i;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۸۴۸۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۸۴۸۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f۸۴۸۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f۸۴۸۹k;

    public c(Object obj, Object obj2) {
        this.f۸۴۸۶h = obj;
        this.f۸۴۸۷i = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f۸۴۸۶h.equals(cVar.f۸۴۸۶h) && this.f۸۴۸۷i.equals(cVar.f۸۴۸۷i);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f۸۴۸۶h;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f۸۴۸۷i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f۸۴۸۶h.hashCode() ^ this.f۸۴۸۷i.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f۸۴۸۶h + "=" + this.f۸۴۸۷i;
    }
}
