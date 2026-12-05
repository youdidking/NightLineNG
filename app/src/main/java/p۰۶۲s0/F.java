package p۰۶۲s0;

import X.d;
import Z.c;
import Z1.D;
import java.util.HashMap;
import java.util.Map;
import p۰۰۱a0.M;
import p۰۴۵m2.j;
import p۰۵۶q0.AbstractC۰۷۱۸c;
import p۰۵۶q0.C۰۷۲۹n;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC۰۷۶۷b f۱۰۴۹۹a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f۱۰۵۰۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۱۰۵۰۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۱۰۵۰۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۰۵۰۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۱۰۵۰۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC۰۷۶۷b f۱۰۵۰۶h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۵۰۸j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۱۰۵۰۰b = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f۱۰۵۰۷i = new HashMap();

    public F(InterfaceC۰۷۶۷b r3, int i3) {
        this.f۱۰۵۰۸j = i3;
        this.f۱۰۴۹۹a = r3;
    }

    public static final void a(F f3, C۰۷۲۹n r3, int i3, b0 b0Var) {
        f3.getClass();
        float f4 = i3;
        long jG = d.g(f4, f4);
        while (true) {
            jG = f3.b(b0Var, jG);
            b0Var = b0Var.f۱۰۶۵۷v;
            j.c(b0Var);
            if (b0Var.equals(f3.f۱۰۴۹۹a.G())) {
                break;
            } else if (f3.c(b0Var).containsKey(r3)) {
                float fD = f3.d(b0Var, r3);
                jG = d.g(fD, fD);
            }
        }
        int iRound = Math.round(r3 instanceof C۰۷۲۹n ? c.e(jG) : c.d(jG));
        HashMap map = f3.f۱۰۵۰۷i;
        if (map.containsKey(r3)) {
            int iIntValue = ((Number) D.Q(r3, map)).intValue();
            C۰۷۲۹n r4 = AbstractC۰۷۱۸c.f۱۰۰۶۸a;
            iRound = ((Number) r3.f۱۰۰۹۰a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
        }
        map.put(r3, Integer.valueOf(iRound));
    }

    public final long b(b0 b0Var, long j3) {
        switch (this.f۱۰۵۰۸j) {
            case 0:
                M m3 = b0.f۱۰۶۳۷N;
                return b0Var.j1(j3, true);
            default:
                Q qO0 = b0Var.O0();
                j.c(qO0);
                long j4 = qO0.f۱۰۵۹۵t;
                return c.h(d.g((int) (j4 >> 32), (int) (j4 & 4294967295L)), j3);
        }
    }

    public final Map c(b0 b0Var) {
        switch (this.f۱۰۵۰۸j) {
            case 0:
                return b0Var.z0().i();
            default:
                Q qO0 = b0Var.O0();
                j.c(qO0);
                return qO0.z0().i();
        }
    }

    public final int d(b0 b0Var, C۰۷۲۹n r3) {
        switch (this.f۱۰۵۰۸j) {
            case 0:
                return b0Var.Z(r3);
            default:
                Q qO0 = b0Var.O0();
                j.c(qO0);
                return qO0.Z(r3);
        }
    }

    public final boolean e() {
        return this.f۱۰۵۰۱c || this.f۱۰۵۰۳e || this.f۱۰۵۰۴f || this.f۱۰۵۰۵g;
    }

    public final boolean f() {
        i();
        return this.f۱۰۵۰۶h != null;
    }

    public final void g() {
        this.f۱۰۵۰۰b = true;
        InterfaceC۰۷۶۷b r3 = this.f۱۰۴۹۹a;
        InterfaceC۰۷۶۷b r4 = r3.e();
        if (r4 == null) {
            return;
        }
        if (this.f۱۰۵۰۱c) {
            r4.K();
        } else if (this.f۱۰۵۰۳e || this.f۱۰۵۰۲d) {
            r4.requestLayout();
        }
        if (this.f۱۰۵۰۴f) {
            r3.K();
        }
        if (this.f۱۰۵۰۵g) {
            r3.requestLayout();
        }
        r4.i().g();
    }

    public final void h() {
        HashMap map = this.f۱۰۵۰۷i;
        map.clear();
        C۰۷۶۶a r3 = new C۰۷۶۶a(0, this);
        InterfaceC۰۷۶۷b r4 = this.f۱۰۴۹۹a;
        r4.n(r3);
        map.putAll(c(r4.G()));
        this.f۱۰۵۰۰b = false;
    }

    public final void i() {
        F fI;
        F fI2;
        boolean zE = e();
        InterfaceC۰۷۶۷b r3 = this.f۱۰۴۹۹a;
        if (!zE) {
            InterfaceC۰۷۶۷b r4 = r3.e();
            if (r4 == null) {
                return;
            }
            r3 = r4.i().f۱۰۵۰۶h;
            if (r3 == null || !r3.i().e()) {
                InterfaceC۰۷۶۷b r5 = this.f۱۰۵۰۶h;
                if (r5 == null || r5.i().e()) {
                    return;
                }
                InterfaceC۰۷۶۷b r6 = r5.e();
                if (r6 != null && (fI2 = r6.i()) != null) {
                    fI2.i();
                }
                InterfaceC۰۷۶۷b r7 = r5.e();
                r3 = (r7 == null || (fI = r7.i()) == null) ? null : fI.f۱۰۵۰۶h;
            }
        }
        this.f۱۰۵۰۶h = r3;
    }
}
