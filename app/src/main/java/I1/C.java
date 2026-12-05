package I1;

/* JADX INFO: loaded from: classes.dex */
public final class C implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۴۱۴a;

    public C(String str) {
        p۰۴۵m2.j.f(str, "message");
        this.f۳۴۱۴a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C) && p۰۴۵m2.j.a(this.f۳۴۱۴a, ((C) obj).f۳۴۱۴a);
    }

    public final int hashCode() {
        return this.f۳۴۱۴a.hashCode();
    }

    public final String toString() {
        return A.k.k(new StringBuilder("Error(message="), this.f۳۴۱۴a, ")");
    }
}
