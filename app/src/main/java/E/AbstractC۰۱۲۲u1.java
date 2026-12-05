package E;

import B.C۰۰۲۶x;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import java.util.WeakHashMap;
import p۰۵۸r.C۰۷۴۴d;

/* JADX INFO: renamed from: E.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۱۲۲u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f۱۷۴۱a = 16;

    public static final void a(T.q qVar, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, p۰۴۱l2.e eVar3, p۰۴۱l2.e eVar4, int i3, long j3, long j4, p۰۵۸r.Z z3, P.a aVar, C۰۲۰۷q r38, int i4) {
        p۰۵۸r.Z z4;
        int i5;
        T.q qVar2;
        int i6;
        p۰۴۱l2.e eVar5;
        p۰۴۱l2.e eVar6;
        long j5;
        p۰۴۱l2.e eVar7;
        p۰۴۱l2.e eVar8;
        int i7;
        long j6;
        T.q qVar3;
        p۰۵۸r.Z z5;
        r38.b0(-1219521777);
        int i8 = i4 | 54;
        if ((i4 & 384) == 0) {
            i8 |= r38.i(eVar2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i8 |= r38.i(eVar3) ? 2048 : 1024;
        }
        int i9 = i8 | 221184;
        if ((1572864 & i4) == 0) {
            i9 |= r38.f(j3) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i9 |= 4194304;
        }
        if ((100663296 & i4) == 0) {
            i9 |= 33554432;
        }
        if ((805306368 & i4) == 0) {
            i9 |= r38.i(aVar) ? 536870912 : 268435456;
        }
        if ((306783379 & i9) == 306783378 && r38.F()) {
            r38.U();
            qVar3 = qVar;
            eVar7 = eVar;
            eVar8 = eVar4;
            i7 = i3;
            j6 = j4;
            z5 = z3;
        } else {
            r38.W();
            if ((i4 & 1) == 0 || r38.D()) {
                T.n nVar = T.n.f۶۴۶۹b;
                P.a aVar2 = AbstractC۰۱۳۲y.f۱۷۹۴a;
                P.a aVar3 = AbstractC۰۱۳۲y.f۱۷۹۵b;
                long jB = AbstractC۰۱۱۷t.b(j3, r38);
                WeakHashMap weakHashMap = p۰۵۸r.a0.f۱۰۱۹۱v;
                z4 = C۰۷۴۴d.e(r38).f۱۰۱۹۸g;
                i5 = i9 & (-264241153);
                qVar2 = nVar;
                i6 = 2;
                eVar5 = aVar2;
                eVar6 = aVar3;
                j5 = jB;
            } else {
                r38.U();
                eVar5 = eVar;
                eVar6 = eVar4;
                i6 = i3;
                j5 = j4;
                z4 = z3;
                i5 = i9 & (-264241153);
                qVar2 = qVar;
            }
            r38.s();
            boolean zG = r38.g(z4);
            Object objP = r38.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (zG || objP == obj) {
                objP = new F.G(z4);
                r38.j0(objP);
            }
            F.G g3 = (F.G) objP;
            boolean zG2 = r38.g(g3) | r38.g(z4);
            Object objP2 = r38.P();
            if (zG2 || objP2 == obj) {
                objP2 = new C۰۰۲۶x(g3, 5, z4);
                r38.j0(objP2);
            }
            p۰۵۹r0.h hVar = p۰۵۸r.c0.f۱۰۲۲۱a;
            b2.a(T.a.b(qVar2, new B.h0(3, (p۰۴۱l2.c) objP2)), null, j3, j5, 0.0f, 0.0f, null, P.b.c(-1979205334, new C۰۱۱۱q1(i6, eVar5, aVar, eVar3, eVar6, g3, eVar2), r38), r38, ((i5 >> 12) & 896) | 12582912, 114);
            eVar7 = eVar5;
            eVar8 = eVar6;
            i7 = i6;
            j6 = j5;
            qVar3 = qVar2;
            z5 = z4;
        }
        C۰۲۱۵u0 r15 = r38.v();
        if (r15 != null) {
            r15.f۲۸۶۳d = new C۰۱۱۳r1(qVar3, eVar7, eVar2, eVar3, eVar8, i7, j3, j6, z5, aVar, i4);
        }
    }

    public static final void b(int i3, p۰۴۱l2.e eVar, P.a aVar, p۰۴۱l2.e eVar2, p۰۴۱l2.e eVar3, p۰۵۸r.Z z3, p۰۴۱l2.e eVar4, C۰۲۰۷q r26, int i4) {
        int i5;
        r26.b0(-975511942);
        if ((i4 & 6) == 0) {
            i5 = (r26.e(i3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= r26.i(eVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= r26.i(aVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= r26.i(eVar2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= r26.i(eVar3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= r26.g(z3) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i5 |= r26.i(eVar4) ? 1048576 : 524288;
        }
        if ((i5 & 599187) == 599186 && r26.F()) {
            r26.U();
        } else {
            boolean z4 = ((i5 & 112) == 32) | ((i5 & 7168) == 2048) | ((458752 & i5) == 131072) | ((57344 & i5) == 16384) | ((i5 & 14) == 4) | ((3670016 & i5) == 1048576) | ((i5 & 896) == 256);
            Object objP = r26.P();
            if (z4 || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new C۰۱۱۱q1(eVar, eVar2, eVar3, i3, z3, eVar4, aVar);
                r26.j0(objP);
            }
            p۰۵۶q0.V.b(null, (p۰۴۱l2.e) objP, r26, 0);
        }
        C۰۲۱۵u0 r9 = r26.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new C۰۱۱۹t1(i3, eVar, aVar, eVar2, eVar3, z3, eVar4, i4);
        }
    }
}
