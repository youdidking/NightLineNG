package p۰۵۶q0;

import N0.h;
import Z.c;
import Z.d;
import p۰۴۵m2.j;
import p۰۵۳o2.a;
import p۰۶۲s0.Q;
import p۰۶۲s0.b0;

/* JADX INFO: loaded from: classes.dex */
public final class F implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Q f۱۰۰۳۶h;

    public F(Q q3) {
        this.f۱۰۰۳۶h = q3;
    }

    @Override // p۰۵۶q0.r
    public final long B(r rVar, long j3) {
        return b(rVar, j3);
    }

    @Override // p۰۵۶q0.r
    public final void T(r rVar, float[] fArr) {
        this.f۱۰۰۳۶h.f۱۰۵۹۴s.T(rVar, fArr);
    }

    @Override // p۰۵۶q0.r
    public final d Y(r rVar, boolean z3) {
        return this.f۱۰۰۳۶h.f۱۰۵۹۴s.Y(rVar, z3);
    }

    public final long a() {
        Q q3 = this.f۱۰۰۳۶h;
        Q qH = V.h(q3);
        return c.g(b(qH.f۱۰۵۹۷v, 0L), q3.f۱۰۵۹۴s.Y0(qH.f۱۰۵۹۴s, 0L));
    }

    public final long b(r rVar, long j3) {
        boolean z3 = rVar instanceof F;
        Q q3 = this.f۱۰۰۳۶h;
        if (!z3) {
            Q qH = V.h(q3);
            long jB = b(qH.f۱۰۵۹۷v, j3);
            b0 b0Var = qH.f۱۰۵۹۴s;
            b0Var.getClass();
            return c.h(jB, b0Var.Y0(rVar, 0L));
        }
        Q q4 = ((F) rVar).f۱۰۰۳۶h;
        q4.f۱۰۵۹۴s.Z0();
        Q qO0 = q3.f۱۰۵۹۴s.M0(q4.f۱۰۵۹۴s).O0();
        if (qO0 != null) {
            long jB2 = h.b(h.c(q4.H0(qO0, false), a.q0(j3)), q3.H0(qO0, false));
            return X.d.g((int) (jB2 >> 32), (int) (jB2 & 4294967295L));
        }
        Q qH2 = V.h(q4);
        long jC = h.c(h.c(q4.H0(qH2, false), qH2.f۱۰۵۹۵t), a.q0(j3));
        Q qH3 = V.h(q3);
        long jB3 = h.b(jC, h.c(q3.H0(qH3, false), qH3.f۱۰۵۹۵t));
        long jG = X.d.g((int) (jB3 >> 32), (int) (jB3 & 4294967295L));
        b0 b0Var2 = qH3.f۱۰۵۹۴s.f۱۰۶۵۷v;
        j.c(b0Var2);
        b0 b0Var3 = qH2.f۱۰۵۹۴s.f۱۰۶۵۷v;
        j.c(b0Var3);
        return b0Var2.Y0(b0Var3, jG);
    }

    @Override // p۰۵۶q0.r
    public final long d(long j3) {
        return c.h(this.f۱۰۰۳۶h.f۱۰۵۹۴s.d(j3), a());
    }

    @Override // p۰۵۶q0.r
    public final long k(long j3) {
        return this.f۱۰۰۳۶h.f۱۰۵۹۴s.k(c.h(j3, a()));
    }

    @Override // p۰۵۶q0.r
    public final long m(long j3) {
        return c.h(this.f۱۰۰۳۶h.f۱۰۵۹۴s.m(j3), a());
    }

    @Override // p۰۵۶q0.r
    public final boolean p() {
        return this.f۱۰۰۳۶h.f۱۰۵۹۴s.Q0().f۶۴۸۲t;
    }

    @Override // p۰۵۶q0.r
    public final void t(float[] fArr) {
        this.f۱۰۰۳۶h.f۱۰۵۹۴s.t(fArr);
    }

    @Override // p۰۵۶q0.r
    public final r v() {
        Q qO0;
        if (!p()) {
            Y0.d.R("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        b0 b0Var = ((b0) this.f۱۰۰۳۶h.f۱۰۵۹۴s.f۱۰۶۵۴s.C.f۲۸۵۴d).f۱۰۶۵۷v;
        if (b0Var == null || (qO0 = b0Var.O0()) == null) {
            return null;
        }
        return qO0.f۱۰۵۹۷v;
    }

    @Override // p۰۵۶q0.r
    public final long x() {
        Q q3 = this.f۱۰۰۳۶h;
        return p۰۰۰a.a.m(q3.f۱۰۰۴۴h, q3.f۱۰۰۴۵i);
    }

    @Override // p۰۵۶q0.r
    public final long z(long j3) {
        return this.f۱۰۰۳۶h.f۱۰۵۹۴s.z(c.h(j3, a()));
    }
}
