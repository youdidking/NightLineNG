package E;

import B.C۰۰۲۶x;
import F.AbstractC۰۱۵۶t;
import F.C۰۱۵۵s;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.C۰۲۲۴z;
import androidx.compose.foundation.gestures.DraggableElement;
import com.youdidking.nightlineng.R;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.AbstractC۰۶۱۹h;
import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.InterfaceC۰۶۳۴x;
import p۰۶۵t0.AbstractC۰۸۲۷j0;

/* JADX INFO: loaded from: classes.dex */
public abstract class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f۱۰۱۹a = 48;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f۱۰۲۰b = 24;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f۱۰۲۱c = p۰۰۱a0.K.i(0.5f, 0.0f);

    public static final void a(p۰۴۱l2.a aVar, T.q qVar, D1 d3, float f3, p۰۰۱a0.O o3, long j3, long j4, float f4, long j5, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, M0 m3, P.a aVar2, C۰۲۰۷q r58, int i3, int i4) {
        int i5;
        long jD;
        long jB;
        long j6;
        int i6;
        p۰۴۱l2.e eVar3;
        M0 m4;
        D1 d4;
        T.q qVar2;
        int i7;
        p۰۴۱l2.e eVar4;
        float f5;
        p۰۰۱a0.O o4;
        float f6;
        int i8;
        Object obj;
        Object obj2;
        p۰۴۱l2.e eVar5;
        T.q qVar3;
        D1 d5;
        float f7;
        p۰۰۱a0.O o5;
        long j7;
        long j8;
        long j9;
        p۰۴۱l2.e eVar6;
        M0 m5;
        float f8;
        Object obj3 = C۰۱۹۹m.f۲۷۷۱a;
        r58.b0(2132719801);
        if ((i3 & 6) == 0) {
            i5 = (r58.i(aVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i9 = i5 | 48;
        if ((i3 & 384) == 0) {
            i9 = i5 | 176;
        }
        int i10 = i9 | 3072;
        if ((i3 & 24576) == 0) {
            i10 = i9 | 11264;
        }
        if ((196608 & i3) == 0) {
            i10 |= 65536;
        }
        if ((1572864 & i3) == 0) {
            i10 |= 524288;
        }
        int i11 = 12582912 | i10;
        if ((100663296 & i3) == 0) {
            i11 = 46137344 | i10;
        }
        int i12 = 805306368 | i11;
        int i13 = ((i4 & 6) == 0 ? i4 | 2 : i4) | 48;
        if ((i4 & 384) == 0) {
            i13 |= r58.i(aVar2) ? 256 : 128;
        }
        if ((306783379 & i12) == 306783378 && (i13 & 147) == 146 && r58.F()) {
            r58.U();
            qVar3 = qVar;
            d5 = d3;
            f7 = f3;
            o5 = o3;
            j7 = j3;
            j8 = j4;
            f8 = f4;
            j9 = j5;
            eVar5 = eVar;
            eVar6 = eVar2;
            m5 = m3;
        } else {
            r58.W();
            if ((i3 & 1) == 0 || r58.D()) {
                T.n nVar = T.n.f۶۴۶۹b;
                E1 e3 = E1.f۹۲۷h;
                C۰۱۰۰n r12 = C۰۱۰۰n.f۱۵۷۷l;
                float f9 = B1.f۹۰۲a;
                N0.b bVar = (N0.b) r58.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f);
                Object[] objArr = {false, r12, Boolean.FALSE};
                C۰۱۲۳v r10 = C۰۱۲۳v.f۱۷۵۵w;
                C1 c3 = new C1(false, bVar, r12, false);
                p۰۸۷z.s sVar = Q.n.f۶۱۶۶a;
                p۰۸۷z.s sVar2 = new p۰۸۷z.s(r10, 12, c3);
                boolean zG = r58.g(bVar) | r58.h(false) | r58.g(r12) | r58.h(false);
                Object objP = r58.P();
                Object obj4 = objP;
                if (zG || objP == obj3) {
                    Object a1 = new A1(false, bVar, e3, r12, false);
                    r58.j0(a1);
                    obj4 = a1;
                }
                D1 d6 = (D1) p۰۳۶k0.c.x0(objArr, sVar2, (p۰۴۱l2.a) obj4, r58, 0, 4);
                float f10 = C۰۰۸۲h.f۱۴۶۱b;
                C۰۰۸۲h r5 = C۰۰۸۲h.f۱۴۶۰a;
                float f11 = G.k.f۲۲۸۲a;
                p۰۰۱a0.O oA = AbstractC۰۱۳۴y1.a(2, r58);
                jD = AbstractC۰۱۱۷t.d(40, r58);
                jB = AbstractC۰۱۱۷t.b(jD, r58);
                long jB2 = p۰۰۱a0.u.b(0.32f, AbstractC۰۱۱۷t.d(30, r58));
                P.a aVar3 = AbstractC۰۱۲۶w.f۱۷۶۵a;
                j6 = jB2;
                i6 = i13 & (-15);
                eVar3 = C۰۱۲۳v.f۱۷۵۰r;
                m4 = AbstractC۰۰۷۱d0.f۱۳۷۰a;
                d4 = d6;
                qVar2 = nVar;
                i7 = i12 & (-239068033);
                eVar4 = aVar3;
                f5 = 0;
                o4 = oA;
                f6 = f10;
            } else {
                r58.U();
                int i14 = i12 & (-239068033);
                int i15 = i13 & (-15);
                qVar2 = qVar;
                f6 = f3;
                jD = j3;
                jB = j4;
                f5 = f4;
                j6 = j5;
                eVar4 = eVar;
                eVar3 = eVar2;
                m4 = m3;
                i7 = i14;
                i6 = i15;
                d4 = d3;
                o4 = o3;
            }
            r58.s();
            Object objP2 = r58.P();
            if (objP2 == obj3) {
                Object obj5 = new C۰۲۲۴z(C۰۱۸۱d.B(r58));
                r58.j0(obj5);
                objP2 = obj5;
            }
            Object obj6 = ((C۰۲۲۴z) objP2).f۲۹۰۹h;
            int i16 = i7 & 14;
            p۰۴۱l2.e eVar7 = eVar4;
            boolean zG2 = (i16 == 4) | r58.g(d4) | r58.i(obj6);
            Object objP3 = r58.P();
            if (zG2 || objP3 == obj3) {
                i8 = 0;
                Object obj7 = new C۰۱۳۶z0(d4, (B2.e) obj6, aVar, i8);
                r58.j0(obj7);
                obj = obj7;
            } else {
                i8 = 0;
                obj = objP3;
            }
            p۰۴۱l2.a aVar4 = (p۰۴۱l2.a) obj;
            int i17 = (r58.i(obj6) ? 1 : 0) | (r58.g(d4) ? 1 : 0) | (i16 == 4 ? 1 : i8);
            Object objP4 = r58.P();
            if (i17 != 0 || objP4 == obj3) {
                Object qVar4 = new B2.q((B2.e) obj6, d4, aVar, 1);
                r58.j0(qVar4);
                obj2 = qVar4;
            } else {
                obj2 = objP4;
            }
            p۰۴۱l2.c cVar = (p۰۴۱l2.c) obj2;
            Object objP5 = r58.P();
            Object obj8 = objP5;
            if (objP5 == obj3) {
                Object objA = AbstractC۰۶۱۶e.a(0.0f);
                r58.j0(objA);
                obj8 = objA;
            }
            C۰۶۱۵d r8 = (C۰۶۱۵d) obj8;
            boolean zG3 = r58.g(d4) | r58.i(obj6) | r58.i(r8) | (i16 == 4);
            Object objP6 = r58.P();
            Object obj9 = objP6;
            if (zG3 || objP6 == obj3) {
                Object obj10 = new C۰۱۱۸t0(d4, (B2.e) obj6, r8, aVar, 0);
                r58.j0(obj10);
                obj9 = obj10;
            }
            AbstractC۰۰۷۱d0.e((p۰۴۱l2.a) obj9, m4, r8, P.b.c(-314673510, new C۰۱۲۱u0(j6, aVar4, d4, r8, (B2.e) obj6, cVar, qVar2, f6, o4, jD, jB, f5, eVar7, eVar3, aVar2), r58), r58, (i6 & 112) | 3584);
            if (d4.f۹۲۲c.d().f۱۹۰۳a.containsKey(E1.f۹۲۸i)) {
                boolean zG4 = r58.g(d4);
                Object objP7 = r58.P();
                Object obj11 = objP7;
                if (zG4 || objP7 == obj3) {
                    Object obj12 = new C۰۱۲۴v0(d4, null);
                    r58.j0(obj12);
                    obj11 = obj12;
                }
                C۰۱۸۱d.e(r58, d4, (p۰۴۱l2.e) obj11);
            }
            eVar5 = eVar7;
            qVar3 = qVar2;
            d5 = d4;
            f7 = f6;
            o5 = o4;
            j7 = jD;
            j8 = jB;
            j9 = j6;
            eVar6 = eVar3;
            m5 = m4;
            f8 = f5;
        }
        C۰۲۱۵u0 r3 = r58.v();
        if (r3 != null) {
            r3.f۲۸۶۳d = new C۰۱۲۷w0(aVar, qVar3, d5, f7, o5, j7, j8, f8, j9, eVar5, eVar6, m5, aVar2, i3, i4);
        }
    }

    public static final void b(C۰۶۱۵d r40, B2.e eVar, p۰۴۱l2.a aVar, p۰۴۱l2.c cVar, T.q qVar, D1 d3, float f3, p۰۰۱a0.O o3, long j3, long j4, float f4, p۰۴۱l2.e eVar2, p۰۴۱l2.e eVar3, P.a aVar2, C۰۲۰۷q r56, int i3, int i4) {
        int i5;
        int i6;
        androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f۷۱۲۲a;
        r56.b0(-1676960531);
        if ((i3 & 6) == 0) {
            i5 = (r56.g(bVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= (i3 & 64) == 0 ? r56.g(r40) : r56.i(r40) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= r56.i(eVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= r56.i(aVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= r56.i(cVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= r56.g(qVar) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= r56.g(d3) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= r56.d(f3) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= r56.g(o3) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= r56.f(j3) ? 536870912 : 268435456;
        }
        int i7 = i5;
        if ((i4 & 6) == 0) {
            i6 = i4 | (r56.f(j4) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= r56.d(f4) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= r56.i(eVar2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= r56.i(eVar3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= r56.i(aVar2) ? 16384 : 8192;
        }
        int i8 = i6;
        if ((i7 & 306783379) == 306783378 && (i8 & 9363) == 9362 && r56.F()) {
            r56.U();
        } else {
            r56.W();
            if ((i3 & 1) != 0 && !r56.D()) {
                r56.U();
            }
            r56.s();
            String strB = AbstractC۰۱۵۶t.b(R.string.m3c_bottom_sheet_pane_title, r56);
            T.q qVarC = androidx.compose.foundation.layout.c.c(androidx.compose.foundation.layout.c.m(bVar.a(qVar, T.b.f۶۴۴۲i), f3), 1.0f);
            int i9 = (i7 & 3670016) ^ 1572864;
            boolean z3 = (i9 > 1048576 && r56.g(d3)) || (i7 & 1572864) == 1048576;
            Object objP = r56.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (z3 || objP == obj) {
                float f5 = B1.f۹۰۲a;
                objP = new C۰۱۳۷z1(d3, cVar);
                r56.j0(objP);
            }
            T.q qVarA = androidx.compose.ui.input.nestedscroll.a.a(qVarC, (p۰۳۹l0.a) objP);
            C۰۱۵۵s r3 = d3.f۹۲۲c;
            boolean z4 = (i9 > 1048576 && r56.g(d3)) || (i7 & 1572864) == 1048576;
            Object objP2 = r56.P();
            if (z4 || objP2 == obj) {
                objP2 = new A2.y(3, d3);
                r56.j0(objP2);
            }
            T.q qVarC2 = androidx.compose.material3.internal.a.c(qVarA, r3, (p۰۴۱l2.e) objP2);
            p۰۸۷z.s sVar = d3.f۹۲۲c.f۲۰۴۱f;
            boolean zC = d3.c();
            boolean z5 = d3.f۹۲۲c.f۲۰۴۶k.getValue() != null;
            boolean z6 = (i7 & 57344) == 16384;
            Object objP3 = r56.P();
            if (z6 || objP3 == obj) {
                objP3 = new B0(cVar, null);
                r56.j0(objP3);
            }
            T.q qVarJ = qVarC2.j(new DraggableElement(sVar, zC, null, z5, p۰۵۴p.P.f۹۷۳۹a, (p۰۴۱l2.f) objP3, false));
            boolean zG = r56.g(strB);
            Object objP4 = r56.P();
            if (zG || objP4 == obj) {
                objP4 = new C۰۰۷۳e(strB, 2);
                r56.j0(objP4);
            }
            T.q qVarA2 = p۰۸۸z0.l.a(qVarJ, false, (p۰۴۱l2.c) objP4);
            boolean z7 = ((i9 > 1048576 && r56.g(d3)) || (i7 & 1572864) == 1048576) | ((i7 & 112) == 32 || ((i7 & 64) != 0 && r56.i(r40)));
            Object objP5 = r56.P();
            if (z7 || objP5 == obj) {
                objP5 = new C۰۰۲۶x(d3, 2, r40);
                r56.j0(objP5);
            }
            int i10 = i7 >> 21;
            int i11 = i8 << 9;
            b2.a(androidx.compose.ui.graphics.a.a(qVarA2, (p۰۴۱l2.c) objP5), o3, j3, j4, f4, 0.0f, null, P.b.c(-692668920, new H0(eVar3, r40, eVar2, d3, aVar, eVar, aVar2), r56), r56, (i10 & 896) | (i10 & 112) | 12582912 | (i11 & 7168) | (i11 & 57344), 96);
        }
        C۰۲۱۵u0 r15 = r56.v();
        if (r15 != null) {
            r15.f۲۸۶۳d = new I0(r40, eVar, aVar, cVar, qVar, d3, f3, o3, j3, j4, f4, eVar2, eVar3, aVar2, i3, i4);
        }
    }

    public static final void c(long j3, p۰۴۱l2.a aVar, boolean z3, C۰۲۰۷q r21, int i3) {
        int i4;
        boolean z4;
        r21.b0(951870469);
        if ((i3 & 6) == 0) {
            i4 = (r21.f(j3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r21.i(aVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r21.h(z3) ? 256 : 128;
        }
        int i5 = i4;
        if ((i5 & 147) == 146 && r21.F()) {
            r21.U();
        } else if (j3 != 16) {
            H.Y0 y0A = AbstractC۰۶۱۹h.a(z3 ? 1.0f : 0.0f, new p۰۴۲m.l0(0, (InterfaceC۰۶۳۴x) null, 7), null, r21, 48, 28);
            Object objB = AbstractC۰۱۵۶t.b(R.string.close_sheet, r21);
            r21.Z(-1785653838);
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            T.q qVarA = T.n.f۶۴۶۹b;
            if (z3) {
                int i6 = i5 & 112;
                boolean z5 = i6 == 32;
                Object objP = r21.P();
                if (z5 || objP == obj) {
                    objP = new K0(aVar, null);
                    r21.j0(objP);
                }
                T.q qVarA2 = p۰۴۳m0.w.a(qVarA, aVar, (p۰۴۱l2.e) objP);
                boolean zG = (i6 == 32) | r21.g(objB);
                Object objP2 = r21.P();
                if (zG || objP2 == obj) {
                    objP2 = new C۰۰۲۶x(objB, 3, aVar);
                    r21.j0(objP2);
                }
                qVarA = p۰۸۸z0.l.a(qVarA2, true, (p۰۴۱l2.c) objP2);
                z4 = false;
            } else {
                z4 = false;
            }
            r21.r(z4);
            T.q qVarJ = androidx.compose.foundation.layout.c.f۷۱۲۵c.j(qVarA);
            boolean zG2 = r21.g(y0A) | ((i5 & 14) == 4);
            Object objP3 = r21.P();
            if (zG2 || objP3 == obj) {
                objP3 = new p۰۳۸l.B(j3, y0A);
                r21.j0(objP3);
            }
            X.k.a(qVarJ, (p۰۴۱l2.c) objP3, r21, 0);
        }
        C۰۲۱۵u0 r6 = r21.v();
        if (r6 != null) {
            r6.f۲۸۶۳d = new J0(j3, aVar, z3, i3);
        }
    }

    public static final float d(p۰۰۱a0.M m3, float f3) {
        float fD = Z.f.d(m3.f۶۹۲۰y);
        if (Float.isNaN(fD) || fD == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (p۰۵۳o2.a.f0(0.0f, Math.min(m3.b() * f۱۰۱۹a, fD), f3) / fD);
    }

    public static final float e(p۰۰۱a0.M m3, float f3) {
        float fB = Z.f.b(m3.f۶۹۲۰y);
        if (Float.isNaN(fB) || fB == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (p۰۵۳o2.a.f0(0.0f, Math.min(m3.b() * f۱۰۲۰b, fB), f3) / fB);
    }
}
