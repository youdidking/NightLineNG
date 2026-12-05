package J1;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۲۰۸a;

    public u(String str) {
        p۰۴۵m2.j.f(str, "message");
        this.f۴۲۰۸a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && p۰۴۵m2.j.a(this.f۴۲۰۸a, ((u) obj).f۴۲۰۸a);
    }

    public final int hashCode() {
        return this.f۴۲۰۸a.hashCode();
    }

    public final String toString() {
        return A.k.k(new StringBuilder("Failed(message="), this.f۴۲۰۸a, ")");
    }
}
