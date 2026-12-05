package p۰۶۰r2;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۱۰۲۹۹a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۱۰۳۰۰b = 0.0f;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            float f3 = this.f۱۰۲۹۹a;
            float f4 = this.f۱۰۳۰۰b;
            if (f3 > f4) {
                a aVar = (a) obj;
                if (aVar.f۱۰۲۹۹a <= aVar.f۱۰۳۰۰b) {
                }
                return true;
            }
            a aVar2 = (a) obj;
            if (f3 == aVar2.f۱۰۲۹۹a && f4 == aVar2.f۱۰۳۰۰b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        float f3 = this.f۱۰۲۹۹a;
        float f4 = this.f۱۰۳۰۰b;
        if (f3 > f4) {
            return -1;
        }
        return (Float.hashCode(f3) * 31) + Float.hashCode(f4);
    }

    public final String toString() {
        return this.f۱۰۲۹۹a + ".." + this.f۱۰۳۰۰b;
    }
}
