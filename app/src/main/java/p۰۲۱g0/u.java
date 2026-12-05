package p۰۲۱g0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class u extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۶۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۶۷d;

    public u(float f3, float f4) {
        super(3, false, false);
        this.f۸۲۶۶c = f3;
        this.f۸۲۶۷d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Float.compare(this.f۸۲۶۶c, uVar.f۸۲۶۶c) == 0 && Float.compare(this.f۸۲۶۷d, uVar.f۸۲۶۷d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۶۷d) + (Float.hashCode(this.f۸۲۶۶c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.f۸۲۶۶c);
        sb.append(", dy=");
        return k.i(sb, this.f۸۲۶۷d, ')');
    }
}
