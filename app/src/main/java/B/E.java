package B;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۷۹x.D f۱۷۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۱۷۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۷۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۱۷۶d;

    public E(p۰۷۹x.D d3, long j3, int i3, boolean z3) {
        this.f۱۷۳a = d3;
        this.f۱۷۴b = j3;
        this.f۱۷۵c = i3;
        this.f۱۷۶d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e3 = (E) obj;
        return this.f۱۷۳a == e3.f۱۷۳a && Z.c.b(this.f۱۷۴b, e3.f۱۷۴b) && this.f۱۷۵c == e3.f۱۷۵c && this.f۱۷۶d == e3.f۱۷۶d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۱۷۶d) + ((AbstractC۰۶۲۱j.c(this.f۱۷۵c) + p۰۳۸l.H.b(this.f۱۷۳a.hashCode() * 31, 31, this.f۱۷۴b)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.f۱۷۳a);
        sb.append(", position=");
        sb.append((Object) Z.c.j(this.f۱۷۴b));
        sb.append(", anchor=");
        int i3 = this.f۱۷۵c;
        if (i3 == 1) {
            str = "Left";
        } else if (i3 != 2) {
            str = i3 != 3 ? "null" : "Right";
        } else {
            str = "Middle";
        }
        sb.append(str);
        sb.append(", visible=");
        sb.append(this.f۱۷۶d);
        sb.append(')');
        return sb.toString();
    }
}
