package K1;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۴۳۲۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۳۲۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۴۳۲۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۴۳۲۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f۴۳۲۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۴۳۲۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۴۳۲۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۴۳۳۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۴۳۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۴۳۳۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f۴۳۳۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f۴۳۳۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f۴۳۳۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f۴۳۳۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f۴۳۳۷o;

    public l(boolean z3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f۴۳۲۳a = z3;
        this.f۴۳۲۴b = i3;
        this.f۴۳۲۵c = i4;
        this.f۴۳۲۶d = i5;
        this.f۴۳۲۷e = i6;
        this.f۴۳۲۸f = i7;
        this.f۴۳۲۹g = i8;
        this.f۴۳۳۰h = i9;
        this.f۴۳۳۱i = i10;
        this.f۴۳۳۲j = i11;
        this.f۴۳۳۳k = i12;
        this.f۴۳۳۴l = i13;
        this.f۴۳۳۵m = i14;
        this.f۴۳۳۶n = i15;
        this.f۴۳۳۷o = i16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f۴۳۲۳a == lVar.f۴۳۲۳a && this.f۴۳۲۴b == lVar.f۴۳۲۴b && this.f۴۳۲۵c == lVar.f۴۳۲۵c && this.f۴۳۲۶d == lVar.f۴۳۲۶d && this.f۴۳۲۷e == lVar.f۴۳۲۷e && this.f۴۳۲۸f == lVar.f۴۳۲۸f && this.f۴۳۲۹g == lVar.f۴۳۲۹g && this.f۴۳۳۰h == lVar.f۴۳۳۰h && this.f۴۳۳۱i == lVar.f۴۳۳۱i && this.f۴۳۳۲j == lVar.f۴۳۳۲j && this.f۴۳۳۳k == lVar.f۴۳۳۳k && this.f۴۳۳۴l == lVar.f۴۳۳۴l && this.f۴۳۳۵m == lVar.f۴۳۳۵m && this.f۴۳۳۶n == lVar.f۴۳۳۶n && this.f۴۳۳۷o == lVar.f۴۳۳۷o;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۳۳۷o) + AbstractC۰۶۲۱j.a(this.f۴۳۳۶n, AbstractC۰۶۲۱j.a(this.f۴۳۳۵m, AbstractC۰۶۲۱j.a(this.f۴۳۳۴l, AbstractC۰۶۲۱j.a(this.f۴۳۳۳k, AbstractC۰۶۲۱j.a(this.f۴۳۳۲j, AbstractC۰۶۲۱j.a(this.f۴۳۳۱i, AbstractC۰۶۲۱j.a(this.f۴۳۳۰h, AbstractC۰۶۲۱j.a(this.f۴۳۲۹g, AbstractC۰۶۲۱j.a(this.f۴۳۲۸f, AbstractC۰۶۲۱j.a(this.f۴۳۲۷e, AbstractC۰۶۲۱j.a(this.f۴۳۲۶d, AbstractC۰۶۲۱j.a(this.f۴۳۲۵c, AbstractC۰۶۲۱j.a(this.f۴۳۲۴b, Boolean.hashCode(this.f۴۳۲۳a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ClientHelloInfo(isValidCh=" + this.f۴۳۲۳a + ", recordLen=" + this.f۴۳۲۴b + ", cipherSuitesPos=" + this.f۴۳۲۵c + ", cipherSuitesLen=" + this.f۴۳۲۶d + ", extTotalLenPos=" + this.f۴۳۲۷e + ", sniExtPos=" + this.f۴۳۲۸f + ", sniListLenPos=" + this.f۴۳۲۹g + ", sniNameLenPos=" + this.f۴۳۳۰h + ", sniNamePos=" + this.f۴۳۳۱i + ", sniNameLen=" + this.f۴۳۳۲j + ", sniFirstDotPos=" + this.f۴۳۳۳k + ", sniLastDotPos=" + this.f۴۳۳۴l + ", alpnExtPos=" + this.f۴۳۳۵m + ", supVerExtPos=" + this.f۴۳۳۶n + ", keyShareExtPos=" + this.f۴۳۳۷o + ")";
    }
}
