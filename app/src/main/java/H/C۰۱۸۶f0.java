package H;

/* JADX INFO: renamed from: H.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۸۶f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۲۷۵۱a;

    public C۰۱۸۶f0(String str) {
        this.f۲۷۵۱a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C۰۱۸۶f0) && p۰۴۵m2.j.a(this.f۲۷۵۱a, ((C۰۱۸۶f0) obj).f۲۷۵۱a);
    }

    public final int hashCode() {
        return this.f۲۷۵۱a.hashCode();
    }

    public final String toString() {
        return "OpaqueKey(key=" + this.f۲۷۵۱a + ')';
    }
}
