package p۰۴۶n;

import E.C0;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import N0.o;
import X.d;
import Y1.n;
import Z.c;
import Z.f;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import p۰۰۱a0.K;
import p۰۱۱d2.a;
import p۰۴۳m0.q;
import p۰۴۳m0.w;
import p۰۵۴p.A0;
import p۰۵۴p.C۰۷۱۳y0;

/* JADX INFO: renamed from: n.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۵۲m implements g0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f۹۴۵۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D f۹۴۵۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۴۵۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f۹۴۵۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۹۴۵۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f۹۴۵۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public q f۹۴۵۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final T.q f۹۴۵۷o;

    public C۰۶۵۲m(Context context, e0 e0Var) {
        D d3 = new D(context, K.C(e0Var.f۹۴۲۶a));
        this.f۹۴۵۱i = d3;
        n nVar = n.f۶۷۷۲a;
        this.f۹۴۵۲j = C۰۱۸۱d.O(nVar, X.f۲۷۲۳j);
        this.f۹۴۵۳k = true;
        this.f۹۴۵۵m = 0L;
        this.f۹۴۵۷o = w.a(T.n.f۶۴۶۹b, nVar, new C۰۶۵۱l(this, null)).j(Build.VERSION.SDK_INT >= 31 ? new C(this, d3) : new C(this, d3, e0Var));
    }

    public final void a() {
        boolean zIsFinished;
        D d3 = this.f۹۴۵۱i;
        EdgeEffect edgeEffect = d3.f۹۳۲۶d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = d3.f۹۳۲۷e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = d3.f۹۳۲۸f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = d3.f۹۳۲۹g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            g();
        }
    }

    public final long b() {
        c cVar = this.f۹۴۵۰h;
        long jZ = cVar != null ? cVar.f۶۷۹۴a : d.z(this.f۹۴۵۵m);
        return d.g(c.d(jZ) / f.d(this.f۹۴۵۵m), c.e(jZ) / f.b(this.f۹۴۵۵m));
    }

    @Override // p۰۴۶n.g0
    public final T.q c() {
        return this.f۹۴۵۷o;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b A[PHI: r4 r9
  0x008b: PHI (r4v16 android.widget.EdgeEffect) = 
  (r4v10 android.widget.EdgeEffect)
  (r4v10 android.widget.EdgeEffect)
  (r4v19 android.widget.EdgeEffect)
  (r4v19 android.widget.EdgeEffect)
 binds: [B:38:0x00ba, B:41:0x00c1, B:27:0x0089, B:30:0x0093] A[DONT_GENERATE, DONT_INLINE]
  0x008b: PHI (r9v19 int) = (r9v3 int), (r9v3 int), (r9v21 int), (r9v21 int) binds: [B:38:0x00ba, B:41:0x00c1, B:27:0x0089, B:30:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5 A[PHI: r7 r9
  0x00e5: PHI (r7v6 android.widget.EdgeEffect) = 
  (r7v3 android.widget.EdgeEffect)
  (r7v3 android.widget.EdgeEffect)
  (r7v7 android.widget.EdgeEffect)
  (r7v7 android.widget.EdgeEffect)
 binds: [B:60:0x0114, B:63:0x011b, B:49:0x00e3, B:52:0x00ed] A[DONT_GENERATE, DONT_INLINE]
  0x00e5: PHI (r9v14 int) = (r9v12 int), (r9v12 int), (r9v18 int), (r9v18 int) binds: [B:60:0x0114, B:63:0x011b, B:49:0x00e3, B:52:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0160  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177 A[PHI: r4 r6
  0x0177: PHI (r4v30 android.widget.EdgeEffect) = 
  (r4v29 android.widget.EdgeEffect)
  (r4v29 android.widget.EdgeEffect)
  (r4v39 android.widget.EdgeEffect)
  (r4v39 android.widget.EdgeEffect)
 binds: [B:85:0x0192, B:88:0x0199, B:77:0x016e, B:80:0x0175] A[DONT_GENERATE, DONT_INLINE]
  0x0177: PHI (r6v4 int) = (r6v3 int), (r6v3 int), (r6v10 int), (r6v10 int) binds: [B:85:0x0192, B:88:0x0199, B:77:0x016e, B:80:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x017b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0183  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b4 A[PHI: r4 r5
  0x01b4: PHI (r4v37 android.widget.EdgeEffect) = 
  (r4v35 android.widget.EdgeEffect)
  (r4v35 android.widget.EdgeEffect)
  (r4v38 android.widget.EdgeEffect)
  (r4v38 android.widget.EdgeEffect)
 binds: [B:102:0x01d9, B:105:0x01e0, B:93:0x01b2, B:96:0x01bc] A[DONT_GENERATE, DONT_INLINE]
  0x01b4: PHI (r5v7 int) = (r5v6 int), (r5v6 int), (r5v9 int), (r5v9 int) binds: [B:102:0x01d9, B:105:0x01e0, B:93:0x01b2, B:96:0x01bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x01c2  */
    @Override // p۰۴۶n.g0
    public final Object d(long j3, C۰۷۱۳y0 r20, c2.d dVar) throws Throwable {
        C۰۶۴۹j r5;
        float fB;
        EdgeEffect edgeEffectD;
        int iR0;
        float fC;
        EdgeEffect edgeEffectB;
        int iR1;
        long jD;
        C۰۶۵۲m r3;
        long jD2;
        float fB2;
        D d3;
        EdgeEffect edgeEffectD2;
        int iR2;
        EdgeEffect edgeEffectB2;
        int iR3;
        if (dVar instanceof C۰۶۴۹j) {
            r5 = (C۰۶۴۹j) dVar;
            int i3 = r5.f۹۴۴۱l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r5.f۹۴۴۱l = i3 - Integer.MIN_VALUE;
            } else {
                r5 = new C۰۶۴۹j(this, dVar);
            }
        } else {
            r5 = new C۰۶۴۹j(this, dVar);
        }
        Object objInvokeSuspend = r5.f۹۴۳۹j;
        a aVar = a.f۸۰۵۰h;
        int i4 = r5.f۹۴۴۱l;
        n nVar = n.f۶۷۷۲a;
        if (i4 != 0) {
            if (i4 == 1) {
                Y0.d.T(objInvokeSuspend);
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jD = r5.f۹۴۳۸i;
            r3 = r5.f۹۴۳۷h;
            Y0.d.T(objInvokeSuspend);
            jD2 = o.d(jD, ((o) objInvokeSuspend).f۴۶۱۵a);
            r3.f۹۴۵۴l = false;
            fB2 = o.b(jD2);
            d3 = r3.f۹۴۵۱i;
            if (fB2 > 0.0f) {
                edgeEffectD2 = d3.c();
                iR2 = p۰۵۳o2.a.r0(o.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectD2.isFinished()) {
                    edgeEffectD2.onAbsorb(iR2);
                }
            } else if (o.b(jD2) < 0.0f) {
                edgeEffectD2 = d3.d();
                iR2 = -p۰۵۳o2.a.r0(o.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectD2.isFinished()) {
                    edgeEffectD2.onAbsorb(iR2);
                }
            }
            if (o.c(jD2) > 0.0f) {
                edgeEffectB2 = d3.e();
                iR3 = p۰۵۳o2.a.r0(o.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectB2.isFinished()) {
                    edgeEffectB2.onAbsorb(iR3);
                }
            } else if (o.c(jD2) < 0.0f) {
                edgeEffectB2 = d3.b();
                iR3 = -p۰۵۳o2.a.r0(o.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectB2.isFinished()) {
                    edgeEffectB2.onAbsorb(iR3);
                }
            }
            if (jD2 != 0) {
                r3.g();
            }
            r3.a();
            return nVar;
        }
        Y0.d.T(objInvokeSuspend);
        if (f.e(this.f۹۴۵۵m)) {
            r5.f۹۴۴۱l = 1;
            r20.getClass();
            C۰۷۱۳y0 r4 = new C۰۷۱۳y0(r20.f۹۹۸۶k, r5);
            r4.f۹۹۸۵j = j3;
            return r4.invokeSuspend(nVar) == aVar ? aVar : nVar;
        }
        float fB3 = o.b(j3);
        D d4 = this.f۹۴۵۱i;
        if (fB3 > 0.0f && D.g(d4.f۹۳۲۸f)) {
            edgeEffectD = d4.c();
            iR0 = p۰۵۳o2.a.r0(o.b(j3));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectD.isFinished()) {
                edgeEffectD.onAbsorb(iR0);
            }
            fB = o.b(j3);
        } else if (o.b(j3) >= 0.0f || !D.g(d4.f۹۳۲۹g)) {
            fB = 0.0f;
        } else {
            edgeEffectD = d4.d();
            iR0 = -p۰۵۳o2.a.r0(o.b(j3));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectD.isFinished()) {
                edgeEffectD.onAbsorb(iR0);
            }
            fB = o.b(j3);
        }
        if (o.c(j3) > 0.0f && D.g(d4.f۹۳۲۶d)) {
            edgeEffectB = d4.e();
            iR1 = p۰۵۳o2.a.r0(o.c(j3));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectB.isFinished()) {
                edgeEffectB.onAbsorb(iR1);
            }
            fC = o.c(j3);
        } else if (o.c(j3) >= 0.0f || !D.g(d4.f۹۳۲۷e)) {
            fC = 0.0f;
        } else {
            edgeEffectB = d4.b();
            iR1 = -p۰۵۳o2.a.r0(o.c(j3));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectB.isFinished()) {
                edgeEffectB.onAbsorb(iR1);
            }
            fC = o.c(j3);
        }
        long jW = p۰۵۳o2.a.w(fB, fC);
        if (jW != 0) {
            g();
        }
        jD = o.d(j3, jW);
        r5.f۹۴۳۷h = this;
        r5.f۹۴۳۸i = jD;
        r5.f۹۴۴۱l = 2;
        r20.getClass();
        C۰۷۱۳y0 r6 = new C۰۷۱۳y0(r20.f۹۹۸۶k, r5);
        r6.f۹۹۸۵j = jD;
        objInvokeSuspend = r6.invokeSuspend(nVar);
        if (objInvokeSuspend == aVar) {
            return aVar;
        }
        r3 = this;
        jD2 = o.d(jD, ((o) objInvokeSuspend).f۴۶۱۵a);
        r3.f۹۴۵۴l = false;
        fB2 = o.b(jD2);
        d3 = r3.f۹۴۵۱i;
        if (fB2 > 0.0f) {
            edgeEffectD2 = d3.c();
            iR2 = p۰۵۳o2.a.r0(o.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectD2.onAbsorb(iR2);
            } else {
                edgeEffectD2.onAbsorb(iR2);
            }
        } else if (o.b(jD2) < 0.0f) {
            edgeEffectD2 = d3.d();
            iR2 = -p۰۵۳o2.a.r0(o.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectD2.onAbsorb(iR2);
            } else {
                edgeEffectD2.onAbsorb(iR2);
            }
        }
        if (o.c(jD2) > 0.0f) {
            edgeEffectB2 = d3.e();
            iR3 = p۰۵۳o2.a.r0(o.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectB2.onAbsorb(iR3);
            } else {
                edgeEffectB2.onAbsorb(iR3);
            }
        } else if (o.c(jD2) < 0.0f) {
            edgeEffectB2 = d3.b();
            iR3 = -p۰۵۳o2.a.r0(o.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectB2.onAbsorb(iR3);
            } else {
                edgeEffectB2.onAbsorb(iR3);
            }
        }
        if (jD2 != 0) {
            r3.g();
        }
        r3.a();
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x0136  */
    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0143  */
    /* JADX WARN: Code duplicated, block: B:72:0x0147  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x014e  */
    @Override // p۰۴۶n.g0
    public final long e(long j3, int i3, C0 c3) {
        float fH;
        EdgeEffect edgeEffectB;
        float fJ;
        EdgeEffect edgeEffectD;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        if (f.e(this.f۹۴۵۵m)) {
            c3.getClass();
            A0 a1 = (A0) c3.f۹۰۷j;
            return new c(A0.a(a1, a1.f۹۶۳۴h, j3, a1.f۹۶۳۳g)).f۶۷۹۴a;
        }
        boolean z7 = this.f۹۴۵۴l;
        boolean z8 = true;
        D d3 = this.f۹۴۵۱i;
        if (!z7) {
            if (D.g(d3.f۹۳۲۸f)) {
                i(0L);
            }
            if (D.g(d3.f۹۳۲۹g)) {
                j(0L);
            }
            if (D.g(d3.f۹۳۲۶d)) {
                k(0L);
            }
            if (D.g(d3.f۹۳۲۷e)) {
                h(0L);
            }
            this.f۹۴۵۴l = true;
        }
        if (c.e(j3) == 0.0f) {
            fH = 0.0f;
        } else if (D.g(d3.f۹۳۲۶d)) {
            fH = k(j3);
            if (!D.g(d3.f۹۳۲۶d)) {
                edgeEffectB = d3.e();
                edgeEffectB.onRelease();
            }
        } else if (D.g(d3.f۹۳۲۷e)) {
            fH = h(j3);
            if (!D.g(d3.f۹۳۲۷e)) {
                edgeEffectB = d3.b();
                edgeEffectB.onRelease();
            }
        } else {
            fH = 0.0f;
        }
        if (c.d(j3) == 0.0f) {
            fJ = 0.0f;
        } else if (D.g(d3.f۹۳۲۸f)) {
            fJ = i(j3);
            if (!D.g(d3.f۹۳۲۸f)) {
                edgeEffectD = d3.c();
                edgeEffectD.onRelease();
            }
        } else if (D.g(d3.f۹۳۲۹g)) {
            fJ = j(j3);
            if (!D.g(d3.f۹۳۲۹g)) {
                edgeEffectD = d3.d();
                edgeEffectD.onRelease();
            }
        } else {
            fJ = 0.0f;
        }
        long jG = d.g(fJ, fH);
        if (!c.b(jG, 0L)) {
            g();
        }
        long jG2 = c.g(j3, jG);
        c3.getClass();
        A0 a3 = (A0) c3.f۹۰۷j;
        long j4 = new c(A0.a(a3, a3.f۹۶۳۴h, jG2, a3.f۹۶۳۳g)).f۶۷۹۴a;
        long jG3 = c.g(jG2, j4);
        if (i3 == 1) {
            if (c.d(jG3) > 0.5f) {
                i(jG3);
            } else {
                if (c.d(jG3) < -0.5f) {
                    j(jG3);
                } else {
                    z5 = false;
                }
                if (c.e(jG3) > 0.5f) {
                    k(jG3);
                } else {
                    if (c.e(jG3) < -0.5f) {
                        h(jG3);
                    } else {
                        z6 = false;
                    }
                    if (!z5 || z6) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                z6 = true;
                if (z5) {
                }
                z3 = true;
            }
            z5 = true;
            if (c.e(jG3) > 0.5f) {
                k(jG3);
            } else {
                if (c.e(jG3) < -0.5f) {
                    h(jG3);
                } else {
                    z6 = false;
                }
                if (z5) {
                }
                z3 = true;
            }
            z6 = true;
            if (z5) {
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (!D.f(d3.f۹۳۲۸f) || c.d(j3) >= 0.0f) {
            z4 = false;
        } else {
            EdgeEffect edgeEffectC = d3.c();
            float fD = c.d(j3);
            if (edgeEffectC instanceof N) {
                N n3 = (N) edgeEffectC;
                float f3 = n3.f۹۳۵۷b + fD;
                n3.f۹۳۵۷b = f3;
                if (Math.abs(f3) > n3.f۹۳۵۶a) {
                    n3.onRelease();
                }
            } else {
                edgeEffectC.onRelease();
            }
            z4 = !D.f(d3.f۹۳۲۸f);
        }
        if (D.f(d3.f۹۳۲۹g) && c.d(j3) > 0.0f) {
            EdgeEffect edgeEffectD2 = d3.d();
            float fD2 = c.d(j3);
            if (edgeEffectD2 instanceof N) {
                N n4 = (N) edgeEffectD2;
                float f4 = n4.f۹۳۵۷b + fD2;
                n4.f۹۳۵۷b = f4;
                if (Math.abs(f4) > n4.f۹۳۵۶a) {
                    n4.onRelease();
                }
            } else {
                edgeEffectD2.onRelease();
            }
            z4 = z4 || !D.f(d3.f۹۳۲۹g);
        }
        if (D.f(d3.f۹۳۲۶d) && c.e(j3) < 0.0f) {
            EdgeEffect edgeEffectE = d3.e();
            float fE = c.e(j3);
            if (edgeEffectE instanceof N) {
                N n5 = (N) edgeEffectE;
                float f5 = n5.f۹۳۵۷b + fE;
                n5.f۹۳۵۷b = f5;
                if (Math.abs(f5) > n5.f۹۳۵۶a) {
                    n5.onRelease();
                }
            } else {
                edgeEffectE.onRelease();
            }
            z4 = z4 || !D.f(d3.f۹۳۲۶d);
        }
        if (D.f(d3.f۹۳۲۷e) && c.e(j3) > 0.0f) {
            EdgeEffect edgeEffectB2 = d3.b();
            float fE2 = c.e(j3);
            if (edgeEffectB2 instanceof N) {
                N n6 = (N) edgeEffectB2;
                float f6 = n6.f۹۳۵۷b + fE2;
                n6.f۹۳۵۷b = f6;
                if (Math.abs(f6) > n6.f۹۳۵۶a) {
                    n6.onRelease();
                }
            } else {
                edgeEffectB2.onRelease();
            }
            z4 = z4 || !D.f(d3.f۹۳۲۷e);
        }
        if (!z4 && !z3) {
            z8 = false;
        }
        if (z8) {
            g();
        }
        return c.h(jG, j4);
    }

    @Override // p۰۴۶n.g0
    public final boolean f() {
        D d3 = this.f۹۴۵۱i;
        EdgeEffect edgeEffect = d3.f۹۳۲۶d;
        C۰۶۵۳n r3 = C۰۶۵۳n.f۹۴۵۹a;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? r3.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = d3.f۹۳۲۷e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? r3.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = d3.f۹۳۲۸f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? r3.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = d3.f۹۳۲۹g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? r3.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    public final void g() {
        if (this.f۹۴۵۳k) {
            this.f۹۴۵۲j.setValue(n.f۶۷۷۲a);
        }
    }

    public final float h(long j3) {
        float fD = c.d(b());
        float fE = c.e(j3) / f.b(this.f۹۴۵۵m);
        EdgeEffect edgeEffectB = this.f۹۴۵۱i.b();
        float fC = -fE;
        float f3 = 1 - fD;
        int i3 = Build.VERSION.SDK_INT;
        C۰۶۵۳n r4 = C۰۶۵۳n.f۹۴۵۹a;
        if (i3 >= 31) {
            fC = r4.c(edgeEffectB, fC, f3);
        } else {
            edgeEffectB.onPull(fC, f3);
        }
        return (Build.VERSION.SDK_INT >= 31 ? r4.b(edgeEffectB) : 0.0f) == 0.0f ? f.b(this.f۹۴۵۵m) * (-fC) : c.e(j3);
    }

    public final float i(long j3) {
        float fE = c.e(b());
        float fD = c.d(j3) / f.d(this.f۹۴۵۵m);
        EdgeEffect edgeEffectC = this.f۹۴۵۱i.c();
        float f3 = 1 - fE;
        int i3 = Build.VERSION.SDK_INT;
        C۰۶۵۳n r4 = C۰۶۵۳n.f۹۴۵۹a;
        if (i3 >= 31) {
            fD = r4.c(edgeEffectC, fD, f3);
        } else {
            edgeEffectC.onPull(fD, f3);
        }
        return (Build.VERSION.SDK_INT >= 31 ? r4.b(edgeEffectC) : 0.0f) == 0.0f ? f.d(this.f۹۴۵۵m) * fD : c.d(j3);
    }

    public final float j(long j3) {
        float fE = c.e(b());
        float fD = c.d(j3) / f.d(this.f۹۴۵۵m);
        EdgeEffect edgeEffectD = this.f۹۴۵۱i.d();
        float fC = -fD;
        int i3 = Build.VERSION.SDK_INT;
        C۰۶۵۳n r4 = C۰۶۵۳n.f۹۴۵۹a;
        if (i3 >= 31) {
            fC = r4.c(edgeEffectD, fC, fE);
        } else {
            edgeEffectD.onPull(fC, fE);
        }
        return (Build.VERSION.SDK_INT >= 31 ? r4.b(edgeEffectD) : 0.0f) == 0.0f ? f.d(this.f۹۴۵۵m) * (-fC) : c.d(j3);
    }

    public final float k(long j3) {
        float fD = c.d(b());
        float fE = c.e(j3) / f.b(this.f۹۴۵۵m);
        EdgeEffect edgeEffectE = this.f۹۴۵۱i.e();
        int i3 = Build.VERSION.SDK_INT;
        C۰۶۵۳n r4 = C۰۶۵۳n.f۹۴۵۹a;
        if (i3 >= 31) {
            fE = r4.c(edgeEffectE, fE, fD);
        } else {
            edgeEffectE.onPull(fE, fD);
        }
        return (Build.VERSION.SDK_INT >= 31 ? r4.b(edgeEffectE) : 0.0f) == 0.0f ? f.b(this.f۹۴۵۵m) * fE : c.e(j3);
    }

    public final void l(long j3) {
        boolean zA = f.a(this.f۹۴۵۵m, 0L);
        boolean z3 = !f.a(j3, this.f۹۴۵۵m);
        this.f۹۴۵۵m = j3;
        if (z3) {
            long jM = p۰۰۰a.a.m(p۰۵۳o2.a.r0(f.d(j3)), p۰۵۳o2.a.r0(f.b(j3)));
            D d3 = this.f۹۴۵۱i;
            d3.f۹۳۲۵c = jM;
            EdgeEffect edgeEffect = d3.f۹۳۲۶d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jM >> 32), (int) (jM & 4294967295L));
            }
            EdgeEffect edgeEffect2 = d3.f۹۳۲۷e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jM >> 32), (int) (jM & 4294967295L));
            }
            EdgeEffect edgeEffect3 = d3.f۹۳۲۸f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jM & 4294967295L), (int) (jM >> 32));
            }
            EdgeEffect edgeEffect4 = d3.f۹۳۲۹g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jM & 4294967295L), (int) (jM >> 32));
            }
            EdgeEffect edgeEffect5 = d3.f۹۳۳۰h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jM >> 32), (int) (jM & 4294967295L));
            }
            EdgeEffect edgeEffect6 = d3.f۹۳۳۱i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jM >> 32), (int) (jM & 4294967295L));
            }
            EdgeEffect edgeEffect7 = d3.f۹۳۳۲j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jM & 4294967295L), (int) (jM >> 32));
            }
            EdgeEffect edgeEffect8 = d3.f۹۳۳۳k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jM & 4294967295L), (int) (jM >> 32));
            }
        }
        if (zA || !z3) {
            return;
        }
        g();
        a();
    }
}
