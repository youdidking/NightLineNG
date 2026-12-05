package p۰۵۸r;

import E.G0;
import N0.a;
import T.d;
import T.i;
import Z1.x;
import java.util.List;
import p۰۳۶k0.c;
import p۰۴۵m2.j;
import p۰۴۵m2.s;
import p۰۵۶q0.G;
import p۰۵۶q0.H;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۵۶q0.P;

/* JADX INFO: loaded from: classes.dex */
public final class r implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f۱۰۲۶۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۱۰۲۶۷b;

    public r(i iVar, boolean z3) {
        this.f۱۰۲۶۶a = iVar;
        this.f۱۰۲۶۷b = z3;
    }

    @Override // p۰۵۶q0.H
    public final I c(J j3, List list, long j4) {
        int iJ;
        int i3;
        P pA;
        boolean zIsEmpty = list.isEmpty();
        x xVar = x.f۶۸۷۸h;
        if (zIsEmpty) {
            return j3.v0(a.j(j4), a.i(j4), xVar, C۰۷۵۴n.f۱۰۲۵۱k);
        }
        long jA = this.f۱۰۲۶۷b ? j4 : a.a(j4, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            G g3 = (G) list.get(0);
            Object objQ = g3.q();
            C۰۷۵۳m r3 = objQ instanceof C۰۷۵۳m ? (C۰۷۵۳m) objQ : null;
            if (r3 != null ? r3.f۱۰۲۴۹v : false) {
                iJ = a.j(j4);
                i3 = a.i(j4);
                int iJ2 = a.j(j4);
                int i4 = a.i(j4);
                if (!(iJ2 >= 0 && i4 >= 0)) {
                    c.z0("width(" + iJ2 + ") and height(" + i4 + ") must be >= 0");
                    throw null;
                }
                pA = g3.a(c.S(iJ2, iJ2, i4, i4));
            } else {
                pA = g3.a(jA);
                iJ = Math.max(a.j(j4), pA.f۱۰۰۴۴h);
                i3 = Math.max(a.i(j4), pA.f۱۰۰۴۵i);
            }
            int i5 = iJ;
            int i6 = i3;
            return j3.v0(i5, i6, xVar, new C۰۷۵۷q(pA, g3, j3, i5, i6, this));
        }
        P[] pArr = new P[list.size()];
        s sVar = new s();
        sVar.f۹۳۱۰h = a.j(j4);
        s sVar2 = new s();
        sVar2.f۹۳۱۰h = a.i(j4);
        int size = list.size();
        boolean z3 = false;
        for (int i7 = 0; i7 < size; i7++) {
            G g4 = (G) list.get(i7);
            Object objQ2 = g4.q();
            C۰۷۵۳m r4 = objQ2 instanceof C۰۷۵۳m ? (C۰۷۵۳m) objQ2 : null;
            if (r4 != null ? r4.f۱۰۲۴۹v : false) {
                z3 = true;
            } else {
                P pA2 = g4.a(jA);
                pArr[i7] = pA2;
                sVar.f۹۳۱۰h = Math.max(sVar.f۹۳۱۰h, pA2.f۱۰۰۴۴h);
                sVar2.f۹۳۱۰h = Math.max(sVar2.f۹۳۱۰h, pA2.f۱۰۰۴۵i);
            }
        }
        if (z3) {
            int i8 = sVar.f۹۳۱۰h;
            int i9 = i8 != Integer.MAX_VALUE ? i8 : 0;
            int i10 = sVar2.f۹۳۱۰h;
            long jC = c.c(i9, i8, i10 != Integer.MAX_VALUE ? i10 : 0, i10);
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                G g5 = (G) list.get(i11);
                Object objQ3 = g5.q();
                C۰۷۵۳m r13 = objQ3 instanceof C۰۷۵۳m ? (C۰۷۵۳m) objQ3 : null;
                if (r13 != null ? r13.f۱۰۲۴۹v : false) {
                    pArr[i11] = g5.a(jC);
                }
            }
        }
        return j3.v0(sVar.f۹۳۱۰h, sVar2.f۹۳۱۰h, xVar, new G0(pArr, list, j3, sVar, sVar2, this, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return j.a(this.f۱۰۲۶۶a, rVar.f۱۰۲۶۶a) && this.f۱۰۲۶۷b == rVar.f۱۰۲۶۷b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۱۰۲۶۷b) + (this.f۱۰۲۶۶a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f۱۰۲۶۶a + ", propagateMinConstraints=" + this.f۱۰۲۶۷b + ')';
    }
}
