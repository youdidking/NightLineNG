package p۰۶۴t;

import A.k;

/* JADX INFO: renamed from: t.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۰۶i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۰۹۵۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۰۹۵۵b;

    public C۰۸۰۶i(int i3, int i4) {
        this.f۱۰۹۵۴a = i3;
        this.f۱۰۹۵۵b = i4;
        if (i3 < 0) {
            throw new IllegalArgumentException("negative start index".toString());
        }
        if (i4 < i3) {
            throw new IllegalArgumentException("end index greater than start".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۸۰۶i)) {
            return false;
        }
        C۰۸۰۶i r5 = (C۰۸۰۶i) obj;
        return this.f۱۰۹۵۴a == r5.f۱۰۹۵۴a && this.f۱۰۹۵۵b == r5.f۱۰۹۵۵b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۰۹۵۵b) + (Integer.hashCode(this.f۱۰۹۵۴a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.f۱۰۹۵۴a);
        sb.append(", end=");
        return k.j(sb, this.f۱۰۹۵۵b, ')');
    }
}
