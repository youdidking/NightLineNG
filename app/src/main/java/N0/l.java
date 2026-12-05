package N0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements O0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۴۶۱۰a;

    public l(float f3) {
        this.f۴۶۱۰a = f3;
    }

    @Override // O0.a
    public final float a(float f3) {
        return f3 / this.f۴۶۱۰a;
    }

    @Override // O0.a
    public final float b(float f3) {
        return f3 * this.f۴۶۱۰a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Float.compare(this.f۴۶۱۰a, ((l) obj).f۴۶۱۰a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۴۶۱۰a);
    }

    public final String toString() {
        return A.k.i(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f۴۶۱۰a, ')');
    }
}
