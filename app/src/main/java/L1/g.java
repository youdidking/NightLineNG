package L1;

import A.k;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۴۳۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۴۴۳۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f۴۴۳۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۴۴۳۳d;

    public g(String str, String str2, String str3, String str4) {
        this.f۴۴۳۰a = str;
        this.f۴۴۳۱b = str2;
        this.f۴۴۳۲c = str3;
        this.f۴۴۳۳d = str4;
    }

    public final String a() {
        return this.f۴۴۳۰a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return j.a(this.f۴۴۳۰a, gVar.f۴۴۳۰a) && j.a(this.f۴۴۳۱b, gVar.f۴۴۳۱b) && j.a(this.f۴۴۳۲c, gVar.f۴۴۳۲c) && j.a(this.f۴۴۳۳d, gVar.f۴۴۳۳d);
    }

    public final int hashCode() {
        return this.f۴۴۳۳d.hashCode() + k.b(k.b(this.f۴۴۳۰a.hashCode() * 31, 31, this.f۴۴۳۱b), 31, this.f۴۴۳۲c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InitialState(documentJson=");
        sb.append(this.f۴۴۳۰a);
        sb.append(", firstUserUuid=");
        sb.append(this.f۴۴۳۱b);
        sb.append(", firstUserSubToken=");
        sb.append(this.f۴۴۳۲c);
        sb.append(", firstUserTrojanPassword=");
        return k.k(sb, this.f۴۴۳۳d, ")");
    }
}
