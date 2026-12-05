package J1;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC۰۳۳۳i f۴۱۸۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۴۱۸۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۴۱۸۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۴۱۸۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۴۱۸۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f۴۱۸۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f۴۱۹۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۴۱۹۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f۴۱۹۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f۴۱۹۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final EnumC۰۳۲۸d f۴۱۹۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f۴۱۹۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f۴۱۹۶m;

    public /* synthetic */ p() {
        this(EnumC۰۳۳۳i.f۴۱۶۰j, "", "", "", false, "", "", false, "", "", EnumC۰۳۲۸d.CHROME, "", "");
    }

    public static p a(p pVar, EnumC۰۳۳۳i r15, String str, String str2, String str3, boolean z3, String str4, String str5, boolean z4, String str6, String str7, EnumC۰۳۲۸d r25, String str8, String str9, int i3) {
        EnumC۰۳۳۳i r3 = (i3 & 1) != 0 ? pVar.f۴۱۸۴a : r15;
        String str10 = (i3 & 2) != 0 ? pVar.f۴۱۸۵b : str;
        String str11 = (i3 & 4) != 0 ? pVar.f۴۱۸۶c : str2;
        String str12 = (i3 & 8) != 0 ? pVar.f۴۱۸۷d : str3;
        boolean z5 = (i3 & 16) != 0 ? pVar.f۴۱۸۸e : z3;
        String str13 = (i3 & 32) != 0 ? pVar.f۴۱۸۹f : str4;
        String str14 = (i3 & 64) != 0 ? pVar.f۴۱۹۰g : str5;
        boolean z6 = (i3 & 128) != 0 ? pVar.f۴۱۹۱h : z4;
        String str15 = (i3 & 256) != 0 ? pVar.f۴۱۹۲i : str6;
        String str16 = (i3 & 512) != 0 ? pVar.f۴۱۹۳j : str7;
        EnumC۰۳۲۸d r12 = (i3 & 1024) != 0 ? pVar.f۴۱۹۴k : r25;
        String str17 = (i3 & 2048) != 0 ? pVar.f۴۱۹۵l : str8;
        String str18 = (i3 & 4096) != 0 ? pVar.f۴۱۹۶m : str9;
        pVar.getClass();
        p۰۴۵m2.j.f(r3, "kind");
        p۰۴۵m2.j.f(str10, "apiAddress");
        p۰۴۵m2.j.f(str11, "apiSni");
        p۰۴۵m2.j.f(str12, "apiHost");
        p۰۴۵m2.j.f(str13, "fragmentSize");
        p۰۴۵m2.j.f(str14, "fragmentDelay");
        p۰۴۵m2.j.f(str15, "echDns");
        p۰۴۵m2.j.f(str16, "echDomain");
        p۰۴۵m2.j.f(r12, "fingerprint");
        p۰۴۵m2.j.f(str17, "exitNodeName");
        p۰۴۵m2.j.f(str18, "commandOverride");
        return new p(r3, str10, str11, str12, z5, str13, str14, z6, str15, str16, r12, str17, str18);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f۴۱۸۴a == pVar.f۴۱۸۴a && p۰۴۵m2.j.a(this.f۴۱۸۵b, pVar.f۴۱۸۵b) && p۰۴۵m2.j.a(this.f۴۱۸۶c, pVar.f۴۱۸۶c) && p۰۴۵m2.j.a(this.f۴۱۸۷d, pVar.f۴۱۸۷d) && this.f۴۱۸۸e == pVar.f۴۱۸۸e && p۰۴۵m2.j.a(this.f۴۱۸۹f, pVar.f۴۱۸۹f) && p۰۴۵m2.j.a(this.f۴۱۹۰g, pVar.f۴۱۹۰g) && this.f۴۱۹۱h == pVar.f۴۱۹۱h && p۰۴۵m2.j.a(this.f۴۱۹۲i, pVar.f۴۱۹۲i) && p۰۴۵m2.j.a(this.f۴۱۹۳j, pVar.f۴۱۹۳j) && this.f۴۱۹۴k == pVar.f۴۱۹۴k && p۰۴۵m2.j.a(this.f۴۱۹۵l, pVar.f۴۱۹۵l) && p۰۴۵m2.j.a(this.f۴۱۹۶m, pVar.f۴۱۹۶m);
    }

    public final int hashCode() {
        return this.f۴۱۹۶m.hashCode() + A.k.b((this.f۴۱۹۴k.hashCode() + A.k.b(A.k.b(p۰۳۸l.H.c(A.k.b(A.k.b(p۰۳۸l.H.c(A.k.b(A.k.b(A.k.b(this.f۴۱۸۴a.hashCode() * 31, 31, this.f۴۱۸۵b), 31, this.f۴۱۸۶c), 31, this.f۴۱۸۷d), 31, this.f۴۱۸۸e), 31, this.f۴۱۸۹f), 31, this.f۴۱۹۰g), 31, this.f۴۱۹۱h), 31, this.f۴۱۹۲i), 31, this.f۴۱۹۳j)) * 31, 31, this.f۴۱۹۵l);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Settings(kind=");
        sb.append(this.f۴۱۸۴a);
        sb.append(", apiAddress=");
        sb.append(this.f۴۱۸۵b);
        sb.append(", apiSni=");
        sb.append(this.f۴۱۸۶c);
        sb.append(", apiHost=");
        sb.append(this.f۴۱۸۷d);
        sb.append(", fragment=");
        sb.append(this.f۴۱۸۸e);
        sb.append(", fragmentSize=");
        sb.append(this.f۴۱۸۹f);
        sb.append(", fragmentDelay=");
        sb.append(this.f۴۱۹۰g);
        sb.append(", ech=");
        sb.append(this.f۴۱۹۱h);
        sb.append(", echDns=");
        sb.append(this.f۴۱۹۲i);
        sb.append(", echDomain=");
        sb.append(this.f۴۱۹۳j);
        sb.append(", fingerprint=");
        sb.append(this.f۴۱۹۴k);
        sb.append(", exitNodeName=");
        sb.append(this.f۴۱۹۵l);
        sb.append(", commandOverride=");
        return A.k.k(sb, this.f۴۱۹۶m, ")");
    }

    public p(EnumC۰۳۳۳i r3, String str, String str2, String str3, boolean z3, String str4, String str5, boolean z4, String str6, String str7, EnumC۰۳۲۸d r12, String str8, String str9) {
        p۰۴۵m2.j.f(r3, "kind");
        p۰۴۵m2.j.f(str, "apiAddress");
        p۰۴۵m2.j.f(str2, "apiSni");
        p۰۴۵m2.j.f(str3, "apiHost");
        p۰۴۵m2.j.f(str4, "fragmentSize");
        p۰۴۵m2.j.f(str5, "fragmentDelay");
        p۰۴۵m2.j.f(str6, "echDns");
        p۰۴۵m2.j.f(str7, "echDomain");
        p۰۴۵m2.j.f(r12, "fingerprint");
        p۰۴۵m2.j.f(str8, "exitNodeName");
        p۰۴۵m2.j.f(str9, "commandOverride");
        this.f۴۱۸۴a = r3;
        this.f۴۱۸۵b = str;
        this.f۴۱۸۶c = str2;
        this.f۴۱۸۷d = str3;
        this.f۴۱۸۸e = z3;
        this.f۴۱۸۹f = str4;
        this.f۴۱۹۰g = str5;
        this.f۴۱۹۱h = z4;
        this.f۴۱۹۲i = str6;
        this.f۴۱۹۳j = str7;
        this.f۴۱۹۴k = r12;
        this.f۴۱۹۵l = str8;
        this.f۴۱۹۶m = str9;
    }
}
