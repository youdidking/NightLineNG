package A;

import B0.AbstractC۰۰۳۵g;
import B0.AbstractC۰۰۴۰l;
import B0.C;
import B0.C۰۰۳۲d;
import B0.C۰۰۳۴f;
import B0.F;
import B0.J;
import G0.o;
import T.p;
import Z1.w;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.N;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۰۱a0.v;
import p۰۵۶q0.AbstractC۰۷۱۸c;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.P;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.G;
import p۰۶۲s0.InterfaceC۰۷۸۱p;
import p۰۶۲s0.InterfaceC۰۷۸۸x;
import p۰۶۲s0.o0;
import p۰۷۹x.L;
import p۰۸۸z0.q;
import p۰۸۸z0.s;
import p۰۸۸z0.t;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p implements InterfaceC۰۷۸۸x, InterfaceC۰۷۸۱p, o0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f۵۶A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f۵۷B;
    public List C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public p۰۴۱l2.c f۵۸D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public v f۵۹E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public p۰۴۱l2.c f۶۰F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Map f۶۱G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public d f۶۲H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public g f۶۳I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public f f۶۴J;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C۰۰۳۴f f۶۵u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public J f۶۶v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public o f۶۷w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p۰۴۱l2.c f۶۸x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f۶۹y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f۷۰z;

    public final void I0(boolean z3, boolean z4, boolean z5, boolean z6) {
        if (z4 || z5 || z6) {
            d dVarJ0 = J0();
            C۰۰۳۴f r3 = this.f۶۵u;
            J j3 = this.f۶۶v;
            o oVar = this.f۶۷w;
            int i3 = this.f۶۹y;
            boolean z7 = this.f۷۰z;
            int i4 = this.f۵۶A;
            int i5 = this.f۵۷B;
            List list = this.C;
            dVarJ0.f۱۲a = r3;
            dVarJ0.f۱۳b = j3;
            dVarJ0.f۱۴c = oVar;
            dVarJ0.f۱۵d = i3;
            dVarJ0.f۱۶e = z7;
            dVarJ0.f۱۷f = i4;
            dVarJ0.f۱۸g = i5;
            dVarJ0.f۱۹h = list;
            dVarJ0.f۲۳l = null;
            dVarJ0.f۲۵n = null;
            dVarJ0.f۲۷p = -1;
            dVarJ0.f۲۶o = -1;
        }
        if (this.f۶۴۸۲t) {
            if (z4 || (z3 && this.f۶۳I != null)) {
                AbstractC۰۷۷۲g.o(this);
            }
            if (z4 || z5 || z6) {
                AbstractC۰۷۷۲g.n(this);
                AbstractC۰۷۷۲g.m(this);
            }
            if (z3) {
                AbstractC۰۷۷۲g.m(this);
            }
        }
    }

    public final d J0() {
        if (this.f۶۲H == null) {
            this.f۶۲H = new d(this.f۶۵u, this.f۶۶v, this.f۶۷w, this.f۶۹y, this.f۷۰z, this.f۵۶A, this.f۵۷B, this.C);
        }
        d dVar = this.f۶۲H;
        p۰۴۵m2.j.c(dVar);
        return dVar;
    }

    public final d K0(N0.b bVar) {
        d dVar;
        f fVar = this.f۶۴J;
        if (fVar != null && fVar.f۴۸c && (dVar = fVar.f۴۹d) != null) {
            dVar.c(bVar);
            return dVar;
        }
        d dVarJ0 = J0();
        dVarJ0.c(bVar);
        return dVarJ0;
    }

    public final boolean L0(p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2) {
        boolean z3;
        if (this.f۶۸x != cVar) {
            this.f۶۸x = cVar;
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f۵۸D != null) {
            this.f۵۸D = null;
            z3 = true;
        }
        if (!p۰۴۵m2.j.a(null, null)) {
            z3 = true;
        }
        if (this.f۶۰F == cVar2) {
            return z3;
        }
        this.f۶۰F = cVar2;
        return true;
    }

    public final boolean M0(J j3, int i3, int i4, boolean z3, o oVar, int i5) {
        boolean z4 = !this.f۶۶v.c(j3);
        this.f۶۶v = j3;
        if (!p۰۴۵m2.j.a(this.C, null)) {
            this.C = null;
            z4 = true;
        }
        if (this.f۵۷B != i3) {
            this.f۵۷B = i3;
            z4 = true;
        }
        if (this.f۵۶A != i4) {
            this.f۵۶A = i4;
            z4 = true;
        }
        if (this.f۷۰z != z3) {
            this.f۷۰z = z3;
            z4 = true;
        }
        if (!p۰۴۵m2.j.a(this.f۶۷w, oVar)) {
            this.f۶۷w = oVar;
            z4 = true;
        }
        if (p۰۵۳o2.a.Q(this.f۶۹y, i5)) {
            return z4;
        }
        this.f۶۹y = i5;
        return true;
    }

    public final boolean N0(C۰۰۳۴f r7) {
        boolean z3 = true;
        boolean z4 = !p۰۴۵m2.j.a(this.f۶۵u.f۴۶۳a, r7.f۴۶۳a);
        boolean z5 = !this.f۶۵u.a().equals(r7.a());
        List list = this.f۶۵u.f۴۶۵c;
        List list2 = w.f۶۸۷۷h;
        if (list == null) {
            list = list2;
        }
        List list3 = r7.f۴۶۵c;
        if (list3 != null) {
            list2 = list3;
        }
        boolean z6 = !list.equals(list2);
        boolean z7 = !p۰۴۵m2.j.a(this.f۶۵u.f۴۶۶d, r7.f۴۶۶d);
        if (!z4 && !z5 && !z6 && !z7) {
            z3 = false;
        }
        if (z3) {
            this.f۶۵u = r7;
        }
        if (z4) {
            this.f۶۴J = null;
        }
        return z3;
    }

    @Override // p۰۶۲s0.o0
    public final boolean V() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:86:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(G g3) {
        List list;
        if (this.f۶۴۸۲t) {
            r rVarH = g3.f۱۰۵۰۹h.f۷۸۸۲i.h();
            B0.G g4 = K0(g3).f۲۵n;
            if (g4 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            long j3 = g4.f۴۲۸c;
            float f3 = (int) (j3 >> 32);
            B0.n nVar = g4.f۴۲۷b;
            boolean z3 = ((f3 > nVar.f۴۸۹d ? 1 : (f3 == nVar.f۴۸۹d ? 0 : -1)) < 0 || nVar.f۴۸۸c || (((float) ((int) (j3 & 4294967295L))) > nVar.f۴۹۰e ? 1 : (((float) ((int) (j3 & 4294967295L))) == nVar.f۴۹۰e ? 0 : -1)) < 0) && !p۰۵۳o2.a.Q(this.f۶۹y, 3);
            if (z3) {
                Z.d dVarG = X.k.g(0L, X.d.h((int) (j3 >> 32), (int) (j3 & 4294967295L)));
                rVarH.f();
                r.r(rVarH, dVarG);
            }
            try {
                C c3 = this.f۶۶v.f۴۴۰a;
                M0.j jVar = c3.f۴۰۶m;
                if (jVar == null) {
                    jVar = M0.j.f۴۴۹۳b;
                }
                M0.j jVar2 = jVar;
                N n3 = c3.f۴۰۷n;
                if (n3 == null) {
                    n3 = N.f۶۹۲۲d;
                }
                N n4 = n3;
                p۰۰۷c0.e eVar = c3.f۴۰۹p;
                if (eVar == null) {
                    eVar = p۰۰۷c0.g.f۷۸۸۶a;
                }
                p۰۰۷c0.e eVar2 = eVar;
                AbstractC۰۴۵۹p r3 = c3.f۳۹۴a.c();
                B0.n nVar2 = g4.f۴۲۷b;
                if (r3 != null) {
                    B0.n.h(nVar2, rVarH, r3, this.f۶۶v.f۴۴۰a.f۳۹۴a.a(), n4, jVar2, eVar2);
                } else {
                    v vVar = this.f۵۹E;
                    long jA = vVar != null ? vVar.a() : u.f۶۹۸۲g;
                    if (jA == 16) {
                        jA = this.f۶۶v.b() != 16 ? this.f۶۶v.b() : u.f۶۹۷۷b;
                    }
                    B0.n.g(nVar2, rVarH, jA, n4, jVar2, eVar2);
                }
                if (z3) {
                    rVarH.b();
                }
                f fVar = this.f۶۴J;
                if (fVar != null && fVar.f۴۸c) {
                    list = this.C;
                    if (list != null) {
                        return;
                    } else {
                        return;
                    }
                }
                C۰۰۳۴f r4 = this.f۶۵u;
                int length = r4.f۴۶۳a.length();
                List list2 = r4.f۴۶۶d;
                if (list2 == null) {
                    list = this.C;
                    if (list != null) {
                        return;
                    } else {
                        return;
                    }
                }
                int size = list2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C۰۰۳۲d r5 = (C۰۰۳۲d) list2.get(i3);
                    if (!(r5.f۴۵۹a instanceof AbstractC۰۰۴۰l) || !AbstractC۰۰۳۵g.c(0, length, r5.f۴۶۰b, r5.f۴۶۱c)) {
                    }
                }
                list = this.C;
                if (list != null || list.isEmpty()) {
                    return;
                }
                g3.a();
            } catch (Throwable th) {
                if (z3) {
                    rVarH.b();
                }
                throw th;
            }
        }
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int d(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return L.k(K0(r3).d(r3.getLayoutDirection()).c());
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int e(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return K0(r3).a(i3, r3.getLayoutDirection());
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int g(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return K0(r3).a(i3, r3.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(p۰۵۶q0.J j3, p۰۵۶q0.G g3, long j4) {
        B0.n nVarB;
        d dVarK0 = K0(j3);
        N0.k layoutDirection = j3.getLayoutDirection();
        boolean z3 = true;
        if (dVarK0.f۱۸g > 1) {
            b bVar = dVarK0.f۲۰i;
            J j5 = dVarK0.f۱۳b;
            N0.b bVar2 = dVarK0.f۲۲k;
            p۰۴۵m2.j.c(bVar2);
            b bVarA0 = p۰۳۶k0.c.a0(bVar, layoutDirection, j5, bVar2, dVarK0.f۱۴c);
            dVarK0.f۲۰i = bVarA0;
            j4 = bVarA0.a(dVarK0.f۱۸g, j4);
        }
        B0.G g4 = dVarK0.f۲۵n;
        if (g4 == null) {
            nVarB = dVarK0.b(j4, layoutDirection);
            dVarK0.f۲۵n = dVarK0.e(layoutDirection, j4, nVarB);
        } else {
            B0.n nVar = g4.f۴۲۷b;
            if (nVar.f۴۸۶a.b()) {
                nVarB = dVarK0.b(j4, layoutDirection);
                dVarK0.f۲۵n = dVarK0.e(layoutDirection, j4, nVarB);
            } else {
                F f3 = g4.f۴۲۶a;
                if (layoutDirection != f3.f۴۲۳h) {
                    nVarB = dVarK0.b(j4, layoutDirection);
                    dVarK0.f۲۵n = dVarK0.e(layoutDirection, j4, nVarB);
                } else {
                    long j6 = f3.f۴۲۵j;
                    if (!N0.a.b(j4, j6) && (N0.a.h(j4) != N0.a.h(j6) || N0.a.g(j4) < nVar.f۴۹۰e || nVar.f۴۸۸c)) {
                        nVarB = dVarK0.b(j4, layoutDirection);
                    } else {
                        B0.G g5 = dVarK0.f۲۵n;
                        p۰۴۵m2.j.c(g5);
                        if (N0.a.b(j4, g5.f۴۲۶a.f۴۲۵j)) {
                            z3 = false;
                        } else {
                            B0.G g6 = dVarK0.f۲۵n;
                            p۰۴۵m2.j.c(g6);
                            nVarB = g6.f۴۲۷b;
                        }
                    }
                    dVarK0.f۲۵n = dVarK0.e(layoutDirection, j4, nVarB);
                }
            }
        }
        B0.G g7 = dVarK0.f۲۵n;
        if (g7 == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        g7.f۴۲۷b.f۴۸۶a.b();
        if (z3) {
            AbstractC۰۷۷۲g.r(this, 2).W0();
            p۰۴۱l2.c cVar = this.f۶۸x;
            if (cVar != null) {
                cVar.i(g7);
            }
            Map linkedHashMap = this.f۶۱G;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AbstractC۰۷۱۸c.f۱۰۰۶۸a, Integer.valueOf(Math.round(g7.f۴۲۹d)));
            linkedHashMap.put(AbstractC۰۷۱۸c.f۱۰۰۶۹b, Integer.valueOf(Math.round(g7.f۴۳۰e)));
            this.f۶۱G = linkedHashMap;
        }
        p۰۴۱l2.c cVar2 = this.f۵۸D;
        if (cVar2 != null) {
            cVar2.i(g7.f۴۳۱f);
        }
        long j7 = g7.f۴۲۸c;
        int i3 = (int) (j7 >> 32);
        int i4 = (int) (j7 & 4294967295L);
        int iMin = Math.min(i3, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int iB = p۰۳۶k0.c.B(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        P pA = g3.a(p۰۳۶k0.c.c(iMin, iMin2, Math.min(iB, i4), i4 != Integer.MAX_VALUE ? Math.min(iB, i4) : Integer.MAX_VALUE));
        Map map = this.f۶۱G;
        p۰۴۵m2.j.c(map);
        return j3.v0(i3, i4, map, new i(pA, 0));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int i(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return L.k(K0(r3).d(r3.getLayoutDirection()).a());
    }

    @Override // p۰۶۲s0.o0
    public final void k(p۰۸۸z0.j jVar) {
        g gVar = this.f۶۳I;
        if (gVar == null) {
            gVar = new g(this, 0);
            this.f۶۳I = gVar;
        }
        C۰۰۳۴f r3 = this.f۶۵u;
        p۰۶۳s2.e[] eVarArr = s.f۱۲۴۴۹a;
        jVar.c(q.f۱۲۴۴۲u, X.d.F(r3));
        f fVar = this.f۶۴J;
        if (fVar != null) {
            C۰۰۳۴f r4 = fVar.f۴۷b;
            t tVar = q.f۱۲۴۴۳v;
            p۰۶۳s2.e[] eVarArr2 = s.f۱۲۴۴۹a;
            p۰۶۳s2.e eVar = eVarArr2[14];
            tVar.a(jVar, r4);
            boolean z3 = fVar.f۴۸c;
            t tVar2 = q.f۱۲۴۴۴w;
            p۰۶۳s2.e eVar2 = eVarArr2[15];
            tVar2.a(jVar, Boolean.valueOf(z3));
        }
        jVar.c(p۰۸۸z0.i.f۱۲۳۷۲j, new p۰۸۸z0.a(null, new g(this, 1)));
        jVar.c(p۰۸۸z0.i.f۱۲۳۷۳k, new p۰۸۸z0.a(null, new g(this, 2)));
        jVar.c(p۰۸۸z0.i.f۱۲۳۷۴l, new p۰۸۸z0.a(null, new h(0, this)));
        s.c(jVar, gVar);
    }
}
