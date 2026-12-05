package N0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f۴۶۰۱e = new i(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۶۰۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۶۰۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۴۶۰۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۴۶۰۵d;

    public i(int i3, int i4, int i5, int i6) {
        this.f۴۶۰۲a = i3;
        this.f۴۶۰۳b = i4;
        this.f۴۶۰۴c = i5;
        this.f۴۶۰۵d = i6;
    }

    public final int a() {
        return this.f۴۶۰۵d - this.f۴۶۰۳b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f۴۶۰۲a == iVar.f۴۶۰۲a && this.f۴۶۰۳b == iVar.f۴۶۰۳b && this.f۴۶۰۴c == iVar.f۴۶۰۴c && this.f۴۶۰۵d == iVar.f۴۶۰۵d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۶۰۵d) + AbstractC۰۶۲۱j.a(this.f۴۶۰۴c, AbstractC۰۶۲۱j.a(this.f۴۶۰۳b, Integer.hashCode(this.f۴۶۰۲a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.f۴۶۰۲a);
        sb.append(", ");
        sb.append(this.f۴۶۰۳b);
        sb.append(", ");
        sb.append(this.f۴۶۰۴c);
        sb.append(", ");
        return A.k.j(sb, this.f۴۶۰۵d, ')');
    }
}
