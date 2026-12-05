package T;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۶۴۶۱a;

    public h(float f3) {
        this.f۶۴۶۱a = f3;
    }

    public final int a(int i3, int i4) {
        return Math.round((1 + this.f۶۴۶۱a) * ((i4 - i3) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Float.compare(this.f۶۴۶۱a, ((h) obj).f۶۴۶۱a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۶۴۶۱a);
    }

    public final String toString() {
        return A.k.i(new StringBuilder("Vertical(bias="), this.f۶۴۶۱a, ')');
    }
}
