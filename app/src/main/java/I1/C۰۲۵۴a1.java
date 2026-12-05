package I1;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: I1.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۵۴a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۳۶۶۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۶۶۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۳۶۶۸c;

    public C۰۲۵۴a1(int i3, String str, String str2) {
        p۰۴۵m2.j.f(str, "username");
        p۰۴۵m2.j.f(str2, "password");
        this.f۳۶۶۶a = i3;
        this.f۳۶۶۷b = str;
        this.f۳۶۶۸c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۵۴a1)) {
            return false;
        }
        C۰۲۵۴a1 r5 = (C۰۲۵۴a1) obj;
        r5.getClass();
        return "127.0.0.1".equals("127.0.0.1") && this.f۳۶۶۶a == r5.f۳۶۶۶a && p۰۴۵m2.j.a(this.f۳۶۶۷b, r5.f۳۶۶۷b) && p۰۴۵m2.j.a(this.f۳۶۶۸c, r5.f۳۶۶۸c);
    }

    public final int hashCode() {
        return this.f۳۶۶۸c.hashCode() + A.k.b(AbstractC۰۶۲۱j.a(this.f۳۶۶۶a, -558695901, 31), 31, this.f۳۶۶۷b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProxyEndpoint(host=127.0.0.1, port=");
        sb.append(this.f۳۶۶۶a);
        sb.append(", username=");
        sb.append(this.f۳۶۶۷b);
        sb.append(", password=");
        return A.k.k(sb, this.f۳۶۶۸c, ")");
    }
}
