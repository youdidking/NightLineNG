package E;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۹۵۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۴۱l2.f f۹۵۴b;

    public H(K1 k2, P.a aVar) {
        this.f۹۵۳a = k2;
        this.f۹۵۴b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return p۰۴۵m2.j.a(this.f۹۵۳a, h3.f۹۵۳a) && p۰۴۵m2.j.a(this.f۹۵۴b, h3.f۹۵۴b);
    }

    public final int hashCode() {
        Object obj = this.f۹۵۳a;
        return this.f۹۵۴b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f۹۵۳a + ", transition=" + this.f۹۵۴b + ')';
    }
}
