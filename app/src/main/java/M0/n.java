package M0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f۴۴۹۹c = new n(1.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۴۵۰۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۴۵۰۱b;

    public n(float f3, float f4) {
        this.f۴۵۰۰a = f3;
        this.f۴۵۰۱b = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f۴۵۰۰a == nVar.f۴۵۰۰a && this.f۴۵۰۱b == nVar.f۴۵۰۱b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۴۵۰۱b) + (Float.hashCode(this.f۴۵۰۰a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.f۴۵۰۰a);
        sb.append(", skewX=");
        return A.k.i(sb, this.f۴۵۰۱b, ')');
    }
}
