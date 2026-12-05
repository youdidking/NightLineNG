package E;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class L1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۱۰۲۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۱۰۲۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۱۰۲۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۱۰۲۵d;

    public L1(int i3, String str, String str2, boolean z3) {
        this.f۱۰۲۲a = str;
        this.f۱۰۲۳b = str2;
        this.f۱۰۲۴c = z3;
        this.f۱۰۲۵d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || L1.class != obj.getClass()) {
            return false;
        }
        L1 l3 = (L1) obj;
        return p۰۴۵m2.j.a(this.f۱۰۲۲a, l3.f۱۰۲۲a) && p۰۴۵m2.j.a(this.f۱۰۲۳b, l3.f۱۰۲۳b) && this.f۱۰۲۴c == l3.f۱۰۲۴c && this.f۱۰۲۵d == l3.f۱۰۲۵d;
    }

    public final int hashCode() {
        int iHashCode = this.f۱۰۲۲a.hashCode() * 31;
        String str = this.f۱۰۲۳b;
        return AbstractC۰۶۲۱j.c(this.f۱۰۲۵d) + p۰۳۸l.H.c((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.f۱۰۲۴c);
    }
}
