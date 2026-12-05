package p۰۶۵t0;

import G0.C۰۱۷۲l;
import N0.h;
import N0.k;
import Z.c;
import android.graphics.Canvas;
import android.os.Build;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۰۱a0.B;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.E;
import p۰۰۱a0.F;
import p۰۰۱a0.G;
import p۰۰۱a0.H;
import p۰۰۱a0.I;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۰۱a0.M;
import p۰۰۱a0.S;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۰۹d0.b;
import p۰۰۹d0.d;
import p۰۴۱l2.a;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۲s0.g0;

/* JADX INFO: renamed from: t0.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۴۶t0 implements g0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f۱۱۴۰۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B f۱۱۴۰۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۸۴۵t f۱۱۴۱۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f۱۱۴۱۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f۱۱۴۱۲l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۱۱۴۱۴n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float[] f۱۱۴۱۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f۱۱۴۱۷q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f۱۱۴۲۱u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public I f۱۱۴۲۳w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C۰۴۵۳j f۱۱۴۲۴x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C۰۴۵۱h f۱۱۴۲۵y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f۱۱۴۲۶z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f۱۱۴۱۳m = p۰۰۰a.a.m(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f۱۱۴۱۵o = E.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public N0.b f۱۱۴۱۸r = p۰۵۳o2.a.e();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public k f۱۱۴۱۹s = k.f۴۶۰۷h;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p۰۰۷c0.b f۱۱۴۲۰t = new p۰۰۷c0.b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f۱۱۴۲۲v = S.f۶۹۴۳b;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C۰۷۶۶a f۱۱۴۰۷A = new C۰۷۶۶a(9, this);

    public C۰۸۴۶t0(b bVar, B b3, C۰۸۴۵t r3, e eVar, a aVar) {
        this.f۱۱۴۰۸h = bVar;
        this.f۱۱۴۰۹i = b3;
        this.f۱۱۴۱۰j = r3;
        this.f۱۱۴۱۱k = eVar;
        this.f۱۱۴۱۲l = aVar;
    }

    @Override // p۰۶۲s0.g0
    public final void a(float[] fArr) {
        float[] fArrM = m();
        if (fArrM != null) {
            E.g(fArr, fArrM);
        }
    }

    @Override // p۰۶۲s0.g0
    public final void b(e eVar, a aVar) {
        B b3 = this.f۱۱۴۰۹i;
        if (b3 == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle".toString());
        }
        if (!this.f۱۱۴۰۸h.f۷۹۵۳q) {
            throw new IllegalArgumentException("layer should have been released before reuse".toString());
        }
        this.f۱۱۴۰۸h = b3.b();
        this.f۱۱۴۱۴n = false;
        this.f۱۱۴۱۱k = eVar;
        this.f۱۱۴۱۲l = aVar;
        int i3 = S.f۶۹۴۴c;
        this.f۱۱۴۲۲v = S.f۶۹۴۳b;
        this.f۱۱۴۲۶z = false;
        this.f۱۱۴۱۳m = p۰۰۰a.a.m(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f۱۱۴۲۳w = null;
        this.f۱۱۴۲۱u = 0;
    }

    @Override // p۰۶۲s0.g0
    public final void c() {
        this.f۱۱۴۱۱k = null;
        this.f۱۱۴۱۲l = null;
        this.f۱۱۴۱۴n = true;
        boolean z3 = this.f۱۱۴۱۷q;
        C۰۸۴۵t r3 = this.f۱۱۴۱۰j;
        if (z3) {
            this.f۱۱۴۱۷q = false;
            r3.v(this, false);
        }
        B b3 = this.f۱۱۴۰۹i;
        if (b3 != null) {
            b3.a(this.f۱۱۴۰۸h);
            r3.D(this);
        }
    }

    @Override // p۰۶۲s0.g0
    public final long d(long j3, boolean z3) {
        if (!z3) {
            return E.b(j3, n());
        }
        float[] fArrM = m();
        if (fArrM != null) {
            return E.b(j3, fArrM);
        }
        return 9187343241974906880L;
    }

    @Override // p۰۶۲s0.g0
    public final void e(M m3) {
        a aVar;
        int i3;
        a aVar2;
        int i4 = m3.f۶۹۰۳h | this.f۱۱۴۲۱u;
        this.f۱۱۴۱۹s = m3.f۶۹۰۱A;
        this.f۱۱۴۱۸r = m3.f۶۹۲۱z;
        int i5 = i4 & 4096;
        if (i5 != 0) {
            this.f۱۱۴۲۲v = m3.f۶۹۱۶u;
        }
        if ((i4 & 1) != 0) {
            b bVar = this.f۱۱۴۰۸h;
            float f3 = m3.f۶۹۰۴i;
            d dVar = bVar.f۷۹۳۷a;
            if (dVar.t() != f3) {
                dVar.n(f3);
            }
        }
        if ((i4 & 2) != 0) {
            b bVar2 = this.f۱۱۴۰۸h;
            float f4 = m3.f۶۹۰۵j;
            d dVar2 = bVar2.f۷۹۳۷a;
            if (dVar2.E() != f4) {
                dVar2.e(f4);
            }
        }
        if ((i4 & 4) != 0) {
            this.f۱۱۴۰۸h.f(m3.f۶۹۰۶k);
        }
        if ((i4 & 8) != 0) {
            b bVar3 = this.f۱۱۴۰۸h;
            float f5 = m3.f۶۹۰۷l;
            d dVar3 = bVar3.f۷۹۳۷a;
            if (dVar3.K() != f5) {
                dVar3.c(f5);
            }
        }
        if ((i4 & 16) != 0) {
            b bVar4 = this.f۱۱۴۰۸h;
            float f6 = m3.f۶۹۰۸m;
            d dVar4 = bVar4.f۷۹۳۷a;
            if (dVar4.x() != f6) {
                dVar4.j(f6);
            }
        }
        boolean z3 = false;
        if ((i4 & 32) != 0) {
            b bVar5 = this.f۱۱۴۰۸h;
            float f7 = m3.f۶۹۰۹n;
            d dVar5 = bVar5.f۷۹۳۷a;
            if (dVar5.C() != f7) {
                dVar5.w(f7);
                dVar5.L(dVar5.s() || f7 > 0.0f);
                bVar5.f۷۹۴۲f = true;
                bVar5.a();
            }
            if (m3.f۶۹۰۹n > 0.0f && !this.f۱۱۴۲۶z && (aVar2 = this.f۱۱۴۱۲l) != null) {
                aVar2.invoke();
            }
        }
        if ((i4 & 64) != 0) {
            b bVar6 = this.f۱۱۴۰۸h;
            long j3 = m3.f۶۹۱۰o;
            d dVar6 = bVar6.f۷۹۳۷a;
            if (!u.c(j3, dVar6.J())) {
                dVar6.B(j3);
            }
        }
        if ((i4 & 128) != 0) {
            b bVar7 = this.f۱۱۴۰۸h;
            long j4 = m3.f۶۹۱۱p;
            d dVar7 = bVar7.f۷۹۳۷a;
            if (!u.c(j4, dVar7.A())) {
                dVar7.r(j4);
            }
        }
        if ((i4 & 1024) != 0) {
            b bVar8 = this.f۱۱۴۰۸h;
            float f8 = m3.f۶۹۱۴s;
            d dVar8 = bVar8.f۷۹۳۷a;
            if (dVar8.G() != f8) {
                dVar8.i(f8);
            }
        }
        if ((i4 & 256) != 0) {
            b bVar9 = this.f۱۱۴۰۸h;
            float f9 = m3.f۶۹۱۲q;
            d dVar9 = bVar9.f۷۹۳۷a;
            if (dVar9.N() != f9) {
                dVar9.o(f9);
            }
        }
        if ((i4 & 512) != 0) {
            b bVar10 = this.f۱۱۴۰۸h;
            float f10 = m3.f۶۹۱۳r;
            d dVar10 = bVar10.f۷۹۳۷a;
            if (dVar10.z() != f10) {
                dVar10.b(f10);
            }
        }
        if ((i4 & 2048) != 0) {
            b bVar11 = this.f۱۱۴۰۸h;
            float f11 = m3.f۶۹۱۵t;
            d dVar11 = bVar11.f۷۹۳۷a;
            if (dVar11.F() != f11) {
                dVar11.k(f11);
            }
        }
        if (i5 != 0) {
            if (S.a(this.f۱۱۴۲۲v, S.f۶۹۴۳b)) {
                b bVar12 = this.f۱۱۴۰۸h;
                if (!c.b(bVar12.f۷۹۵۶t, 9205357640488583168L)) {
                    bVar12.f۷۹۵۶t = 9205357640488583168L;
                    bVar12.f۷۹۳۷a.I(9205357640488583168L);
                }
            } else {
                b bVar13 = this.f۱۱۴۰۸h;
                long jG = X.d.g(S.b(this.f۱۱۴۲۲v) * ((int) (this.f۱۱۴۱۳m >> 32)), S.c(this.f۱۱۴۲۲v) * ((int) (this.f۱۱۴۱۳m & 4294967295L)));
                if (!c.b(bVar13.f۷۹۵۶t, jG)) {
                    bVar13.f۷۹۵۶t = jG;
                    bVar13.f۷۹۳۷a.I(jG);
                }
            }
        }
        if ((i4 & 16384) != 0) {
            b bVar14 = this.f۱۱۴۰۸h;
            boolean z4 = m3.f۶۹۱۸w;
            d dVar12 = bVar14.f۷۹۳۷a;
            if (dVar12.s() != z4) {
                dVar12.L(z4);
                bVar14.f۷۹۴۲f = true;
                bVar14.a();
            }
        }
        if ((131072 & i4) != 0) {
            d dVar13 = this.f۱۱۴۰۸h.f۷۹۳۷a;
            dVar13.getClass();
            if (!j.a(null, null)) {
                dVar13.g();
            }
        }
        if ((32768 & i4) != 0) {
            b bVar15 = this.f۱۱۴۰۸h;
            int i6 = m3.f۶۹۱۹x;
            if (K.p(i6, 0)) {
                i3 = 0;
            } else if (K.p(i6, 1)) {
                i3 = 1;
            } else {
                i3 = 2;
                if (!K.p(i6, 2)) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            d dVar14 = bVar15.f۷۹۳۷a;
            if (!Y0.d.w(dVar14.M(), i3)) {
                dVar14.q(i3);
            }
        }
        if (!j.a(this.f۱۱۴۲۳w, m3.f۶۹۰۲B)) {
            I i7 = m3.f۶۹۰۲B;
            this.f۱۱۴۲۳w = i7;
            if (i7 != null) {
                b bVar16 = this.f۱۱۴۰۸h;
                if (i7 instanceof G) {
                    Z.d dVar15 = ((G) i7).f۶۸۹۴a;
                    bVar16.g(X.d.g(dVar15.f۶۷۹۶a, dVar15.f۶۷۹۷b), X.d.h(dVar15.d(), dVar15.c()), 0.0f);
                } else {
                    if (i7 instanceof F) {
                        bVar16.f۷۹۴۶j = null;
                        bVar16.f۷۹۴۴h = 9205357640488583168L;
                        bVar16.f۷۹۴۳g = 0L;
                        bVar16.f۷۹۴۵i = 0.0f;
                        bVar16.f۷۹۴۲f = true;
                        bVar16.f۷۹۴۹m = false;
                        bVar16.f۷۹۴۷k = ((F) i7).f۶۸۹۳a;
                    } else if (i7 instanceof H) {
                        H h3 = (H) i7;
                        C۰۴۵۳j r12 = h3.f۶۸۹۶b;
                        if (r12 != null) {
                            bVar16.f۷۹۴۶j = null;
                            bVar16.f۷۹۴۴h = 9205357640488583168L;
                            bVar16.f۷۹۴۳g = 0L;
                            bVar16.f۷۹۴۵i = 0.0f;
                            bVar16.f۷۹۴۲f = true;
                            bVar16.f۷۹۴۹m = false;
                            bVar16.f۷۹۴۷k = r12;
                        } else {
                            Z.e eVar = h3.f۶۸۹۵a;
                            bVar16.g(X.d.g(eVar.f۶۸۰۰a, eVar.f۶۸۰۱b), X.d.h(eVar.b(), eVar.a()), Z.a.b(eVar.f۶۸۰۷h));
                        }
                    }
                    bVar16.a();
                }
                if ((i7 instanceof F) && Build.VERSION.SDK_INT < 33 && (aVar = this.f۱۱۴۱۲l) != null) {
                    aVar.invoke();
                }
            }
            z3 = true;
        }
        this.f۱۱۴۲۱u = m3.f۶۹۰۳h;
        if (i4 != 0 || z3) {
            int i8 = Build.VERSION.SDK_INT;
            C۰۸۴۵t r3 = this.f۱۱۴۱۰j;
            if (i8 >= 26) {
                q1.f۱۱۳۲۱a.a(r3);
            } else {
                r3.invalidate();
            }
        }
    }

    @Override // p۰۶۲s0.g0
    public final void f(long j3) {
        b bVar = this.f۱۱۴۰۸h;
        if (!h.a(bVar.f۷۹۵۴r, j3)) {
            bVar.f۷۹۵۴r = j3;
            long j4 = bVar.f۷۹۵۵s;
            bVar.f۷۹۳۷a.y((int) (j3 >> 32), (int) (j3 & 4294967295L), j4);
        }
        int i3 = Build.VERSION.SDK_INT;
        C۰۸۴۵t r3 = this.f۱۱۴۱۰j;
        if (i3 >= 26) {
            q1.f۱۱۳۲۱a.a(r3);
        } else {
            r3.invalidate();
        }
    }

    @Override // p۰۶۲s0.g0
    public final void g() {
        if (this.f۱۱۴۱۷q) {
            if (!S.a(this.f۱۱۴۲۲v, S.f۶۹۴۳b) && !N0.j.a(this.f۱۱۴۰۸h.f۷۹۵۵s, this.f۱۱۴۱۳m)) {
                b bVar = this.f۱۱۴۰۸h;
                long jG = X.d.g(S.b(this.f۱۱۴۲۲v) * ((int) (this.f۱۱۴۱۳m >> 32)), S.c(this.f۱۱۴۲۲v) * ((int) (this.f۱۱۴۱۳m & 4294967295L)));
                if (!c.b(bVar.f۷۹۵۶t, jG)) {
                    bVar.f۷۹۵۶t = jG;
                    bVar.f۷۹۳۷a.I(jG);
                }
            }
            b bVar2 = this.f۱۱۴۰۸h;
            N0.b bVar3 = this.f۱۱۴۱۸r;
            k kVar = this.f۱۱۴۱۹s;
            long j3 = this.f۱۱۴۱۳m;
            boolean zA = N0.j.a(bVar2.f۷۹۵۵s, j3);
            d dVar = bVar2.f۷۹۳۷a;
            if (!zA) {
                bVar2.f۷۹۵۵s = j3;
                long j4 = bVar2.f۷۹۵۴r;
                dVar.y((int) (j4 >> 32), (int) (4294967295L & j4), j3);
                if (bVar2.f۷۹۴۴h == 9205357640488583168L) {
                    bVar2.f۷۹۴۲f = true;
                    bVar2.a();
                }
            }
            bVar2.f۷۹۳۸b = bVar3;
            bVar2.f۷۹۳۹c = kVar;
            bVar2.f۷۹۴۰d = this.f۱۱۴۰۷A;
            dVar.getClass();
            bVar2.e();
            if (this.f۱۱۴۱۷q) {
                this.f۱۱۴۱۷q = false;
                this.f۱۱۴۱۰j.v(this, false);
            }
        }
    }

    @Override // p۰۶۲s0.g0
    public final void h(long j3) {
        if (N0.j.a(j3, this.f۱۱۴۱۳m)) {
            return;
        }
        this.f۱۱۴۱۳m = j3;
        if (this.f۱۱۴۱۷q || this.f۱۱۴۱۴n) {
            return;
        }
        C۰۸۴۵t r3 = this.f۱۱۴۱۰j;
        r3.invalidate();
        if (true != this.f۱۱۴۱۷q) {
            this.f۱۱۴۱۷q = true;
            r3.v(this, true);
        }
    }

    @Override // p۰۶۲s0.g0
    public final void i(float[] fArr) {
        E.g(fArr, n());
    }

    @Override // p۰۶۲s0.g0
    public final void invalidate() {
        if (this.f۱۱۴۱۷q || this.f۱۱۴۱۴n) {
            return;
        }
        C۰۸۴۵t r3 = this.f۱۱۴۱۰j;
        r3.invalidate();
        if (true != this.f۱۱۴۱۷q) {
            this.f۱۱۴۱۷q = true;
            r3.v(this, true);
        }
    }

    @Override // p۰۶۲s0.g0
    public final boolean j(long j3) {
        float fD = c.d(j3);
        float fE = c.e(j3);
        if (this.f۱۱۴۰۸h.f۷۹۳۷a.s()) {
            return M.v(this.f۱۱۴۰۸h.c(), fD, fE, null, null);
        }
        return true;
    }

    @Override // p۰۶۲s0.g0
    public final void k(Z.b bVar, boolean z3) {
        if (!z3) {
            E.c(n(), bVar);
            return;
        }
        float[] fArrM = m();
        if (fArrM != null) {
            E.c(fArrM, bVar);
            return;
        }
        bVar.f۶۷۹۰a = 0.0f;
        bVar.f۶۷۹۱b = 0.0f;
        bVar.f۶۷۹۲c = 0.0f;
        bVar.f۶۷۹۳d = 0.0f;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p۰۶۲s0.g0
    public final void l(r rVar, b bVar) {
        int i3;
        boolean z3;
        Canvas canvasA = AbstractC۰۴۴۷d.a(rVar);
        if (!canvasA.isHardwareAccelerated()) {
            b bVar2 = this.f۱۱۴۰۸h;
            long j3 = bVar2.f۷۹۵۴r;
            float f3 = (int) (j3 >> 32);
            float f4 = (int) (j3 & 4294967295L);
            long j4 = this.f۱۱۴۱۳m;
            float f5 = f3 + ((int) (j4 >> 32));
            float f6 = f4 + ((int) (4294967295L & j4));
            if (bVar2.f۷۹۳۷a.a() < 1.0f) {
                C۰۴۵۱h r3 = this.f۱۱۴۲۵y;
                if (r3 == null) {
                    r3 = K.g();
                    this.f۱۱۴۲۵y = r3;
                }
                r3.c(this.f۱۱۴۰۸h.f۷۹۳۷a.a());
                canvasA.saveLayer(f3, f4, f5, f6, r3.f۶۹۵۷a);
            } else {
                rVar.f();
            }
            rVar.t(f3, f4);
            rVar.o(n());
            if (this.f۱۱۴۰۸h.f۷۹۳۷a.s() && this.f۱۱۴۰۸h.f۷۹۳۷a.s()) {
                I iC = this.f۱۱۴۰۸h.c();
                if (iC instanceof G) {
                    r.r(rVar, ((G) iC).f۶۸۹۴a);
                } else if (iC instanceof H) {
                    C۰۴۵۳j r4 = this.f۱۱۴۲۴x;
                    if (r4 == null) {
                        r4 = K.h();
                        this.f۱۱۴۲۴x = r4;
                    }
                    r4.f();
                    J.b(r4, ((H) iC).f۶۸۹۵a);
                    rVar.q(r4, 1);
                } else if (iC instanceof F) {
                    rVar.q(((F) iC).f۶۸۹۳a, 1);
                }
            }
            e eVar = this.f۱۱۴۱۱k;
            if (eVar != null) {
                eVar.invoke(rVar, null);
            }
            rVar.b();
            return;
        }
        g();
        this.f۱۱۴۲۶z = this.f۱۱۴۰۸h.f۷۹۳۷a.C() > 0.0f;
        p۰۰۷c0.b bVar3 = this.f۱۱۴۲۰t;
        C۰۱۷۲l r10 = bVar3.f۷۸۸۲i;
        r10.w(rVar);
        r10.f۲۴۴۲c = bVar;
        b bVar4 = this.f۱۱۴۰۸h;
        r rVarH = bVar3.a0().h();
        b bVar5 = (b) bVar3.a0().f۲۴۴۲c;
        if (bVar4.f۷۹۵۳q) {
            return;
        }
        d dVar = bVar4.f۷۹۳۷a;
        if (!dVar.l()) {
            try {
                bVar4.e();
            } catch (Throwable unused) {
            }
        }
        bVar4.a();
        boolean z4 = dVar.C() > 0.0f;
        if (z4) {
            rVarH.p();
        }
        Canvas canvasA2 = AbstractC۰۴۴۷d.a(rVarH);
        boolean z5 = !canvasA2.isHardwareAccelerated();
        if (z5) {
            canvasA2.save();
            long j5 = bVar4.f۷۹۵۴r;
            float f7 = (int) (j5 >> 32);
            float f8 = (int) (j5 & 4294967295L);
            long j6 = bVar4.f۷۹۵۵s;
            float f9 = f7 + ((int) (j6 >> 32));
            float f10 = f8 + ((int) (4294967295L & j6));
            float fA = dVar.a();
            int iH = dVar.H();
            if (fA < 1.0f || !K.o(iH, 3) || Y0.d.w(dVar.M(), 1)) {
                C۰۴۵۱h r5 = bVar4.f۷۹۵۰n;
                if (r5 == null) {
                    r5 = K.g();
                    bVar4.f۷۹۵۰n = r5;
                }
                r5.c(fA);
                r5.d(iH);
                r5.f(null);
                canvasA2.saveLayer(f7, f8, f9, f10, r5.f۶۹۵۷a);
            } else {
                canvasA2.save();
            }
            canvasA2.translate(f7, f8);
            canvasA2.concat(dVar.v());
        }
        boolean z6 = bVar4.f۷۹۴۹m || (z5 && dVar.s());
        if (z6) {
            rVarH.f();
            I iC2 = bVar4.c();
            if (iC2 instanceof G) {
                r.r(rVarH, iC2.a());
            } else if (iC2 instanceof H) {
                C۰۴۵۳j r6 = bVar4.f۷۹۴۸l;
                if (r6 != null) {
                    r6.f۶۹۶۳a.rewind();
                } else {
                    r6 = K.h();
                    bVar4.f۷۹۴۸l = r6;
                }
                J.b(r6, ((H) iC2).f۶۸۹۵a);
                rVarH.q(r6, 1);
            } else if (iC2 instanceof F) {
                rVarH.q(((F) iC2).f۶۸۹۳a, 1);
            }
        }
        if (bVar5 != 0) {
            D.F f11 = bVar5.f۷۹۵۲p;
            if (!f11.f۷۲۷a) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            p۰۳۱j.B b3 = (p۰۳۱j.B) f11.f۷۳۰d;
            if (b3 != null) {
                b3.a(bVar4);
            } else if (((b) f11.f۷۲۸b) != null) {
                int i4 = p۰۳۱j.G.f۸۵۵۴a;
                p۰۳۱j.B b4 = new p۰۳۱j.B();
                b bVar6 = (b) f11.f۷۲۸b;
                j.c(bVar6);
                b4.a(bVar6);
                b4.a(bVar4);
                f11.f۷۳۰d = b4;
                f11.f۷۲۸b = null;
            } else {
                f11.f۷۲۸b = bVar4;
            }
            p۰۳۱j.B b5 = (p۰۳۱j.B) f11.f۷۳۱e;
            if (b5 != null) {
                boolean zJ = b5.j(bVar4);
                i3 = 1;
                z3 = !zJ;
            } else {
                i3 = 1;
                if (((b) f11.f۷۲۹c) != bVar4) {
                    z3 = true;
                } else {
                    f11.f۷۲۹c = null;
                    z3 = false;
                }
            }
            if (z3) {
                bVar4.f۷۹۵۱o += i3;
            }
        }
        dVar.D(rVarH);
        if (z6) {
            rVarH.b();
        }
        if (z4) {
            rVarH.h();
        }
        if (z5) {
            canvasA2.restore();
        }
    }

    public final float[] m() {
        float[] fArrN = n();
        float[] fArrA = this.f۱۱۴۱۶p;
        if (fArrA == null) {
            fArrA = E.a();
            this.f۱۱۴۱۶p = fArrA;
        }
        if (M.s(fArrN, fArrA)) {
            return fArrA;
        }
        return null;
    }

    public final float[] n() {
        b bVar = this.f۱۱۴۰۸h;
        long jZ = X.d.E(bVar.f۷۹۵۶t) ? X.d.z(p۰۰۰a.a.l0(this.f۱۱۴۱۳m)) : bVar.f۷۹۵۶t;
        float[] fArr = this.f۱۱۴۱۵o;
        E.d(fArr);
        float[] fArrA = E.a();
        E.h(fArrA, -c.d(jZ), -c.e(jZ), 0.0f);
        E.g(fArr, fArrA);
        float[] fArrA2 = E.a();
        d dVar = bVar.f۷۹۳۷a;
        E.h(fArrA2, dVar.K(), dVar.x(), 0.0f);
        double dN = (((double) dVar.N()) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(dN);
        float fSin = (float) Math.sin(dN);
        float f3 = fArrA2[1];
        float f4 = fArrA2[2];
        float f5 = fArrA2[5];
        float f6 = fArrA2[6];
        float f7 = fArrA2[9];
        float f8 = fArrA2[10];
        float f9 = fArrA2[13];
        float f10 = fArrA2[14];
        fArrA2[1] = (f3 * fCos) - (f4 * fSin);
        fArrA2[2] = (f4 * fCos) + (f3 * fSin);
        fArrA2[5] = (f5 * fCos) - (f6 * fSin);
        fArrA2[6] = (f6 * fCos) + (f5 * fSin);
        fArrA2[9] = (f7 * fCos) - (f8 * fSin);
        fArrA2[10] = (f8 * fCos) + (f7 * fSin);
        fArrA2[13] = (f9 * fCos) - (f10 * fSin);
        fArrA2[14] = (f10 * fCos) + (f9 * fSin);
        double dZ = (((double) dVar.z()) * 3.141592653589793d) / 180.0d;
        float fCos2 = (float) Math.cos(dZ);
        float fSin2 = (float) Math.sin(dZ);
        float f11 = fArrA2[0];
        float f12 = fArrA2[2];
        float f13 = fArrA2[4];
        float f14 = fArrA2[6];
        float f15 = (f14 * fSin2) + (f13 * fCos2);
        float f16 = (f14 * fCos2) + ((-f13) * fSin2);
        float f17 = fArrA2[8];
        float f18 = fArrA2[10];
        float f19 = fArrA2[12];
        float f20 = fArrA2[14];
        fArrA2[0] = (f12 * fSin2) + (f11 * fCos2);
        fArrA2[2] = (f12 * fCos2) + ((-f11) * fSin2);
        fArrA2[4] = f15;
        fArrA2[6] = f16;
        fArrA2[8] = (f18 * fSin2) + (f17 * fCos2);
        fArrA2[10] = (f18 * fCos2) + ((-f17) * fSin2);
        fArrA2[12] = (f20 * fSin2) + (f19 * fCos2);
        fArrA2[14] = (f20 * fCos2) + ((-f19) * fSin2);
        E.e(fArrA2, dVar.G());
        E.f(fArrA2, dVar.t(), dVar.E(), 1.0f);
        E.g(fArr, fArrA2);
        float[] fArrA3 = E.a();
        E.h(fArrA3, c.d(jZ), c.e(jZ), 0.0f);
        E.g(fArr, fArrA3);
        return fArr;
    }
}
