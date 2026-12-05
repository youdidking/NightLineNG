package p۰۰۷c0;

import G0.C۰۱۷۲l;
import N0.b;
import N0.k;
import Z.c;
import Z.f;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.J;

/* JADX INFO: loaded from: classes.dex */
public interface d extends b {
    static void D(d dVar, C۰۴۵۰g r19, long j3, long j4, long j5, float f3, C۰۴۵۶m r27, int i3, int i4) {
        dVar.t0(r19, (i4 & 2) != 0 ? 0L : j3, j4, 0L, (i4 & 16) != 0 ? j4 : j5, (i4 & 32) != 0 ? 1.0f : f3, g.f۷۸۸۶a, r27, 3, (i4 & 512) != 0 ? 1 : i3);
    }

    static /* synthetic */ void F(d dVar, C۰۴۵۳j r9, long j3, h hVar, int i3) {
        e eVar = hVar;
        if ((i3 & 8) != 0) {
            eVar = g.f۷۸۸۶a;
        }
        dVar.o(r9, j3, 1.0f, eVar, null, 3);
    }

    static /* synthetic */ void W(d dVar, long j3, long j4, long j5, float f3, int i3) {
        long j6 = (i3 & 2) != 0 ? 0L : j4;
        dVar.U(j3, j6, (i3 & 4) != 0 ? u0(dVar.f(), j6) : j5, (i3 & 8) != 0 ? 1.0f : f3, g.f۷۸۸۶a, null, (i3 & 64) != 0 ? 3 : 0);
    }

    static /* synthetic */ void h0(d dVar, AbstractC۰۴۵۹p r13, long j3, long j4, float f3, e eVar, int i3) {
        long j5 = (i3 & 2) != 0 ? 0L : j3;
        dVar.X(r13, j5, (i3 & 4) != 0 ? u0(dVar.f(), j5) : j4, (i3 & 8) != 0 ? 1.0f : f3, (i3 & 16) != 0 ? g.f۷۸۸۶a : eVar, null, 3);
    }

    static void k0(d dVar, AbstractC۰۴۵۹p r15, long j3, long j4, long j5, e eVar, int i3) {
        long j6 = (i3 & 2) != 0 ? 0L : j3;
        dVar.C(r15, j6, (i3 & 4) != 0 ? u0(dVar.f(), j6) : j4, j5, 1.0f, (i3 & 32) != 0 ? g.f۷۸۸۶a : eVar, null, 3);
    }

    static /* synthetic */ void u(d dVar, J j3, AbstractC۰۴۵۹p r9, float f3, h hVar, int i3) {
        if ((i3 & 4) != 0) {
            f3 = 1.0f;
        }
        float f4 = f3;
        e eVar = hVar;
        if ((i3 & 8) != 0) {
            eVar = g.f۷۸۸۶a;
        }
        dVar.P(j3, r9, f4, eVar, null, (i3 & 32) != 0 ? 3 : 0);
    }

    static long u0(long j3, long j4) {
        return X.d.h(f.d(j3) - c.d(j4), f.b(j3) - c.e(j4));
    }

    void C(AbstractC۰۴۵۹p r3, long j3, long j4, long j5, float f3, e eVar, C۰۴۵۶m r10, int i3);

    void E(C۰۴۵۰g r3, long j3, float f3, e eVar, C۰۴۵۶m r6, int i3);

    void N(long j3, long j4, long j5, float f3, int i3, float f4, C۰۴۵۶m r10, int i4);

    void P(J j3, AbstractC۰۴۵۹p r3, float f3, e eVar, C۰۴۵۶m r5, int i3);

    void S(long j3, float f3, float f4, long j4, long j5, float f5, e eVar, C۰۴۵۶m r11, int i3);

    void U(long j3, long j4, long j5, float f3, e eVar, C۰۴۵۶m r9, int i3);

    void X(AbstractC۰۴۵۹p r3, long j3, long j4, float f3, e eVar, C۰۴۵۶m r8, int i3);

    C۰۱۷۲l a0();

    default long f() {
        return a0().n();
    }

    k getLayoutDirection();

    void o(J j3, long j4, float f3, e eVar, C۰۴۵۶m r6, int i3);

    void r0(long j3, float f3, long j4, float f4, e eVar, C۰۴۵۶m r8, int i3);

    void s0(long j3, long j4, long j5, long j6, e eVar, float f3, C۰۴۵۶m r11, int i3);

    void t0(C۰۴۵۰g r3, long j3, long j4, long j5, long j6, float f3, e eVar, C۰۴۵۶m r12, int i3, int i4);

    default long y() {
        return X.d.z(a0().n());
    }
}
