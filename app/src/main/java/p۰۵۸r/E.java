package p۰۵۸r;

import N0.b;
import N0.k;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class E implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f۱۰۱۳۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f۱۰۱۴۰b;

    public E(Z z3, b bVar) {
        this.f۱۰۱۳۹a = z3;
        this.f۱۰۱۴۰b = bVar;
    }

    @Override // p۰۵۸r.M
    public final float a(k kVar) {
        Z z3 = this.f۱۰۱۳۹a;
        b bVar = this.f۱۰۱۴۰b;
        return bVar.l0(z3.c(bVar, kVar));
    }

    @Override // p۰۵۸r.M
    public final float b() {
        Z z3 = this.f۱۰۱۳۹a;
        b bVar = this.f۱۰۱۴۰b;
        return bVar.l0(z3.d(bVar));
    }

    @Override // p۰۵۸r.M
    public final float c(k kVar) {
        Z z3 = this.f۱۰۱۳۹a;
        b bVar = this.f۱۰۱۴۰b;
        return bVar.l0(z3.b(bVar, kVar));
    }

    @Override // p۰۵۸r.M
    public final float d() {
        Z z3 = this.f۱۰۱۳۹a;
        b bVar = this.f۱۰۱۴۰b;
        return bVar.l0(z3.a(bVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e3 = (E) obj;
        return j.a(this.f۱۰۱۳۹a, e3.f۱۰۱۳۹a) && j.a(this.f۱۰۱۴۰b, e3.f۱۰۱۴۰b);
    }

    public final int hashCode() {
        return this.f۱۰۱۴۰b.hashCode() + (this.f۱۰۱۳۹a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f۱۰۱۳۹a + ", density=" + this.f۱۰۱۴۰b + ')';
    }
}
