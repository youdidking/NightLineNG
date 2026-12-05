package E;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import p۰۵۶q0.AbstractC۰۷۱۸c;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۶۰u;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public abstract class W1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f۱۱۸۰d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f۱۱۸۳g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f۱۱۷۷a = 600;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f۱۱۷۸b = 30;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f۱۱۷۹c = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f۱۱۸۱e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f۱۱۸۲f = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f۱۱۸۴h = 12;

    static {
        float f3 = 8;
        f۱۱۸۰d = f3;
        f۱۱۸۳g = f3;
    }

    public static final void a(T.q qVar, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, boolean z3, p۰۰۱a0.O o3, long j3, long j4, long j5, long j6, P.a aVar, C۰۲۰۷q r35, int i3) {
        int i4;
        r35.b0(-1235788955);
        if ((i3 & 6) == 0) {
            i4 = (r35.g(qVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r35.i(eVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r35.i(eVar2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r35.h(z3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r35.g(o3) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= r35.f(j3) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= r35.f(j4) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= r35.f(j5) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= r35.f(j6) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            i4 |= r35.i(aVar) ? 536870912 : 268435456;
        }
        if ((306783379 & i4) == 306783378 && r35.F()) {
            r35.U();
        } else {
            r35.W();
            if ((i3 & 1) != 0 && !r35.D()) {
                r35.U();
            }
            r35.s();
            int i5 = (i4 & 14) | 12779520;
            int i6 = i4 >> 9;
            b2.a(qVar, o3, j3, j4, 0.0f, G.l.f۲۲۸۵a, null, P.b.c(-1829663446, new S1(z3, eVar, aVar, eVar2, j5, j6), r35), r35, i5 | (i6 & 112) | (i6 & 896) | (i6 & 7168), 80);
        }
        C۰۲۱۵u0 r12 = r35.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new T1(qVar, eVar, eVar2, z3, o3, j3, j4, j5, j6, aVar, i3);
        }
    }

    public static final void b(K1 k2, T.q qVar, boolean z3, p۰۰۱a0.O o3, long j3, long j4, long j5, long j6, long j7, C۰۲۰۷q r46, int i3, int i4) {
        int i5;
        long jD;
        long jD2;
        T.q qVar2;
        int i6;
        long j8;
        long jD3;
        long jD4;
        long jD5;
        long j9;
        boolean z4;
        p۰۰۱a0.O o4;
        P.a aVarC;
        boolean z5;
        p۰۰۱a0.O o5;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        T.q qVar3;
        r46.b0(274621471);
        if ((i3 & 6) == 0) {
            i5 = (r46.g(k2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i5 | 432;
        if ((i3 & 3072) == 0) {
            i7 = i5 | 1456;
        }
        if ((i3 & 24576) == 0) {
            jD = j3;
            i7 |= ((i4 & 16) == 0 && r46.f(jD)) ? 16384 : 8192;
        } else {
            jD = j3;
        }
        if ((196608 & i3) == 0) {
            jD2 = j4;
            i7 |= ((i4 & 32) == 0 && r46.f(jD2)) ? 131072 : 65536;
        } else {
            jD2 = j4;
        }
        if ((1572864 & i3) == 0) {
            i7 |= 524288;
        }
        if ((12582912 & i3) == 0) {
            i7 |= 4194304;
        }
        if ((100663296 & i3) == 0) {
            i7 |= 33554432;
        }
        if ((38347923 & i7) == 38347922 && r46.F()) {
            r46.U();
            qVar3 = qVar;
            z5 = z3;
            j12 = j5;
            j13 = j6;
            j14 = j7;
            j11 = jD2;
            j10 = jD;
            o5 = o3;
        } else {
            r46.W();
            if ((i3 & 1) == 0 || r46.D()) {
                T.n nVar = T.n.f۶۴۶۹b;
                p۰۰۱a0.O oA = AbstractC۰۱۳۴y1.a(G.l.f۲۲۸۶b, r46);
                int i8 = i7 & (-7169);
                if ((i4 & 16) != 0) {
                    jD = AbstractC۰۱۱۷t.d(6, r46);
                    i8 = i7 & (-64513);
                }
                if ((i4 & 32) != 0) {
                    jD2 = AbstractC۰۱۱۷t.d(G.l.f۲۲۸۸d, r46);
                    i8 &= -458753;
                }
                int i9 = i8 & (-267911169);
                qVar2 = nVar;
                i6 = i9;
                j8 = jD2;
                jD3 = AbstractC۰۱۱۷t.d(5, r46);
                jD4 = AbstractC۰۱۱۷t.d(5, r46);
                jD5 = AbstractC۰۱۱۷t.d(G.l.f۲۲۸۷c, r46);
                j9 = jD;
                z4 = false;
                o4 = oA;
            } else {
                r46.U();
                int i10 = i7 & (-7169);
                if ((i4 & 16) != 0) {
                    i10 = i7 & (-64513);
                }
                if ((i4 & 32) != 0) {
                    i10 &= -458753;
                }
                i6 = i10 & (-267911169);
                qVar2 = qVar;
                z4 = z3;
                o4 = o3;
                jD3 = j5;
                jD4 = j6;
                jD5 = j7;
                j9 = jD;
                j8 = jD2;
            }
            r46.s();
            String str = k2.f۱۰۱۲a.f۱۰۲۳b;
            r46.Z(1561344786);
            if (str != null) {
                aVarC = P.b.c(-1378313599, new C۰۱۰۶p(jD3, k2, str, 1), r46);
            } else {
                aVarC = null;
            }
            r46.r(false);
            r46.Z(1561358724);
            P.a aVarC2 = k2.f۱۰۱۲a.f۱۰۲۴c ? P.b.c(-1812633777, new U1(k2, 1), r46) : null;
            r46.r(false);
            int i11 = i6 << 3;
            T.q qVar4 = qVar2;
            a(androidx.compose.foundation.layout.a.g(qVar2, 12), aVarC, aVarC2, z4, o4, j9, j8, jD4, jD5, P.b.c(-1266389126, new U1(k2, 0), r46), r46, (i11 & 7168) | 805306368 | (458752 & i11) | (i11 & 3670016));
            z5 = z4;
            o5 = o4;
            j10 = j9;
            j11 = j8;
            j12 = jD3;
            j13 = jD4;
            j14 = jD5;
            qVar3 = qVar4;
        }
        C۰۲۱۵u0 r15 = r46.v();
        if (r15 != null) {
            r15.f۲۸۶۳d = new V1(k2, qVar3, z5, o5, j10, j11, j12, j13, j14, i3, i4);
        }
    }

    public static final void c(P.a aVar, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, B0.J j3, long j4, long j5, C۰۲۰۷q r34, int i3) {
        int i4;
        r34.b0(-1332496681);
        if ((i3 & 6) == 0) {
            i4 = (r34.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r34.i(eVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r34.i(eVar2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r34.g(j3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r34.f(j4) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= r34.f(j5) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && r34.F()) {
            r34.U();
        } else {
            T.n nVar = T.n.f۶۴۶۹b;
            T.q qVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.c.c(androidx.compose.foundation.layout.c.m(nVar, f۱۱۷۷a), 1.0f), f۱۱۷۹c, 0.0f, 0.0f, f۱۱۸۱e, 6);
            C۰۷۴۴d r15 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
            C۰۷۶۰u r16 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r34, 0);
            int i5 = r34.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r12 = r34.n();
            T.q qVarD = T.a.d(r34, qVarJ);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r9 = C۰۷۷۵j.f۱۰۶۹۵b;
            boolean z3 = r34.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
            if (!z3) {
                C۰۱۸۱d.J();
                throw null;
            }
            r34.d0();
            if (r34.f۲۸۰۹O) {
                r34.m(r9);
            } else {
                r34.m0();
            }
            C۰۷۷۴i r8 = C۰۷۷۵j.f۱۰۶۹۸e;
            C۰۱۸۱d.V(r34, r16, r8);
            C۰۷۷۴i r17 = C۰۷۷۵j.f۱۰۶۹۷d;
            C۰۱۸۱d.V(r34, r12, r17);
            C۰۷۷۴i r13 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r34.f۲۸۰۹O || !p۰۴۵m2.j.a(r34.P(), Integer.valueOf(i5))) {
                A.k.p(i5, r34, i5, r13);
            }
            C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۶c;
            C۰۱۸۱d.V(r34, qVarD, r3);
            float f3 = f۱۱۷۸b;
            T.q qVarK = !N0.e.a(f3, Float.NaN) ? androidx.compose.foundation.layout.a.k(AbstractC۰۷۱۸c.f۱۰۰۶۸a, f3, 0.0f, 4) : nVar;
            float f4 = f۱۱۸۴h;
            T.q qVarJ2 = qVarK.j(!N0.e.a(f4, Float.NaN) ? androidx.compose.foundation.layout.a.k(AbstractC۰۷۱۸c.f۱۰۰۶۹b, 0.0f, f4, 2) : nVar);
            float f5 = f۱۱۸۰d;
            T.q qVarJ3 = androidx.compose.foundation.layout.a.j(qVarJ2, 0.0f, 0.0f, f5, 0.0f, 11);
            T.i iVar = T.b.f۶۴۴۱h;
            p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(iVar, false);
            int i6 = r34.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r4 = r34.n();
            T.q qVarD2 = T.a.d(r34, qVarJ3);
            if (!z3) {
                C۰۱۸۱d.J();
                throw null;
            }
            r34.d0();
            if (r34.f۲۸۰۹O) {
                r34.m(r9);
            } else {
                r34.m0();
            }
            C۰۱۸۱d.V(r34, hE, r8);
            C۰۱۸۱d.V(r34, r4, r17);
            if (r34.f۲۸۰۹O || !p۰۴۵m2.j.a(r34.P(), Integer.valueOf(i6))) {
                A.k.p(i6, r34, i6, r13);
            }
            C۰۱۸۱d.V(r34, qVarD2, r3);
            aVar.invoke(r34, Integer.valueOf(i4 & 14));
            r34.r(true);
            T.q qVarJ4 = androidx.compose.foundation.layout.a.j(new HorizontalAlignElement(T.b.f۶۴۵۵v), 0.0f, 0.0f, eVar2 == null ? f5 : 0, 0.0f, 11);
            p۰۵۶q0.H hE2 = AbstractC۰۷۵۶p.e(iVar, false);
            int i7 = r34.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r14 = r34.n();
            T.q qVarD3 = T.a.d(r34, qVarJ4);
            if (!z3) {
                C۰۱۸۱d.J();
                throw null;
            }
            r34.d0();
            if (r34.f۲۸۰۹O) {
                r34.m(r9);
            } else {
                r34.m0();
            }
            C۰۱۸۱d.V(r34, hE2, r8);
            C۰۱۸۱d.V(r34, r14, r17);
            if (r34.f۲۸۰۹O || !p۰۴۵m2.j.a(r34.P(), Integer.valueOf(i7))) {
                A.k.p(i7, r34, i7, r13);
            }
            C۰۱۸۱d.V(r34, qVarD3, r3);
            p۰۵۸r.T tA = p۰۵۸r.S.a(AbstractC۰۷۵۲l.f۱۰۲۴۴a, T.b.f۶۴۵۰q, r34, 0);
            int i8 = r34.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r11 = r34.n();
            T.q qVarD4 = T.a.d(r34, nVar);
            if (!z3) {
                C۰۱۸۱d.J();
                throw null;
            }
            r34.d0();
            if (r34.f۲۸۰۹O) {
                r34.m(r9);
            } else {
                r34.m0();
            }
            C۰۱۸۱d.V(r34, tA, r8);
            C۰۱۸۱d.V(r34, r11, r17);
            if (r34.f۲۸۰۹O || !p۰۴۵m2.j.a(r34.P(), Integer.valueOf(i8))) {
                A.k.p(i8, r34, i8, r13);
            }
            C۰۱۸۱d.V(r34, qVarD4, r3);
            H.A a3 = A.f۸۸۹a;
            C۰۱۸۱d.b(new C۰۲۱۱s0[]{a3.a(new p۰۰۱a0.u(j4)), h2.f۱۴۹۰a.a(j3)}, eVar, r34, (i4 & 112) | 8);
            r34.Z(618603253);
            if (eVar2 != null) {
                C۰۱۸۱d.a(a3.a(new p۰۰۱a0.u(j5)), eVar2, r34, ((i4 >> 3) & 112) | 8);
            }
            r34.r(false);
            r34.r(true);
            r34.r(true);
            r34.r(true);
        }
        C۰۲۱۵u0 r18 = r34.v();
        if (r18 != null) {
            r18.f۲۸۶۳d = new O1(aVar, eVar, eVar2, j3, j4, j5, i3, 0);
        }
    }

    public static final void d(P.a aVar, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, B0.J j3, long j4, long j5, C۰۲۰۷q r28, int i3) {
        int i4;
        boolean z3;
        boolean z4;
        r28.b0(-903235475);
        if ((i3 & 6) == 0) {
            i4 = (r28.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r28.i(eVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r28.i(eVar2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= r28.g(j3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= r28.f(j4) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= r28.f(j5) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && r28.F()) {
            r28.U();
        } else {
            T.n nVar = T.n.f۶۴۶۹b;
            T.q qVarJ = androidx.compose.foundation.layout.a.j(nVar, f۱۱۷۹c, 0.0f, eVar2 == null ? f۱۱۸۰d : 0, 0.0f, 10);
            Object objP = r28.P();
            if (objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new Q1();
                r28.j0(objP);
            }
            p۰۵۶q0.H h3 = (p۰۵۶q0.H) objP;
            int i5 = r28.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r15 = r28.n();
            T.q qVarD = T.a.d(r28, qVarJ);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r9 = C۰۷۷۵j.f۱۰۶۹۵b;
            boolean z5 = r28.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
            if (!z5) {
                C۰۱۸۱d.J();
                throw null;
            }
            r28.d0();
            if (r28.f۲۸۰۹O) {
                r28.m(r9);
            } else {
                r28.m0();
            }
            C۰۷۷۴i r8 = C۰۷۷۵j.f۱۰۶۹۸e;
            C۰۱۸۱d.V(r28, h3, r8);
            C۰۷۷۴i r13 = C۰۷۷۵j.f۱۰۶۹۷d;
            C۰۱۸۱d.V(r28, r15, r13);
            C۰۷۷۴i r16 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r28.f۲۸۰۹O || !p۰۴۵m2.j.a(r28.P(), Integer.valueOf(i5))) {
                A.k.p(i5, r28, i5, r16);
            }
            C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۶c;
            C۰۱۸۱d.V(r28, qVarD, r3);
            T.q qVarI = androidx.compose.foundation.layout.a.i(androidx.compose.ui.layout.a.c(nVar, "text"), 0.0f, f۱۱۸۲f, 1);
            T.i iVar = T.b.f۶۴۴۱h;
            p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(iVar, false);
            int i6 = r28.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r5 = r28.n();
            T.q qVarD2 = T.a.d(r28, qVarI);
            if (!z5) {
                C۰۱۸۱d.J();
                throw null;
            }
            r28.d0();
            if (r28.f۲۸۰۹O) {
                r28.m(r9);
            } else {
                r28.m0();
            }
            C۰۱۸۱d.V(r28, hE, r8);
            C۰۱۸۱d.V(r28, r5, r13);
            if (r28.f۲۸۰۹O || !p۰۴۵m2.j.a(r28.P(), Integer.valueOf(i6))) {
                A.k.p(i6, r28, i6, r16);
            }
            C۰۱۸۱d.V(r28, qVarD2, r3);
            aVar.invoke(r28, Integer.valueOf(i4 & 14));
            r28.r(true);
            r28.Z(-904778058);
            if (eVar != null) {
                T.q qVarC = androidx.compose.ui.layout.a.c(nVar, "action");
                p۰۵۶q0.H hE2 = AbstractC۰۷۵۶p.e(iVar, false);
                int i7 = r28.f۲۸۱۰P;
                InterfaceC۰۲۰۶p0 r4 = r28.n();
                T.q qVarD3 = T.a.d(r28, qVarC);
                if (!z5) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r28.d0();
                if (r28.f۲۸۰۹O) {
                    r28.m(r9);
                } else {
                    r28.m0();
                }
                C۰۱۸۱d.V(r28, hE2, r8);
                C۰۱۸۱d.V(r28, r4, r13);
                if (r28.f۲۸۰۹O || !p۰۴۵m2.j.a(r28.P(), Integer.valueOf(i7))) {
                    A.k.p(i7, r28, i7, r16);
                }
                C۰۱۸۱d.V(r28, qVarD3, r3);
                C۰۱۸۱d.b(new C۰۲۱۱s0[]{A.f۸۸۹a.a(new p۰۰۱a0.u(j4)), h2.f۱۴۹۰a.a(j3)}, eVar, r28, 8 | (i4 & 112));
                r28.r(true);
            }
            r28.r(false);
            r28.Z(-904766579);
            if (eVar2 != null) {
                T.q qVarC2 = androidx.compose.ui.layout.a.c(nVar, "dismissAction");
                p۰۵۶q0.H hE3 = AbstractC۰۷۵۶p.e(iVar, false);
                int i8 = r28.f۲۸۱۰P;
                InterfaceC۰۲۰۶p0 r11 = r28.n();
                T.q qVarD4 = T.a.d(r28, qVarC2);
                if (!z5) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r28.d0();
                if (r28.f۲۸۰۹O) {
                    r28.m(r9);
                } else {
                    r28.m0();
                }
                C۰۱۸۱d.V(r28, hE3, r8);
                C۰۱۸۱d.V(r28, r11, r13);
                if (r28.f۲۸۰۹O || !p۰۴۵m2.j.a(r28.P(), Integer.valueOf(i8))) {
                    A.k.p(i8, r28, i8, r16);
                }
                C۰۱۸۱d.V(r28, qVarD4, r3);
                C۰۱۸۱d.a(A.f۸۸۹a.a(new p۰۰۱a0.u(j5)), eVar2, r28, ((i4 >> 3) & 112) | 8);
                z3 = true;
                r28.r(true);
                z4 = false;
            } else {
                z3 = true;
                z4 = false;
            }
            r28.r(z4);
            r28.r(z3);
        }
        C۰۲۱۵u0 r12 = r28.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new O1(aVar, eVar, eVar2, j3, j4, j5, i3, 1);
        }
    }
}
