package p۰۴۶n;

import B.f0;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.H;
import N0.b;
import N0.g;
import N0.j;
import T.p;
import X.d;
import Y1.n;
import android.view.View;
import p۰۰۰a.a;
import p۰۴۱l2.c;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.G;
import p۰۶۲s0.InterfaceC۰۷۸۱p;
import p۰۶۲s0.InterfaceC۰۷۸۲q;
import p۰۶۲s0.b0;
import p۰۶۲s0.d0;
import p۰۶۲s0.o0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۸۶y2.i;

/* JADX INFO: loaded from: classes.dex */
public final class X extends p implements InterfaceC۰۷۸۲q, InterfaceC۰۷۸۱p, o0, d0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f۹۳۶۷A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f۹۳۶۸B;
    public boolean C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public i0 f۹۳۶۹D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public View f۹۳۷۰E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public b f۹۳۷۱F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public h0 f۹۳۷۲G;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public H f۹۳۷۴I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public j f۹۳۷۶K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p۰۸۶y2.b f۹۳۷۷L;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f۹۳۷۸u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f۹۳۷۹v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public c f۹۳۸۰w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f۹۳۸۱x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f۹۳۸۲y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f۹۳۸۳z;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۳۷۳H = C۰۱۸۱d.O(null, H.X.f۲۷۲۳j);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f۹۳۷۵J = 9205357640488583168L;

    public X(f0 f0Var, c cVar, c cVar2, float f3, boolean z3, long j3, float f4, float f5, boolean z4, i0 i0Var) {
        this.f۹۳۷۸u = f0Var;
        this.f۹۳۷۹v = cVar;
        this.f۹۳۸۰w = cVar2;
        this.f۹۳۸۱x = f3;
        this.f۹۳۸۲y = z3;
        this.f۹۳۸۳z = j3;
        this.f۹۳۶۷A = f4;
        this.f۹۳۶۸B = f5;
        this.C = z4;
        this.f۹۳۶۹D = i0Var;
    }

    @Override // T.p
    public final void A0() {
        q0();
        this.f۹۳۷۷L = i.a(0, 0, 7);
        AbstractC۰۸۸۳z.r(w0(), null, 0, new W(this, null), 3);
    }

    @Override // T.p
    public final void B0() {
        h0 h0Var = this.f۹۳۷۲G;
        if (h0Var != null) {
            ((j0) h0Var).b();
        }
        this.f۹۳۷۲G = null;
    }

    public final long I0() {
        if (this.f۹۳۷۴I == null) {
            this.f۹۳۷۴I = C۰۱۸۱d.F(new V(this, 0));
        }
        H h3 = this.f۹۳۷۴I;
        if (h3 != null) {
            return ((Z.c) h3.getValue()).f۶۷۹۴a;
        }
        return 9205357640488583168L;
    }

    public final void J0() {
        h0 h0Var = this.f۹۳۷۲G;
        if (h0Var != null) {
            ((j0) h0Var).b();
        }
        View viewV = this.f۹۳۷۰E;
        if (viewV == null) {
            viewV = AbstractC۰۷۷۲g.v(this);
        }
        View view = viewV;
        this.f۹۳۷۰E = view;
        b bVar = this.f۹۳۷۱F;
        if (bVar == null) {
            bVar = AbstractC۰۷۷۲g.t(this).f۱۰۴۹۶x;
        }
        b bVar2 = bVar;
        this.f۹۳۷۱F = bVar2;
        this.f۹۳۷۲G = this.f۹۳۶۹D.b(view, this.f۹۳۸۲y, this.f۹۳۸۳z, this.f۹۳۶۷A, this.f۹۳۶۸B, this.C, bVar2, this.f۹۳۸۱x);
        L0();
    }

    public final void K0() {
        b bVar = this.f۹۳۷۱F;
        if (bVar == null) {
            bVar = AbstractC۰۷۷۲g.t(this).f۱۰۴۹۶x;
            this.f۹۳۷۱F = bVar;
        }
        long j3 = ((Z.c) this.f۹۳۷۸u.i(bVar)).f۶۷۹۴a;
        long jH = 9205357640488583168L;
        if (!d.D(j3) || !d.D(I0())) {
            this.f۹۳۷۵J = 9205357640488583168L;
            h0 h0Var = this.f۹۳۷۲G;
            if (h0Var != null) {
                ((j0) h0Var).b();
                return;
            }
            return;
        }
        this.f۹۳۷۵J = Z.c.h(I0(), j3);
        c cVar = this.f۹۳۷۹v;
        if (cVar != null) {
            long j4 = ((Z.c) cVar.i(bVar)).f۶۷۹۴a;
            Z.c cVar2 = new Z.c(j4);
            if (!d.D(j4)) {
                cVar2 = null;
            }
            if (cVar2 != null) {
                jH = Z.c.h(I0(), cVar2.f۶۷۹۴a);
            }
        }
        long j5 = jH;
        if (this.f۹۳۷۲G == null) {
            J0();
        }
        h0 h0Var2 = this.f۹۳۷۲G;
        if (h0Var2 != null) {
            h0Var2.a(this.f۹۳۷۵J, j5, this.f۹۳۸۱x);
        }
        L0();
    }

    public final void L0() {
        b bVar;
        h0 h0Var = this.f۹۳۷۲G;
        if (h0Var == null || (bVar = this.f۹۳۷۱F) == null) {
            return;
        }
        j0 j0Var = (j0) h0Var;
        long jC = j0Var.c();
        j jVar = this.f۹۳۷۶K;
        if ((jVar instanceof j) && jC == jVar.f۴۶۰۶a) {
            return;
        }
        c cVar = this.f۹۳۸۰w;
        if (cVar != null) {
            cVar.i(new g(bVar.L(a.l0(j0Var.c()))));
        }
        this.f۹۳۷۶K = new j(j0Var.c());
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(G g3) {
        g3.a();
        p۰۸۶y2.b bVar = this.f۹۳۷۷L;
        if (bVar != null) {
            bVar.j(n.f۶۷۷۲a);
        }
    }

    @Override // p۰۶۲s0.o0
    public final void k(p۰۸۸z0.j jVar) {
        jVar.c(Y.f۹۳۸۴a, new V(this, 1));
    }

    @Override // p۰۶۲s0.d0
    public final void q0() {
        AbstractC۰۷۷۲g.q(this, new V(this, 2));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۲q
    public final void z(b0 b0Var) {
        this.f۹۳۷۳H.setValue(b0Var);
    }
}
