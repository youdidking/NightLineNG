package p۰۶۵t0;

import V2.d;
import Z.b;
import Z.c;
import android.graphics.Canvas;
import android.os.Build;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.C۰۴۶۱s;
import p۰۰۱a0.E;
import p۰۰۱a0.I;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۰۱a0.M;
import p۰۰۱a0.S;
import p۰۰۱a0.r;
import p۰۴۱l2.a;
import p۰۴۱l2.e;
import p۰۵۴p.B;
import p۰۶۲s0.g0;

/* JADX INFO: loaded from: classes.dex */
public final class J0 implements g0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۸۴۵t f۱۱۰۸۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f۱۱۰۸۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f۱۱۰۸۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۱۱۰۸۴k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۱۱۰۸۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۱۱۰۸۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C۰۴۵۱h f۱۱۰۸۸o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC۰۸۳۳m0 f۱۱۰۹۲s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f۱۱۰۹۳t;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B0 f۱۱۰۸۵l = new B0();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C۰۸۵۶y0 f۱۱۰۸۹p = new C۰۸۵۶y0(C۰۸۲۱g0.f۱۱۲۳۰k);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C۰۴۶۱s f۱۱۰۹۰q = new C۰۴۶۱s();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f۱۱۰۹۱r = S.f۶۹۴۳b;

    public J0(C۰۸۴۵t r3, e eVar, a aVar) {
        this.f۱۱۰۸۱h = r3;
        this.f۱۱۰۸۲i = eVar;
        this.f۱۱۰۸۳j = aVar;
        InterfaceC۰۸۳۳m0 h1 = Build.VERSION.SDK_INT >= 29 ? new H0() : new F0(r3);
        h1.I();
        h1.F(false);
        this.f۱۱۰۹۲s = h1;
    }

    @Override // p۰۶۲s0.g0
    public final void a(float[] fArr) {
        float[] fArrA = this.f۱۱۰۸۹p.a(this.f۱۱۰۹۲s);
        if (fArrA != null) {
            E.g(fArr, fArrA);
        }
    }

    @Override // p۰۶۲s0.g0
    public final void b(e eVar, a aVar) {
        m(false);
        this.f۱۱۰۸۶m = false;
        this.f۱۱۰۸۷n = false;
        int i3 = S.f۶۹۴۴c;
        this.f۱۱۰۹۱r = S.f۶۹۴۳b;
        this.f۱۱۰۸۲i = eVar;
        this.f۱۱۰۸۳j = aVar;
    }

    @Override // p۰۶۲s0.g0
    public final void c() {
        InterfaceC۰۸۳۳m0 r3 = this.f۱۱۰۹۲s;
        if (r3.l()) {
            r3.p();
        }
        this.f۱۱۰۸۲i = null;
        this.f۱۱۰۸۳j = null;
        this.f۱۱۰۸۶m = true;
        m(false);
        C۰۸۴۵t r4 = this.f۱۱۰۸۱h;
        r4.f۱۱۳۴۵F = true;
        r4.D(this);
    }

    @Override // p۰۶۲s0.g0
    public final long d(long j3, boolean z3) {
        InterfaceC۰۸۳۳m0 r3 = this.f۱۱۰۹۲s;
        C۰۸۵۶y0 r4 = this.f۱۱۰۸۹p;
        if (!z3) {
            return E.b(j3, r4.b(r3));
        }
        float[] fArrA = r4.a(r3);
        if (fArrA != null) {
            return E.b(j3, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // p۰۶۲s0.g0
    public final void e(M m3) {
        a aVar;
        int i3 = m3.f۶۹۰۳h | this.f۱۱۰۹۳t;
        int i4 = i3 & 4096;
        if (i4 != 0) {
            this.f۱۱۰۹۱r = m3.f۶۹۱۶u;
        }
        InterfaceC۰۸۳۳m0 r4 = this.f۱۱۰۹۲s;
        boolean zW = r4.w();
        B0 b3 = this.f۱۱۰۸۵l;
        boolean z3 = false;
        boolean z4 = zW && !(b3.f۱۱۰۱۵g ^ true);
        if ((i3 & 1) != 0) {
            r4.n(m3.f۶۹۰۴i);
        }
        if ((i3 & 2) != 0) {
            r4.e(m3.f۶۹۰۵j);
        }
        if ((i3 & 4) != 0) {
            r4.d(m3.f۶۹۰۶k);
        }
        if ((i3 & 8) != 0) {
            r4.c(m3.f۶۹۰۷l);
        }
        if ((i3 & 16) != 0) {
            r4.j(m3.f۶۹۰۸m);
        }
        if ((i3 & 32) != 0) {
            r4.s(m3.f۶۹۰۹n);
        }
        if ((i3 & 64) != 0) {
            r4.L(K.C(m3.f۶۹۱۰o));
        }
        if ((i3 & 128) != 0) {
            r4.G(K.C(m3.f۶۹۱۱p));
        }
        if ((i3 & 1024) != 0) {
            r4.i(m3.f۶۹۱۴s);
        }
        if ((i3 & 256) != 0) {
            r4.o(m3.f۶۹۱۲q);
        }
        if ((i3 & 512) != 0) {
            r4.b(m3.f۶۹۱۳r);
        }
        if ((i3 & 2048) != 0) {
            r4.k(m3.f۶۹۱۵t);
        }
        if (i4 != 0) {
            r4.E(S.b(this.f۱۱۰۹۱r) * r4.f());
            r4.q(S.c(this.f۱۱۰۹۱r) * r4.h());
        }
        boolean z5 = m3.f۶۹۱۸w;
        d dVar = K.f۶۸۹۷a;
        boolean z6 = z5 && m3.f۶۹۱۷v != dVar;
        if ((i3 & 24576) != 0) {
            r4.C(z6);
            r4.F(m3.f۶۹۱۸w && m3.f۶۹۱۷v == dVar);
        }
        if ((131072 & i3) != 0) {
            r4.g();
        }
        if ((32768 & i3) != 0) {
            r4.D(m3.f۶۹۱۹x);
        }
        boolean zC = this.f۱۱۰۸۵l.c(m3.f۶۹۰۲B, m3.f۶۹۰۶k, z6, m3.f۶۹۰۹n, m3.f۶۹۲۰y);
        if (b3.f۱۱۰۱۴f) {
            r4.m(b3.b());
        }
        if (z6 && !(!b3.f۱۱۰۱۵g)) {
            z3 = true;
        }
        C۰۸۴۵t r3 = this.f۱۱۰۸۱h;
        if (z4 != z3 || (z3 && zC)) {
            if (!this.f۱۱۰۸۴k && !this.f۱۱۰۸۶m) {
                r3.invalidate();
                m(true);
            }
        } else if (Build.VERSION.SDK_INT >= 26) {
            q1.f۱۱۳۲۱a.a(r3);
        } else {
            r3.invalidate();
        }
        if (!this.f۱۱۰۸۷n && r4.K() > 0.0f && (aVar = this.f۱۱۰۸۳j) != null) {
            aVar.invoke();
        }
        if ((i3 & 7963) != 0) {
            this.f۱۱۰۸۹p.c();
        }
        this.f۱۱۰۹۳t = m3.f۶۹۰۳h;
    }

    @Override // p۰۶۲s0.g0
    public final void f(long j3) {
        InterfaceC۰۸۳۳m0 r3 = this.f۱۱۰۹۲s;
        int iB = r3.B();
        int iA = r3.A();
        int i3 = (int) (j3 >> 32);
        int i4 = (int) (j3 & 4294967295L);
        if (iB == i3 && iA == i4) {
            return;
        }
        if (iB != i3) {
            r3.t(i3 - iB);
        }
        if (iA != i4) {
            r3.x(i4 - iA);
        }
        int i5 = Build.VERSION.SDK_INT;
        C۰۸۴۵t r4 = this.f۱۱۰۸۱h;
        if (i5 >= 26) {
            q1.f۱۱۳۲۱a.a(r4);
        } else {
            r4.invalidate();
        }
        this.f۱۱۰۸۹p.c();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    @Override // p۰۶۲s0.g0
    public final void g() {
        J j3;
        boolean z3 = this.f۱۱۰۸۴k;
        InterfaceC۰۸۳۳m0 r3 = this.f۱۱۰۹۲s;
        if (z3 || !r3.l()) {
            if (r3.w()) {
                B0 b3 = this.f۱۱۰۸۵l;
                if (!b3.f۱۱۰۱۵g) {
                    j3 = null;
                } else {
                    b3.d();
                    j3 = b3.f۱۱۰۱۳e;
                }
            } else {
                j3 = null;
            }
            e eVar = this.f۱۱۰۸۲i;
            if (eVar != null) {
                r3.r(this.f۱۱۰۹۰q, j3, new B(eVar, 1));
            }
            m(false);
        }
    }

    @Override // p۰۶۲s0.g0
    public final void h(long j3) {
        int i3 = (int) (j3 >> 32);
        int i4 = (int) (j3 & 4294967295L);
        float fB = S.b(this.f۱۱۰۹۱r) * i3;
        InterfaceC۰۸۳۳m0 r3 = this.f۱۱۰۹۲s;
        r3.E(fB);
        r3.q(S.c(this.f۱۱۰۹۱r) * i4);
        if (r3.H(r3.B(), r3.A(), r3.B() + i3, r3.A() + i4)) {
            r3.m(this.f۱۱۰۸۵l.b());
            if (!this.f۱۱۰۸۴k && !this.f۱۱۰۸۶m) {
                this.f۱۱۰۸۱h.invalidate();
                m(true);
            }
            this.f۱۱۰۸۹p.c();
        }
    }

    @Override // p۰۶۲s0.g0
    public final void i(float[] fArr) {
        E.g(fArr, this.f۱۱۰۸۹p.b(this.f۱۱۰۹۲s));
    }

    @Override // p۰۶۲s0.g0
    public final void invalidate() {
        if (this.f۱۱۰۸۴k || this.f۱۱۰۸۶m) {
            return;
        }
        this.f۱۱۰۸۱h.invalidate();
        m(true);
    }

    @Override // p۰۶۲s0.g0
    public final boolean j(long j3) {
        I i3;
        float fD = c.d(j3);
        float fE = c.e(j3);
        InterfaceC۰۸۳۳m0 r3 = this.f۱۱۰۹۲s;
        if (r3.y()) {
            return 0.0f <= fD && fD < ((float) r3.f()) && 0.0f <= fE && fE < ((float) r3.h());
        }
        if (!r3.w()) {
            return true;
        }
        B0 b3 = this.f۱۱۰۸۵l;
        if (b3.f۱۱۰۲۱m && (i3 = b3.f۱۱۰۱۱c) != null) {
            return M.v(i3, c.d(j3), c.e(j3), null, null);
        }
        return true;
    }

    @Override // p۰۶۲s0.g0
    public final void k(b bVar, boolean z3) {
        InterfaceC۰۸۳۳m0 r3 = this.f۱۱۰۹۲s;
        C۰۸۵۶y0 r4 = this.f۱۱۰۸۹p;
        if (!z3) {
            E.c(r4.b(r3), bVar);
            return;
        }
        float[] fArrA = r4.a(r3);
        if (fArrA != null) {
            E.c(fArrA, bVar);
            return;
        }
        bVar.f۶۷۹۰a = 0.0f;
        bVar.f۶۷۹۱b = 0.0f;
        bVar.f۶۷۹۲c = 0.0f;
        bVar.f۶۷۹۳d = 0.0f;
    }

    @Override // p۰۶۲s0.g0
    public final void l(r rVar, p۰۰۹d0.b bVar) {
        Canvas canvasA = AbstractC۰۴۴۷d.a(rVar);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        InterfaceC۰۸۳۳m0 r7 = this.f۱۱۰۹۲s;
        if (zIsHardwareAccelerated) {
            g();
            boolean z3 = r7.K() > 0.0f;
            this.f۱۱۰۸۷n = z3;
            if (z3) {
                rVar.p();
            }
            r7.z(canvasA);
            if (this.f۱۱۰۸۷n) {
                rVar.h();
                return;
            }
            return;
        }
        float fB = r7.B();
        float fA = r7.A();
        float fV = r7.v();
        float fU = r7.u();
        if (r7.a() < 1.0f) {
            C۰۴۵۱h r3 = this.f۱۱۰۸۸o;
            if (r3 == null) {
                r3 = K.g();
                this.f۱۱۰۸۸o = r3;
            }
            r3.c(r7.a());
            canvasA.saveLayer(fB, fA, fV, fU, r3.f۶۹۵۷a);
        } else {
            rVar.f();
        }
        rVar.t(fB, fA);
        rVar.o(this.f۱۱۰۸۹p.b(r7));
        if (r7.w() || r7.y()) {
            this.f۱۱۰۸۵l.a(rVar);
        }
        e eVar = this.f۱۱۰۸۲i;
        if (eVar != null) {
            eVar.invoke(rVar, null);
        }
        rVar.b();
        m(false);
    }

    public final void m(boolean z3) {
        if (z3 != this.f۱۱۰۸۴k) {
            this.f۱۱۰۸۴k = z3;
            this.f۱۱۰۸۱h.v(this, z3);
        }
    }
}
