package p۰۵۸r;

import p۰۴۵m2.j;
import p۰۵۹r0.c;
import p۰۵۹r0.g;

/* JADX INFO: renamed from: r.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۶۲w implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۴۱l2.c f۱۰۲۷۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z f۱۰۲۷۸c;

    public C۰۷۶۲w(p۰۴۱l2.c cVar) {
        this.f۱۰۲۷۷b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C۰۷۶۲w) && ((C۰۷۶۲w) obj).f۱۰۲۷۷b == this.f۱۰۲۷۷b;
    }

    @Override // p۰۵۹r0.c
    public final void f(g gVar) {
        Z z3 = (Z) gVar.a(c0.f۱۰۲۲۱a);
        if (j.a(z3, this.f۱۰۲۷۸c)) {
            return;
        }
        this.f۱۰۲۷۸c = z3;
        this.f۱۰۲۷۷b.i(z3);
    }

    public final int hashCode() {
        return this.f۱۰۲۷۷b.hashCode();
    }
}
