package E;

import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public final class K1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L1 f۱۰۱۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC۰۸۶۴f f۱۰۱۳b;

    public K1(L1 l3, C۰۸۶۵g r3) {
        this.f۱۰۱۲a = l3;
        this.f۱۰۱۳b = r3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || K1.class != obj.getClass()) {
            return false;
        }
        K1 k2 = (K1) obj;
        return p۰۴۵m2.j.a(this.f۱۰۱۲a, k2.f۱۰۱۲a) && p۰۴۵m2.j.a(this.f۱۰۱۳b, k2.f۱۰۱۳b);
    }

    public final int hashCode() {
        return this.f۱۰۱۳b.hashCode() + (this.f۱۰۱۲a.hashCode() * 31);
    }
}
