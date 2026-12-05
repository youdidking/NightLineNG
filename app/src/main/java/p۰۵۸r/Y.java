package p۰۵۸r;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import N0.b;
import N0.k;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class Y implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۱۰۱۸۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۱۸۳b;

    public Y(F f3, String str) {
        this.f۱۰۱۸۲a = str;
        this.f۱۰۱۸۳b = C۰۱۸۱d.O(f3, X.f۲۷۲۶m);
    }

    @Override // p۰۵۸r.Z
    public final int a(b bVar) {
        return e().f۱۰۱۴۲b;
    }

    @Override // p۰۵۸r.Z
    public final int b(b bVar, k kVar) {
        return e().f۱۰۱۴۱a;
    }

    @Override // p۰۵۸r.Z
    public final int c(b bVar, k kVar) {
        return e().f۱۰۱۴۳c;
    }

    @Override // p۰۵۸r.Z
    public final int d(b bVar) {
        return e().f۱۰۱۴۴d;
    }

    public final F e() {
        return (F) this.f۱۰۱۸۳b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Y) {
            return j.a(e(), ((Y) obj).e());
        }
        return false;
    }

    public final void f(F f3) {
        this.f۱۰۱۸۳b.setValue(f3);
    }

    public final int hashCode() {
        return this.f۱۰۱۸۲a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f۱۰۱۸۲a);
        sb.append("(left=");
        sb.append(e().f۱۰۱۴۱a);
        sb.append(", top=");
        sb.append(e().f۱۰۱۴۲b);
        sb.append(", right=");
        sb.append(e().f۱۰۱۴۳c);
        sb.append(", bottom=");
        return A.k.j(sb, e().f۱۰۱۴۴d, ')');
    }
}
