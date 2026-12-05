package p۰۶۲s0;

import T.p;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.K;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۰۹d0.b;
import p۰۳۸l.H;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۵۶q0.C۰۷۲۰e;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۶q0.I;
import p۰۵۶q0.P;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: renamed from: s0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۹۰z extends b0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final C۰۴۵۱h f۱۰۷۴۵V;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public InterfaceC۰۷۸۸x f۱۰۷۴۶S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Q f۱۰۷۴۷T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public C۰۷۲۰e f۱۰۷۴۸U;

    static {
        C۰۴۵۱h r3 = K.g();
        int i3 = u.f۶۹۸۳h;
        r3.e(u.f۶۹۸۰e);
        r3.k(1.0f);
        r3.l(1);
        f۱۰۷۴۵V = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C۰۷۹۰z(E e3, InterfaceC۰۷۸۸x r3) {
        super(e3);
        this.f۱۰۷۴۶S = r3;
        this.f۱۰۷۴۷T = e3.f۱۰۴۸۲j != null ? new C۰۷۸۹y(this) : null;
        if ((((p) r3).f۶۴۷۰h.f۶۴۷۲j & 512) == 0) {
            this.f۱۰۷۴۸U = null;
        } else {
            H.g(r3);
            throw null;
        }
    }

    @Override // p۰۵۶q0.G
    public final int A(int i3) {
        if (this.f۱۰۷۴۸U != null) {
            j.c(this.f۱۰۶۵۶u);
            throw null;
        }
        InterfaceC۰۷۸۸x r3 = this.f۱۰۷۴۶S;
        b0 b0Var = this.f۱۰۶۵۶u;
        j.c(b0Var);
        return r3.i(this, b0Var, i3);
    }

    @Override // p۰۶۲s0.b0
    public final void L0() {
        if (this.f۱۰۷۴۷T == null) {
            this.f۱۰۷۴۷T = new C۰۷۸۹y(this);
        }
    }

    @Override // p۰۵۶q0.G
    public final int M(int i3) {
        if (this.f۱۰۷۴۸U != null) {
            j.c(this.f۱۰۶۵۶u);
            throw null;
        }
        InterfaceC۰۷۸۸x r3 = this.f۱۰۷۴۶S;
        b0 b0Var = this.f۱۰۶۵۶u;
        j.c(b0Var);
        return r3.d(this, b0Var, i3);
    }

    @Override // p۰۶۲s0.b0
    public final Q O0() {
        return this.f۱۰۷۴۷T;
    }

    @Override // p۰۶۲s0.b0
    public final p Q0() {
        return ((p) this.f۱۰۷۴۶S).f۶۴۷۰h;
    }

    @Override // p۰۵۶q0.G
    public final int V(int i3) {
        if (this.f۱۰۷۴۸U != null) {
            j.c(this.f۱۰۶۵۶u);
            throw null;
        }
        InterfaceC۰۷۸۸x r3 = this.f۱۰۷۴۶S;
        b0 b0Var = this.f۱۰۶۵۶u;
        j.c(b0Var);
        return r3.g(this, b0Var, i3);
    }

    @Override // p۰۵۶q0.G
    public final P a(long j3) {
        i0(j3);
        C۰۷۲۰e r3 = this.f۱۰۷۴۸U;
        if (r3 == null) {
            InterfaceC۰۷۸۸x r4 = this.f۱۰۷۴۶S;
            b0 b0Var = this.f۱۰۶۵۶u;
            j.c(b0Var);
            g1(r4.h(this, b0Var, j3));
            a1();
            return this;
        }
        Q q3 = r3.f۱۰۰۷۷h.f۱۰۷۴۷T;
        j.c(q3);
        I iZ0 = q3.z0();
        iZ0.f();
        iZ0.h();
        throw null;
    }

    @Override // p۰۵۶q0.G
    public final int c(int i3) {
        if (this.f۱۰۷۴۸U != null) {
            j.c(this.f۱۰۶۵۶u);
            throw null;
        }
        InterfaceC۰۷۸۸x r3 = this.f۱۰۷۴۶S;
        b0 b0Var = this.f۱۰۶۵۶u;
        j.c(b0Var);
        return r3.e(this, b0Var, i3);
    }

    @Override // p۰۶۲s0.b0
    public final void c1(r rVar, b bVar) {
        b0 b0Var = this.f۱۰۶۵۶u;
        j.c(b0Var);
        b0Var.I0(rVar, bVar);
        if (((C۰۸۴۵t) H.a(this.f۱۰۶۵۴s)).getShowLayoutBounds()) {
            J0(rVar, f۱۰۷۴۵V);
        }
    }

    @Override // p۰۶۲s0.b0
    public final void d1(long j3, float f3, b bVar) {
        if (this.f۱۰۶۵۵t) {
            Q qO0 = O0();
            j.c(qO0);
            e1(qO0.f۱۰۵۹۵t, f3, null, bVar);
        } else {
            e1(j3, f3, null, bVar);
        }
        p1();
    }

    @Override // p۰۵۶q0.P
    public final void e0(long j3, float f3, c cVar) {
        b bVar;
        long j4;
        if (this.f۱۰۶۵۵t) {
            Q qO0 = O0();
            j.c(qO0);
            j4 = qO0.f۱۰۵۹۵t;
            bVar = null;
        } else {
            bVar = null;
            j4 = j3;
        }
        e1(j4, f3, cVar, bVar);
        p1();
    }

    @Override // p۰۶۲s0.P
    public final int m0(C۰۷۲۹n r3) {
        Q q3 = this.f۱۰۷۴۷T;
        if (q3 == null) {
            return AbstractC۰۷۷۲g.c(this, r3);
        }
        Integer num = (Integer) q3.f۱۰۵۹۹x.get(r3);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    public final void p1() {
        if (this.f۱۰۵۸۹n) {
            return;
        }
        b1();
        if (this.f۱۰۷۴۸U != null) {
            j.c(this.f۱۰۷۴۷T);
            throw null;
        }
        z0().j();
        b0 b0Var = this.f۱۰۶۵۶u;
        j.c(b0Var);
        b0Var.f۱۰۶۵۵t = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1(InterfaceC۰۷۸۸x r3) {
        C۰۷۲۰e r4;
        if (!j.a(r3, this.f۱۰۷۴۶S)) {
            if ((((p) r3).f۶۴۷۰h.f۶۴۷۲j & 512) != 0) {
                H.h(r3);
                r4 = this.f۱۰۷۴۸U;
                if (r4 != null) {
                    H.h(r3);
                } else {
                    H.h(r3);
                    r4 = new C۰۷۲۰e(this);
                }
            } else {
                r4 = null;
            }
            this.f۱۰۷۴۸U = r4;
        }
        this.f۱۰۷۴۶S = r3;
    }
}
