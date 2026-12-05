package T;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۶۴۶۰a;

    public g(float f3) {
        this.f۶۴۶۰a = f3;
    }

    @Override // T.c
    public final int a(int i3, int i4, N0.k kVar) {
        float f3 = (i4 - i3) / 2.0f;
        N0.k kVar2 = N0.k.f۴۶۰۷h;
        float f4 = this.f۶۴۶۰a;
        if (kVar != kVar2) {
            f4 *= -1;
        }
        return Math.round((1 + f4) * f3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Float.compare(this.f۶۴۶۰a, ((g) obj).f۶۴۶۰a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۶۴۶۰a);
    }

    public final String toString() {
        return A.k.i(new StringBuilder("Horizontal(bias="), this.f۶۴۶۰a, ')');
    }
}
