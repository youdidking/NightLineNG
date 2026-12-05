package p۰۶۲s0;

import p۰۴۵m2.j;
import p۰۵۶q0.I;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements i0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I f۱۰۷۰۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final P f۱۰۷۱۰i;

    public l0(I i3, P p3) {
        this.f۱۰۷۰۹h = i3;
        this.f۱۰۷۱۰i = p3;
    }

    @Override // p۰۶۲s0.i0
    public final boolean R() {
        return this.f۱۰۷۱۰i.w0().p();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return j.a(this.f۱۰۷۰۹h, l0Var.f۱۰۷۰۹h) && j.a(this.f۱۰۷۱۰i, l0Var.f۱۰۷۱۰i);
    }

    public final int hashCode() {
        return this.f۱۰۷۱۰i.hashCode() + (this.f۱۰۷۰۹h.hashCode() * 31);
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.f۱۰۷۰۹h + ", placeable=" + this.f۱۰۷۱۰i + ')';
    }
}
