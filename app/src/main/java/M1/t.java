package M1;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۵۵۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۵۵۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۴۵۵۵c;

    public t(int i3, int i4, String str) {
        this.f۴۵۵۳a = str;
        this.f۴۵۵۴b = i3;
        this.f۴۵۵۵c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return p۰۴۵m2.j.a(this.f۴۵۵۳a, tVar.f۴۵۵۳a) && this.f۴۵۵۴b == tVar.f۴۵۵۴b && this.f۴۵۵۵c == tVar.f۴۵۵۵c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۵۵۵c) + AbstractC۰۶۲۱j.a(this.f۴۵۵۴b, this.f۴۵۵۳a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Tab(route=" + this.f۴۵۵۳a + ", labelRes=" + this.f۴۵۵۴b + ", iconRes=" + this.f۴۵۵۵c + ")";
    }
}
