package A;

import B0.C;
import B0.C۰۰۲۹a;
import B0.C۰۰۳۴f;
import B0.J;
import B0.s;
import G0.o;
import T.p;
import java.util.LinkedHashMap;
import java.util.Map;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.N;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۰۱a0.v;
import p۰۵۶q0.AbstractC۰۷۱۸c;
import p۰۵۶q0.C۰۷۲۹n;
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
import p۰۸۸z0.t;

/* JADX INFO: loaded from: classes.dex */
public final class n extends p implements InterfaceC۰۷۸۸x, InterfaceC۰۷۸۱p, o0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f۷۷A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public v f۷۸B;
    public Map C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public e f۷۹D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public m f۸۰E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public l f۸۱F;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f۸۲u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public J f۸۳v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public o f۸۴w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f۸۵x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f۸۶y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f۸۷z;

    public final e I0() {
        if (this.f۷۹D == null) {
            this.f۷۹D = new e(this.f۸۲u, this.f۸۳v, this.f۸۴w, this.f۸۵x, this.f۸۶y, this.f۸۷z, this.f۷۷A);
        }
        e eVar = this.f۷۹D;
        p۰۴۵m2.j.c(eVar);
        return eVar;
    }

    public final e J0(N0.b bVar) {
        e eVar;
        l lVar = this.f۸۱F;
        if (lVar != null && lVar.f۷۳c && (eVar = lVar.f۷۴d) != null) {
            eVar.c(bVar);
            return eVar;
        }
        e eVarI0 = I0();
        eVarI0.c(bVar);
        return eVarI0;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(G g3) {
        if (this.f۶۴۸۲t) {
            e eVarJ0 = J0(g3);
            C۰۰۲۹a r3 = eVarJ0.f۳۷j;
            if (r3 == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.f۷۹D + ", textSubstitution=" + this.f۸۱F + ')').toString());
            }
            r rVarH = g3.f۱۰۵۰۹h.f۷۸۸۲i.h();
            boolean z3 = eVarJ0.f۳۸k;
            if (z3) {
                long j3 = eVarJ0.f۳۹l;
                rVarH.f();
                rVarH.s(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L), 1);
            }
            try {
                C c3 = this.f۸۳v.f۴۴۰a;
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
                AbstractC۰۴۵۹p r4 = c3.f۳۹۴a.c();
                if (r4 != null) {
                    r3.g(rVarH, r4, this.f۸۳v.f۴۴۰a.f۳۹۴a.a(), n4, jVar2, eVar2, 3);
                } else {
                    v vVar = this.f۷۸B;
                    long jA = vVar != null ? vVar.a() : u.f۶۹۸۲g;
                    if (jA == 16) {
                        jA = this.f۸۳v.b() != 16 ? this.f۸۳v.b() : u.f۶۹۷۷b;
                    }
                    r3.f(rVarH, jA, n4, jVar2, eVar2, 3);
                }
            } finally {
                if (z3) {
                    rVarH.b();
                }
            }
        }
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int d(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return L.k(J0(r3).d(r3.getLayoutDirection()).c());
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int e(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return J0(r3).a(i3, r3.getLayoutDirection());
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int g(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return J0(r3).a(i3, r3.getLayoutDirection());
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(p۰۵۶q0.J j3, p۰۵۶q0.G g3, long j4) {
        long jA;
        boolean z3;
        s sVar;
        e eVarJ0 = J0(j3);
        N0.k layoutDirection = j3.getLayoutDirection();
        if (eVarJ0.f۳۴g > 1) {
            b bVar = eVarJ0.f۴۰m;
            J j5 = eVarJ0.f۲۹b;
            N0.b bVar2 = eVarJ0.f۳۶i;
            p۰۴۵m2.j.c(bVar2);
            b bVarA0 = p۰۳۶k0.c.a0(bVar, layoutDirection, j5, bVar2, eVarJ0.f۳۰c);
            eVarJ0.f۴۰m = bVarA0;
            jA = bVarA0.a(eVarJ0.f۳۴g, j4);
        } else {
            jA = j4;
        }
        C۰۰۲۹a r3 = eVarJ0.f۳۷j;
        if (r3 == null || (sVar = eVarJ0.f۴۱n) == null || sVar.b() || layoutDirection != eVarJ0.f۴۲o || (!N0.a.b(jA, eVarJ0.f۴۳p) && (N0.a.h(jA) != N0.a.h(eVarJ0.f۴۳p) || N0.a.g(jA) < r3.b() || r3.f۴۴۸d.f۶۷۳d))) {
            C۰۰۲۹a r4 = eVarJ0.b(jA, layoutDirection);
            eVarJ0.f۴۳p = jA;
            long jO = p۰۳۶k0.c.O(jA, p۰۰۰a.a.m(L.k(r4.d()), L.k(r4.b())));
            eVarJ0.f۳۹l = jO;
            eVarJ0.f۳۸k = !p۰۵۳o2.a.Q(eVarJ0.f۳۱d, 3) && (((float) ((int) (jO >> 32))) < r4.d() || ((float) ((int) (jO & 4294967295L))) < r4.b());
            eVarJ0.f۳۷j = r4;
            z3 = true;
        } else {
            if (!N0.a.b(jA, eVarJ0.f۴۳p)) {
                C۰۰۲۹a r5 = eVarJ0.f۳۷j;
                p۰۴۵m2.j.c(r5);
                long jO2 = p۰۳۶k0.c.O(jA, p۰۰۰a.a.m(L.k(Math.min(r5.f۴۴۵a.f۴۰۳۸i.b(), r5.d())), L.k(r5.b())));
                eVarJ0.f۳۹l = jO2;
                eVarJ0.f۳۸k = !p۰۵۳o2.a.Q(eVarJ0.f۳۱d, 3) && (((float) ((int) (jO2 >> 32))) < r5.d() || ((float) ((int) (jO2 & 4294967295L))) < r5.b());
                eVarJ0.f۴۳p = jA;
            }
            z3 = false;
        }
        s sVar2 = eVarJ0.f۴۱n;
        if (sVar2 != null) {
            sVar2.b();
        }
        C۰۰۲۹a r6 = eVarJ0.f۳۷j;
        p۰۴۵m2.j.c(r6);
        long j6 = eVarJ0.f۳۹l;
        if (z3) {
            AbstractC۰۷۷۲g.r(this, 2).W0();
            Map linkedHashMap = this.C;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            C۰۷۲۹n r7 = AbstractC۰۷۱۸c.f۱۰۰۶۸a;
            C0.G g4 = r6.f۴۴۸d;
            linkedHashMap.put(r7, Integer.valueOf(Math.round(g4.d(0))));
            linkedHashMap.put(AbstractC۰۷۱۸c.f۱۰۰۶۹b, Integer.valueOf(Math.round(g4.d(g4.f۶۷۶g - 1))));
            this.C = linkedHashMap;
        }
        int i3 = (int) (j6 >> 32);
        int i4 = (int) (j6 & 4294967295L);
        int iMin = Math.min(i3, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int iB = p۰۳۶k0.c.B(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        P pA = g3.a(p۰۳۶k0.c.c(iMin, iMin2, Math.min(iB, i4), i4 != Integer.MAX_VALUE ? Math.min(iB, i4) : Integer.MAX_VALUE));
        Map map = this.C;
        p۰۴۵m2.j.c(map);
        return j3.v0(i3, i4, map, new i(pA, 1));
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int i(InterfaceC۰۷۳۰o r3, p۰۵۶q0.G g3, int i3) {
        return L.k(J0(r3).d(r3.getLayoutDirection()).a());
    }

    @Override // p۰۶۲s0.o0
    public final void k(p۰۸۸z0.j jVar) {
        m mVar = this.f۸۰E;
        if (mVar == null) {
            mVar = new m(this, 0);
            this.f۸۰E = mVar;
        }
        C۰۰۳۴f r3 = new C۰۰۳۴f(this.f۸۲u, null, 6);
        p۰۶۳s2.e[] eVarArr = p۰۸۸z0.s.f۱۲۴۴۹a;
        jVar.c(q.f۱۲۴۴۲u, X.d.F(r3));
        l lVar = this.f۸۱F;
        if (lVar != null) {
            boolean z3 = lVar.f۷۳c;
            t tVar = q.f۱۲۴۴۴w;
            p۰۶۳s2.e[] eVarArr2 = p۰۸۸z0.s.f۱۲۴۴۹a;
            p۰۶۳s2.e eVar = eVarArr2[15];
            tVar.a(jVar, Boolean.valueOf(z3));
            C۰۰۳۴f r4 = new C۰۰۳۴f(lVar.f۷۲b, null, 6);
            t tVar2 = q.f۱۲۴۴۳v;
            p۰۶۳s2.e eVar2 = eVarArr2[14];
            tVar2.a(jVar, r4);
        }
        jVar.c(p۰۸۸z0.i.f۱۲۳۷۲j, new p۰۸۸z0.a(null, new m(this, 1)));
        jVar.c(p۰۸۸z0.i.f۱۲۳۷۳k, new p۰۸۸z0.a(null, new m(this, 2)));
        jVar.c(p۰۸۸z0.i.f۱۲۳۷۴l, new p۰۸۸z0.a(null, new h(1, this)));
        p۰۸۸z0.s.c(jVar, mVar);
    }
}
