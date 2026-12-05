package p۰۶۲s0;

import G0.C۰۱۷۲l;
import N0.k;
import T.p;
import android.graphics.Paint;
import p۰۰۰a.a;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۰۱a0.r;
import p۰۰۷c0.b;
import p۰۰۷c0.d;
import p۰۰۷c0.e;
import p۰۴۵m2.j;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class G implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f۱۰۵۰۹h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC۰۷۸۱p f۱۰۵۱۰i;

    @Override // p۰۰۷c0.d
    public final void C(AbstractC۰۴۵۹p r14, long j3, long j4, long j5, float f3, e eVar, C۰۴۵۶m r23, int i3) {
        this.f۱۰۵۰۹h.C(r14, j3, j4, j5, f3, eVar, r23, i3);
    }

    @Override // p۰۰۷c0.d
    public final void E(C۰۴۵۰g r9, long j3, float f3, e eVar, C۰۴۵۶m r14, int i3) {
        this.f۱۰۵۰۹h.E(r9, j3, f3, eVar, r14, i3);
    }

    @Override // N0.b
    public final long I(long j3) {
        return this.f۱۰۵۰۹h.I(j3);
    }

    @Override // N0.b
    public final long J(float f3) {
        return this.f۱۰۵۰۹h.J(f3);
    }

    @Override // N0.b
    public final long L(long j3) {
        return this.f۱۰۵۰۹h.L(j3);
    }

    @Override // p۰۰۷c0.d
    public final void N(long j3, long j4, long j5, float f3, int i3, float f4, C۰۴۵۶m r23, int i4) {
        this.f۱۰۵۰۹h.N(j3, j4, j5, f3, i3, f4, r23, i4);
    }

    @Override // N0.b
    public final float O(float f3) {
        return this.f۱۰۵۰۹h.b() * f3;
    }

    @Override // p۰۰۷c0.d
    public final void P(J j3, AbstractC۰۴۵۹p r9, float f3, e eVar, C۰۴۵۶m r12, int i3) {
        this.f۱۰۵۰۹h.P(j3, r9, f3, eVar, r12, i3);
    }

    @Override // N0.b
    public final float Q(long j3) {
        return this.f۱۰۵۰۹h.Q(j3);
    }

    @Override // p۰۰۷c0.d
    public final void S(long j3, float f3, float f4, long j4, long j5, float f5, e eVar, C۰۴۵۶m r25, int i3) {
        this.f۱۰۵۰۹h.S(j3, f3, f4, j4, j5, f5, eVar, r25, i3);
    }

    @Override // p۰۰۷c0.d
    public final void U(long j3, long j4, long j5, float f3, e eVar, C۰۴۵۶m r21, int i3) {
        this.f۱۰۵۰۹h.U(j3, j4, j5, f3, eVar, r21, i3);
    }

    @Override // p۰۰۷c0.d
    public final void X(AbstractC۰۴۵۹p r12, long j3, long j4, float f3, e eVar, C۰۴۵۶m r19, int i3) {
        this.f۱۰۵۰۹h.X(r12, j3, j4, f3, eVar, r19, i3);
    }

    public final void a() {
        b bVar = this.f۱۰۵۰۹h;
        r rVarH = bVar.f۷۸۸۲i.h();
        InterfaceC۰۷۷۸m r3 = this.f۱۰۵۱۰i;
        j.c(r3);
        p pVar = (p) r3;
        p pVarF = pVar.f۶۴۷۰h.f۶۴۷۵m;
        if (pVarF != null && (pVarF.f۶۴۷۳k & 4) != 0) {
            while (true) {
                if (pVarF != null) {
                    int i3 = pVarF.f۶۴۷۲j;
                    if ((i3 & 2) == 0) {
                        if ((i3 & 4) != 0) {
                            break;
                        } else {
                            pVarF = pVarF.f۶۴۷۵m;
                        }
                    }
                }
                pVarF = null;
                break;
            }
        } else {
            pVarF = null;
            break;
        }
        if (pVarF == null) {
            b0 b0VarR = AbstractC۰۷۷۲g.r(r3, 4);
            if (b0VarR.Q0() == pVar.f۶۴۷۰h) {
                b0VarR = b0VarR.f۱۰۶۵۶u;
                j.c(b0VarR);
            }
            b0VarR.c1(rVarH, (p۰۰۹d0.b) bVar.f۷۸۸۲i.f۲۴۴۲c);
            return;
        }
        J.d dVar = null;
        while (pVarF != null) {
            if (pVarF instanceof InterfaceC۰۷۸۱p) {
                InterfaceC۰۷۸۱p r7 = (InterfaceC۰۷۸۱p) pVarF;
                p۰۰۹d0.b bVar2 = (p۰۰۹d0.b) bVar.f۷۸۸۲i.f۲۴۴۲c;
                b0 b0VarR2 = AbstractC۰۷۷۲g.r(r7, 4);
                long jL0 = a.l0(b0VarR2.f۱۰۰۴۶j);
                E e3 = b0VarR2.f۱۰۶۵۴s;
                e3.getClass();
                ((C۰۸۴۵t) H.a(e3)).getSharedDrawScope().c(rVarH, jL0, b0VarR2, r7, bVar2);
            } else if ((pVarF.f۶۴۷۲j & 4) != 0 && (pVarF instanceof AbstractC۰۷۷۹n)) {
                int i4 = 0;
                for (p pVar2 = ((AbstractC۰۷۷۹n) pVarF).f۱۰۷۱۲v; pVar2 != null; pVar2 = pVar2.f۶۴۷۵m) {
                    if ((pVar2.f۶۴۷۲j & 4) != 0) {
                        i4++;
                        if (i4 == 1) {
                            pVarF = pVar2;
                        } else {
                            if (dVar == null) {
                                dVar = new J.d(new p[16]);
                            }
                            if (pVarF != null) {
                                dVar.b(pVarF);
                                pVarF = null;
                            }
                            dVar.b(pVar2);
                        }
                    }
                }
                if (i4 == 1) {
                }
            }
            pVarF = AbstractC۰۷۷۲g.f(dVar);
        }
    }

    @Override // p۰۰۷c0.d
    public final C۰۱۷۲l a0() {
        return this.f۱۰۵۰۹h.f۷۸۸۲i;
    }

    @Override // N0.b
    public final float b() {
        return this.f۱۰۵۰۹h.b();
    }

    @Override // N0.b
    public final long b0(float f3) {
        return this.f۱۰۵۰۹h.b0(f3);
    }

    public final void c(r rVar, long j3, b0 b0Var, InterfaceC۰۷۸۱p r14, p۰۰۹d0.b bVar) {
        InterfaceC۰۷۸۱p r3 = this.f۱۰۵۱۰i;
        this.f۱۰۵۱۰i = r14;
        k kVar = b0Var.f۱۰۶۵۴s.f۱۰۴۹۷y;
        b bVar2 = this.f۱۰۵۰۹h;
        N0.b bVarJ = bVar2.f۷۸۸۲i.j();
        C۰۱۷۲l r4 = bVar2.f۷۸۸۲i;
        k kVarM = r4.m();
        r rVarH = r4.h();
        long jN = r4.n();
        p۰۰۹d0.b bVar3 = (p۰۰۹d0.b) r4.f۲۴۴۲c;
        r4.x(b0Var);
        r4.z(kVar);
        r4.w(rVar);
        r4.A(j3);
        r4.f۲۴۴۲c = bVar;
        rVar.f();
        try {
            r14.c(this);
            rVar.b();
            r4.x(bVarJ);
            r4.z(kVarM);
            r4.w(rVarH);
            r4.A(jN);
            r4.f۲۴۴۲c = bVar3;
            this.f۱۰۵۱۰i = r3;
        } catch (Throwable th) {
            rVar.b();
            r4.x(bVarJ);
            r4.z(kVarM);
            r4.w(rVarH);
            r4.A(jN);
            r4.f۲۴۴۲c = bVar3;
            throw th;
        }
    }

    public final void d(AbstractC۰۴۵۹p r14, long j3, long j4, float f3, int i3, float f4, C۰۴۵۶m r22, int i4) {
        b bVar = this.f۱۰۵۰۹h;
        r rVar = bVar.f۷۸۸۱h.f۷۸۷۹c;
        C۰۴۵۱h r9 = bVar.f۷۸۸۴k;
        if (r9 == null) {
            r9 = K.g();
            r9.l(1);
            bVar.f۷۸۸۴k = r9;
        }
        if (r14 != null) {
            r14.a(f4, bVar.f(), r9);
        } else if (r9.f۶۹۵۷a.getAlpha() / 255.0f != f4) {
            r9.c(f4);
        }
        if (!j.a(r9.f۶۹۶۰d, r22)) {
            r9.f(r22);
        }
        if (!K.o(r9.f۶۹۵۸b, i4)) {
            r9.d(i4);
        }
        Paint paint = r9.f۶۹۵۷a;
        if (paint.getStrokeWidth() != f3) {
            r9.k(f3);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            r9.f۶۹۵۷a.setStrokeMiter(4.0f);
        }
        if (!K.r(r9.a(), i3)) {
            r9.i(i3);
        }
        if (!K.s(r9.b(), 0)) {
            r9.j(0);
        }
        if (!j.a(null, null)) {
            r9.f۶۹۵۷a.setPathEffect(null);
        }
        if (!K.q(paint.isFilterBitmap() ? 1 : 0, 1)) {
            r9.g(1);
        }
        rVar.c(j3, j4, r9);
    }

    @Override // p۰۰۷c0.d
    public final long f() {
        return this.f۱۰۵۰۹h.f();
    }

    @Override // p۰۰۷c0.d
    public final k getLayoutDirection() {
        return this.f۱۰۵۰۹h.f۷۸۸۱h.f۷۸۷۸b;
    }

    @Override // N0.b
    public final int l(float f3) {
        return this.f۱۰۵۰۹h.l(f3);
    }

    @Override // N0.b
    public final float l0(int i3) {
        return this.f۱۰۵۰۹h.l0(i3);
    }

    @Override // N0.b
    public final float n0(long j3) {
        return this.f۱۰۵۰۹h.n0(j3);
    }

    @Override // p۰۰۷c0.d
    public final void o(J j3, long j4, float f3, e eVar, C۰۴۵۶m r14, int i3) {
        this.f۱۰۵۰۹h.o(j3, j4, f3, eVar, r14, i3);
    }

    @Override // N0.b
    public final float o0(float f3) {
        return f3 / this.f۱۰۵۰۹h.b();
    }

    @Override // N0.b
    public final float r() {
        return this.f۱۰۵۰۹h.r();
    }

    @Override // p۰۰۷c0.d
    public final void r0(long j3, float f3, long j4, float f4, e eVar, C۰۴۵۶m r19, int i3) {
        this.f۱۰۵۰۹h.r0(j3, f3, j4, f4, eVar, r19, i3);
    }

    @Override // p۰۰۷c0.d
    public final void s0(long j3, long j4, long j5, long j6, e eVar, float f3, C۰۴۵۶m r25, int i3) {
        this.f۱۰۵۰۹h.s0(j3, j4, j5, j6, eVar, f3, r25, i3);
    }

    @Override // p۰۰۷c0.d
    public final void t0(C۰۴۵۰g r17, long j3, long j4, long j5, long j6, float f3, e eVar, C۰۴۵۶m r28, int i3, int i4) {
        this.f۱۰۵۰۹h.t0(r17, j3, j4, j5, j6, f3, eVar, r28, i3, i4);
    }

    @Override // p۰۰۷c0.d
    public final long y() {
        return this.f۱۰۵۰۹h.y();
    }
}
