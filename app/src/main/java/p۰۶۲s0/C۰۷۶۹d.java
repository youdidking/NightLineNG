package p۰۶۲s0;

import H.C۰۲۱۴u;
import N0.b;
import N0.k;
import T.o;
import T.p;
import X.a;
import Y.c;
import Y.m;
import Y.r;
import Y0.d;
import Y1.n;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import p۰۳۸l.C۰۶۰۴i;
import p۰۳۸l.H;
import p۰۴۳m0.i;
import p۰۴۵m2.j;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.InterfaceC۰۷۳۴t;
import p۰۵۶q0.J;
import p۰۵۹r0.e;
import p۰۵۹r0.f;
import p۰۵۹r0.g;
import p۰۵۹r0.h;
import p۰۶۱s.q;
import p۰۶۴t.C۰۸۰۱d;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۸۸z0.t;

/* JADX INFO: renamed from: s0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۶۹d extends p implements InterfaceC۰۷۸۸x, InterfaceC۰۷۸۱p, o0, m0, e, g, k0, InterfaceC۰۷۸۷w, InterfaceC۰۷۸۲q, c, m, Y.p, i0, a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public o f۱۰۶۶۵u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p۰۵۹r0.a f۱۰۶۶۶v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HashSet f۱۰۶۶۷w;

    @Override // T.p
    public final void A0() {
        I0(true);
    }

    @Override // p۰۶۲s0.m0
    public final boolean B() {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        H.h(oVar);
        throw null;
    }

    @Override // T.p
    public final void B0() {
        J0();
    }

    public final void I0(boolean z3) {
        if (!this.f۶۴۸۲t) {
            d.R("initializeModifier called on unattached node");
            throw null;
        }
        o oVar = this.f۱۰۶۶۵u;
        if ((this.f۶۴۷۲j & 32) != 0) {
            if (oVar instanceof p۰۵۹r0.c) {
                C۰۷۶۸c r3 = new C۰۷۶۸c(this, 0);
                J.d dVar = ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).f۱۱۴۰۰w0;
                if (!dVar.i(r3)) {
                    dVar.b(r3);
                }
            }
            if (oVar instanceof f) {
                f fVar = (f) oVar;
                p۰۵۹r0.a aVar = this.f۱۰۶۶۶v;
                if (aVar == null || !aVar.n(fVar.getKey())) {
                    p۰۵۹r0.a aVar2 = new p۰۵۹r0.a();
                    aVar2.f۱۰۲۸۴a = fVar;
                    this.f۱۰۶۶۶v = aVar2;
                    if (AbstractC۰۷۷۲g.d(this)) {
                        p۰۵۹r0.d modifierLocalManager = ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).getModifierLocalManager();
                        h key = fVar.getKey();
                        modifierLocalManager.f۱۰۲۸۷b.b(this);
                        modifierLocalManager.f۱۰۲۸۸c.b(key);
                        modifierLocalManager.a();
                    }
                } else {
                    aVar.f۱۰۲۸۴a = fVar;
                    p۰۵۹r0.d modifierLocalManager2 = ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).getModifierLocalManager();
                    h key2 = fVar.getKey();
                    modifierLocalManager2.f۱۰۲۸۷b.b(this);
                    modifierLocalManager2.f۱۰۲۸۸c.b(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.f۶۴۷۲j & 4) != 0 && !z3) {
            AbstractC۰۷۷۲g.r(this, 2).W0();
        }
        if ((this.f۶۴۷۲j & 2) != 0) {
            if (AbstractC۰۷۷۲g.d(this)) {
                b0 b0Var = this.f۶۴۷۷o;
                j.c(b0Var);
                ((C۰۷۹۰z) b0Var).q1(this);
                g0 g0Var = b0Var.f۱۰۶۵۲L;
                if (g0Var != null) {
                    g0Var.invalidate();
                }
            }
            if (!z3) {
                AbstractC۰۷۷۲g.r(this, 2).W0();
                AbstractC۰۷۷۲g.t(this).A();
            }
        }
        if (oVar instanceof q) {
            ((q) oVar).f۱۰۴۲۲b.f۱۰۴۴۶j = AbstractC۰۷۷۲g.t(this);
        }
        if ((this.f۶۴۷۲j & 256) != 0 && (oVar instanceof C۰۸۰۱d) && AbstractC۰۷۷۲g.d(this)) {
            AbstractC۰۷۷۲g.t(this).A();
        }
        if ((this.f۶۴۷۲j & 8) != 0) {
            ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).B();
        }
    }

    public final void J0() {
        if (!this.f۶۴۸۲t) {
            d.R("unInitializeModifier called on unattached node");
            throw null;
        }
        o oVar = this.f۱۰۶۶۵u;
        if ((this.f۶۴۷۲j & 32) != 0) {
            if (oVar instanceof f) {
                p۰۵۹r0.d modifierLocalManager = ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).getModifierLocalManager();
                h key = ((f) oVar).getKey();
                modifierLocalManager.f۱۰۲۸۹d.b(AbstractC۰۷۷۲g.t(this));
                modifierLocalManager.f۱۰۲۹۰e.b(key);
                modifierLocalManager.a();
            }
            if (oVar instanceof p۰۵۹r0.c) {
                ((p۰۵۹r0.c) oVar).f(AbstractC۰۷۷۲g.f۱۰۶۸۵a);
            }
        }
        if ((this.f۶۴۷۲j & 8) != 0) {
            ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).B();
        }
    }

    public final void K0() {
        if (this.f۶۴۸۲t) {
            this.f۱۰۶۶۷w.clear();
            ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).getSnapshotObserver().a(this, C۰۷۷۱f.f۱۰۶۷۰j, new C۰۷۶۸c(this, 1));
        }
    }

    @Override // p۰۶۲s0.i0
    public final boolean R() {
        return this.f۶۴۸۲t;
    }

    @Override // p۰۶۲s0.m0
    public final void T() {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        H.h(oVar);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [T.p] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // p۰۵۹r0.e, p۰۵۹r0.g
    public final Object a(h hVar) {
        C۰۲۱۴u r3;
        this.f۱۰۶۶۷w.add(hVar);
        p pVar = this.f۶۴۷۰h;
        if (!pVar.f۶۴۸۲t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        p pVar2 = pVar.f۶۴۷۴l;
        E eT = AbstractC۰۷۷۲g.t(this);
        while (eT != null) {
            if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 32) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 32) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof e) {
                                e eVar = (e) F3;
                                if (eVar.m().n(hVar)) {
                                    return eVar.m().A(hVar);
                                }
                            } else if ((F3.f۶۴۷۲j & 32) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                int i3 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar3 != null) {
                                    if ((pVar3.f۶۴۷۲j & 32) != 0) {
                                        i3++;
                                        dVar = dVar;
                                        if (i3 == 1) {
                                            F3 = pVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new J.d(new p[16]);
                                            }
                                            if (F3 != 0) {
                                                dVar.b(F3);
                                                F3 = 0;
                                            }
                                            dVar.b(pVar3);
                                        }
                                    }
                                    pVar3 = pVar3.f۶۴۷۵m;
                                    F3 = F3;
                                    dVar = dVar;
                                }
                                if (i3 == 1) {
                                }
                            }
                            F3 = AbstractC۰۷۷۲g.f(dVar);
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
        }
        return hVar.f۱۰۲۹۲a.invoke();
    }

    @Override // X.a
    public final b b() {
        return AbstractC۰۷۷۲g.t(this).f۱۰۴۹۶x;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(G g3) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((X.f) oVar).c(g3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int d(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC۰۷۳۴t) oVar).d(r3, g3, i3);
    }

    @Override // p۰۶۲s0.k0
    public final Object d0(Object obj) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return (C۰۶۰۴i) oVar;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int e(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC۰۷۳۴t) oVar).e(r3, g3, i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void e0() {
        AbstractC۰۷۷۲g.m(this);
    }

    @Override // X.a
    public final long f() {
        return p۰۰۰a.a.l0(AbstractC۰۷۷۲g.r(this, 128).f۱۰۰۴۶j);
    }

    @Override // Y.c
    public final void f0(r rVar) {
        d.R("onFocusEvent called on wrong node");
        throw null;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int g(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC۰۷۳۴t) oVar).g(r3, g3, i3);
    }

    @Override // X.a
    public final k getLayoutDirection() {
        return AbstractC۰۷۷۲g.t(this).f۱۰۴۹۷y;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC۰۷۳۴t) oVar).h(j3, g3, j4);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int i(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC۰۷۳۴t) oVar).i(r3, g3, i3);
    }

    @Override // p۰۶۲s0.m0
    public final boolean i0() {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        H.h(oVar);
        throw null;
    }

    @Override // p۰۶۲s0.o0
    public final void k(p۰۸۸z0.j jVar) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        p۰۸۸z0.j jVarK = ((p۰۸۸z0.k) oVar).k();
        j.d(jVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        if (jVarK.f۱۲۳۹۰i) {
            jVar.f۱۲۳۹۰i = true;
        }
        if (jVarK.f۱۲۳۹۱j) {
            jVar.f۱۲۳۹۱j = true;
        }
        for (Map.Entry entry : jVarK.f۱۲۳۸۹h.entrySet()) {
            t tVar = (t) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = jVar.f۱۲۳۸۹h;
            if (!linkedHashMap.containsKey(tVar)) {
                linkedHashMap.put(tVar, value);
            } else if (value instanceof p۰۸۸z0.a) {
                Object obj = linkedHashMap.get(tVar);
                j.d(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                p۰۸۸z0.a aVar = (p۰۸۸z0.a) obj;
                String str = aVar.f۱۲۳۴۷a;
                if (str == null) {
                    str = ((p۰۸۸z0.a) value).f۱۲۳۴۷a;
                }
                Y1.c cVar = aVar.f۱۲۳۴۸b;
                if (cVar == null) {
                    cVar = ((p۰۸۸z0.a) value).f۱۲۳۴۸b;
                }
                linkedHashMap.put(tVar, new p۰۸۸z0.a(str, cVar));
            }
        }
    }

    @Override // p۰۵۹r0.e
    public final d m() {
        p۰۵۹r0.a aVar = this.f۱۰۶۶۶v;
        return aVar != null ? aVar : p۰۵۹r0.b.f۱۰۲۸۵a;
    }

    @Override // p۰۶۲s0.m0
    public final void m0(p۰۴۳m0.h hVar, i iVar, long j3) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        H.h(oVar);
        throw null;
    }

    @Override // Y.m
    public final void p0(Y.j jVar) {
        d.R("applyFocusProperties called on wrong node");
        throw null;
    }

    public final String toString() {
        return this.f۱۰۶۶۵u.toString();
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۲q
    public final void z(b0 b0Var) {
        o oVar = this.f۱۰۶۶۵u;
        j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        C۰۸۰۱d r3 = (C۰۸۰۱d) oVar;
        if (r3.f۱۰۹۴۶b) {
            return;
        }
        r3.f۱۰۹۴۶b = true;
        c2.k kVar = r3.f۱۰۹۴۷c;
        if (kVar != null) {
            kVar.resumeWith(n.f۶۷۷۲a);
        }
        r3.f۱۰۹۴۷c = null;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۷w
    public final void G(long j3) {
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۷w
    public final void w(p۰۵۶q0.r rVar) {
    }
}
