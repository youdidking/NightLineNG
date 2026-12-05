package I1;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: I1.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۸۶l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۳۷۵۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۳۷۵۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K1.f f۳۷۵۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۳۷۵۴d;

    public C۰۲۸۶l0(String str, int i3, K1.f fVar, int i4) {
        p۰۴۵m2.j.f(str, "remoteHost");
        p۰۴۵m2.j.f(fVar, "vector");
        this.f۳۷۵۱a = str;
        this.f۳۷۵۲b = i3;
        this.f۳۷۵۳c = fVar;
        this.f۳۷۵۴d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۸۶l0)) {
            return false;
        }
        C۰۲۸۶l0 r5 = (C۰۲۸۶l0) obj;
        return p۰۴۵m2.j.a(this.f۳۷۵۱a, r5.f۳۷۵۱a) && this.f۳۷۵۲b == r5.f۳۷۵۲b && p۰۴۵m2.j.a(this.f۳۷۵۳c, r5.f۳۷۵۳c) && this.f۳۷۵۴d == r5.f۳۷۵۴d;
    }

    public final int hashCode() {
        return Integer.hashCode(20) + AbstractC۰۶۲۱j.a(this.f۳۷۵۴d, (this.f۳۷۵۳c.hashCode() + AbstractC۰۶۲۱j.a(this.f۳۷۵۲b, this.f۳۷۵۱a.hashCode() * 31, 31)) * 31, 31);
    }

    public final String toString() {
        return "AlanBridgeParams(remoteHost=" + this.f۳۷۵۱a + ", remotePort=" + this.f۳۷۵۲b + ", vector=" + this.f۳۷۵۳c + ", customStride=" + this.f۳۷۵۴d + ", jitterBytes=20)";
    }
}
