package I1;

/* JADX INFO: loaded from: classes.dex */
public final class A implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۴۰۱a;

    public A(String str) {
        this.f۳۴۰۱a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A) && p۰۴۵m2.j.a(this.f۳۴۰۱a, ((A) obj).f۳۴۰۱a);
    }

    public final int hashCode() {
        return this.f۳۴۰۱a.hashCode();
    }

    public final String toString() {
        return A.k.k(new StringBuilder("Connecting(serverName="), this.f۳۴۰۱a, ")");
    }
}
