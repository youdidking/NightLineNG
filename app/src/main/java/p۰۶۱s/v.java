package p۰۶۱s;

import D.F;
import E.C0;
import E.X;
import G0.C۰۱۷۲l;
import H.C۰۱۸۱d;
import H.C۰۱۹۲i0;
import H.C۰۱۹۸l0;
import H.InterfaceC۰۱۸۲d0;
import Q.n;
import R.q;
import androidx.compose.foundation.lazy.layout.a;
import c2.d;
import java.util.List;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۲m.C۰۶۲۴m;
import p۰۴۲m.C۰۶۲۵n;
import p۰۴۲m.n0;
import p۰۴۲m.q0;
import p۰۴۳m0.g;
import p۰۴۵m2.x;
import p۰۴۶n.Z;
import p۰۵۴p.C۰۶۹۷q;
import p۰۵۴p.InterfaceC۰۷۰۳t0;
import p۰۵۵q.l;
import p۰۶۲s0.E;
import p۰۶۴t.C۰۸۰۱d;
import p۰۶۴t.C۰۸۰۴g;
import p۰۶۴t.H;
import p۰۶۴t.RunnableC۰۷۹۹b;
import p۰۶۴t.t;
import p۰۶۴t.y;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class v implements InterfaceC۰۷۰۳t0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final s f۱۰۴۳۶w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f۱۰۴۳۷a = new a(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۱۰۴۳۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f۱۰۴۳۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F f۱۰۴۴۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۴۴۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f۱۰۴۴۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f۱۰۴۴۳g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۶۹۷q f۱۰۴۴۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f۱۰۴۴۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public E f۱۰۴۴۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f۱۰۴۴۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C۰۸۰۱d f۱۰۴۴۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f۱۰۴۴۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g f۱۰۴۵۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final y f۱۰۴۵۱o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final q0 f۱۰۴۵۲p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p۰۶۴t.v f۱۰۴۵۳q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final InterfaceC۰۱۸۲d0 f۱۰۴۵۴r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۴۵۵s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۰۴۵۶t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final InterfaceC۰۱۸۲d0 f۱۰۴۵۷u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C۰۶۲۴m f۱۰۴۵۸v;

    static {
        p pVar = p.f۱۰۴۲۱i;
        m mVar = m.f۱۰۳۸۴l;
        X x3 = new X(pVar, 3);
        x.d(1, mVar);
        s sVar = n.f۶۱۶۶a;
        f۱۰۴۳۶w = new s(x3, 12, mVar);
    }

    public v(int i3, int i4) {
        F f3 = new F();
        f3.f۷۲۸b = C۰۱۸۱d.N(i3);
        f3.f۷۲۹c = C۰۱۸۱d.N(i4);
        f3.f۷۳۱e = new t(i3);
        this.f۱۰۴۴۰d = f3;
        n nVar = y.f۱۰۴۶۲b;
        H.X x3 = H.X.f۲۷۲۳j;
        this.f۱۰۴۴۱e = C۰۱۸۱d.O(nVar, x3);
        this.f۱۰۴۴۲f = new l();
        this.f۱۰۴۴۴h = new C۰۶۹۷q(new C0(29, this));
        this.f۱۰۴۴۵i = true;
        this.f۱۰۴۴۷k = new q(this);
        this.f۱۰۴۴۸l = new C۰۸۰۱d();
        this.f۱۰۴۴۹m = new a();
        this.f۱۰۴۵۰n = new g(2);
        this.f۱۰۴۵۱o = new y(new q(i3, 2, this));
        this.f۱۰۴۵۲p = new q0(this);
        this.f۱۰۴۵۳q = new p۰۶۴t.v();
        Y1.n nVar2 = Y1.n.f۶۷۷۲a;
        this.f۱۰۴۵۴r = C۰۱۸۱d.O(nVar2, x3);
        Boolean bool = Boolean.FALSE;
        H.X x4 = H.X.f۲۷۲۶m;
        this.f۱۰۴۵۵s = C۰۱۸۱d.O(bool, x4);
        this.f۱۰۴۵۶t = C۰۱۸۱d.O(bool, x4);
        this.f۱۰۴۵۷u = C۰۱۸۱d.O(nVar2, x3);
        this.f۱۰۴۵۸v = new C۰۶۲۴m(n0.f۹۱۵۲a, Float.valueOf(0.0f), new C۰۶۲۵n(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean a() {
        return ((Boolean) this.f۱۰۴۵۵s.getValue()).booleanValue();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final float b(float f3) {
        return this.f۱۰۴۴۴h.b(f3);
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean c() {
        return ((Boolean) this.f۱۰۴۵۶t.getValue()).booleanValue();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean d() {
        return this.f۱۰۴۴۴h.d();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final Object e(Z z3, e eVar, d dVar) throws Throwable {
        r rVar;
        v vVar;
        if (dVar instanceof r) {
            rVar = (r) dVar;
            int i3 = rVar.f۱۰۴۲۸m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rVar.f۱۰۴۲۸m = i3 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, dVar);
            }
        } else {
            rVar = new r(this, dVar);
        }
        Object obj = rVar.f۱۰۴۲۶k;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = rVar.f۱۰۴۲۸m;
        if (i4 != 0) {
            if (i4 == 1) {
                eVar = rVar.f۱۰۴۲۵j;
                z3 = rVar.f۱۰۴۲۴i;
                vVar = rVar.f۱۰۴۲۳h;
                Y0.d.T(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        rVar.f۱۰۴۲۳h = this;
        rVar.f۱۰۴۲۴i = z3;
        rVar.f۱۰۴۲۵j = eVar;
        rVar.f۱۰۴۲۸m = 1;
        if (this.f۱۰۴۴۸l.l(rVar) == aVar) {
            return aVar;
        }
        vVar = this;
        C۰۶۹۷q r8 = vVar.f۱۰۴۴۴h;
        rVar.f۱۰۴۲۳h = null;
        rVar.f۱۰۴۲۴i = null;
        rVar.f۱۰۴۲۵j = null;
        rVar.f۱۰۴۲۸m = 2;
        if (r8.e(z3, eVar, rVar) == aVar) {
            return aVar;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public final void f(n nVar, boolean z3, boolean z4) {
        e uVar;
        int i3;
        int i4;
        if (!z3 && this.f۱۰۴۳۸b) {
            this.f۱۰۴۳۹c = nVar;
            return;
        }
        if (z3) {
            this.f۱۰۴۳۸b = true;
        }
        o oVar = nVar.f۱۰۳۸۶a;
        this.f۱۰۴۵۶t.setValue(Boolean.valueOf(((oVar != null ? oVar.f۱۰۴۰۳a : 0) == 0 && nVar.f۱۰۳۸۷b == 0) ? false : true));
        this.f۱۰۴۵۵s.setValue(Boolean.valueOf(nVar.f۱۰۳۸۸c));
        this.f۱۰۴۴۳g -= nVar.f۱۰۳۸۹d;
        this.f۱۰۴۴۱e.setValue(nVar);
        F f3 = this.f۱۰۴۴۰d;
        if (z4) {
            int i5 = nVar.f۱۰۳۸۷b;
            if (i5 < 0.0f) {
                f3.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i5 + ')').toString());
            }
            ((C۰۱۹۲i0) f3.f۷۲۹c).i(i5);
        } else {
            f3.getClass();
            f3.f۷۳۰d = oVar != null ? oVar.f۱۰۴۱۲j : null;
            if (f3.f۷۲۷a || nVar.f۱۰۳۹۸m > 0) {
                f3.f۷۲۷a = true;
                int i6 = nVar.f۱۰۳۸۷b;
                if (i6 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i6 + ')').toString());
                }
                f3.g(oVar != null ? oVar.f۱۰۴۰۳a : 0, i6);
            }
            if (this.f۱۰۴۴۵i) {
                a aVar = this.f۱۰۴۳۷a;
                if (aVar.f۱۰۳۱۰b != -1) {
                    List list = nVar.f۱۰۳۹۵j;
                    if (!list.isEmpty()) {
                        if (aVar.f۱۰۳۱۰b != (aVar.f۱۰۳۱۲d ? ((o) Z1.n.l0(list)).f۱۰۴۰۳a + 1 : ((o) Z1.n.e0(list)).f۱۰۴۰۳a - 1)) {
                            aVar.f۱۰۳۱۰b = -1;
                            p۰۶۴t.x xVar = aVar.f۱۰۳۱۱c;
                            if (xVar != null) {
                                xVar.cancel();
                            }
                            aVar.f۱۰۳۱۱c = null;
                        }
                    }
                }
            }
        }
        if (z3) {
            float fO = nVar.f۱۰۳۹۳h.O(y.f۱۰۴۶۱a);
            float f4 = nVar.f۱۰۳۹۰e;
            if (f4 <= fO) {
                return;
            }
            R.g gVarC = R.s.c();
            c cVarF = gVarC != null ? gVarC.f() : null;
            R.g gVarD = R.s.d(gVarC);
            try {
                float fFloatValue = ((Number) this.f۱۰۴۵۸v.f۹۱۴۴i.getValue()).floatValue();
                C۰۶۲۴m r9 = this.f۱۰۴۵۸v;
                boolean z5 = r9.f۹۱۴۸m;
                InterfaceC۰۸۸۲y r3 = nVar.f۱۰۳۹۲g;
                if (z5) {
                    this.f۱۰۴۵۸v = new C۰۶۲۴m(r9.f۹۱۴۳h, Float.valueOf(fFloatValue - f4), new C۰۶۲۵n(((C۰۶۲۵n) r9.f۹۱۴۵j).f۹۱۵۱a), r9.f۹۱۴۶k, r9.f۹۱۴۷l, r9.f۹۱۴۸m);
                    uVar = new t(this, null);
                    i3 = 0;
                    i4 = 3;
                } else {
                    this.f۱۰۴۵۸v = new C۰۶۲۴m(n0.f۹۱۵۲a, Float.valueOf(-f4), null, 60);
                    uVar = new u(this, null);
                    i3 = 0;
                    i4 = 3;
                }
                AbstractC۰۸۸۳z.r(r3, null, i3, uVar, i4);
            } finally {
                R.s.f(gVarC, gVarD, cVarF);
            }
        }
    }

    public final n g() {
        return (n) this.f۱۰۴۴۱e.getValue();
    }

    public final void h(float f3, n nVar) {
        p۰۶۴t.x xVar;
        p۰۶۴t.x h3;
        p۰۶۴t.x xVar2;
        if (this.f۱۰۴۴۵i) {
            a aVar = this.f۱۰۴۳۷a;
            aVar.getClass();
            if (!nVar.f۱۰۳۹۵j.isEmpty()) {
                boolean z3 = f3 < 0.0f;
                List list = nVar.f۱۰۳۹۵j;
                int i3 = z3 ? ((o) Z1.n.l0(list)).f۱۰۴۰۳a + 1 : ((o) Z1.n.e0(list)).f۱۰۴۰۳a - 1;
                if (i3 < 0 || i3 >= nVar.f۱۰۳۹۸m) {
                    return;
                }
                if (i3 != aVar.f۱۰۳۱۰b) {
                    if (aVar.f۱۰۳۱۲d != z3 && (xVar2 = aVar.f۱۰۳۱۱c) != null) {
                        xVar2.cancel();
                    }
                    aVar.f۱۰۳۱۲d = z3;
                    aVar.f۱۰۳۱۰b = i3;
                    v vVar = (v) this.f۱۰۴۵۲p.f۹۱۷۰h;
                    R.g gVarC = R.s.c();
                    c cVarF = gVarC != null ? gVarC.f() : null;
                    R.g gVarD = R.s.d(gVarC);
                    try {
                        long j3 = ((n) vVar.f۱۰۴۴۱e.getValue()).f۱۰۳۹۴i;
                        R.s.f(gVarC, gVarD, cVarF);
                        y yVar = vVar.f۱۰۴۵۱o;
                        C۰۱۷۲l r11 = yVar.f۱۰۹۹۳c;
                        if (r11 != null) {
                            h3 = new H(r11, i3, j3, yVar.f۱۰۹۹۲b);
                            RunnableC۰۷۹۹b r4 = (RunnableC۰۷۹۹b) r11.f۲۴۴۳d;
                            r4.f۱۰۹۳۷i.b(h3);
                            if (!r4.f۱۰۹۳۸j) {
                                r4.f۱۰۹۳۸j = true;
                                r4.f۱۰۹۳۶h.post(r4);
                            }
                        } else {
                            h3 = C۰۸۰۴g.f۱۰۹۴۹a;
                        }
                        aVar.f۱۰۳۱۱c = h3;
                    } catch (Throwable th) {
                        R.s.f(gVarC, gVarD, cVarF);
                        throw th;
                    }
                }
                if (z3) {
                    o oVar = (o) Z1.n.l0(list);
                    if (((oVar.f۱۰۴۱۵m + oVar.f۱۰۴۱۶n) + nVar.f۱۰۴۰۱p) - nVar.f۱۰۳۹۷l >= (-f3) || (xVar = aVar.f۱۰۳۱۱c) == null) {
                        return;
                    }
                } else if (nVar.f۱۰۳۹۶k - ((o) Z1.n.e0(list)).f۱۰۴۱۵m >= f3 || (xVar = aVar.f۱۰۳۱۱c) == null) {
                    return;
                }
                xVar.a();
            }
        }
    }
}
