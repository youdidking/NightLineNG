package G0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f۲۳۹۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f۲۳۹۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۲۳۹۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۲۳۹۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f۲۳۹۶e;

    public K(p pVar, z zVar, int i3, int i4, Object obj) {
        this.f۲۳۹۲a = pVar;
        this.f۲۳۹۳b = zVar;
        this.f۲۳۹۴c = i3;
        this.f۲۳۹۵d = i4;
        this.f۲۳۹۶e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k2 = (K) obj;
        return p۰۴۵m2.j.a(this.f۲۳۹۲a, k2.f۲۳۹۲a) && p۰۴۵m2.j.a(this.f۲۳۹۳b, k2.f۲۳۹۳b) && v.a(this.f۲۳۹۴c, k2.f۲۳۹۴c) && w.a(this.f۲۳۹۵d, k2.f۲۳۹۵d) && p۰۴۵m2.j.a(this.f۲۳۹۶e, k2.f۲۳۹۶e);
    }

    public final int hashCode() {
        p pVar = this.f۲۳۹۲a;
        int iA = AbstractC۰۶۲۱j.a(this.f۲۳۹۵d, AbstractC۰۶۲۱j.a(this.f۲۳۹۴c, (((pVar == null ? 0 : pVar.hashCode()) * 31) + this.f۲۳۹۳b.f۲۴۷۰h) * 31, 31), 31);
        Object obj = this.f۲۳۹۶e;
        return iA + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "TypefaceRequest(fontFamily=" + this.f۲۳۹۲a + ", fontWeight=" + this.f۲۳۹۳b + ", fontStyle=" + ((Object) v.b(this.f۲۳۹۴c)) + ", fontSynthesis=" + ((Object) w.b(this.f۲۳۹۵d)) + ", resourceLoaderCacheKey=" + this.f۲۳۹۶e + ')';
    }
}
