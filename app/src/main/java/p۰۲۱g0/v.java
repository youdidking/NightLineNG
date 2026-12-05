package p۰۲۱g0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class v extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۶۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۶۹d;

    public v(float f3, float f4) {
        super(3, false, false);
        this.f۸۲۶۸c = f3;
        this.f۸۲۶۹d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(this.f۸۲۶۸c, vVar.f۸۲۶۸c) == 0 && Float.compare(this.f۸۲۶۹d, vVar.f۸۲۶۹d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۶۹d) + (Float.hashCode(this.f۸۲۶۸c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.f۸۲۶۸c);
        sb.append(", dy=");
        return k.i(sb, this.f۸۲۶۹d, ')');
    }
}
