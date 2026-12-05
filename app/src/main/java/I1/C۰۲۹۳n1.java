package I1;

import android.content.Intent;
import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: I1.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۹۳n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f۳۸۵۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۳۸۵۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۳۸۵۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۳۸۵۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f۳۸۵۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f۳۸۵۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f۳۸۶۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۳۸۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۳۸۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۳۸۶۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f۳۸۶۴k;

    public C۰۲۹۳n1(K k2, String str, String str2, boolean z3, String str3, String str4, String str5, boolean z4, int i3, int i4, String str6) {
        p۰۴۵m2.j.f(k2, "engine");
        this.f۳۸۵۴a = k2;
        this.f۳۸۵۵b = str;
        this.f۳۸۵۶c = str2;
        this.f۳۸۵۷d = z3;
        this.f۳۸۵۸e = str3;
        this.f۳۸۵۹f = str4;
        this.f۳۸۶۰g = str5;
        this.f۳۸۶۱h = z4;
        this.f۳۸۶۲i = i3;
        this.f۳۸۶۳j = i4;
        this.f۳۸۶۴k = str6;
    }

    public final Intent a() {
        Intent intent = new Intent();
        intent.putExtra("engine", this.f۳۸۵۴a.name());
        intent.putExtra("config", this.f۳۸۵۵b);
        intent.putExtra("name", this.f۳۸۵۶c);
        intent.putExtra("proxy_only", this.f۳۸۵۷d);
        String str = this.f۳۸۵۸e;
        if (str != null) {
            intent.putExtra("server_json", str);
        }
        String str2 = this.f۳۸۵۹f;
        if (str2 != null) {
            intent.putExtra("settings_json", str2);
        }
        intent.putExtra("panel_doh_overridden", this.f۳۸۶۱h);
        String str3 = this.f۳۸۶۰g;
        if (str3 != null) {
            intent.putExtra("panel_doh_url", str3);
        }
        intent.putExtra("socks_port", this.f۳۸۶۲i);
        intent.putExtra("http_port", this.f۳۸۶۳j);
        String str4 = this.f۳۸۶۴k;
        if (str4 != null) {
            intent.putExtra("aether_exit_json", str4);
        }
        return intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۹۳n1)) {
            return false;
        }
        C۰۲۹۳n1 r5 = (C۰۲۹۳n1) obj;
        return this.f۳۸۵۴a == r5.f۳۸۵۴a && p۰۴۵m2.j.a(this.f۳۸۵۵b, r5.f۳۸۵۵b) && p۰۴۵m2.j.a(this.f۳۸۵۶c, r5.f۳۸۵۶c) && this.f۳۸۵۷d == r5.f۳۸۵۷d && p۰۴۵m2.j.a(this.f۳۸۵۸e, r5.f۳۸۵۸e) && p۰۴۵m2.j.a(this.f۳۸۵۹f, r5.f۳۸۵۹f) && p۰۴۵m2.j.a(this.f۳۸۶۰g, r5.f۳۸۶۰g) && this.f۳۸۶۱h == r5.f۳۸۶۱h && this.f۳۸۶۲i == r5.f۳۸۶۲i && this.f۳۸۶۳j == r5.f۳۸۶۳j && p۰۴۵m2.j.a(this.f۳۸۶۴k, r5.f۳۸۶۴k);
    }

    public final int hashCode() {
        int iC = p۰۳۸l.H.c(A.k.b(A.k.b(this.f۳۸۵۴a.hashCode() * 31, 31, this.f۳۸۵۵b), 31, this.f۳۸۵۶c), 31, this.f۳۸۵۷d);
        String str = this.f۳۸۵۸e;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f۳۸۵۹f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f۳۸۶۰g;
        int iA = AbstractC۰۶۲۱j.a(this.f۳۸۶۳j, AbstractC۰۶۲۱j.a(this.f۳۸۶۲i, p۰۳۸l.H.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f۳۸۶۱h), 31), 31);
        String str4 = this.f۳۸۶۴k;
        return iA + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionPayload(engine=");
        sb.append(this.f۳۸۵۴a);
        sb.append(", config=");
        sb.append(this.f۳۸۵۵b);
        sb.append(", name=");
        sb.append(this.f۳۸۵۶c);
        sb.append(", proxyOnly=");
        sb.append(this.f۳۸۵۷d);
        sb.append(", serverJson=");
        sb.append(this.f۳۸۵۸e);
        sb.append(", settingsJson=");
        sb.append(this.f۳۸۵۹f);
        sb.append(", panelDohUrl=");
        sb.append(this.f۳۸۶۰g);
        sb.append(", panelDohOverridden=");
        sb.append(this.f۳۸۶۱h);
        sb.append(", socksPort=");
        sb.append(this.f۳۸۶۲i);
        sb.append(", httpPort=");
        sb.append(this.f۳۸۶۳j);
        sb.append(", aetherExitJson=");
        return A.k.k(sb, this.f۳۸۶۴k, ")");
    }
}
