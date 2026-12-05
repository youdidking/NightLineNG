package p۰۷۷w1;

import A.k;
import java.util.Locale;
import p۰۴۵m2.j;
import p۰۷۱u2.g;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۱۱۶۴۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۱۱۶۴۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۱۱۶۴۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۱۱۶۵۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f۱۱۶۵۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۱۱۶۵۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۱۱۶۵۳g;

    public a(String str, String str2, boolean z3, int i3, String str3, int i4) {
        this.f۱۱۶۴۷a = str;
        this.f۱۱۶۴۸b = str2;
        this.f۱۱۶۴۹c = z3;
        this.f۱۱۶۵۰d = i3;
        this.f۱۱۶۵۱e = str3;
        this.f۱۱۶۵۲f = i4;
        Locale locale = Locale.US;
        j.e(locale, "US");
        String upperCase = str2.toUpperCase(locale);
        j.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        this.f۱۱۶۵۳g = g.y(upperCase, "INT", false) ? 3 : (g.y(upperCase, "CHAR", false) || g.y(upperCase, "CLOB", false) || g.y(upperCase, "TEXT", false)) ? 2 : g.y(upperCase, "BLOB", false) ? 5 : (g.y(upperCase, "REAL", false) || g.y(upperCase, "FLOA", false) || g.y(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f۱۱۶۵۰d != aVar.f۱۱۶۵۰d) {
            return false;
        }
        if (!j.a(this.f۱۱۶۴۷a, aVar.f۱۱۶۴۷a) || this.f۱۱۶۴۹c != aVar.f۱۱۶۴۹c) {
            return false;
        }
        int i3 = aVar.f۱۱۶۵۲f;
        String str = aVar.f۱۱۶۵۱e;
        String str2 = this.f۱۱۶۵۱e;
        int i4 = this.f۱۱۶۵۲f;
        if (i4 == 1 && i3 == 2 && str2 != null && !p۰۶۹u0.a.d(str2, str)) {
            return false;
        }
        if (i4 != 2 || i3 != 1 || str == null || p۰۶۹u0.a.d(str, str2)) {
            return (i4 == 0 || i4 != i3 || (str2 == null ? str == null : p۰۶۹u0.a.d(str2, str))) && this.f۱۱۶۵۳g == aVar.f۱۱۶۵۳g;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f۱۱۶۴۷a.hashCode() * 31) + this.f۱۱۶۵۳g) * 31) + (this.f۱۱۶۴۹c ? 1231 : 1237)) * 31) + this.f۱۱۶۵۰d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.f۱۱۶۴۷a);
        sb.append("', type='");
        sb.append(this.f۱۱۶۴۸b);
        sb.append("', affinity='");
        sb.append(this.f۱۱۶۵۳g);
        sb.append("', notNull=");
        sb.append(this.f۱۱۶۴۹c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.f۱۱۶۵۰d);
        sb.append(", defaultValue='");
        String str = this.f۱۱۶۵۱e;
        if (str == null) {
            str = "undefined";
        }
        return k.k(sb, str, "'}");
    }
}
