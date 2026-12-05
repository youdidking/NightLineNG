package p۰۵۶q0;

import A.h;
import A.k;
import B.C۰۰۰۴a;
import B.S;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۳o;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import T.a;
import T.n;
import T.q;
import Z.c;
import Z.d;
import Z.f;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.E;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۲s0.Q;
import p۰۶۲s0.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K f۱۰۰۵۷a = new K(3);

    public static final long a(float f3, float f4) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
        int i3 = U.f۱۰۰۵۶b;
        return jFloatToRawIntBits;
    }

    public static final void b(q qVar, e eVar, C۰۲۰۷q r5, int i3) {
        r5.b0(-1298353104);
        int i4 = i3 | 6;
        if ((i3 & 48) == 0) {
            i4 |= r5.i(eVar) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && r5.F()) {
            r5.U();
        } else {
            qVar = n.f۶۴۶۹b;
            Object objP = r5.P();
            if (objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new Y(K.f۱۰۰۳۷i);
                r5.j0(objP);
            }
            c((Y) objP, qVar, eVar, r5, (i4 << 3) & 1008);
        }
        C۰۲۱۵u0 r6 = r5.v();
        if (r6 != null) {
            r6.f۲۸۶۳d = new S(qVar, eVar, i3, 2);
        }
    }

    public static final void c(Y y3, q qVar, e eVar, C۰۲۰۷q r10, int i3) {
        int i4;
        r10.b0(-511989831);
        if ((i3 & 6) == 0) {
            i4 = (r10.i(y3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r10.g(qVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= r10.i(eVar) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && r10.F()) {
            r10.U();
        } else {
            int i5 = r10.f۲۸۱۰P;
            C۰۲۰۳o r3 = C۰۱۸۱d.Q(r10);
            q qVarD = a.d(r10, qVar);
            InterfaceC۰۲۰۶p0 r4 = r10.n();
            C۰۷۸۰o r5 = C۰۷۸۰o.f۱۰۷۱۴k;
            if (!(r10.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r10.d0();
            if (r10.f۲۸۰۹O) {
                r10.m(r5);
            } else {
                r10.m0();
            }
            C۰۱۸۱d.V(r10, y3, y3.f۱۰۰۶۲c);
            C۰۱۸۱d.V(r10, r3, y3.f۱۰۰۶۳d);
            C۰۱۸۱d.V(r10, eVar, y3.f۱۰۰۶۴e);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۱۸۱d.V(r10, r4, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۱۸۱d.V(r10, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            C۰۷۷۴i r6 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r10.f۲۸۰۹O || !j.a(r10.P(), Integer.valueOf(i5))) {
                k.p(i5, r10, i5, r6);
            }
            r10.r(true);
            if (r10.F()) {
                r10.Z(-26502501);
            } else {
                r10.Z(-26580342);
                boolean zI = r10.i(y3);
                Object objP = r10.P();
                if (zI || objP == C۰۱۹۹m.f۲۷۷۱a) {
                    objP = new h(26, y3);
                    r10.j0(objP);
                }
                C۰۱۸۱d.g((p۰۴۱l2.a) objP, r10);
            }
            r10.r(false);
        }
        C۰۲۱۵u0 r11 = r10.v();
        if (r11 != null) {
            r11.f۲۸۶۳d = new C۰۰۰۴a(y3, qVar, eVar, i3, 7);
        }
    }

    public static final d d(r rVar) {
        r rVarV = rVar.v();
        return rVarV != null ? rVarV.Y(rVar, true) : new d(0.0f, 0.0f, (int) (rVar.x() >> 32), (int) (rVar.x() & 4294967295L));
    }

    public static final d e(r rVar) {
        r rVarG = g(rVar);
        float fX = (int) (rVarG.x() >> 32);
        float fX2 = (int) (rVarG.x() & 4294967295L);
        d dVarY = g(rVar).Y(rVar, true);
        float f3 = dVarY.f۶۷۹۶a;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > fX) {
            f3 = fX;
        }
        float f4 = dVarY.f۶۷۹۷b;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > fX2) {
            f4 = fX2;
        }
        float f5 = dVarY.f۶۷۹۸c;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 <= fX) {
            fX = f5;
        }
        float f6 = dVarY.f۶۷۹۹d;
        float f7 = f6 >= 0.0f ? f6 : 0.0f;
        if (f7 <= fX2) {
            fX2 = f7;
        }
        if (f3 == fX || f4 == fX2) {
            return d.f۶۷۹۵e;
        }
        long jK = rVarG.k(X.d.g(f3, f4));
        long jK2 = rVarG.k(X.d.g(fX, f4));
        long jK3 = rVarG.k(X.d.g(fX, fX2));
        long jK4 = rVarG.k(X.d.g(f3, fX2));
        float fD = c.d(jK);
        float fD2 = c.d(jK2);
        float fD3 = c.d(jK4);
        float fD4 = c.d(jK3);
        float fMin = Math.min(fD, Math.min(fD2, Math.min(fD3, fD4)));
        float fMax = Math.max(fD, Math.max(fD2, Math.max(fD3, fD4)));
        float fE = c.e(jK);
        float fE2 = c.e(jK2);
        float fE3 = c.e(jK4);
        float fE4 = c.e(jK3);
        return new d(fMin, Math.min(fE, Math.min(fE2, Math.min(fE3, fE4))), fMax, Math.max(fE, Math.max(fE2, Math.max(fE3, fE4))));
    }

    public static final boolean f(int i3, int i4) {
        return i3 == i4;
    }

    public static final r g(r rVar) {
        r rVar2;
        b0 b0Var;
        do {
            rVar2 = rVar;
            rVar = rVar.v();
        } while (rVar != null);
        b0 b0Var2 = rVar2 instanceof b0 ? (b0) rVar2 : null;
        if (b0Var2 == null) {
            return rVar2;
        }
        do {
            b0Var = b0Var2;
            b0Var2 = b0Var2.f۱۰۶۵۷v;
        } while (b0Var2 != null);
        return b0Var;
    }

    public static final Q h(Q q3) {
        E e3 = q3.f۱۰۵۹۴s.f۱۰۶۵۴s;
        while (true) {
            E eS = e3.s();
            E e4 = null;
            if ((eS != null ? eS.f۱۰۴۸۲j : null) == null) {
                Q qO0 = ((b0) e3.C.f۲۸۵۴d).O0();
                j.c(qO0);
                return qO0;
            }
            E eS2 = e3.s();
            if (eS2 != null) {
                e4 = eS2.f۱۰۴۸۲j;
            }
            j.c(e4);
            E eS3 = e3.s();
            j.c(eS3);
            e3 = eS3.f۱۰۴۸۲j;
            j.c(e3);
        }
    }

    public static final long i(long j3, long j4) {
        float fD = f.d(j3);
        long j5 = U.f۱۰۰۵۵a;
        if (j4 == j5) {
            Y0.d.R("ScaleFactor is unspecified");
            throw null;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) * fD;
        float fB = f.b(j3);
        if (j4 != j5) {
            return X.d.h(fIntBitsToFloat, Float.intBitsToFloat((int) (j4 & 4294967295L)) * fB);
        }
        Y0.d.R("ScaleFactor is unspecified");
        throw null;
    }
}
