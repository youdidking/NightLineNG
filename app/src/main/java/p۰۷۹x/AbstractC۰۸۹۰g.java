package p۰۷۹x;

import B.e0;
import B0.C۰۰۳۴f;
import B0.J;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۲d0;
import H.X;
import H0.A;
import H0.m;
import H0.n;
import H0.o;
import I0.b;
import T.q;
import p۰۰۰a.a;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۴۱l2.c;
import p۰۴۱l2.f;
import p۰۵۵q.l;

/* JADX INFO: renamed from: x.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۸۹۰g {
    static {
        float f3 = 40;
        a.h(f3, f3);
    }

    public static final void a(String str, c cVar, q qVar, boolean z3, boolean z4, J j3, N n3, M m3, boolean z5, int i3, int i4, H0.J j4, c cVar2, l lVar, AbstractC۰۴۵۹p r53, f fVar, C۰۲۰۷q r55, int i5, int i6) {
        int i7;
        int i8;
        c cVar3;
        c cVar4;
        r55.b0(945255183);
        if ((i5 & 6) == 0) {
            i7 = (r55.g(str) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= r55.i(cVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= r55.g(qVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= r55.h(z3) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= r55.h(z4) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i7 |= r55.g(j3) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i7 |= r55.g(n3) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i7 |= r55.g(m3) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i7 |= r55.h(z5) ? 67108864 : 33554432;
        }
        if ((i5 & 805306368) == 0) {
            i7 |= r55.e(i3) ? 536870912 : 268435456;
        }
        if ((i6 & 6) == 0) {
            i8 = i6 | (r55.e(i4) ? 4 : 2);
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= r55.g(j4) ? 32 : 16;
        }
        int i9 = i8 | 384;
        if ((i6 & 3072) == 0) {
            i9 |= r55.g(lVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i9 |= r55.g(r53) ? 16384 : 8192;
        }
        if ((i6 & 196608) == 0) {
            i9 |= r55.i(fVar) ? 131072 : 65536;
        }
        int i10 = i9;
        if ((306783379 & i7) == 306783378 && (i10 & 74899) == 74898 && r55.F()) {
            r55.U();
            cVar4 = cVar2;
        } else {
            r55.W();
            if ((i5 & 1) == 0 || r55.D()) {
                cVar3 = C۰۸۸۸e.f۱۱۹۲۹j;
            } else {
                r55.U();
                cVar3 = cVar2;
            }
            r55.s();
            Object objP = r55.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            X x3 = X.f۲۷۲۶m;
            if (objP == obj) {
                objP = C۰۱۸۱d.O(new A(str, 0L, 6), x3);
                r55.j0(objP);
            }
            InterfaceC۰۱۸۲d0 r10 = (InterfaceC۰۱۸۲d0) objP;
            A a3 = (A) r10.getValue();
            A a4 = new A(new C۰۰۳۴f(str, null, 6), a3.f۲۹۲۰b, a3.f۲۹۲۱c);
            boolean zG = r55.g(a4);
            Object objP2 = r55.P();
            if (zG || objP2 == obj) {
                objP2 = new e0(a4, 16, r10);
                r55.j0(objP2);
            }
            C۰۱۸۱d.g((p۰۴۱l2.a) objP2, r55);
            boolean z6 = (i7 & 14) == 4;
            Object objP3 = r55.P();
            if (z6 || objP3 == obj) {
                objP3 = C۰۱۸۱d.O(str, x3);
                r55.j0(objP3);
            }
            Object obj2 = (InterfaceC۰۱۸۲d0) objP3;
            n3.getClass();
            int i11 = n3.f۱۱۸۱۰a;
            n nVar = new n(i11);
            if (n.a(i11, -1)) {
                nVar = null;
            }
            int i12 = nVar != null ? nVar.f۲۹۹۵a : 0;
            Boolean bool = n3.f۱۱۸۱۱b;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
            int i13 = n3.f۱۱۸۱۲c;
            o oVar = new o(i13);
            if (o.a(i13, 0)) {
                oVar = null;
            }
            int i14 = oVar != null ? oVar.f۲۹۹۶a : 1;
            int i15 = n3.f۱۱۸۱۳d;
            H0.l lVar2 = !H0.l.a(i15, -1) ? new H0.l(i15) : null;
            int i16 = lVar2 != null ? lVar2.f۲۹۸۷a : 1;
            b bVar = n3.f۱۱۸۱۵f;
            if (bVar == null) {
                bVar = b.f۳۳۹۷j;
            }
            m mVar = new m(z5, i12, zBooleanValue, i14, i16, bVar);
            boolean z7 = !z5;
            int i17 = z5 ? 1 : i4;
            int i18 = z5 ? 1 : i3;
            boolean zG2 = ((i7 & 112) == 32) | r55.g(obj2);
            Object objP4 = r55.P();
            if (zG2 || objP4 == obj) {
                objP4 = new B2.q(cVar, r10, obj2, 19);
                r55.j0(objP4);
            }
            int i19 = i10 << 9;
            L.c(a4, (c) objP4, qVar, j3, j4, cVar3, lVar, r53, z7, i18, i17, mVar, m3, z3, z4, fVar, r55, (i7 & 896) | ((i7 >> 6) & 7168) | (i19 & 57344) | (i19 & 458752) | (3670016 & i19) | (i19 & 29360128), (i7 & 57344) | ((i7 >> 15) & 896) | (i7 & 7168) | (i10 & 458752));
            cVar4 = cVar3;
        }
        C۰۲۱۵u0 r14 = r55.v();
        if (r14 != null) {
            r14.f۲۸۶۳d = new C۰۸۸۹f(str, cVar, qVar, z3, z4, j3, n3, m3, z5, i3, i4, j4, cVar4, lVar, r53, fVar, i5, i6);
        }
    }
}
