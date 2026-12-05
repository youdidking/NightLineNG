package X;

import B.X;
import T.p;
import Z1.x;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;
import p۰۵۶q0.K;
import p۰۵۶q0.P;
import p۰۵۶q0.V;
import p۰۶۲s0.G;
import p۰۶۲s0.InterfaceC۰۷۸۱p;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p implements InterfaceC۰۷۸۸x, InterfaceC۰۷۸۱p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p۰۱۷f0.b f۶۶۶۹u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۶۶۷۰v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public T.d f۶۶۷۱w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public K f۶۶۷۲x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f۶۶۷۳y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C۰۴۵۶m f۶۶۷۴z;

    public static boolean J0(long j3) {
        if (!Z.f.a(j3, 9205357640488583168L)) {
            float fB = Z.f.b(j3);
            if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                return true;
            }
        }
        return false;
    }

    public static boolean K0(long j3) {
        if (!Z.f.a(j3, 9205357640488583168L)) {
            float fD = Z.f.d(j3);
            if (!Float.isInfinite(fD) && !Float.isNaN(fD)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I0() {
        return this.f۶۶۷۰v && this.f۶۶۶۹u.d() != 9205357640488583168L;
    }

    public final long L0(long j3) {
        boolean z3 = false;
        boolean z4 = N0.a.d(j3) && N0.a.c(j3);
        if (N0.a.f(j3) && N0.a.e(j3)) {
            z3 = true;
        }
        if ((!I0() && z4) || z3) {
            return N0.a.a(j3, N0.a.h(j3), 0, N0.a.g(j3), 0, 10);
        }
        long jD = this.f۶۶۶۹u.d();
        long jH = d.h(p۰۳۶k0.c.R(K0(jD) ? Math.round(Z.f.d(jD)) : N0.a.j(j3), j3), p۰۳۶k0.c.Q(J0(jD) ? Math.round(Z.f.b(jD)) : N0.a.i(j3), j3));
        if (I0()) {
            long jH2 = d.h(!K0(this.f۶۶۶۹u.d()) ? Z.f.d(jH) : Z.f.d(this.f۶۶۶۹u.d()), !J0(this.f۶۶۶۹u.d()) ? Z.f.b(jH) : Z.f.b(this.f۶۶۶۹u.d()));
            jH = (Z.f.d(jH) == 0.0f || Z.f.b(jH) == 0.0f) ? 0L : V.i(jH2, this.f۶۶۷۲x.a(jH2, jH));
        }
        return N0.a.a(j3, p۰۳۶k0.c.R(Math.round(Z.f.d(jH)), j3), 0, p۰۳۶k0.c.Q(Math.round(Z.f.b(jH)), j3), 0, 10);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(G g3) {
        long jI;
        long jD = this.f۶۶۶۹u.d();
        float fD = K0(jD) ? Z.f.d(jD) : Z.f.d(g3.f۱۰۵۰۹h.f());
        if (!J0(jD)) {
            jD = g3.f۱۰۵۰۹h.f();
        }
        long jH = d.h(fD, Z.f.b(jD));
        if (Z.f.d(g3.f۱۰۵۰۹h.f()) == 0.0f) {
            jI = 0;
        } else {
            p۰۰۷c0.b bVar = g3.f۱۰۵۰۹h;
            if (Z.f.b(bVar.f()) == 0.0f) {
                jI = 0;
            } else {
                jI = V.i(jH, this.f۶۶۷۲x.a(jH, bVar.f()));
            }
        }
        long j3 = jI;
        T.d dVar = this.f۶۶۷۱w;
        long jM = p۰۰۰a.a.m(Math.round(Z.f.d(j3)), Math.round(Z.f.b(j3)));
        p۰۰۷c0.b bVar2 = g3.f۱۰۵۰۹h;
        long jA = dVar.a(jM, p۰۰۰a.a.m(Math.round(Z.f.d(bVar2.f())), Math.round(Z.f.b(bVar2.f()))), g3.getLayoutDirection());
        float f3 = (int) (jA >> 32);
        float f4 = (int) (jA & 4294967295L);
        ((X) g3.f۱۰۵۰۹h.f۷۸۸۲i.f۲۴۴۱b).t(f3, f4);
        try {
            this.f۶۶۶۹u.c(g3, j3, this.f۶۶۷۳y, this.f۶۶۷۴z);
            ((X) g3.f۱۰۵۰۹h.f۷۸۸۲i.f۲۴۴۱b).t(-f3, -f4);
            g3.a();
        } catch (Throwable th) {
            ((X) g3.f۱۰۵۰۹h.f۷۸۸۲i.f۲۴۴۱b).t(-f3, -f4);
            throw th;
        }
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int d(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        if (!I0()) {
            return g3.M(i3);
        }
        long jL0 = L0(p۰۳۶k0.c.d(0, i3, 7));
        return Math.max(N0.a.j(jL0), g3.M(i3));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int e(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        if (!I0()) {
            return g3.c(i3);
        }
        long jL0 = L0(p۰۳۶k0.c.d(i3, 0, 13));
        return Math.max(N0.a.i(jL0), g3.c(i3));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int g(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        if (!I0()) {
            return g3.V(i3);
        }
        long jL0 = L0(p۰۳۶k0.c.d(i3, 0, 13));
        return Math.max(N0.a.i(jL0), g3.V(i3));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, p۰۵۶q0.G g3, long j4) {
        P pA = g3.a(L0(j4));
        return j3.v0(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i, x.f۶۸۷۸h, new A.i(pA, 3));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int i(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        if (!I0()) {
            return g3.A(i3);
        }
        long jL0 = L0(p۰۳۶k0.c.d(0, i3, 7));
        return Math.max(N0.a.j(jL0), g3.A(i3));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f۶۶۶۹u + ", sizeToIntrinsics=" + this.f۶۶۷۰v + ", alignment=" + this.f۶۶۷۱w + ", alpha=" + this.f۶۶۷۳y + ", colorFilter=" + this.f۶۶۷۴z + ')';
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }
}
