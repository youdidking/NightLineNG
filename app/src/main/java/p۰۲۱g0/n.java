package p۰۲۱g0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class n extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۴۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۴۱d;

    public n(float f3, float f4) {
        super(3, false, false);
        this.f۸۲۴۰c = f3;
        this.f۸۲۴۱d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Float.compare(this.f۸۲۴۰c, nVar.f۸۲۴۰c) == 0 && Float.compare(this.f۸۲۴۱d, nVar.f۸۲۴۱d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۴۱d) + (Float.hashCode(this.f۸۲۴۰c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.f۸۲۴۰c);
        sb.append(", y=");
        return k.i(sb, this.f۸۲۴۱d, ')');
    }
}
