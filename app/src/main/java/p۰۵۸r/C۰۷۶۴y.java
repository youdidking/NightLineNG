package p۰۵۸r;

import N0.b;
import N0.k;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: r.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۶۴y implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f۱۰۲۸۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f۱۰۲۸۱b;

    public C۰۷۶۴y(Z z3, Z z4) {
        this.f۱۰۲۸۰a = z3;
        this.f۱۰۲۸۱b = z4;
    }

    @Override // p۰۵۸r.Z
    public final int a(b bVar) {
        int iA = this.f۱۰۲۸۰a.a(bVar) - this.f۱۰۲۸۱b.a(bVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // p۰۵۸r.Z
    public final int b(b bVar, k kVar) {
        int iB = this.f۱۰۲۸۰a.b(bVar, kVar) - this.f۱۰۲۸۱b.b(bVar, kVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // p۰۵۸r.Z
    public final int c(b bVar, k kVar) {
        int iC = this.f۱۰۲۸۰a.c(bVar, kVar) - this.f۱۰۲۸۱b.c(bVar, kVar);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // p۰۵۸r.Z
    public final int d(b bVar) {
        int iD = this.f۱۰۲۸۰a.d(bVar) - this.f۱۰۲۸۱b.d(bVar);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۷۶۴y)) {
            return false;
        }
        C۰۷۶۴y r5 = (C۰۷۶۴y) obj;
        return j.a(r5.f۱۰۲۸۰a, this.f۱۰۲۸۰a) && j.a(r5.f۱۰۲۸۱b, this.f۱۰۲۸۱b);
    }

    public final int hashCode() {
        return this.f۱۰۲۸۱b.hashCode() + (this.f۱۰۲۸۰a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f۱۰۲۸۰a + " - " + this.f۱۰۲۸۱b + ')';
    }
}
