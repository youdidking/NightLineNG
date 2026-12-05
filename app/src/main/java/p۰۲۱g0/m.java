package p۰۲۱g0;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class m extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۲۳۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۲۳۹d;

    public m(float f3, float f4) {
        super(3, false, false);
        this.f۸۲۳۸c = f3;
        this.f۸۲۳۹d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.compare(this.f۸۲۳۸c, mVar.f۸۲۳۸c) == 0 && Float.compare(this.f۸۲۳۹d, mVar.f۸۲۳۹d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۸۲۳۹d) + (Float.hashCode(this.f۸۲۳۸c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.f۸۲۳۸c);
        sb.append(", y=");
        return k.i(sb, this.f۸۲۳۹d, ')');
    }
}
