package p۰۰۹d0;

import D.F;
import N0.k;
import Z.d;
import Z.e;
import Z.f;
import android.graphics.Outline;
import android.os.Build;
import p۰۰۰a.a;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.G;
import p۰۰۱a0.H;
import p۰۰۱a0.I;
import p۰۰۱a0.J;
import p۰۰۷c0.c;
import p۰۳۱j.B;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f۷۹۳۷a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Outline f۷۹۴۱e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f۷۹۴۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public I f۷۹۴۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J f۷۹۴۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C۰۴۵۳j f۷۹۴۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۷۹۴۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C۰۴۵۱h f۷۹۵۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۷۹۵۱o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f۷۹۵۳q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f۷۹۵۴r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f۷۹۵۵s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f۷۹۵۶t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N0.b f۷۹۳۸b = c.f۷۸۸۵a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f۷۹۳۹c = k.f۴۶۰۷h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p۰۴۱l2.c f۷۹۴۰d = a.f۷۹۳۴j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۷۹۴۲f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f۷۹۴۳g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f۷۹۴۴h = 9205357640488583168L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final F f۷۹۵۲p = new F();

    public b(d dVar) {
        this.f۷۹۳۷a = dVar;
        dVar.L(false);
        this.f۷۹۵۴r = 0L;
        this.f۷۹۵۵s = 0L;
        this.f۷۹۵۶t = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.f۷۹۴۲f) {
            d dVar = this.f۷۹۳۷a;
            if (dVar.s() || dVar.C() > 0.0f) {
                J j3 = this.f۷۹۴۷k;
                if (j3 != null) {
                    Outline outline2 = this.f۷۹۴۱e;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f۷۹۴۱e = outline2;
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 > 28 || ((C۰۴۵۳j) j3).f۶۹۶۳a.isConvex()) {
                        if (i3 > 30) {
                            j.f۸۰۳۳a.a(outline2, j3);
                        } else {
                            if (!(j3 instanceof C۰۴۵۳j)) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline2.setConvexPath(((C۰۴۵۳j) j3).f۶۹۶۳a);
                        }
                        this.f۷۹۴۹m = !outline2.canClip();
                    } else {
                        Outline outline3 = this.f۷۹۴۱e;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.f۷۹۴۹m = true;
                    }
                    this.f۷۹۴۷k = j3;
                    outline2.setAlpha(dVar.a());
                    dVar.m(outline2);
                } else {
                    outline = this.f۷۹۴۱e;
                    if (outline == null) {
                        outline = new Outline();
                        this.f۷۹۴۱e = outline;
                    }
                    long jL0 = a.l0(this.f۷۹۵۵s);
                    long j4 = this.f۷۹۴۳g;
                    long j5 = this.f۷۹۴۴h;
                    if (j5 != 9205357640488583168L) {
                        jL0 = j5;
                    }
                    outline.setRoundRect(Math.round(Z.c.d(j4)), Math.round(Z.c.e(j4)), Math.round(f.d(jL0) + Z.c.d(j4)), Math.round(f.b(jL0) + Z.c.e(j4)), this.f۷۹۴۵i);
                    outline.setAlpha(dVar.a());
                }
            } else {
                outline = null;
            }
            dVar.m(outline);
        }
        this.f۷۹۴۲f = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:0: B:14:0x0027->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:14:0x0027->B:24:0x005e], SYNTHETIC] */
    public final void b() {
        if (this.f۷۹۵۳q && this.f۷۹۵۱o == 0) {
            F f3 = this.f۷۹۵۲p;
            b bVar = (b) f3.f۷۲۸b;
            if (bVar != null) {
                bVar.d();
                f3.f۷۲۸b = null;
            }
            B b3 = (B) f3.f۷۳۰d;
            if (b3 != null) {
                Object[] objArr = b3.f۸۵۴۶b;
                long[] jArr = b3.f۸۵۴۵a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j3 = jArr[i3];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j3) < 128) {
                                    ((b) objArr[(i3 << 3) + i5]).d();
                                }
                                j3 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                b3.b();
            }
            this.f۷۹۳۷a.p();
        }
    }

    public final I c() {
        I g3;
        I i3 = this.f۷۹۴۶j;
        J j3 = this.f۷۹۴۷k;
        if (i3 != null) {
            return i3;
        }
        if (j3 != null) {
            p۰۰۱a0.F f3 = new p۰۰۱a0.F(j3);
            this.f۷۹۴۶j = f3;
            return f3;
        }
        long jL0 = a.l0(this.f۷۹۵۵s);
        long j4 = this.f۷۹۴۳g;
        long j5 = this.f۷۹۴۴h;
        if (j5 != 9205357640488583168L) {
            jL0 = j5;
        }
        float fD = Z.c.d(j4);
        float fE = Z.c.e(j4);
        float fD2 = f.d(jL0) + fD;
        float fB = f.b(jL0) + fE;
        float f4 = this.f۷۹۴۵i;
        if (f4 > 0.0f) {
            long jB = X.k.b(f4, f4);
            long jB2 = X.k.b(Z.a.b(jB), Z.a.c(jB));
            g3 = new H(new e(fD, fE, fD2, fB, jB2, jB2, jB2, jB2));
        } else {
            g3 = new G(new d(fD, fE, fD2, fB));
        }
        this.f۷۹۴۶j = g3;
        return g3;
    }

    public final void d() {
        this.f۷۹۵۱o--;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[LOOP:0: B:20:0x005b->B:30:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[EDGE_INSN: B:34:0x0093->B:31:0x0093 BREAK  A[LOOP:0: B:20:0x005b->B:30:0x0091], SYNTHETIC] */
    public final void e() {
        F f3 = this.f۷۹۵۲p;
        f3.f۷۲۹c = (b) f3.f۷۲۸b;
        B b3 = (B) f3.f۷۳۰d;
        if (b3 != null && b3.h()) {
            B b4 = (B) f3.f۷۳۱e;
            if (b4 == null) {
                int i3 = p۰۳۱j.G.f۸۵۵۴a;
                b4 = new B();
                f3.f۷۳۱e = b4;
            }
            b4.i(b3);
            b3.b();
        }
        f3.f۷۲۷a = true;
        this.f۷۹۳۷a.u(this.f۷۹۳۸b, this.f۷۹۳۹c, this, this.f۷۹۴۰d);
        f3.f۷۲۷a = false;
        b bVar = (b) f3.f۷۲۹c;
        if (bVar != null) {
            bVar.d();
        }
        B b5 = (B) f3.f۷۳۱e;
        if (b5 == null || !b5.h()) {
            return;
        }
        Object[] objArr = b5.f۸۵۴۶b;
        long[] jArr = b5.f۸۵۴۵a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j3 = jArr[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j3) < 128) {
                            ((b) objArr[(i4 << 3) + i6]).d();
                        }
                        j3 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        b5.b();
    }

    public final void f(float f3) {
        d dVar = this.f۷۹۳۷a;
        if (dVar.a() == f3) {
            return;
        }
        dVar.d(f3);
    }

    public final void g(long j3, long j4, float f3) {
        if (Z.c.b(this.f۷۹۴۳g, j3) && f.a(this.f۷۹۴۴h, j4) && this.f۷۹۴۵i == f3 && this.f۷۹۴۷k == null) {
            return;
        }
        this.f۷۹۴۶j = null;
        this.f۷۹۴۷k = null;
        this.f۷۹۴۲f = true;
        this.f۷۹۴۹m = false;
        this.f۷۹۴۳g = j3;
        this.f۷۹۴۴h = j4;
        this.f۷۹۴۵i = f3;
        a();
    }
}
