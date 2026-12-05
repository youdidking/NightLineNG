package p۰۶۰r2;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f۱۰۳۰۸k = new d(1, 0, 1);

    public final boolean b(int i3) {
        return this.f۱۰۳۰۱h <= i3 && i3 <= this.f۱۰۳۰۲i;
    }

    @Override // p۰۶۰r2.b
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (this.f۱۰۳۰۱h == dVar.f۱۰۳۰۱h) {
                    if (this.f۱۰۳۰۲i == dVar.f۱۰۳۰۲i) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // p۰۶۰r2.b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f۱۰۳۰۱h * 31) + this.f۱۰۳۰۲i;
    }

    @Override // p۰۶۰r2.b
    public final boolean isEmpty() {
        return this.f۱۰۳۰۱h > this.f۱۰۳۰۲i;
    }

    @Override // p۰۶۰r2.b
    public final String toString() {
        return this.f۱۰۳۰۱h + ".." + this.f۱۰۳۰۲i;
    }
}
