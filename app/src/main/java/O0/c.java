package O0;

import F2.n;
import java.util.Arrays;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f۴۷۱۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f۴۷۱۲b;

    public c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero".toString());
        }
        this.f۴۷۱۱a = fArr;
        this.f۴۷۱۲b = fArr2;
    }

    @Override // O0.a
    public final float a(float f3) {
        return n.b(f3, this.f۴۷۱۲b, this.f۴۷۱۱a);
    }

    @Override // O0.a
    public final float b(float f3) {
        return n.b(f3, this.f۴۷۱۱a, this.f۴۷۱۲b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.f۴۷۱۱a, cVar.f۴۷۱۱a) && Arrays.equals(this.f۴۷۱۲b, cVar.f۴۷۱۲b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f۴۷۱۲b) + (Arrays.hashCode(this.f۴۷۱۱a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f۴۷۱۱a);
        j.e(string, "toString(this)");
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.f۴۷۱۲b);
        j.e(string2, "toString(this)");
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}
