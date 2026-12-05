package K1;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۳۰۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۳۰۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f۴۳۰۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۴۳۰۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۴۳۰۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۴۳۰۵f;

    public j(String str, int i3, f fVar, int i4, int i5, boolean z3) {
        this.f۴۳۰۰a = str;
        this.f۴۳۰۱b = i3;
        this.f۴۳۰۲c = fVar;
        this.f۴۳۰۳d = i4;
        this.f۴۳۰۴e = i5;
        this.f۴۳۰۵f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return p۰۴۵m2.j.a(this.f۴۳۰۰a, jVar.f۴۳۰۰a) && this.f۴۳۰۱b == jVar.f۴۳۰۱b && p۰۴۵m2.j.a(this.f۴۳۰۲c, jVar.f۴۳۰۲c) && this.f۴۳۰۳d == jVar.f۴۳۰۳d && this.f۴۳۰۴e == jVar.f۴۳۰۴e && this.f۴۳۰۵f == jVar.f۴۳۰۵f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۴۳۰۵f) + AbstractC۰۶۲۱j.a(this.f۴۳۰۴e, AbstractC۰۶۲۱j.a(this.f۴۳۰۳d, (this.f۴۳۰۲c.hashCode() + AbstractC۰۶۲۱j.a(this.f۴۳۰۱b, this.f۴۳۰۰a.hashCode() * 31, 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "RouteConfig(remoteHost=" + this.f۴۳۰۰a + ", remotePort=" + this.f۴۳۰۱b + ", vector=" + this.f۴۳۰۲c + ", customStride=" + this.f۴۳۰۳d + ", jitterBytes=" + this.f۴۳۰۴e + ", rawPassthrough=" + this.f۴۳۰۵f + ")";
    }
}
