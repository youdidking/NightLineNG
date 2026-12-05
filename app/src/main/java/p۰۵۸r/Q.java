package p۰۵۸r;

import p۰۳۸l.H;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f۱۰۱۶۶a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۱۰۱۶۷b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C۰۷۶۳x f۱۰۱۶۸c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q3 = (Q) obj;
        return Float.compare(this.f۱۰۱۶۶a, q3.f۱۰۱۶۶a) == 0 && this.f۱۰۱۶۷b == q3.f۱۰۱۶۷b && j.a(this.f۱۰۱۶۸c, q3.f۱۰۱۶۸c) && j.a(null, null);
    }

    public final int hashCode() {
        int iC = H.c(Float.hashCode(this.f۱۰۱۶۶a) * 31, 31, this.f۱۰۱۶۷b);
        C۰۷۶۳x r3 = this.f۱۰۱۶۸c;
        return (iC + (r3 == null ? 0 : r3.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f۱۰۱۶۶a + ", fill=" + this.f۱۰۱۶۷b + ", crossAxisAlignment=" + this.f۱۰۱۶۸c + ", flowLayoutData=null)";
    }
}
