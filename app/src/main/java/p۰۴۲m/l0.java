package p۰۴۲m;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements InterfaceC۰۶۳۶z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۹۱۴۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۹۱۴۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC۰۶۳۴x f۹۱۴۲c;

    public l0(int i3, int i4, InterfaceC۰۶۳۴x r3) {
        this.f۹۱۴۰a = i3;
        this.f۹۱۴۱b = i4;
        this.f۹۱۴۲c = r3;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۳l
    public final o0 a(m0 m0Var) {
        return new s0(this.f۹۱۴۰a, this.f۹۱۴۱b, this.f۹۱۴۲c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return l0Var.f۹۱۴۰a == this.f۹۱۴۰a && l0Var.f۹۱۴۱b == this.f۹۱۴۱b && j.a(l0Var.f۹۱۴۲c, this.f۹۱۴۲c);
    }

    public final s0 f(m0 m0Var) {
        return new s0(this.f۹۱۴۰a, this.f۹۱۴۱b, this.f۹۱۴۲c);
    }

    public final int hashCode() {
        return ((this.f۹۱۴۲c.hashCode() + (this.f۹۱۴۰a * 31)) * 31) + this.f۹۱۴۱b;
    }

    public l0(int i3, InterfaceC۰۶۳۴x r3, int i4) {
        this((i4 & 1) != 0 ? 300 : i3, 0, (i4 & 4) != 0 ? AbstractC۰۶۳۵y.f۹۱۹۵a : r3);
    }
}
