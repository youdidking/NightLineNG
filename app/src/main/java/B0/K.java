package B0;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۴۳a;

    public K(String str) {
        this.f۴۴۳a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof K) {
            return p۰۴۵m2.j.a(this.f۴۴۳a, ((K) obj).f۴۴۳a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۴۴۳a.hashCode();
    }

    public final String toString() {
        return "UrlAnnotation(url=" + this.f۴۴۳a + ')';
    }
}
