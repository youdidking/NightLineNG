package B0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f۵۰۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۵۱۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۵۱۱c;

    public r(J0.d dVar, int i3, int i4) {
        this.f۵۰۹a = dVar;
        this.f۵۱۰b = i3;
        this.f۵۱۱c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return p۰۴۵m2.j.a(this.f۵۰۹a, rVar.f۵۰۹a) && this.f۵۱۰b == rVar.f۵۱۰b && this.f۵۱۱c == rVar.f۵۱۱c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۵۱۱c) + AbstractC۰۶۲۱j.a(this.f۵۱۰b, this.f۵۰۹a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.f۵۰۹a);
        sb.append(", startIndex=");
        sb.append(this.f۵۱۰b);
        sb.append(", endIndex=");
        return A.k.j(sb, this.f۵۱۱c, ')');
    }
}
