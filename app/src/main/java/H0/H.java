package H0;

import B0.C۰۰۳۴f;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۳۴f f۲۹۴۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f۲۹۴۹b;

    public H(C۰۰۳۴f r3, t tVar) {
        this.f۲۹۴۸a = r3;
        this.f۲۹۴۹b = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return p۰۴۵m2.j.a(this.f۲۹۴۸a, h3.f۲۹۴۸a) && p۰۴۵m2.j.a(this.f۲۹۴۹b, h3.f۲۹۴۹b);
    }

    public final int hashCode() {
        return this.f۲۹۴۹b.hashCode() + (this.f۲۹۴۸a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f۲۹۴۸a) + ", offsetMapping=" + this.f۲۹۴۹b + ')';
    }
}
