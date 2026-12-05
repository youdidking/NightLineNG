package I1;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۴۸۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۴۸۵b;

    public H(String str, String str2) {
        this.f۳۴۸۴a = str;
        this.f۳۴۸۵b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return p۰۴۵m2.j.a(this.f۳۴۸۴a, h3.f۳۴۸۴a) && p۰۴۵m2.j.a(this.f۳۴۸۵b, h3.f۳۴۸۵b);
    }

    public final int hashCode() {
        return this.f۳۴۸۵b.hashCode() + (this.f۳۴۸۴a.hashCode() * 31);
    }

    public final String toString() {
        return "LastCrash(timestamp=" + this.f۳۴۸۴a + ", trace=" + this.f۳۴۸۵b + ")";
    }
}
