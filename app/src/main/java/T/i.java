package T;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۶۴۶۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۶۴۶۳c;

    public i(float f3, float f4) {
        this.f۶۴۶۲b = f3;
        this.f۶۴۶۳c = f4;
    }

    @Override // T.d
    public final long a(long j3, long j4, N0.k kVar) {
        float f3 = (((int) (j4 >> 32)) - ((int) (j3 >> 32))) / 2.0f;
        float f4 = (((int) (j4 & 4294967295L)) - ((int) (j3 & 4294967295L))) / 2.0f;
        N0.k kVar2 = N0.k.f۴۶۰۷h;
        float f5 = this.f۶۴۶۲b;
        if (kVar != kVar2) {
            f5 *= -1;
        }
        float f6 = 1;
        return p۰۵۳o2.a.j(Math.round((f5 + f6) * f3), Math.round((f6 + this.f۶۴۶۳c) * f4));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f۶۴۶۲b, iVar.f۶۴۶۲b) == 0 && Float.compare(this.f۶۴۶۳c, iVar.f۶۴۶۳c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۶۴۶۳c) + (Float.hashCode(this.f۶۴۶۲b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f۶۴۶۲b);
        sb.append(", verticalBias=");
        return A.k.i(sb, this.f۶۴۶۳c, ')');
    }
}
