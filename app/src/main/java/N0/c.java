package N0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f۴۵۹۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f۴۵۹۳i;

    public c(float f3, float f4) {
        this.f۴۵۹۲h = f3;
        this.f۴۵۹۳i = f4;
    }

    @Override // N0.b
    public final float b() {
        return this.f۴۵۹۲h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f۴۵۹۲h, cVar.f۴۵۹۲h) == 0 && Float.compare(this.f۴۵۹۳i, cVar.f۴۵۹۳i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۴۵۹۳i) + (Float.hashCode(this.f۴۵۹۲h) * 31);
    }

    @Override // N0.b
    public final float r() {
        return this.f۴۵۹۳i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f۴۵۹۲h);
        sb.append(", fontScale=");
        return A.k.i(sb, this.f۴۵۹۳i, ')');
    }
}
