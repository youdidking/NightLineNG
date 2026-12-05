package p۰۵۸r;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۰۱۴۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۰۱۴۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۰۱۴۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۱۰۱۴۴d;

    public F(int i3, int i4, int i5, int i6) {
        this.f۱۰۱۴۱a = i3;
        this.f۱۰۱۴۲b = i4;
        this.f۱۰۱۴۳c = i5;
        this.f۱۰۱۴۴d = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f3 = (F) obj;
        return this.f۱۰۱۴۱a == f3.f۱۰۱۴۱a && this.f۱۰۱۴۲b == f3.f۱۰۱۴۲b && this.f۱۰۱۴۳c == f3.f۱۰۱۴۳c && this.f۱۰۱۴۴d == f3.f۱۰۱۴۴d;
    }

    public final int hashCode() {
        return (((((this.f۱۰۱۴۱a * 31) + this.f۱۰۱۴۲b) * 31) + this.f۱۰۱۴۳c) * 31) + this.f۱۰۱۴۴d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.f۱۰۱۴۱a);
        sb.append(", top=");
        sb.append(this.f۱۰۱۴۲b);
        sb.append(", right=");
        sb.append(this.f۱۰۱۴۳c);
        sb.append(", bottom=");
        return k.j(sb, this.f۱۰۱۴۴d, ')');
    }
}
