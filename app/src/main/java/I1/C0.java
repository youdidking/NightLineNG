package I1;

/* JADX INFO: loaded from: classes.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۴۱۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۴۱۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۳۴۱۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۳۴۱۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f۳۴۱۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f۳۴۲۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f۳۴۲۱g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۳۴۲۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f۳۴۲۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f۳۴۲۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f۳۴۲۵k;

    public C0(String str, String str2, String str3, String str4, long j3, String str5, String str6, String str7, boolean z3, String str8, String str9) {
        this.f۳۴۱۵a = str;
        this.f۳۴۱۶b = str2;
        this.f۳۴۱۷c = str3;
        this.f۳۴۱۸d = str4;
        this.f۳۴۱۹e = j3;
        this.f۳۴۲۰f = str5;
        this.f۳۴۲۱g = str6;
        this.f۳۴۲۲h = str7;
        this.f۳۴۲۳i = z3;
        this.f۳۴۲۴j = str8;
        this.f۳۴۲۵k = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0)) {
            return false;
        }
        C0 c3 = (C0) obj;
        return p۰۴۵m2.j.a(this.f۳۴۱۵a, c3.f۳۴۱۵a) && p۰۴۵m2.j.a(this.f۳۴۱۶b, c3.f۳۴۱۶b) && p۰۴۵m2.j.a(this.f۳۴۱۷c, c3.f۳۴۱۷c) && p۰۴۵m2.j.a(this.f۳۴۱۸d, c3.f۳۴۱۸d) && this.f۳۴۱۹e == c3.f۳۴۱۹e && p۰۴۵m2.j.a(this.f۳۴۲۰f, c3.f۳۴۲۰f) && p۰۴۵m2.j.a(this.f۳۴۲۱g, c3.f۳۴۲۱g) && p۰۴۵m2.j.a(this.f۳۴۲۲h, c3.f۳۴۲۲h) && this.f۳۴۲۳i == c3.f۳۴۲۳i && p۰۴۵m2.j.a(this.f۳۴۲۴j, c3.f۳۴۲۴j) && p۰۴۵m2.j.a(this.f۳۴۲۵k, c3.f۳۴۲۵k);
    }

    public final int hashCode() {
        String str = this.f۳۴۱۵a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f۳۴۱۶b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f۳۴۱۷c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f۳۴۱۸d;
        int iB = p۰۳۸l.H.b((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f۳۴۱۹e);
        String str5 = this.f۳۴۲۰f;
        int iHashCode4 = (iB + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f۳۴۲۱g;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f۳۴۲۲h;
        int iC = p۰۳۸l.H.c((iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.f۳۴۲۳i);
        String str8 = this.f۳۴۲۴j;
        int iHashCode6 = (iC + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f۳۴۲۵k;
        return iHashCode6 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PanelClientInfo(country=");
        sb.append(this.f۳۴۱۵a);
        sb.append(", countryNameEn=");
        sb.append(this.f۳۴۱۶b);
        sb.append(", countryNameFa=");
        sb.append(this.f۳۴۱۷c);
        sb.append(", city=");
        sb.append(this.f۳۴۱۸d);
        sb.append(", asn=");
        sb.append(this.f۳۴۱۹e);
        sb.append(", organisation=");
        sb.append(this.f۳۴۲۰f);
        sb.append(", ispEn=");
        sb.append(this.f۳۴۲۱g);
        sb.append(", ispFa=");
        sb.append(this.f۳۴۲۲h);
        sb.append(", iranIsp=");
        sb.append(this.f۳۴۲۳i);
        sb.append(", colo=");
        sb.append(this.f۳۴۲۴j);
        sb.append(", httpProtocol=");
        return A.k.k(sb, this.f۳۴۲۵k, ")");
    }
}
