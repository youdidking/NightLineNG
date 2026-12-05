package p۰۷۹x;

import B0.G;
import Z.c;
import Z.d;
import p۰۵۶q0.r;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f۱۲۰۳۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f۱۲۰۳۴b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f۱۲۰۳۵c;

    public n0(G g3, r rVar) {
        this.f۱۲۰۳۳a = g3;
        this.f۱۲۰۳۵c = rVar;
    }

    public final long a(long j3) {
        d dVarY;
        r rVar = this.f۱۲۰۳۴b;
        d dVar = d.f۶۷۹۵e;
        if (rVar != null) {
            if (rVar.p()) {
                r rVar2 = this.f۱۲۰۳۵c;
                dVarY = rVar2 != null ? rVar2.Y(rVar, true) : null;
            } else {
                dVarY = dVar;
            }
            if (dVarY != null) {
                dVar = dVarY;
            }
        }
        float fD = c.d(j3);
        float fD2 = dVar.f۶۷۹۶a;
        if (fD >= fD2) {
            float fD3 = c.d(j3);
            fD2 = dVar.f۶۷۹۸c;
            if (fD3 <= fD2) {
                fD2 = c.d(j3);
            }
        }
        float fE = c.e(j3);
        float fE2 = dVar.f۶۷۹۷b;
        if (fE >= fE2) {
            float fE3 = c.e(j3);
            fE2 = dVar.f۶۷۹۹d;
            if (fE3 <= fE2) {
                fE2 = c.e(j3);
            }
        }
        return X.d.g(fD2, fE2);
    }

    public final int b(long j3, boolean z3) {
        if (z3) {
            j3 = a(j3);
        }
        return this.f۱۲۰۳۳a.f۴۲۷b.e(d(j3));
    }

    public final boolean c(long j3) {
        long jD = d(a(j3));
        float fE = c.e(jD);
        G g3 = this.f۱۲۰۳۳a;
        int iC = g3.f۴۲۷b.c(fE);
        return c.d(jD) >= g3.f(iC) && c.d(jD) <= g3.g(iC);
    }

    public final long d(long j3) {
        r rVar;
        r rVar2 = this.f۱۲۰۳۴b;
        if (rVar2 == null) {
            return j3;
        }
        if (!rVar2.p()) {
            rVar2 = null;
        }
        if (rVar2 == null || (rVar = this.f۱۲۰۳۵c) == null) {
            return j3;
        }
        r rVar3 = rVar.p() ? rVar : null;
        return rVar3 == null ? j3 : rVar2.B(rVar3, j3);
    }

    public final long e(long j3) {
        r rVar;
        r rVar2 = this.f۱۲۰۳۴b;
        if (rVar2 == null) {
            return j3;
        }
        if (!rVar2.p()) {
            rVar2 = null;
        }
        if (rVar2 == null || (rVar = this.f۱۲۰۳۵c) == null) {
            return j3;
        }
        r rVar3 = rVar.p() ? rVar : null;
        return rVar3 == null ? j3 : rVar3.B(rVar2, j3);
    }
}
