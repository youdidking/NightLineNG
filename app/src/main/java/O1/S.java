package O1;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۵۱۶۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۵۱۶۷b;

    public S(String str, String str2) {
        p۰۴۵m2.j.f(str2, "label");
        this.f۵۱۶۶a = str;
        this.f۵۱۶۷b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s3 = (S) obj;
        return p۰۴۵m2.j.a(this.f۵۱۶۶a, s3.f۵۱۶۶a) && p۰۴۵m2.j.a(this.f۵۱۶۷b, s3.f۵۱۶۷b);
    }

    public final int hashCode() {
        return this.f۵۱۶۷b.hashCode() + (this.f۵۱۶۶a.hashCode() * 31);
    }

    public final String toString() {
        return "AppEntry(pkg=" + this.f۵۱۶۶a + ", label=" + this.f۵۱۶۷b + ")";
    }
}
