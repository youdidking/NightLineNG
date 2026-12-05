package p۰۲۱g0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class q extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۵۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۵۱d;

    public q(float f3, float f4) {
        super(1, false, true);
        this.f۸۲۵۰c = f3;
        this.f۸۲۵۱d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f۸۲۵۰c, qVar.f۸۲۵۰c) == 0 && Float.compare(this.f۸۲۵۱d, qVar.f۸۲۵۱d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۵۱d) + (Float.hashCode(this.f۸۲۵۰c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.f۸۲۵۰c);
        sb.append(", y=");
        return k.i(sb, this.f۸۲۵۱d, ')');
    }
}
