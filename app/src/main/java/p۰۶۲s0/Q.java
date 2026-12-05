package p۰۶۲s0;

import N0.h;
import N0.k;
import Y1.n;
import java.util.LinkedHashMap;
import p۰۰۰a.a;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۵۶q0.F;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q extends P implements G {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b0 f۱۰۵۹۴s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinkedHashMap f۱۰۵۹۶u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public I f۱۰۵۹۸w;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f۱۰۵۹۵t = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final F f۱۰۵۹۷v = new F(this);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinkedHashMap f۱۰۵۹۹x = new LinkedHashMap();

    public Q(b0 b0Var) {
        this.f۱۰۵۹۴s = b0Var;
    }

    public static final void E0(Q q3, I i3) {
        n nVar;
        LinkedHashMap linkedHashMap;
        if (i3 != null) {
            q3.getClass();
            q3.f0(a.m(i3.f(), i3.h()));
            nVar = n.f۶۷۷۲a;
        } else {
            nVar = null;
        }
        if (nVar == null) {
            q3.f0(0L);
        }
        if (!j.a(q3.f۱۰۵۹۸w, i3) && i3 != null && ((((linkedHashMap = q3.f۱۰۵۹۶u) != null && !linkedHashMap.isEmpty()) || (!i3.i().isEmpty())) && !j.a(i3.i(), q3.f۱۰۵۹۶u))) {
            J j3 = q3.f۱۰۵۹۴s.f۱۰۶۵۴s.f۱۰۴۷۰D.f۱۰۵۸۴s;
            j.c(j3);
            j3.f۱۰۵۳۲y.g();
            LinkedHashMap linkedHashMap2 = q3.f۱۰۵۹۶u;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                q3.f۱۰۵۹۶u = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i3.i());
        }
        q3.f۱۰۵۹۸w = i3;
    }

    @Override // p۰۶۲s0.P
    public final P A0() {
        b0 b0Var = this.f۱۰۵۹۴s.f۱۰۶۵۷v;
        if (b0Var != null) {
            return b0Var.O0();
        }
        return null;
    }

    @Override // p۰۶۲s0.P
    public final long B0() {
        return this.f۱۰۵۹۵t;
    }

    @Override // p۰۶۲s0.P
    public final void D0() {
        e0(this.f۱۰۵۹۵t, 0.0f, null);
    }

    public void F0() {
        z0().j();
    }

    public final void G0(long j3) {
        if (!h.a(this.f۱۰۵۹۵t, j3)) {
            this.f۱۰۵۹۵t = j3;
            b0 b0Var = this.f۱۰۵۹۴s;
            J j4 = b0Var.f۱۰۶۵۴s.f۱۰۴۷۰D.f۱۰۵۸۴s;
            if (j4 != null) {
                j4.q0();
            }
            P.C0(b0Var);
        }
        if (this.f۱۰۵۹۰o) {
            return;
        }
        p0(new l0(z0(), this));
    }

    @Override // p۰۶۲s0.P, p۰۵۶q0.InterfaceC۰۷۳۰o
    public final boolean H() {
        return true;
    }

    public final long H0(Q q3, boolean z3) {
        long jC = 0;
        Q qO0 = this;
        while (!qO0.equals(q3)) {
            if (!qO0.f۱۰۵۸۸m || !z3) {
                jC = h.c(jC, qO0.f۱۰۵۹۵t);
            }
            b0 b0Var = qO0.f۱۰۵۹۴s.f۱۰۶۵۷v;
            j.c(b0Var);
            qO0 = b0Var.O0();
            j.c(qO0);
        }
        return jC;
    }

    @Override // N0.b
    public final float b() {
        return this.f۱۰۵۹۴s.b();
    }

    @Override // p۰۵۶q0.P
    public final void e0(long j3, float f3, c cVar) {
        G0(j3);
        if (this.f۱۰۵۸۹n) {
            return;
        }
        F0();
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final k getLayoutDirection() {
        return this.f۱۰۵۹۴s.f۱۰۶۵۴s.f۱۰۴۹۷y;
    }

    @Override // p۰۵۶q0.P, p۰۵۶q0.G
    public final Object q() {
        return this.f۱۰۵۹۴s.q();
    }

    @Override // p۰۶۲s0.P
    public final P q0() {
        b0 b0Var = this.f۱۰۵۹۴s.f۱۰۶۵۶u;
        if (b0Var != null) {
            return b0Var.O0();
        }
        return null;
    }

    @Override // N0.b
    public final float r() {
        return this.f۱۰۵۹۴s.r();
    }

    @Override // p۰۶۲s0.P
    public final r w0() {
        return this.f۱۰۵۹۷v;
    }

    @Override // p۰۶۲s0.P
    public final boolean x0() {
        return this.f۱۰۵۹۸w != null;
    }

    @Override // p۰۶۲s0.P
    public final E y0() {
        return this.f۱۰۵۹۴s.f۱۰۶۵۴s;
    }

    @Override // p۰۶۲s0.P
    public final I z0() {
        I i3 = this.f۱۰۵۹۸w;
        if (i3 != null) {
            return i3;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
    }
}
