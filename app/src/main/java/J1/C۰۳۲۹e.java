package J1;

/* JADX INFO: renamed from: J1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۲۹e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۱۴۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۴۱۴۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۴۱۴۹c;

    public C۰۳۲۹e(String str, String str2, boolean z3) {
        p۰۴۵m2.j.f(str, "fileName");
        this.f۴۱۴۷a = str;
        this.f۴۱۴۸b = z3;
        this.f۴۱۴۹c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۳۲۹e)) {
            return false;
        }
        C۰۳۲۹e r5 = (C۰۳۲۹e) obj;
        return p۰۴۵m2.j.a(this.f۴۱۴۷a, r5.f۴۱۴۷a) && this.f۴۱۴۸b == r5.f۴۱۴۸b && p۰۴۵m2.j.a(this.f۴۱۴۹c, r5.f۴۱۴۹c);
    }

    public final int hashCode() {
        int iC = p۰۳۸l.H.c(this.f۴۱۴۷a.hashCode() * 31, 31, this.f۴۱۴۸b);
        String str = this.f۴۱۴۹c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileStatus(fileName=");
        sb.append(this.f۴۱۴۷a);
        sb.append(", present=");
        sb.append(this.f۴۱۴۸b);
        sb.append(", deviceId=");
        return A.k.k(sb, this.f۴۱۴۹c, ")");
    }
}
