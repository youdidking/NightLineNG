package L1;

import A.k;
import p۰۳۸l.H;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۴۱۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۴۴۱۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۴۴۱۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۴۴۲۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f۴۴۲۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f۴۴۲۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f۴۴۲۳g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۴۴۲۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f۴۴۲۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f۴۴۲۶j;

    public e(String str, String str2, String str3, String str4, String str5, String str6, f fVar, boolean z3, String str7, String str8) {
        j.f(str, "origin");
        j.f(str2, "panelUrl");
        j.f(str4, "scriptName");
        j.f(str5, "panelVersion");
        j.f(str6, "bundleSha256");
        j.f(fVar, "target");
        j.f(str7, "firstUserSubToken");
        j.f(str8, "subscriptionUrl");
        this.f۴۴۱۷a = str;
        this.f۴۴۱۸b = str2;
        this.f۴۴۱۹c = str3;
        this.f۴۴۲۰d = str4;
        this.f۴۴۲۱e = str5;
        this.f۴۴۲۲f = str6;
        this.f۴۴۲۳g = fVar;
        this.f۴۴۲۴h = z3;
        this.f۴۴۲۵i = str7;
        this.f۴۴۲۶j = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return j.a(this.f۴۴۱۷a, eVar.f۴۴۱۷a) && j.a(this.f۴۴۱۸b, eVar.f۴۴۱۸b) && j.a(this.f۴۴۱۹c, eVar.f۴۴۱۹c) && j.a(this.f۴۴۲۰d, eVar.f۴۴۲۰d) && j.a(this.f۴۴۲۱e, eVar.f۴۴۲۱e) && j.a(this.f۴۴۲۲f, eVar.f۴۴۲۲f) && this.f۴۴۲۳g == eVar.f۴۴۲۳g && this.f۴۴۲۴h == eVar.f۴۴۲۴h && j.a(this.f۴۴۲۵i, eVar.f۴۴۲۵i) && j.a(this.f۴۴۲۶j, eVar.f۴۴۲۶j);
    }

    public final int hashCode() {
        return this.f۴۴۲۶j.hashCode() + k.b(H.c((this.f۴۴۲۳g.hashCode() + k.b(k.b(k.b(k.b(k.b(this.f۴۴۱۷a.hashCode() * 31, 31, this.f۴۴۱۸b), 31, this.f۴۴۱۹c), 31, this.f۴۴۲۰d), 31, this.f۴۴۲۱e), 31, this.f۴۴۲۲f)) * 31, 31, this.f۴۴۲۴h), 31, this.f۴۴۲۵i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(origin=");
        sb.append(this.f۴۴۱۷a);
        sb.append(", panelUrl=");
        sb.append(this.f۴۴۱۸b);
        sb.append(", adminPassword=");
        sb.append(this.f۴۴۱۹c);
        sb.append(", scriptName=");
        sb.append(this.f۴۴۲۰d);
        sb.append(", panelVersion=");
        sb.append(this.f۴۴۲۱e);
        sb.append(", bundleSha256=");
        sb.append(this.f۴۴۲۲f);
        sb.append(", target=");
        sb.append(this.f۴۴۲۳g);
        sb.append(", verified=");
        sb.append(this.f۴۴۲۴h);
        sb.append(", firstUserSubToken=");
        sb.append(this.f۴۴۲۵i);
        sb.append(", subscriptionUrl=");
        return k.k(sb, this.f۴۴۲۶j, ")");
    }
}
