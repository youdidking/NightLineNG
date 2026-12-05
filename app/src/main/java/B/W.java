package B;

import p۰۷۹x.n0;

/* JADX INFO: loaded from: classes.dex */
public final class W implements p۰۷۹x.X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f۲۲۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f۲۳۰b;

    public W(Z z3, boolean z4) {
        this.f۲۲۹a = z3;
        this.f۲۳۰b = z4;
    }

    @Override // p۰۷۹x.X
    public final void a() {
        Z z3 = this.f۲۲۹a;
        Z.b(z3, null);
        Z.a(z3, null);
        z3.t(true);
    }

    @Override // p۰۷۹x.X
    public final void b() {
        Z z3 = this.f۲۲۹a;
        Z.b(z3, null);
        Z.a(z3, null);
        z3.t(true);
    }

    @Override // p۰۷۹x.X
    public final void d(long j3) {
        Z z3 = this.f۲۲۹a;
        long jH = Z.c.h(z3.f۲۴۸o, j3);
        z3.f۲۴۸o = jH;
        z3.f۲۵۰q.setValue(new Z.c(Z.c.h(z3.f۲۴۶m, jH)));
        H0.A aL = z3.l();
        Z.c cVarI = z3.i();
        p۰۴۵m2.j.c(cVarI);
        r rVar = C۰۰۲۱s.f۳۴۴g;
        Z.c(z3, aL, cVarI.f۶۷۹۴a, false, this.f۲۳۰b, rVar, true);
        z3.t(false);
    }

    @Override // p۰۷۹x.X
    public final void e() {
        n0 n0VarD;
        boolean z3 = this.f۲۳۰b;
        p۰۷۹x.D d3 = z3 ? p۰۷۹x.D.f۱۱۷۸۴i : p۰۷۹x.D.f۱۱۷۸۵j;
        Z z4 = this.f۲۲۹a;
        Z.b(z4, d3);
        long jK = z4.k(z3);
        float f3 = F.f۱۷۷a;
        long jG = X.d.g(Z.c.d(jK), Z.c.e(jK) - 1.0f);
        p۰۷۹x.O o3 = z4.f۲۳۷d;
        if (o3 == null || (n0VarD = o3.d()) == null) {
            return;
        }
        long jE = n0VarD.e(jG);
        z4.f۲۴۶m = jE;
        z4.f۲۵۰q.setValue(new Z.c(jE));
        z4.f۲۴۸o = 0L;
        z4.f۲۵۱r = -1;
        p۰۷۹x.O o4 = z4.f۲۳۷d;
        if (o4 != null) {
            o4.f۱۱۸۳۲q.setValue(Boolean.TRUE);
        }
        z4.t(false);
    }

    @Override // p۰۷۹x.X
    public final void onCancel() {
    }

    @Override // p۰۷۹x.X
    public final void c(long j3) {
    }
}
