package p۰۰۱a0;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends AbstractC۰۴۵۹p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۶۹۴۲a;

    public Q(long j3) {
        this.f۶۹۴۲a = j3;
    }

    @Override // p۰۰۱a0.AbstractC۰۴۵۹p
    public final void a(float f3, long j3, C۰۴۵۱h r6) {
        r6.c(1.0f);
        long jB = this.f۶۹۴۲a;
        if (f3 != 1.0f) {
            jB = u.b(u.d(jB) * f3, jB);
        }
        r6.e(jB);
        if (r6.f۶۹۵۹c != null) {
            r6.h(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Q) {
            return u.c(this.f۶۹۴۲a, ((Q) obj).f۶۹۴۲a);
        }
        return false;
    }

    public final int hashCode() {
        int i3 = u.f۶۹۸۳h;
        return Long.hashCode(this.f۶۹۴۲a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) u.i(this.f۶۹۴۲a)) + ')';
    }
}
