package I1;

/* JADX INFO: loaded from: classes.dex */
public final class R1 implements T1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۵۸۰a;

    public R1(String str) {
        p۰۴۵m2.j.f(str, "message");
        this.f۳۵۸۰a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof R1) && p۰۴۵m2.j.a(this.f۳۵۸۰a, ((R1) obj).f۳۵۸۰a);
    }

    public final int hashCode() {
        return this.f۳۵۸۰a.hashCode();
    }

    public final String toString() {
        return A.k.k(new StringBuilder("Failed(message="), this.f۳۵۸۰a, ")");
    }
}
