package p۰۵۸r;

import N0.b;
import N0.k;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class W implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f۱۰۱۷۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f۱۰۱۷۹b;

    public W(Z z3, Z z4) {
        this.f۱۰۱۷۸a = z3;
        this.f۱۰۱۷۹b = z4;
    }

    @Override // p۰۵۸r.Z
    public final int a(b bVar) {
        return Math.max(this.f۱۰۱۷۸a.a(bVar), this.f۱۰۱۷۹b.a(bVar));
    }

    @Override // p۰۵۸r.Z
    public final int b(b bVar, k kVar) {
        return Math.max(this.f۱۰۱۷۸a.b(bVar, kVar), this.f۱۰۱۷۹b.b(bVar, kVar));
    }

    @Override // p۰۵۸r.Z
    public final int c(b bVar, k kVar) {
        return Math.max(this.f۱۰۱۷۸a.c(bVar, kVar), this.f۱۰۱۷۹b.c(bVar, kVar));
    }

    @Override // p۰۵۸r.Z
    public final int d(b bVar) {
        return Math.max(this.f۱۰۱۷۸a.d(bVar), this.f۱۰۱۷۹b.d(bVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        W w3 = (W) obj;
        return j.a(w3.f۱۰۱۷۸a, this.f۱۰۱۷۸a) && j.a(w3.f۱۰۱۷۹b, this.f۱۰۱۷۹b);
    }

    public final int hashCode() {
        return (this.f۱۰۱۷۹b.hashCode() * 31) + this.f۱۰۱۷۸a.hashCode();
    }

    public final String toString() {
        return "(" + this.f۱۰۱۷۸a + " ∪ " + this.f۱۰۱۷۹b + ')';
    }
}
