package H;

import p۰۵۴p.C۰۶۷۳e;

/* JADX INFO: loaded from: classes.dex */
public final class B implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۴۱l2.c f۲۵۵۹a = C۰۶۷۳e.f۹۸۴۸j;

    @Override // H.b1
    public final Object a(InterfaceC۰۲۰۶p0 r3) {
        return this.f۲۵۵۹a.i(r3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B) && p۰۴۵m2.j.a(this.f۲۵۵۹a, ((B) obj).f۲۵۵۹a);
    }

    public final int hashCode() {
        return this.f۲۵۵۹a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.f۲۵۵۹a + ')';
    }
}
