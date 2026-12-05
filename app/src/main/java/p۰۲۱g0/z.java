package p۰۲۱g0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class z extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۸۰c;

    public z(float f3) {
        super(3, false, false);
        this.f۸۲۸۰c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Float.compare(this.f۸۲۸۰c, ((z) obj).f۸۲۸۰c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۸۰c);
    }

    public final String toString() {
        return k.i(new StringBuilder("RelativeVerticalTo(dy="), this.f۸۲۸۰c, ')');
    }
}
