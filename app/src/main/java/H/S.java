package H;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۲۶۸۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۲۶۸۹b;

    public S(Integer num, Object obj) {
        this.f۲۶۸۸a = num;
        this.f۲۶۸۹b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s3 = (S) obj;
        return p۰۴۵m2.j.a(this.f۲۶۸۸a, s3.f۲۶۸۸a) && p۰۴۵m2.j.a(this.f۲۶۸۹b, s3.f۲۶۸۹b);
    }

    public final int hashCode() {
        int iHashCode;
        Object obj = this.f۲۶۸۸a;
        int iHashCode2 = 0;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        int i3 = iHashCode * 31;
        Object obj2 = this.f۲۶۸۹b;
        if (obj2 instanceof Enum) {
            iHashCode2 = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            iHashCode2 = obj2.hashCode();
        }
        return iHashCode2 + i3;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f۲۶۸۸a + ", right=" + this.f۲۶۸۹b + ')';
    }
}
