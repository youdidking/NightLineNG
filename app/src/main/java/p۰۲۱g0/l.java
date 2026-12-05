package p۰۲۱g0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class l extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۳۷c;

    public l(float f3) {
        super(3, false, false);
        this.f۸۲۳۷c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Float.compare(this.f۸۲۳۷c, ((l) obj).f۸۲۳۷c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۳۷c);
    }

    public final String toString() {
        return k.i(new StringBuilder("HorizontalTo(x="), this.f۸۲۳۷c, ')');
    }
}
