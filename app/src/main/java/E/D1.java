package E;

import F.C۰۱۵۵s;

/* JADX INFO: loaded from: classes.dex */
public final class D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f۹۲۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۹۲۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۱۵۵s f۹۲۲c;

    public D1(boolean z3, N0.b bVar, E1 e3, p۰۴۱l2.c cVar, boolean z4) {
        this.f۹۲۰a = z3;
        this.f۹۲۱b = z4;
        if (z3 && e3 == E1.f۹۲۹j) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.".toString());
        }
        if (z4 && e3 == E1.f۹۲۷h) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.".toString());
        }
        this.f۹۲۲c = new C۰۱۵۵s(e3, new C0(2, bVar), new A.h(4, bVar), B1.f۹۰۳b, cVar);
    }

    public static Object a(D1 d3, E1 e3, c2.d dVar) throws Throwable {
        Object objB = androidx.compose.material3.internal.a.b(d3.f۹۲۲c, e3, d3.f۹۲۲c.f۲۰۴۵j.h(), dVar);
        return objB == p۰۱۱d2.a.f۸۰۵۰h ? objB : Y1.n.f۶۷۷۲a;
    }

    public final Object b(c2.d dVar) throws Throwable {
        if (!(!this.f۹۲۱b)) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.".toString());
        }
        Object objA = a(this, E1.f۹۲۷h, dVar);
        return objA == p۰۱۱d2.a.f۸۰۵۰h ? objA : Y1.n.f۶۷۷۲a;
    }

    public final boolean c() {
        return this.f۹۲۲c.f۲۰۴۲g.getValue() != E1.f۹۲۷h;
    }

    public final Object d(c2.d dVar) throws Throwable {
        if (!(!this.f۹۲۰a)) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.".toString());
        }
        Object objA = a(this, E1.f۹۲۹j, dVar);
        return objA == p۰۱۱d2.a.f۸۰۵۰h ? objA : Y1.n.f۶۷۷۲a;
    }
}
