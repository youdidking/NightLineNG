package p۰۷۵w;

import N0.b;
import N0.k;
import Z.e;
import Z.f;
import p۰۰۱a0.G;
import p۰۰۱a0.H;
import p۰۰۱a0.I;
import p۰۰۱a0.O;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d implements O {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f۱۱۶۳۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f۱۱۶۴۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f۱۱۶۴۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f۱۱۶۴۲k;

    public d(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f۱۱۶۳۹h = aVar;
        this.f۱۱۶۴۰i = aVar2;
        this.f۱۱۶۴۱j = aVar3;
        this.f۱۱۶۴۲k = aVar4;
    }

    public static d a(d dVar, b bVar, b bVar2, b bVar3, int i3) {
        a aVar = bVar;
        if ((i3 & 1) != 0) {
            aVar = dVar.f۱۱۶۳۹h;
        }
        a aVar2 = dVar.f۱۱۶۴۰i;
        a aVar3 = bVar2;
        if ((i3 & 4) != 0) {
            aVar3 = dVar.f۱۱۶۴۱j;
        }
        dVar.getClass();
        return new d(aVar, aVar2, aVar3, bVar3);
    }

    @Override // p۰۰۱a0.O
    public final I b(long j3, k kVar, b bVar) {
        float fA = this.f۱۱۶۳۹h.a(j3, bVar);
        float fA2 = this.f۱۱۶۴۰i.a(j3, bVar);
        float fA3 = this.f۱۱۶۴۱j.a(j3, bVar);
        float fA4 = this.f۱۱۶۴۲k.a(j3, bVar);
        float fC = f.c(j3);
        float f3 = fA + fA4;
        if (f3 > fC) {
            float f4 = fC / f3;
            fA *= f4;
            fA4 *= f4;
        }
        float f5 = fA2 + fA3;
        if (f5 > fC) {
            float f6 = fC / f5;
            fA2 *= f6;
            fA3 *= f6;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new G(X.k.g(0L, j3));
        }
        Z.d dVarG = X.k.g(0L, j3);
        k kVar2 = k.f۴۶۰۷h;
        float f7 = kVar == kVar2 ? fA : fA2;
        long jB = X.k.b(f7, f7);
        if (kVar == kVar2) {
            fA = fA2;
        }
        long jB2 = X.k.b(fA, fA);
        float f8 = kVar == kVar2 ? fA3 : fA4;
        long jB3 = X.k.b(f8, f8);
        if (kVar != kVar2) {
            fA4 = fA3;
        }
        return new H(new e(dVarG.f۶۷۹۶a, dVarG.f۶۷۹۷b, dVarG.f۶۷۹۸c, dVarG.f۶۷۹۹d, jB, jB2, jB3, X.k.b(fA4, fA4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!j.a(this.f۱۱۶۳۹h, dVar.f۱۱۶۳۹h)) {
            return false;
        }
        if (!j.a(this.f۱۱۶۴۰i, dVar.f۱۱۶۴۰i)) {
            return false;
        }
        if (j.a(this.f۱۱۶۴۱j, dVar.f۱۱۶۴۱j)) {
            return j.a(this.f۱۱۶۴۲k, dVar.f۱۱۶۴۲k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۱۱۶۴۲k.hashCode() + ((this.f۱۱۶۴۱j.hashCode() + ((this.f۱۱۶۴۰i.hashCode() + (this.f۱۱۶۳۹h.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f۱۱۶۳۹h + ", topEnd = " + this.f۱۱۶۴۰i + ", bottomEnd = " + this.f۱۱۶۴۱j + ", bottomStart = " + this.f۱۱۶۴۲k + ')';
    }
}
