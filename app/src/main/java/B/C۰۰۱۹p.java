package B;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: B.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۱۹p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M0.h f۳۳۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۳۳۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۳۳۳c;

    public C۰۰۱۹p(M0.h hVar, int i3, long j3) {
        this.f۳۳۱a = hVar;
        this.f۳۳۲b = i3;
        this.f۳۳۳c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۰۱۹p)) {
            return false;
        }
        C۰۰۱۹p r8 = (C۰۰۱۹p) obj;
        return this.f۳۳۱a == r8.f۳۳۱a && this.f۳۳۲b == r8.f۳۳۲b && this.f۳۳۳c == r8.f۳۳۳c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۳۳۳c) + AbstractC۰۶۲۱j.a(this.f۳۳۲b, this.f۳۳۱a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.f۳۳۱a + ", offset=" + this.f۳۳۲b + ", selectableId=" + this.f۳۳۳c + ')';
    }
}
