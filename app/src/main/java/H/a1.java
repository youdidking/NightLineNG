package H;

/* JADX INFO: loaded from: classes.dex */
public final class a1 implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۲۷۳۵a;

    public a1(Object obj) {
        this.f۲۷۳۵a = obj;
    }

    @Override // H.b1
    public final Object a(InterfaceC۰۲۰۶p0 r3) {
        return this.f۲۷۳۵a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && p۰۴۵m2.j.a(this.f۲۷۳۵a, ((a1) obj).f۲۷۳۵a);
    }

    public final int hashCode() {
        Object obj = this.f۲۷۳۵a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f۲۷۳۵a + ')';
    }
}
