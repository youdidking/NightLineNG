package I1;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f۳۶۰۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f۳۶۰۷b;

    public V(BigInteger bigInteger, BigInteger bigInteger2) {
        p۰۴۵m2.j.f(bigInteger, "x");
        p۰۴۵m2.j.f(bigInteger2, "y");
        this.f۳۶۰۶a = bigInteger;
        this.f۳۶۰۷b = bigInteger2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v3 = (V) obj;
        return p۰۴۵m2.j.a(this.f۳۶۰۶a, v3.f۳۶۰۶a) && p۰۴۵m2.j.a(this.f۳۶۰۷b, v3.f۳۶۰۷b);
    }

    public final int hashCode() {
        return this.f۳۶۰۷b.hashCode() + (this.f۳۶۰۶a.hashCode() * 31);
    }

    public final String toString() {
        return "AffinePoint(x=" + this.f۳۶۰۶a + ", y=" + this.f۳۶۰۷b + ")";
    }
}
