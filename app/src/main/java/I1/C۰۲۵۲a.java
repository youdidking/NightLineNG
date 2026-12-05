package I1;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: I1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۵۲a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۳۶۵۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۳۶۵۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۳۶۵۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۳۶۵۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۳۶۵۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f۳۶۵۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f۳۶۵۸g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۳۶۵۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f۳۶۶۰i;

    public C۰۲۵۲a(int i3, int i4, int i5, int i6, int i7, String str, String str2, String str3, String str4) {
        this.f۳۶۵۲a = i3;
        this.f۳۶۵۳b = i4;
        this.f۳۶۵۴c = i5;
        this.f۳۶۵۵d = i6;
        this.f۳۶۵۶e = i7;
        this.f۳۶۵۷f = str;
        this.f۳۶۵۸g = str2;
        this.f۳۶۵۹h = str3;
        this.f۳۶۶۰i = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۵۲a)) {
            return false;
        }
        C۰۲۵۲a r5 = (C۰۲۵۲a) obj;
        return this.f۳۶۵۲a == r5.f۳۶۵۲a && this.f۳۶۵۳b == r5.f۳۶۵۳b && this.f۳۶۵۴c == r5.f۳۶۵۴c && this.f۳۶۵۵d == r5.f۳۶۵۵d && this.f۳۶۵۶e == r5.f۳۶۵۶e && p۰۴۵m2.j.a(this.f۳۶۵۷f, r5.f۳۶۵۷f) && p۰۴۵m2.j.a(this.f۳۶۵۸g, r5.f۳۶۵۸g) && p۰۴۵m2.j.a(this.f۳۶۵۹h, r5.f۳۶۵۹h) && p۰۴۵m2.j.a(this.f۳۶۶۰i, r5.f۳۶۶۰i);
    }

    public final int hashCode() {
        return this.f۳۶۶۰i.hashCode() + A.k.b(A.k.b(A.k.b(AbstractC۰۶۲۱j.a(this.f۳۶۵۶e, AbstractC۰۶۲۱j.a(this.f۳۶۵۵d, AbstractC۰۶۲۱j.a(this.f۳۶۵۴c, AbstractC۰۶۲۱j.a(this.f۳۶۵۳b, Integer.hashCode(this.f۳۶۵۲a) * 31, 31), 31), 31), 31), 31, this.f۳۶۵۷f), 31, this.f۳۶۵۸g), 31, this.f۳۶۵۹h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AmneziaWgParams(jc=");
        sb.append(this.f۳۶۵۲a);
        sb.append(", jmin=");
        sb.append(this.f۳۶۵۳b);
        sb.append(", jmax=");
        sb.append(this.f۳۶۵۴c);
        sb.append(", s1=");
        sb.append(this.f۳۶۵۵d);
        sb.append(", s2=");
        sb.append(this.f۳۶۵۶e);
        sb.append(", h1=");
        sb.append(this.f۳۶۵۷f);
        sb.append(", h2=");
        sb.append(this.f۳۶۵۸g);
        sb.append(", h3=");
        sb.append(this.f۳۶۵۹h);
        sb.append(", h4=");
        return A.k.k(sb, this.f۳۶۶۰i, ")");
    }
}
