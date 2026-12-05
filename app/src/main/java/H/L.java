package H;

/* JADX INFO: loaded from: classes.dex */
public final class L implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC۰۱۸۲d0 f۲۶۶۰a;

    public L(C۰۱۹۸l0 r3) {
        this.f۲۶۶۰a = r3;
    }

    @Override // H.b1
    public final Object a(InterfaceC۰۲۰۶p0 r3) {
        return this.f۲۶۶۰a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L) && p۰۴۵m2.j.a(this.f۲۶۶۰a, ((L) obj).f۲۶۶۰a);
    }

    public final int hashCode() {
        return this.f۲۶۶۰a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f۲۶۶۰a + ')';
    }
}
