package p۰۴۶n;

import A.h;
import B.e0;
import Y.c;
import Y.p;
import Y.r;
import Y.s;
import p۰۴۵m2.j;
import p۰۵۵q.d;
import p۰۵۵q.e;
import p۰۵۵q.l;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.InterfaceC۰۷۸۲q;
import p۰۶۲s0.b0;
import p۰۶۲s0.o0;
import p۰۶۴t.u;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۸۸z0.a;
import p۰۸۸z0.i;
import p۰۸۸z0.q;
import p۰۸۸z0.t;

/* JADX INFO: loaded from: classes.dex */
public final class J extends AbstractC۰۷۷۹n implements c, o0, InterfaceC۰۷۸۲q, p {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public r f۹۳۴۵w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final H f۹۳۴۶x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final K f۹۳۴۷y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final L f۹۳۴۸z;

    public J(l lVar) {
        H h3 = new H();
        h3.f۹۳۴۱u = lVar;
        I0(h3);
        this.f۹۳۴۶x = h3;
        K k2 = new K();
        I0(k2);
        this.f۹۳۴۷y = k2;
        L l3 = new L();
        I0(l3);
        this.f۹۳۴۸z = l3;
        I0(new s());
    }

    public final void L0(l lVar) {
        d dVar;
        H h3 = this.f۹۳۴۶x;
        if (j.a(h3.f۹۳۴۱u, lVar)) {
            return;
        }
        l lVar2 = h3.f۹۳۴۱u;
        if (lVar2 != null && (dVar = h3.f۹۳۴۲v) != null) {
            lVar2.c(new e(dVar));
        }
        h3.f۹۳۴۲v = null;
        h3.f۹۳۴۱u = lVar;
    }

    @Override // Y.c
    public final void f0(r rVar) {
        M mI0;
        if (j.a(this.f۹۳۴۵w, rVar)) {
            return;
        }
        boolean zA = rVar.a();
        u uVar = null;
        if (zA) {
            AbstractC۰۸۸۳z.r(w0(), null, 0, new I(this, null), 3);
        }
        if (this.f۶۴۸۲t) {
            AbstractC۰۷۷۲g.o(this);
        }
        H h3 = this.f۹۳۴۶x;
        l lVar = h3.f۹۳۴۱u;
        if (lVar != null) {
            if (zA) {
                d dVar = h3.f۹۳۴۲v;
                if (dVar != null) {
                    h3.I0(lVar, new e(dVar));
                    h3.f۹۳۴۲v = null;
                }
                d dVar2 = new d();
                h3.I0(lVar, dVar2);
                h3.f۹۳۴۲v = dVar2;
            } else {
                d dVar3 = h3.f۹۳۴۲v;
                if (dVar3 != null) {
                    h3.I0(lVar, new e(dVar3));
                    h3.f۹۳۴۲v = null;
                }
            }
        }
        L l3 = this.f۹۳۴۸z;
        if (zA != l3.f۹۳۵۲u) {
            if (zA) {
                p۰۵۶q0.r rVar2 = l3.f۹۳۵۳v;
                if (rVar2 != null && rVar2.p() && (mI0 = l3.I0()) != null) {
                    mI0.I0(l3.f۹۳۵۳v);
                }
            } else {
                M mI1 = l3.I0();
                if (mI1 != null) {
                    mI1.I0(null);
                }
            }
            l3.f۹۳۵۲u = zA;
        }
        K k2 = this.f۹۳۴۷y;
        if (zA) {
            k2.getClass();
            p۰۴۵m2.u uVar2 = new p۰۴۵m2.u();
            AbstractC۰۷۷۲g.q(k2, new e0(uVar2, 8, k2));
            u uVar3 = (u) uVar2.f۹۳۱۲h;
            if (uVar3 != null) {
                uVar3.b();
                uVar = uVar3;
            }
        } else {
            u uVar4 = k2.f۹۳۴۹u;
            if (uVar4 != null) {
                uVar4.c();
            }
        }
        k2.f۹۳۴۹u = uVar;
        k2.f۹۳۵۰v = zA;
        this.f۹۳۴۵w = rVar;
    }

    @Override // p۰۶۲s0.o0
    public final void k(p۰۸۸z0.j jVar) {
        r rVar = this.f۹۳۴۵w;
        boolean z3 = false;
        if (rVar != null && rVar.a()) {
            z3 = true;
        }
        p۰۶۳s2.e[] eVarArr = p۰۸۸z0.s.f۱۲۴۴۹a;
        t tVar = q.f۱۲۴۳۲k;
        p۰۶۳s2.e eVar = p۰۸۸z0.s.f۱۲۴۴۹a[4];
        tVar.a(jVar, Boolean.valueOf(z3));
        jVar.c(i.f۱۲۳۸۳u, new a(null, new h(24, this)));
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۲q
    public final void z(b0 b0Var) {
        this.f۹۳۴۸z.z(b0Var);
    }
}
