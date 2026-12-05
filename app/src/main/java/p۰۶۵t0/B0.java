package p۰۶۵t0;

import X.k;
import Y0.d;
import Z.a;
import Z.c;
import Z.e;
import Z.f;
import android.graphics.Outline;
import android.os.Build;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.F;
import p۰۰۱a0.G;
import p۰۰۱a0.H;
import p۰۰۱a0.I;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۰۱a0.r;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f۱۱۰۰۹a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Outline f۱۱۰۱۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I f۱۱۰۱۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C۰۴۵۳j f۱۱۰۱۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J f۱۱۰۱۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۱۰۱۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۱۱۰۱۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J f۱۱۰۱۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f۱۱۰۱۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f۱۱۰۱۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f۱۱۰۱۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f۱۱۰۲۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۱۱۰۲۱m;

    public B0() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f۱۱۰۱۰b = outline;
        this.f۱۱۰۱۹k = 0L;
        this.f۱۱۰۲۰l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    public final void a(r rVar) {
        d();
        J j3 = this.f۱۱۰۱۳e;
        if (j3 != null) {
            rVar.q(j3, 1);
            return;
        }
        float f3 = this.f۱۱۰۱۸j;
        if (f3 <= 0.0f) {
            rVar.s(c.d(this.f۱۱۰۱۹k), c.e(this.f۱۱۰۱۹k), c.d(this.f۱۱۰۱۹k) + f.d(this.f۱۱۰۲۰l), c.e(this.f۱۱۰۱۹k) + f.b(this.f۱۱۰۲۰l), 1);
            return;
        }
        J jH = this.f۱۱۰۱۶h;
        e eVar = this.f۱۱۰۱۷i;
        if (jH != null) {
            long j4 = this.f۱۱۰۱۹k;
            long j5 = this.f۱۱۰۲۰l;
            if (eVar == null || !d.G(eVar)) {
                float fD = c.d(this.f۱۱۰۱۹k);
                float fE = c.e(this.f۱۱۰۱۹k);
                float fD2 = f.d(this.f۱۱۰۲۰l) + c.d(this.f۱۱۰۱۹k);
                float fB = f.b(this.f۱۱۰۲۰l) + c.e(this.f۱۱۰۱۹k);
                float f4 = this.f۱۱۰۱۸j;
                long jB = k.b(f4, f4);
                long jB2 = k.b(a.b(jB), a.c(jB));
                e eVar2 = new e(fD, fE, fD2, fB, jB2, jB2, jB2, jB2);
                if (jH == null) {
                    jH = K.h();
                } else {
                    ((C۰۴۵۳j) jH).f();
                }
                J.b(jH, eVar2);
                this.f۱۱۰۱۷i = eVar2;
                this.f۱۱۰۱۶h = jH;
            } else {
                if (eVar.f۶۸۰۰a == c.d(j4)) {
                    if (eVar.f۶۸۰۱b == c.e(j4)) {
                        if (eVar.f۶۸۰۲c == f.d(j5) + c.d(j4)) {
                            if (eVar.f۶۸۰۳d != f.b(j5) + c.e(j4) || a.b(eVar.f۶۸۰۴e) != f3) {
                                float fD3 = c.d(this.f۱۱۰۱۹k);
                                float fE2 = c.e(this.f۱۱۰۱۹k);
                                float fD4 = f.d(this.f۱۱۰۲۰l) + c.d(this.f۱۱۰۱۹k);
                                float fB2 = f.b(this.f۱۱۰۲۰l) + c.e(this.f۱۱۰۱۹k);
                                float f5 = this.f۱۱۰۱۸j;
                                long jB3 = k.b(f5, f5);
                                long jB4 = k.b(a.b(jB3), a.c(jB3));
                                e eVar3 = new e(fD3, fE2, fD4, fB2, jB4, jB4, jB4, jB4);
                                if (jH == null) {
                                    jH = K.h();
                                } else {
                                    ((C۰۴۵۳j) jH).f();
                                }
                                J.b(jH, eVar3);
                                this.f۱۱۰۱۷i = eVar3;
                                this.f۱۱۰۱۶h = jH;
                            }
                        } else {
                            float fD5 = c.d(this.f۱۱۰۱۹k);
                            float fE3 = c.e(this.f۱۱۰۱۹k);
                            float fD6 = f.d(this.f۱۱۰۲۰l) + c.d(this.f۱۱۰۱۹k);
                            float fB3 = f.b(this.f۱۱۰۲۰l) + c.e(this.f۱۱۰۱۹k);
                            float f6 = this.f۱۱۰۱۸j;
                            long jB5 = k.b(f6, f6);
                            long jB6 = k.b(a.b(jB5), a.c(jB5));
                            e eVar4 = new e(fD5, fE3, fD6, fB3, jB6, jB6, jB6, jB6);
                            if (jH == null) {
                                jH = K.h();
                            } else {
                                ((C۰۴۵۳j) jH).f();
                            }
                            J.b(jH, eVar4);
                            this.f۱۱۰۱۷i = eVar4;
                            this.f۱۱۰۱۶h = jH;
                        }
                    } else {
                        float fD7 = c.d(this.f۱۱۰۱۹k);
                        float fE4 = c.e(this.f۱۱۰۱۹k);
                        float fD8 = f.d(this.f۱۱۰۲۰l) + c.d(this.f۱۱۰۱۹k);
                        float fB4 = f.b(this.f۱۱۰۲۰l) + c.e(this.f۱۱۰۱۹k);
                        float f7 = this.f۱۱۰۱۸j;
                        long jB7 = k.b(f7, f7);
                        long jB8 = k.b(a.b(jB7), a.c(jB7));
                        e eVar5 = new e(fD7, fE4, fD8, fB4, jB8, jB8, jB8, jB8);
                        if (jH == null) {
                            jH = K.h();
                        } else {
                            ((C۰۴۵۳j) jH).f();
                        }
                        J.b(jH, eVar5);
                        this.f۱۱۰۱۷i = eVar5;
                        this.f۱۱۰۱۶h = jH;
                    }
                } else {
                    float fD9 = c.d(this.f۱۱۰۱۹k);
                    float fE5 = c.e(this.f۱۱۰۱۹k);
                    float fD10 = f.d(this.f۱۱۰۲۰l) + c.d(this.f۱۱۰۱۹k);
                    float fB5 = f.b(this.f۱۱۰۲۰l) + c.e(this.f۱۱۰۱۹k);
                    float f8 = this.f۱۱۰۱۸j;
                    long jB9 = k.b(f8, f8);
                    long jB10 = k.b(a.b(jB9), a.c(jB9));
                    e eVar6 = new e(fD9, fE5, fD10, fB5, jB10, jB10, jB10, jB10);
                    if (jH == null) {
                        jH = K.h();
                    } else {
                        ((C۰۴۵۳j) jH).f();
                    }
                    J.b(jH, eVar6);
                    this.f۱۱۰۱۷i = eVar6;
                    this.f۱۱۰۱۶h = jH;
                }
            }
        } else {
            float fD11 = c.d(this.f۱۱۰۱۹k);
            float fE6 = c.e(this.f۱۱۰۱۹k);
            float fD12 = f.d(this.f۱۱۰۲۰l) + c.d(this.f۱۱۰۱۹k);
            float fB6 = f.b(this.f۱۱۰۲۰l) + c.e(this.f۱۱۰۱۹k);
            float f9 = this.f۱۱۰۱۸j;
            long jB11 = k.b(f9, f9);
            long jB12 = k.b(a.b(jB11), a.c(jB11));
            e eVar7 = new e(fD11, fE6, fD12, fB6, jB12, jB12, jB12, jB12);
            if (jH == null) {
                jH = K.h();
            } else {
                ((C۰۴۵۳j) jH).f();
            }
            J.b(jH, eVar7);
            this.f۱۱۰۱۷i = eVar7;
            this.f۱۱۰۱۶h = jH;
        }
        rVar.q(jH, 1);
    }

    public final Outline b() {
        d();
        if (this.f۱۱۰۲۱m && this.f۱۱۰۰۹a) {
            return this.f۱۱۰۱۰b;
        }
        return null;
    }

    public final boolean c(I i3, float f3, boolean z3, float f4, long j3) {
        this.f۱۱۰۱۰b.setAlpha(f3);
        boolean z4 = !j.a(this.f۱۱۰۱۱c, i3);
        if (z4) {
            this.f۱۱۰۱۱c = i3;
            this.f۱۱۰۱۴f = true;
        }
        this.f۱۱۰۲۰l = j3;
        boolean z5 = i3 != null && (z3 || f4 > 0.0f);
        if (this.f۱۱۰۲۱m != z5) {
            this.f۱۱۰۲۱m = z5;
            this.f۱۱۰۱۴f = true;
        }
        return z4;
    }

    public final void d() {
        if (this.f۱۱۰۱۴f) {
            this.f۱۱۰۱۹k = 0L;
            this.f۱۱۰۱۸j = 0.0f;
            this.f۱۱۰۱۳e = null;
            this.f۱۱۰۱۴f = false;
            this.f۱۱۰۱۵g = false;
            I i3 = this.f۱۱۰۱۱c;
            Outline outline = this.f۱۱۰۱۰b;
            if (i3 == null || !this.f۱۱۰۲۱m || f.d(this.f۱۱۰۲۰l) <= 0.0f || f.b(this.f۱۱۰۲۰l) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.f۱۱۰۰۹a = true;
            if (i3 instanceof G) {
                Z.d dVar = ((G) i3).f۶۸۹۴a;
                float f3 = dVar.f۶۷۹۶a;
                float f4 = dVar.f۶۷۹۷b;
                this.f۱۱۰۱۹k = X.d.g(f3, f4);
                this.f۱۱۰۲۰l = X.d.h(dVar.d(), dVar.c());
                outline.setRect(Math.round(dVar.f۶۷۹۶a), Math.round(f4), Math.round(dVar.f۶۷۹۸c), Math.round(dVar.f۶۷۹۹d));
                return;
            }
            if (!(i3 instanceof H)) {
                if (i3 instanceof F) {
                    e(((F) i3).f۶۸۹۳a);
                    return;
                }
                return;
            }
            e eVar = ((H) i3).f۶۸۹۵a;
            float fB = a.b(eVar.f۶۸۰۴e);
            float f5 = eVar.f۶۸۰۰a;
            float f6 = eVar.f۶۸۰۱b;
            this.f۱۱۰۱۹k = X.d.g(f5, f6);
            this.f۱۱۰۲۰l = X.d.h(eVar.b(), eVar.a());
            if (d.G(eVar)) {
                this.f۱۱۰۱۰b.setRoundRect(Math.round(f5), Math.round(f6), Math.round(eVar.f۶۸۰۲c), Math.round(eVar.f۶۸۰۳d), fB);
                this.f۱۱۰۱۸j = fB;
                return;
            }
            C۰۴۵۳j r3 = this.f۱۱۰۱۲d;
            if (r3 == null) {
                r3 = K.h();
                this.f۱۱۰۱۲d = r3;
            }
            r3.f();
            J.b(r3, eVar);
            e(r3);
        }
    }

    public final void e(J j3) {
        int i3 = Build.VERSION.SDK_INT;
        Outline outline = this.f۱۱۰۱۰b;
        if (i3 <= 28 && !((C۰۴۵۳j) j3).f۶۹۶۳a.isConvex()) {
            this.f۱۱۰۰۹a = false;
            outline.setEmpty();
            this.f۱۱۰۱۵g = true;
        } else {
            if (!(j3 instanceof C۰۴۵۳j)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((C۰۴۵۳j) j3).f۶۹۶۳a);
            this.f۱۱۰۱۵g = !outline.canClip();
        }
        this.f۱۱۰۱۳e = j3;
    }
}
