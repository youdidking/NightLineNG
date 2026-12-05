package Q0;

import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۶۱۶۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۶۱۶۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۶۱۶۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۶۱۷۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۶۱۷۱e;

    public A(int i3, boolean z3) {
        this((i3 & 1) != 0 ? false : z3, true, true, 1, true, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        return this.f۶۱۶۷a == a3.f۶۱۶۷a && this.f۶۱۶۸b == a3.f۶۱۶۸b && this.f۶۱۶۹c == a3.f۶۱۶۹c && this.f۶۱۷۰d == a3.f۶۱۷۰d && this.f۶۱۷۱e == a3.f۶۱۷۱e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + H.c(H.c(H.c(H.c(this.f۶۱۶۷a * 31, 31, this.f۶۱۶۸b), 31, this.f۶۱۶۹c), 31, this.f۶۱۷۰d), 31, this.f۶۱۷۱e);
    }

    public A(boolean z3, boolean z4, boolean z5, int i3, boolean z6, boolean z7) {
        H.A a3 = m.f۶۲۱۸a;
        int i4 = !z3 ? 262152 : 262144;
        i4 = i3 == 2 ? i4 | 8192 : i4;
        i4 = z7 ? i4 : i4 | 512;
        boolean z8 = i3 == 1;
        this.f۶۱۶۷a = i4;
        this.f۶۱۶۸b = z8;
        this.f۶۱۶۹c = z4;
        this.f۶۱۷۰d = z5;
        this.f۶۱۷۱e = z6;
    }
}
