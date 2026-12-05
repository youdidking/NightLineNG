package B;

/* JADX INFO: renamed from: B.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۲۰q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۱۹p f۳۳۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۰۱۹p f۳۳۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۳۳۶c;

    public C۰۰۲۰q(C۰۰۱۹p r3, C۰۰۱۹p r4, boolean z3) {
        this.f۳۳۴a = r3;
        this.f۳۳۵b = r4;
        this.f۳۳۶c = z3;
    }

    public static C۰۰۲۰q a(C۰۰۲۰q r3, C۰۰۱۹p r4, C۰۰۱۹p r5, boolean z3, int i3) {
        if ((i3 & 1) != 0) {
            r4 = r3.f۳۳۴a;
        }
        if ((i3 & 2) != 0) {
            r5 = r3.f۳۳۵b;
        }
        r3.getClass();
        return new C۰۰۲۰q(r4, r5, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۰۲۰q)) {
            return false;
        }
        C۰۰۲۰q r5 = (C۰۰۲۰q) obj;
        return p۰۴۵m2.j.a(this.f۳۳۴a, r5.f۳۳۴a) && p۰۴۵m2.j.a(this.f۳۳۵b, r5.f۳۳۵b) && this.f۳۳۶c == r5.f۳۳۶c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۳۳۶c) + ((this.f۳۳۵b.hashCode() + (this.f۳۳۴a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.f۳۳۴a + ", end=" + this.f۳۳۵b + ", handlesCrossed=" + this.f۳۳۶c + ')';
    }
}
