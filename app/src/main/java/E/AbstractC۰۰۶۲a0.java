package E;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.AbstractC۰۶۳۵y;
import p۰۴۲m.InterfaceC۰۶۳۴x;
import p۰۴۶n.C۰۶۵۸t;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۵t0.AbstractC۰۸۵۴x0;

/* JADX INFO: renamed from: E.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۶۲a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f۱۲۴۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f۱۲۴۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f۱۲۴۶c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f۱۲۴۷d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f۱۲۴۸e = 112;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f۱۲۴۹f = 280;

    static {
        float f3 = 48;
        f۱۲۴۴a = f3;
        f۱۲۴۵b = f3;
    }

    public static final void a(T.q qVar, p۰۴۲m.K k2, InterfaceC۰۱۸۲d0 r31, p۰۴۶n.s0 s0Var, p۰۰۱a0.O o3, long j3, float f3, float f4, C۰۶۵۸t r38, P.a aVar, C۰۲۰۷q r40, int i3) {
        int i4;
        boolean z3;
        InterfaceC۰۶۳۴x r14;
        p۰۴۲m.l0 l0VarI;
        boolean z4;
        int i5;
        int i6;
        r40.b0(-151448888);
        if ((i3 & 6) == 0) {
            i4 = (r40.g(qVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? r40.g(k2) : r40.i(k2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r40.g(r31) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r40.g(s0Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r40.g(o3) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i4 |= r40.f(j3) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i4 |= r40.d(f3) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= r40.d(f4) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i4 |= r40.g(r38) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i4 |= r40.i(aVar) ? 536870912 : 268435456;
        }
        if ((i4 & 306783379) == 306783378 && r40.F()) {
            r40.U();
        } else {
            int i7 = 48 | ((i4 >> 3) & 14);
            int i8 = p۰۴۲m.k0.f۹۱۳۹a;
            boolean z5 = (((i7 & 14) ^ 6) > 4 && r40.g(k2)) || (i7 & 6) == 4;
            Object objP = r40.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (z5 || objP == obj) {
                objP = new p۰۴۲m.g0(k2, null, "DropDownMenu");
                r40.j0(objP);
            }
            p۰۴۲m.g0 g0Var = (p۰۴۲m.g0) objP;
            r40.Z(1030744251);
            g0Var.a(k2.f۸۹۶۳c.getValue(), r40, 0);
            r40.r(false);
            boolean zG = r40.g(g0Var);
            Object objP2 = r40.P();
            if (zG || objP2 == obj) {
                objP2 = new p۰۴۲m.j0(g0Var, 0);
                r40.j0(objP2);
            }
            C۰۱۸۱d.d(g0Var, (p۰۴۱l2.c) objP2, r40);
            p۰۴۲m.m0 m0Var = p۰۴۲m.n0.f۹۱۵۲a;
            boolean zBooleanValue = ((Boolean) g0Var.c()).booleanValue();
            r40.Z(2139028452);
            float f5 = zBooleanValue ? 1.0f : 0.8f;
            r40.r(false);
            Float fValueOf = Float.valueOf(f5);
            C۰۱۹۸l0 r15 = g0Var.f۹۱۱۵d;
            boolean zBooleanValue2 = ((Boolean) r15.getValue()).booleanValue();
            r40.Z(2139028452);
            float f6 = zBooleanValue2 ? 1.0f : 0.8f;
            r40.r(false);
            Float fValueOf2 = Float.valueOf(f6);
            p۰۴۲m.b0 b0VarF = g0Var.f();
            r40.Z(1033023423);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            if (b0VarF.a(bool, bool2)) {
                l0VarI = AbstractC۰۶۱۶e.i(120, 0, AbstractC۰۶۳۵y.f۹۱۹۶b, 2);
                z4 = false;
                z3 = true;
                r14 = null;
            } else {
                z3 = true;
                r14 = null;
                l0VarI = AbstractC۰۶۱۶e.i(1, 74, null, 4);
                z4 = false;
            }
            r40.r(z4);
            InterfaceC۰۶۳۴x r4 = r14;
            p۰۴۲m.d0 d0VarB = p۰۴۲m.k0.b(g0Var, fValueOf, fValueOf2, l0VarI, m0Var, r40, 0);
            boolean zBooleanValue3 = ((Boolean) g0Var.c()).booleanValue();
            r40.Z(-249413128);
            float f7 = zBooleanValue3 ? 1.0f : 0.0f;
            r40.r(false);
            Float fValueOf3 = Float.valueOf(f7);
            boolean zBooleanValue4 = ((Boolean) r15.getValue()).booleanValue();
            r40.Z(-249413128);
            float f8 = zBooleanValue4 ? 1.0f : 0.0f;
            boolean z6 = false;
            r40.r(false);
            Float fValueOf4 = Float.valueOf(f8);
            p۰۴۲m.b0 b0VarF2 = g0Var.f();
            r40.Z(-1355418157);
            if (b0VarF2.a(bool, bool2)) {
                i6 = 30;
                i5 = 6;
            } else {
                i5 = 6;
                i6 = 75;
            }
            p۰۴۲m.l0 l0VarI2 = AbstractC۰۶۱۶e.i(i6, 0, r4, i5);
            r40.r(false);
            p۰۴۲m.d0 d0VarB2 = p۰۴۲m.k0.b(g0Var, fValueOf3, fValueOf4, l0VarI2, m0Var, r40, 0);
            boolean zBooleanValue5 = ((Boolean) r40.l(AbstractC۰۸۵۴x0.f۱۱۴۳۸a)).booleanValue();
            T.n nVar = T.n.f۶۴۶۹b;
            boolean zH = r40.h(zBooleanValue5) | r40.g(d0VarB) | ((i4 & 112) == 32 || ((i4 & 64) != 0 && r40.i(k2))) | r40.g(d0VarB2) | ((i4 & 896) == 256);
            Object objP3 = r40.P();
            if (zH || objP3 == obj) {
                Object u3 = new U(zBooleanValue5, k2, r31, d0VarB, d0VarB2);
                r40.j0(u3);
                objP3 = u3;
            }
            int i9 = i4 >> 9;
            int i10 = i4 >> 6;
            b2.a(androidx.compose.ui.graphics.a.a(nVar, (p۰۴۱l2.c) objP3), o3, j3, 0L, f3, f4, r38, P.b.c(1573559053, new V(qVar, s0Var, aVar, z6), r40), r40, (i9 & 896) | (i9 & 112) | 12582912 | (57344 & i10) | (458752 & i10) | (i10 & 3670016), 8);
        }
        C۰۲۱۵u0 r13 = r40.v();
        if (r13 != null) {
            r13.f۲۸۶۳d = new W(qVar, k2, r31, s0Var, o3, j3, f3, f4, r38, aVar, i3);
        }
    }

    public static final void b(P.a aVar, p۰۴۱l2.a aVar2, T.q qVar, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, boolean z3, T t3, p۰۵۸r.M m3, p۰۵۵q.l lVar, C۰۲۰۷q r27, int i3) {
        int i4;
        r27.b0(-1564716777);
        if ((i3 & 6) == 0) {
            i4 = (r27.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r27.i(aVar2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r27.g(qVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r27.i(eVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r27.i(eVar2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= r27.h(z3) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= r27.g(t3) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= r27.g(m3) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= r27.g(lVar) ? 67108864 : 33554432;
        }
        if ((i4 & 38347923) == 38347922 && r27.F()) {
            r27.U();
        } else {
            T.q qVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.c.k(androidx.compose.foundation.layout.c.c(androidx.compose.foundation.a.c(qVar, lVar, AbstractC۰۱۰۵o1.a(true, 0.0f, r27, 6, 6), z3, null, aVar2, 24), 1.0f), f۱۲۴۸e, f۱۲۴۵b, f۱۲۴۹f, Float.NaN), m3);
            p۰۵۸r.T tA = p۰۵۸r.S.a(AbstractC۰۷۵۲l.f۱۰۲۴۴a, T.b.f۶۴۵۱r, r27, 48);
            int i5 = r27.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r14 = r27.n();
            T.q qVarD = T.a.d(r27, qVarF);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r15 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r27.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r27.d0();
            if (r27.f۲۸۰۹O) {
                r27.m(r15);
            } else {
                r27.m0();
            }
            C۰۱۸۱d.V(r27, tA, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r27, r14, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r27.f۲۸۰۹O || !p۰۴۵m2.j.a(r27.P(), Integer.valueOf(i5))) {
                A.k.p(i5, r27, i5, r3);
            }
            C۰۱۸۱d.V(r27, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            h2.a(((i2) r27.l(j2.f۱۵۳۵a)).f۱۵۲۵m, P.b.c(1065051884, new Z(eVar, t3, z3, eVar2, aVar), r27), r27, 48);
            r27.r(true);
        }
        C۰۲۱۵u0 r12 = r27.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new C۰۰۶۷c(aVar, aVar2, qVar, eVar, eVar2, z3, t3, m3, lVar, i3, 1);
        }
    }
}
