package H1;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۳۰۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۳۰۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۳۳۰۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f۳۳۰۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f۳۳۰۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f۳۳۰۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f۳۳۰۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f۳۳۱۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f۳۳۱۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f۳۳۱۲j;

    public z(String str, String str2, boolean z3, Long l3, Long l4, Long l5, Long l6, Long l7, String str3, boolean z4) {
        p۰۴۵m2.j.f(str, "id");
        p۰۴۵m2.j.f(str2, "name");
        this.f۳۳۰۳a = str;
        this.f۳۳۰۴b = str2;
        this.f۳۳۰۵c = z3;
        this.f۳۳۰۶d = l3;
        this.f۳۳۰۷e = l4;
        this.f۳۳۰۸f = l5;
        this.f۳۳۰۹g = l6;
        this.f۳۳۱۰h = l7;
        this.f۳۳۱۱i = str3;
        this.f۳۳۱۲j = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return p۰۴۵m2.j.a(this.f۳۳۰۳a, zVar.f۳۳۰۳a) && p۰۴۵m2.j.a(this.f۳۳۰۴b, zVar.f۳۳۰۴b) && this.f۳۳۰۵c == zVar.f۳۳۰۵c && p۰۴۵m2.j.a(this.f۳۳۰۶d, zVar.f۳۳۰۶d) && p۰۴۵m2.j.a(this.f۳۳۰۷e, zVar.f۳۳۰۷e) && p۰۴۵m2.j.a(this.f۳۳۰۸f, zVar.f۳۳۰۸f) && p۰۴۵m2.j.a(this.f۳۳۰۹g, zVar.f۳۳۰۹g) && p۰۴۵m2.j.a(this.f۳۳۱۰h, zVar.f۳۳۱۰h) && p۰۴۵m2.j.a(this.f۳۳۱۱i, zVar.f۳۳۱۱i) && this.f۳۳۱۲j == zVar.f۳۳۱۲j;
    }

    public final int hashCode() {
        int iC = p۰۳۸l.H.c(A.k.b(this.f۳۳۰۳a.hashCode() * 31, 31, this.f۳۳۰۴b), 31, this.f۳۳۰۵c);
        Long l3 = this.f۳۳۰۶d;
        int iHashCode = (iC + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f۳۳۰۷e;
        int iHashCode2 = (iHashCode + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.f۳۳۰۸f;
        int iHashCode3 = (iHashCode2 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.f۳۳۰۹g;
        int iHashCode4 = (iHashCode3 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.f۳۳۱۰h;
        int iHashCode5 = (iHashCode4 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str = this.f۳۳۱۱i;
        return Boolean.hashCode(this.f۳۳۱۲j) + ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Subscription(id=" + this.f۳۳۰۳a + ", name=" + this.f۳۳۰۴b + ", isNightLinePanel=" + this.f۳۳۰۵c + ", lastUpdatedEpochMs=" + this.f۳۳۰۶d + ", infoUploadBytes=" + this.f۳۳۰۷e + ", infoDownloadBytes=" + this.f۳۳۰۸f + ", infoTotalBytes=" + this.f۳۳۰۹g + ", infoExpireEpochSeconds=" + this.f۳۳۱۰h + ", profileTitle=" + this.f۳۳۱۱i + ", inactive=" + this.f۳۳۱۲j + ")";
    }
}
