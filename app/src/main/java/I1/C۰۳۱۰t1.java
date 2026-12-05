package I1;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: I1.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۱۰t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۹۲۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۹۲۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۳۹۲۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۳۹۲۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f۳۹۲۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f۳۹۲۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f۳۹۲۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۳۹۳۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f۳۹۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f۳۹۳۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f۳۹۳۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f۳۹۳۴l;

    public C۰۳۱۰t1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z3, int i3, String str10) {
        this.f۳۹۲۳a = str;
        this.f۳۹۲۴b = str2;
        this.f۳۹۲۵c = str3;
        this.f۳۹۲۶d = str4;
        this.f۳۹۲۷e = str5;
        this.f۳۹۲۸f = str6;
        this.f۳۹۲۹g = str7;
        this.f۳۹۳۰h = str8;
        this.f۳۹۳۱i = str9;
        this.f۳۹۳۲j = z3;
        this.f۳۹۳۳k = i3;
        this.f۳۹۳۴l = str10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۳۱۰t1)) {
            return false;
        }
        C۰۳۱۰t1 r5 = (C۰۳۱۰t1) obj;
        return p۰۴۵m2.j.a(this.f۳۹۲۳a, r5.f۳۹۲۳a) && p۰۴۵m2.j.a(this.f۳۹۲۴b, r5.f۳۹۲۴b) && p۰۴۵m2.j.a(this.f۳۹۲۵c, r5.f۳۹۲۵c) && p۰۴۵m2.j.a(this.f۳۹۲۶d, r5.f۳۹۲۶d) && p۰۴۵m2.j.a(this.f۳۹۲۷e, r5.f۳۹۲۷e) && p۰۴۵m2.j.a(this.f۳۹۲۸f, r5.f۳۹۲۸f) && p۰۴۵m2.j.a(this.f۳۹۲۹g, r5.f۳۹۲۹g) && p۰۴۵m2.j.a(this.f۳۹۳۰h, r5.f۳۹۳۰h) && p۰۴۵m2.j.a(this.f۳۹۳۱i, r5.f۳۹۳۱i) && this.f۳۹۳۲j == r5.f۳۹۳۲j && this.f۳۹۳۳k == r5.f۳۹۳۳k && p۰۴۵m2.j.a(this.f۳۹۳۴l, r5.f۳۹۳۴l);
    }

    public final int hashCode() {
        return this.f۳۹۳۴l.hashCode() + AbstractC۰۶۲۱j.a(this.f۳۹۳۳k, p۰۳۸l.H.c(A.k.b(A.k.b(A.k.b(A.k.b(A.k.b(A.k.b(A.k.b(A.k.b(this.f۳۹۲۳a.hashCode() * 31, 31, this.f۳۹۲۴b), 31, this.f۳۹۲۵c), 31, this.f۳۹۲۶d), 31, this.f۳۹۲۷e), 31, this.f۳۹۲۸f), 31, this.f۳۹۲۹g), 31, this.f۳۹۳۰h), 31, this.f۳۹۳۱i), 31, this.f۳۹۳۲j), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TlsParams(security=");
        sb.append(this.f۳۹۲۳a);
        sb.append(", realityPublicKey=");
        sb.append(this.f۳۹۲۴b);
        sb.append(", realityShortId=");
        sb.append(this.f۳۹۲۵c);
        sb.append(", spiderX=");
        sb.append(this.f۳۹۲۶d);
        sb.append(", flow=");
        sb.append(this.f۳۹۲۷e);
        sb.append(", fingerprint=");
        sb.append(this.f۳۹۲۸f);
        sb.append(", alpn=");
        sb.append(this.f۳۹۲۹g);
        sb.append(", cipherSuites=");
        sb.append(this.f۳۹۳۰h);
        sb.append(", curvePreferences=");
        sb.append(this.f۳۹۳۱i);
        sb.append(", enableSessionResumption=");
        sb.append(this.f۳۹۳۲j);
        sb.append(", tcpUserTimeout=");
        sb.append(this.f۳۹۳۳k);
        sb.append(", echConfigList=");
        return A.k.k(sb, this.f۳۹۳۴l, ")");
    }
}
