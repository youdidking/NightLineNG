package p۰۰۷c0;

import G0.C۰۱۷۲l;
import N0.c;
import N0.k;
import Z.a;
import Z.f;
import android.graphics.Paint;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f۷۸۸۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۱۷۲l f۷۸۸۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C۰۴۵۱h f۷۸۸۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C۰۴۵۱h f۷۸۸۴k;

    public b() {
        c cVar = c.f۷۸۸۵a;
        k kVar = k.f۴۶۰۷h;
        f fVar = new f();
        a aVar = new a();
        aVar.f۷۸۷۷a = cVar;
        aVar.f۷۸۷۸b = kVar;
        aVar.f۷۸۷۹c = fVar;
        aVar.f۷۸۸۰d = 0L;
        this.f۷۸۸۱h = aVar;
        this.f۷۸۸۲i = new C۰۱۷۲l(this);
    }

    public static C۰۴۵۱h a(b bVar, long j3, e eVar, float f3, C۰۴۵۶m r5, int i3) {
        C۰۴۵۱h r3 = bVar.d(eVar);
        if (f3 != 1.0f) {
            j3 = u.b(u.d(j3) * f3, j3);
        }
        if (!u.c(K.c(r3.f۶۹۵۷a.getColor()), j3)) {
            r3.e(j3);
        }
        if (r3.f۶۹۵۹c != null) {
            r3.h(null);
        }
        if (!j.a(r3.f۶۹۶۰d, r5)) {
            r3.f(r5);
        }
        if (!K.o(r3.f۶۹۵۸b, i3)) {
            r3.d(i3);
        }
        if (!K.q(r3.f۶۹۵۷a.isFilterBitmap() ? 1 : 0, 1)) {
            r3.g(1);
        }
        return r3;
    }

    @Override // p۰۰۷c0.d
    public final void C(AbstractC۰۴۵۹p r16, long j3, long j4, long j5, float f3, e eVar, C۰۴۵۶m r25, int i3) {
        this.f۷۸۸۱h.f۷۸۷۹c.a(Z.c.d(j3), Z.c.e(j3), f.d(j4) + Z.c.d(j3), f.b(j4) + Z.c.e(j3), a.b(j5), a.c(j5), c(r16, eVar, f3, r25, i3, 1));
    }

    @Override // p۰۰۷c0.d
    public final void E(C۰۴۵۰g r9, long j3, float f3, e eVar, C۰۴۵۶m r14, int i3) {
        this.f۷۸۸۱h.f۷۸۷۹c.m(r9, j3, c(null, eVar, f3, r14, i3, 1));
    }

    @Override // p۰۰۷c0.d
    public final void N(long j3, long j4, long j5, float f3, int i3, float f4, C۰۴۵۶m r24, int i4) {
        r rVar = this.f۷۸۸۱h.f۷۸۷۹c;
        C۰۴۵۱h r5 = this.f۷۸۸۴k;
        if (r5 == null) {
            r5 = K.g();
            r5.l(1);
            this.f۷۸۸۴k = r5;
        }
        C۰۴۵۱h r11 = r5;
        long jB = f4 == 1.0f ? j3 : u.b(u.d(j3) * f4, j3);
        if (!u.c(K.c(r11.f۶۹۵۷a.getColor()), jB)) {
            r11.e(jB);
        }
        if (r11.f۶۹۵۹c != null) {
            r11.h(null);
        }
        if (!j.a(r11.f۶۹۶۰d, r24)) {
            r11.f(r24);
        }
        if (!K.o(r11.f۶۹۵۸b, i4)) {
            r11.d(i4);
        }
        Paint paint = r11.f۶۹۵۷a;
        if (paint.getStrokeWidth() != f3) {
            r11.k(f3);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            r11.f۶۹۵۷a.setStrokeMiter(4.0f);
        }
        if (!K.r(r11.a(), i3)) {
            r11.i(i3);
        }
        if (!K.s(r11.b(), 0)) {
            r11.j(0);
        }
        if (!j.a(null, null)) {
            r11.f۶۹۵۷a.setPathEffect(null);
        }
        if (!K.q(paint.isFilterBitmap() ? 1 : 0, 1)) {
            r11.g(1);
        }
        rVar.c(j4, j5, r11);
    }

    @Override // p۰۰۷c0.d
    public final void P(J j3, AbstractC۰۴۵۹p r10, float f3, e eVar, C۰۴۵۶m r13, int i3) {
        this.f۷۸۸۱h.f۷۸۷۹c.d(j3, c(r10, eVar, f3, r13, i3, 1));
    }

    @Override // p۰۰۷c0.d
    public final void S(long j3, float f3, float f4, long j4, long j5, float f5, e eVar, C۰۴۵۶m r24, int i3) {
        this.f۷۸۸۱h.f۷۸۷۹c.l(Z.c.d(j4), Z.c.e(j4), f.d(j5) + Z.c.d(j4), f.b(j5) + Z.c.e(j4), f3, f4, a(this, j3, eVar, f5, r24, i3));
    }

    @Override // p۰۰۷c0.d
    public final void U(long j3, long j4, long j5, float f3, e eVar, C۰۴۵۶m r22, int i3) {
        this.f۷۸۸۱h.f۷۸۷۹c.k(Z.c.d(j4), Z.c.e(j4), f.d(j5) + Z.c.d(j4), f.b(j5) + Z.c.e(j4), a(this, j3, eVar, f3, r22, i3));
    }

    @Override // p۰۰۷c0.d
    public final void X(AbstractC۰۴۵۹p r14, long j3, long j4, float f3, e eVar, C۰۴۵۶m r21, int i3) {
        this.f۷۸۸۱h.f۷۸۷۹c.k(Z.c.d(j3), Z.c.e(j3), f.d(j4) + Z.c.d(j3), f.b(j4) + Z.c.e(j3), c(r14, eVar, f3, r21, i3, 1));
    }

    @Override // p۰۰۷c0.d
    public final C۰۱۷۲l a0() {
        return this.f۷۸۸۲i;
    }

    @Override // N0.b
    public final float b() {
        return this.f۷۸۸۱h.f۷۸۷۷a.b();
    }

    public final C۰۴۵۱h c(AbstractC۰۴۵۹p r5, e eVar, float f3, C۰۴۵۶m r8, int i3, int i4) {
        C۰۴۵۱h r6 = d(eVar);
        if (r5 != null) {
            r5.a(f3, f(), r6);
        } else {
            if (r6.f۶۹۵۹c != null) {
                r6.h(null);
            }
            long jC = K.c(r6.f۶۹۵۷a.getColor());
            long j3 = u.f۶۹۷۷b;
            if (!u.c(jC, j3)) {
                r6.e(j3);
            }
            if (r6.f۶۹۵۷a.getAlpha() / 255.0f != f3) {
                r6.c(f3);
            }
        }
        if (!j.a(r6.f۶۹۶۰d, r8)) {
            r6.f(r8);
        }
        if (!K.o(r6.f۶۹۵۸b, i3)) {
            r6.d(i3);
        }
        if (!K.q(r6.f۶۹۵۷a.isFilterBitmap() ? 1 : 0, i4)) {
            r6.g(i4);
        }
        return r6;
    }

    public final C۰۴۵۱h d(e eVar) {
        if (j.a(eVar, g.f۷۸۸۶a)) {
            C۰۴۵۱h r5 = this.f۷۸۸۳j;
            if (r5 != null) {
                return r5;
            }
            C۰۴۵۱h r6 = K.g();
            r6.l(0);
            this.f۷۸۸۳j = r6;
            return r6;
        }
        if (!(eVar instanceof h)) {
            throw new B1.c();
        }
        C۰۴۵۱h r3 = this.f۷۸۸۴k;
        if (r3 == null) {
            r3 = K.g();
            r3.l(1);
            this.f۷۸۸۴k = r3;
        }
        Paint paint = r3.f۶۹۵۷a;
        float strokeWidth = paint.getStrokeWidth();
        h hVar = (h) eVar;
        float f3 = hVar.f۷۸۸۷a;
        if (strokeWidth != f3) {
            r3.k(f3);
        }
        int iA = r3.a();
        int i3 = hVar.f۷۸۸۹c;
        if (!K.r(iA, i3)) {
            r3.i(i3);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f4 = hVar.f۷۸۸۸b;
        if (strokeMiter != f4) {
            r3.f۶۹۵۷a.setStrokeMiter(f4);
        }
        int iB = r3.b();
        int i4 = hVar.f۷۸۹۰d;
        if (!K.s(iB, i4)) {
            r3.j(i4);
        }
        if (!j.a(null, null)) {
            r3.f۶۹۵۷a.setPathEffect(null);
        }
        return r3;
    }

    @Override // p۰۰۷c0.d
    public final k getLayoutDirection() {
        return this.f۷۸۸۱h.f۷۸۷۸b;
    }

    @Override // p۰۰۷c0.d
    public final void o(J j3, long j4, float f3, e eVar, C۰۴۵۶m r14, int i3) {
        this.f۷۸۸۱h.f۷۸۷۹c.d(j3, a(this, j4, eVar, f3, r14, i3));
    }

    @Override // N0.b
    public final float r() {
        return this.f۷۸۸۱h.f۷۸۷۷a.r();
    }

    @Override // p۰۰۷c0.d
    public final void r0(long j3, float f3, long j4, float f4, e eVar, C۰۴۵۶m r17, int i3) {
        this.f۷۸۸۱h.f۷۸۷۹c.g(f3, j4, a(this, j3, eVar, f4, r17, i3));
    }

    @Override // p۰۰۷c0.d
    public final void s0(long j3, long j4, long j5, long j6, e eVar, float f3, C۰۴۵۶m r26, int i3) {
        this.f۷۸۸۱h.f۷۸۷۹c.a(Z.c.d(j4), Z.c.e(j4), f.d(j5) + Z.c.d(j4), f.b(j5) + Z.c.e(j4), a.b(j6), a.c(j6), a(this, j3, eVar, f3, r26, i3));
    }

    @Override // p۰۰۷c0.d
    public final void t0(C۰۴۵۰g r20, long j3, long j4, long j5, long j6, float f3, e eVar, C۰۴۵۶m r31, int i3, int i4) {
        this.f۷۸۸۱h.f۷۸۷۹c.i(r20, j3, j4, j5, j6, c(null, eVar, f3, r31, i3, i4));
    }
}
