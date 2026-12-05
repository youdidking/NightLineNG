package p۰۵۴p;

import A.h;
import A2.y;
import B.X;
import E.C0;
import G0.C۰۱۷۲l;
import N0.b;
import X.k;
import Y.m;
import Y.s;
import Y1.n;
import Z.c;
import android.view.KeyEvent;
import androidx.compose.foundation.gestures.a;
import java.util.List;
import p۰۳۶k0.d;
import p۰۳۹l0.f;
import p۰۴۲m.C۰۶۳۳w;
import p۰۴۳m0.p;
import p۰۴۳m0.r;
import p۰۴۶n.M;
import p۰۴۶n.Z;
import p۰۴۶n.g0;
import p۰۵۵q.l;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.d0;
import p۰۶۲s0.o0;
import p۰۶۳s2.e;
import p۰۶۸u.i;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۸z0.j;

/* JADX INFO: renamed from: p.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۰۱s0 extends N implements d0, m, d, o0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public g0 f۹۹۴۱E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public C۰۶۸۹m f۹۹۴۲F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C۰۱۷۲l f۹۹۴۳G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C۰۶۷۰c0 f۹۹۴۴H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final C۰۶۸۹m f۹۹۴۵I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final A0 f۹۹۴۶J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final C۰۶۸۴j0 f۹۹۴۷K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C۰۶۸۵k f۹۹۴۸L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C۰۶۶۵a f۹۹۴۹M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public y f۹۹۵۰N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public C۰۶۹۹r0 f۹۹۵۱O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۷۰۱s0(g0 g0Var, InterfaceC۰۶۷۱d r14, C۰۶۸۹m r15, X x3, InterfaceC۰۷۰۳t0 r17, l lVar, boolean z3, boolean z4) {
        super(C۰۶۷۳e.f۹۸۵۰l, z3, lVar, x3);
        C۰۶۷۴e0 r3 = a.f۷۰۹۰a;
        this.f۹۹۴۱E = g0Var;
        this.f۹۹۴۲F = r15;
        C۰۱۷۲l r10 = new C۰۱۷۲l(11);
        this.f۹۹۴۳G = r10;
        C۰۶۷۰c0 r4 = new C۰۶۷۰c0();
        r4.f۹۸۳۶u = z3;
        I0(r4);
        this.f۹۹۴۴H = r4;
        C۰۶۸۹m r5 = new C۰۶۸۹m(new C۰۶۳۳w(new X((b) a.f۷۰۹۲c)));
        this.f۹۹۴۵I = r5;
        g0 g0Var2 = this.f۹۹۴۱E;
        C۰۶۸۹m r6 = this.f۹۹۴۲F;
        A0 a1 = new A0(r17, g0Var2, r6 == null ? r5 : r6, x3, z4, r10);
        this.f۹۹۴۶J = a1;
        C۰۶۸۴j0 r7 = new C۰۶۸۴j0(a1, z3);
        this.f۹۹۴۷K = r7;
        C۰۶۸۵k r8 = new C۰۶۸۵k(x3, a1, z4, r14);
        I0(r8);
        this.f۹۹۴۸L = r8;
        I0(new f(r7, r10));
        I0(new s());
        i iVar = new i();
        iVar.f۱۱۵۵۸u = r8;
        I0(iVar);
        I0(new M(new C0(27, this)));
    }

    @Override // T.p
    public final void A0() {
        AbstractC۰۷۷۲g.q(this, new h(25, this));
        this.f۹۹۴۹M = C۰۶۶۵a.f۹۸۱۸a;
    }

    @Override // p۰۵۴p.N
    public final Object P0(L l3, c2.d dVar) {
        Z z3 = Z.f۹۳۸۶i;
        A0 a1 = this.f۹۹۴۶J;
        Object objE = a1.e(z3, new C۰۶۸۶k0(l3, a1, null), dVar);
        return objE == p۰۱۱d2.a.f۸۰۵۰h ? objE : n.f۶۷۷۲a;
    }

    @Override // p۰۵۴p.N
    public final void R0(long j3) {
        InterfaceC۰۸۸۲y r3 = (InterfaceC۰۸۸۲y) ((p۰۴۱l2.a) this.f۹۹۴۳G.f۲۴۴۲c).invoke();
        if (r3 == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        AbstractC۰۸۸۳z.r(r3, null, 0, new C۰۶۸۸l0(this, j3, null), 3);
    }

    @Override // p۰۵۴p.N
    public final boolean S0() {
        A0 a1 = this.f۹۹۴۶J;
        if (!a1.f۹۶۲۷a.d()) {
            g0 g0Var = a1.f۹۶۲۸b;
            if (!(g0Var != null ? g0Var.f() : false)) {
                return false;
            }
        }
        return true;
    }

    @Override // p۰۶۲s0.o0
    public final void k(j jVar) {
        if (this.f۹۷۳۳y && (this.f۹۹۵۰N == null || this.f۹۹۵۱O == null)) {
            this.f۹۹۵۰N = new y(13, this);
            this.f۹۹۵۱O = new C۰۶۹۹r0(this, null);
        }
        y yVar = this.f۹۹۵۰N;
        if (yVar != null) {
            e[] eVarArr = p۰۸۸z0.s.f۱۲۴۴۹a;
            jVar.c(p۰۸۸z0.i.f۱۲۳۶۶d, new p۰۸۸z0.a(null, yVar));
        }
        C۰۶۹۹r0 r3 = this.f۹۹۵۱O;
        if (r3 != null) {
            e[] eVarArr2 = p۰۸۸z0.s.f۱۲۴۴۹a;
            jVar.c(p۰۸۸z0.i.f۱۲۳۶۷e, r3);
        }
    }

    @Override // p۰۵۴p.N, p۰۶۲s0.m0
    public final void m0(p۰۴۳m0.h hVar, p۰۴۳m0.i iVar, long j3) {
        long j4;
        List list = hVar.f۹۲۳۵a;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((Boolean) this.f۹۷۳۲x.i((r) list.get(i3))).booleanValue()) {
                super.m0(hVar, iVar, j3);
                break;
            }
        }
        if (iVar == p۰۴۳m0.i.f۹۲۳۹i && p.d(hVar.f۹۲۳۷c, 6)) {
            List list2 = hVar.f۹۲۳۵a;
            int size2 = list2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (!(!((r) list2.get(i4)).b())) {
                    return;
                }
            }
            p۰۴۵m2.j.c(this.f۹۹۴۹M);
            b bVar = AbstractC۰۷۷۲g.t(this).f۱۰۴۹۶x;
            c cVar = new c(0L);
            int size3 = list2.size();
            int i5 = 0;
            while (true) {
                j4 = cVar.f۶۷۹۴a;
                if (i5 >= size3) {
                    break;
                }
                cVar = new c(c.h(j4, ((r) list2.get(i5)).f۹۲۶۰j));
                i5++;
            }
            AbstractC۰۸۸۳z.r(w0(), null, 0, new C۰۶۹۶p0(this, c.i(-bVar.O(64), j4), null), 3);
            int size4 = list2.size();
            for (int i6 = 0; i6 < size4; i6++) {
                ((r) list2.get(i6)).a();
            }
        }
    }

    @Override // p۰۳۶k0.d
    public final boolean p(KeyEvent keyEvent) {
        return false;
    }

    @Override // Y.m
    public final void p0(Y.j jVar) {
        jVar.b(false);
    }

    @Override // p۰۶۲s0.d0
    public final void q0() {
        AbstractC۰۷۷۲g.q(this, new h(25, this));
    }

    @Override // p۰۳۶k0.d
    public final boolean t(KeyEvent keyEvent) {
        long jG;
        if (!this.f۹۷۳۳y) {
            return false;
        }
        if ((!p۰۳۶k0.a.a(p۰۳۶k0.c.d0(keyEvent), p۰۳۶k0.a.f۸۷۰۹l) && !p۰۳۶k0.a.a(k.d(keyEvent.getKeyCode()), p۰۳۶k0.a.f۸۷۰۸k)) || !X.d.w(p۰۳۶k0.c.i0(keyEvent), 2) || keyEvent.isCtrlPressed()) {
            return false;
        }
        boolean z3 = this.f۹۹۴۶J.f۹۶۳۰d == X.f۹۷۹۵h;
        C۰۶۸۵k r4 = this.f۹۹۴۸L;
        if (z3) {
            int i3 = (int) (r4.C & 4294967295L);
            jG = X.d.g(0.0f, p۰۳۶k0.a.a(k.d(keyEvent.getKeyCode()), p۰۳۶k0.a.f۸۷۰۸k) ? i3 : -i3);
        } else {
            int i4 = (int) (r4.C >> 32);
            jG = X.d.g(p۰۳۶k0.a.a(k.d(keyEvent.getKeyCode()), p۰۳۶k0.a.f۸۷۰۸k) ? i4 : -i4, 0.0f);
        }
        AbstractC۰۸۸۳z.r(w0(), null, 0, new C۰۶۹۲n0(this, jG, null), 3);
        return true;
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }

    @Override // p۰۵۴p.N
    public final void Q0(long j3) {
    }
}
