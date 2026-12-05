package H0;

import B0.C۰۰۳۴f;

/* JADX INFO: loaded from: classes.dex */
public final class u implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f۳۰۰۰a = 8226;

    @Override // H0.J
    public final H b(C۰۰۳۴f r5) {
        return new H(new C۰۰۳۴f(p۰۷۱u2.n.r(r5.f۴۶۳a.length(), String.valueOf(this.f۳۰۰۰a)), null, 6), s.f۲۹۹۹a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return this.f۳۰۰۰a == ((u) obj).f۳۰۰۰a;
        }
        return false;
    }

    public final int hashCode() {
        return Character.hashCode(this.f۳۰۰۰a);
    }
}
