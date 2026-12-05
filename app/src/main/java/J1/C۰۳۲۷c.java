package J1;

/* JADX INFO: renamed from: J1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۲۷c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۱۲۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۱۲۵b;

    public C۰۳۲۷c(String str, int i3) {
        this.f۴۱۲۴a = str;
        this.f۴۱۲۵b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۳۲۷c)) {
            return false;
        }
        C۰۳۲۷c r5 = (C۰۳۲۷c) obj;
        return p۰۴۵m2.j.a(this.f۴۱۲۴a, r5.f۴۱۲۴a) && this.f۴۱۲۵b == r5.f۴۱۲۵b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۱۲۵b) + (this.f۴۱۲۴a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb;
        String str;
        String str2 = this.f۴۱۲۴a;
        boolean z3 = p۰۷۱u2.g.z(str2, ':');
        int i3 = this.f۴۱۲۵b;
        if (z3) {
            sb = new StringBuilder("[");
            sb.append(str2);
            str = "]:";
        } else {
            sb = new StringBuilder();
            sb.append(str2);
            str = ":";
        }
        sb.append(str);
        sb.append(i3);
        return sb.toString();
    }
}
