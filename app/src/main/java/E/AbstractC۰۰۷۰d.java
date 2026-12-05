package E;

import F.C۰۱۵۸v;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۲d0;
import p۰۴۶n.C۰۶۵۸t;
import p۰۶۵t0.AbstractC۰۸۲۷j0;

/* JADX INFO: renamed from: E.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۷۰d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q0.A f۱۳۶۹a = new Q0.A(14, true);

    public static final void a(boolean z3, p۰۴۱l2.a aVar, T.q qVar, long j3, p۰۴۶n.s0 s0Var, Q0.A a3, p۰۰۱a0.O o3, long j4, float f3, float f4, C۰۶۵۸t r45, P.a aVar2, C۰۲۰۷q r47, int i3, int i4) {
        int i5;
        T.q qVar2;
        long jFloatToRawIntBits;
        p۰۴۶n.s0 s0VarJ;
        Q0.A a4;
        p۰۰۱a0.O oA;
        float f5;
        float f6;
        int i6;
        long j5;
        C۰۶۵۸t r4;
        Q0.A a5;
        float f7;
        C۰۶۵۸t r13;
        T.q qVar3;
        long j6;
        long j7;
        Q0.A a6;
        float f8;
        p۰۰۱a0.O o4;
        r47.b0(1431928300);
        if ((i3 & 6) == 0) {
            i5 = (r47.h(z3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= r47.i(aVar) ? 32 : 16;
        }
        int i7 = i5 | 3456;
        if ((i3 & 24576) == 0) {
            i7 = i5 | 11648;
        }
        int i8 = 196608 | i7;
        if ((1572864 & i3) == 0) {
            i8 = 720896 | i7;
        }
        if ((12582912 & i3) == 0) {
            i8 |= 4194304;
        }
        int i9 = i8 | 905969664;
        int i10 = i4 | 6;
        if ((i4 & 48) == 0) {
            i10 |= r47.i(aVar2) ? 32 : 16;
        }
        if ((306783379 & i9) == 306783378 && (i10 & 19) == 18 && r47.F()) {
            r47.U();
            qVar3 = qVar;
            j6 = j3;
            s0VarJ = s0Var;
            a6 = a3;
            o4 = o3;
            j7 = j4;
            f7 = f3;
            f8 = f4;
            r13 = r45;
        } else {
            r47.W();
            if ((i3 & 1) == 0 || r47.D()) {
                qVar2 = T.n.f۶۴۶۹b;
                float f9 = 0;
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9)) & 4294967295L) | (((long) Float.floatToRawIntBits(f9)) << 32);
                s0VarJ = X.d.J(r47);
                a4 = f۱۳۶۹a;
                float f10 = S.f۱۰۹۱a;
                oA = AbstractC۰۱۳۴y1.a(G.g.f۲۲۲۷b, r47);
                long jD = AbstractC۰۱۱۷t.d(37, r47);
                f5 = S.f۱۰۹۱a;
                f6 = S.f۱۰۹۲b;
                i6 = i9 & (-33087489);
                j5 = jD;
                r4 = null;
            } else {
                r47.U();
                qVar2 = qVar;
                jFloatToRawIntBits = j3;
                s0VarJ = s0Var;
                a4 = a3;
                oA = o3;
                j5 = j4;
                f5 = f3;
                f6 = f4;
                i6 = i9 & (-33087489);
                r4 = r45;
            }
            r47.s();
            Object objP = r47.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (objP == obj) {
                objP = new p۰۴۲m.K(Boolean.FALSE);
                r47.j0(objP);
            }
            p۰۴۲m.K k2 = (p۰۴۲m.K) objP;
            k2.f۸۹۶۳c.setValue(Boolean.valueOf(z3));
            if (((Boolean) k2.f۸۹۶۲b.getValue()).booleanValue() || ((Boolean) k2.f۸۹۶۳c.getValue()).booleanValue()) {
                Object objP2 = r47.P();
                if (objP2 == obj) {
                    objP2 = C۰۱۸۱d.O(new p۰۰۱a0.S(p۰۰۱a0.S.f۶۹۴۳b), H.X.f۲۷۲۶m);
                    r47.j0(objP2);
                }
                InterfaceC۰۱۸۲d0 r5 = (InterfaceC۰۱۸۲d0) objP2;
                N0.b bVar = (N0.b) r47.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f);
                a5 = a4;
                boolean zG = ((i6 & 7168) == 2048) | r47.g(bVar);
                Object objP3 = r47.P();
                if (zG || objP3 == obj) {
                    objP3 = new C۰۱۵۸v(jFloatToRawIntBits, bVar, new A2.y(2, r5));
                    r47.j0(objP3);
                }
                Q0.m.a((C۰۱۵۸v) objP3, aVar, a5, P.b.c(2126968933, new C۰۰۶۱a(qVar2, k2, r5, s0VarJ, oA, j5, f5, f6, r4, aVar2), r47), r47, (i6 & 112) | 3072 | ((i6 >> 9) & 896), 0);
            } else {
                a5 = a4;
            }
            f7 = f5;
            r13 = r4;
            qVar3 = qVar2;
            j6 = jFloatToRawIntBits;
            j7 = j5;
            a6 = a5;
            p۰۰۱a0.O o5 = oA;
            f8 = f6;
            o4 = o5;
        }
        C۰۲۱۵u0 r15 = r47.v();
        if (r15 != null) {
            r15.f۲۸۶۳d = new C۰۰۶۴b(z3, aVar, qVar3, j6, s0VarJ, a6, o4, j7, f7, f8, r13, aVar2, i3, i4);
        }
    }

    public static final void b(P.a aVar, p۰۴۱l2.a aVar2, T.q qVar, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, boolean z3, T t3, p۰۵۸r.M m3, p۰۵۵q.l lVar, C۰۲۰۷q r38, int i3) {
        int i4;
        boolean z4;
        int i5;
        T.q qVar2;
        p۰۵۸r.M m4;
        p۰۴۱l2.e eVar3;
        p۰۵۵q.l lVar2;
        T t4;
        T.q qVar3;
        p۰۴۱l2.e eVar4;
        boolean z5;
        T t5;
        p۰۵۸r.M m5;
        p۰۵۵q.l lVar3;
        r38.b0(1826340448);
        if ((i3 & 6) == 0) {
            i4 = (r38.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r38.i(aVar2) ? 32 : 16;
        }
        int i6 = i4 | 3456;
        if ((i3 & 24576) == 0) {
            i6 |= r38.i(eVar2) ? 16384 : 8192;
        }
        int i7 = 196608 | i6;
        if ((1572864 & i3) == 0) {
            i7 = 720896 | i6;
        }
        int i8 = 113246208 | i7;
        if ((38347923 & i8) == 38347922 && r38.F()) {
            r38.U();
            qVar3 = qVar;
            eVar4 = eVar;
            z5 = z3;
            t5 = t3;
            m5 = m3;
            lVar3 = lVar;
        } else {
            r38.W();
            if ((i3 & 1) == 0 || r38.D()) {
                T.n nVar = T.n.f۶۴۶۹b;
                float f3 = S.f۱۰۹۱a;
                r rVar = (r) r38.l(AbstractC۰۱۱۷t.f۱۷۱۰a);
                T t6 = rVar.f۱۶۳۸M;
                if (t6 == null) {
                    t6 = new T(AbstractC۰۱۱۷t.c(rVar, G.f.f۲۲۲۳i), AbstractC۰۱۱۷t.c(rVar, G.f.f۲۲۲۴j), AbstractC۰۱۱۷t.c(rVar, G.f.f۲۲۲۵k), p۰۰۱a0.u.b(G.f.f۲۲۱۵a, AbstractC۰۱۱۷t.c(rVar, G.f.f۲۲۲۰f)), p۰۰۱a0.u.b(G.f.f۲۲۱۶b, AbstractC۰۱۱۷t.c(rVar, G.f.f۲۲۲۱g)), p۰۰۱a0.u.b(G.f.f۲۲۱۷c, AbstractC۰۱۱۷t.c(rVar, G.f.f۲۲۲۲h)));
                    rVar.f۱۶۳۸M = t6;
                }
                z4 = true;
                i5 = i8 & (-3670017);
                qVar2 = nVar;
                m4 = S.f۱۰۹۳c;
                eVar3 = null;
                lVar2 = null;
                t4 = t6;
            } else {
                r38.U();
                i5 = i8 & (-3670017);
                qVar2 = qVar;
                eVar3 = eVar;
                z4 = z3;
                t4 = t3;
                m4 = m3;
                lVar2 = lVar;
            }
            r38.s();
            AbstractC۰۰۶۲a0.b(aVar, aVar2, qVar2, eVar3, eVar2, z4, t4, m4, lVar2, r38, i5 & 268435454);
            qVar3 = qVar2;
            eVar4 = eVar3;
            z5 = z4;
            t5 = t4;
            m5 = m4;
            lVar3 = lVar2;
        }
        C۰۲۱۵u0 r11 = r38.v();
        if (r11 != null) {
            r11.f۲۸۶۳d = new C۰۰۶۷c(aVar, aVar2, qVar3, eVar4, eVar2, z5, t5, m5, lVar3, i3, 0);
        }
    }
}
