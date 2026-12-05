package N0;

import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۴۵۹۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f۴۵۹۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O0.a f۴۵۹۶j;

    public d(float f3, float f4, O0.a aVar) {
        this.f۴۵۹۴h = f3;
        this.f۴۵۹۵i = f4;
        this.f۴۵۹۶j = aVar;
    }

    @Override // N0.b
    public final long J(float f3) {
        return p۰۳۶k0.c.q0(this.f۴۵۹۶j.a(f3), 4294967296L);
    }

    @Override // N0.b
    public final float b() {
        return this.f۴۵۹۴h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f۴۵۹۴h, dVar.f۴۵۹۴h) == 0 && Float.compare(this.f۴۵۹۵i, dVar.f۴۵۹۵i) == 0 && p۰۴۵m2.j.a(this.f۴۵۹۶j, dVar.f۴۵۹۶j);
    }

    public final int hashCode() {
        return this.f۴۵۹۶j.hashCode() + H.a(this.f۴۵۹۵i, Float.hashCode(this.f۴۵۹۴h) * 31, 31);
    }

    @Override // N0.b
    public final float n0(long j3) {
        if (n.a(m.b(j3), 4294967296L)) {
            return this.f۴۵۹۶j.b(m.c(j3));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    @Override // N0.b
    public final float r() {
        return this.f۴۵۹۵i;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f۴۵۹۴h + ", fontScale=" + this.f۴۵۹۵i + ", converter=" + this.f۴۵۹۶j + ')';
    }
}
