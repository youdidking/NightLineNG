package A;

import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۷۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f۷۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f۷۳c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f۷۴d = null;

    public l(String str, String str2) {
        this.f۷۱a = str;
        this.f۷۲b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return p۰۴۵m2.j.a(this.f۷۱a, lVar.f۷۱a) && p۰۴۵m2.j.a(this.f۷۲b, lVar.f۷۲b) && this.f۷۳c == lVar.f۷۳c && p۰۴۵m2.j.a(this.f۷۴d, lVar.f۷۴d);
    }

    public final int hashCode() {
        int iC = H.c(k.b(this.f۷۱a.hashCode() * 31, 31, this.f۷۲b), 31, this.f۷۳c);
        e eVar = this.f۷۴d;
        return iC + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f۷۴d + ", isShowingSubstitution=" + this.f۷۳c + ')';
    }
}
