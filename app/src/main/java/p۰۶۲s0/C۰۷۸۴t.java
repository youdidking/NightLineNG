package p۰۶۲s0;

import J.d;
import p۰۴۵m2.j;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۶q0.H;
import p۰۵۶q0.P;
import p۰۸۷z.s;

/* JADX INFO: renamed from: s0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۸۴t extends Q {
    @Override // p۰۵۶q0.G
    public final int A(int i3) {
        s sVarR = this.f۱۰۵۹۴s.f۱۰۶۵۴s.r();
        H hB = sVarR.B();
        E e3 = (E) sVarR.f۱۲۳۰۵i;
        return hB.b((b0) e3.C.f۲۸۵۴d, e3.l(), i3);
    }

    @Override // p۰۶۲s0.Q
    public final void F0() {
        J j3 = this.f۱۰۵۹۴s.f۱۰۶۵۴s.f۱۰۴۷۰D.f۱۰۵۸۴s;
        j.c(j3);
        j3.x0();
    }

    @Override // p۰۵۶q0.G
    public final int M(int i3) {
        s sVarR = this.f۱۰۵۹۴s.f۱۰۶۵۴s.r();
        H hB = sVarR.B();
        E e3 = (E) sVarR.f۱۲۳۰۵i;
        return hB.i((b0) e3.C.f۲۸۵۴d, e3.l(), i3);
    }

    @Override // p۰۵۶q0.G
    public final int V(int i3) {
        s sVarR = this.f۱۰۵۹۴s.f۱۰۶۵۴s.r();
        H hB = sVarR.B();
        E e3 = (E) sVarR.f۱۲۳۰۵i;
        return hB.g((b0) e3.C.f۲۸۵۴d, e3.l(), i3);
    }

    @Override // p۰۵۶q0.G
    public final P a(long j3) {
        i0(j3);
        b0 b0Var = this.f۱۰۵۹۴s;
        d dVarV = b0Var.f۱۰۶۵۴s.v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                J j4 = ((E) objArr[i4]).f۱۰۴۷۰D.f۱۰۵۸۴s;
                j.c(j4);
                j4.f۱۰۵۲۳p = 3;
                i4++;
            } while (i4 < i3);
        }
        E e3 = b0Var.f۱۰۶۵۴s;
        Q.E0(this, e3.f۱۰۴۹۴v.c(this, e3.l(), j3));
        return this;
    }

    @Override // p۰۵۶q0.G
    public final int c(int i3) {
        s sVarR = this.f۱۰۵۹۴s.f۱۰۶۵۴s.r();
        H hB = sVarR.B();
        E e3 = (E) sVarR.f۱۲۳۰۵i;
        return hB.a((b0) e3.C.f۲۸۵۴d, e3.l(), i3);
    }

    @Override // p۰۶۲s0.P
    public final int m0(C۰۷۲۹n r7) {
        J j3 = this.f۱۰۵۹۴s.f۱۰۶۵۴s.f۱۰۴۷۰D.f۱۰۵۸۴s;
        j.c(j3);
        boolean z3 = j3.f۱۰۵۲۴q;
        F f3 = j3.f۱۰۵۳۲y;
        if (!z3) {
            N n3 = j3.f۱۰۵۱۹F;
            if (n3.f۱۰۵۶۸c == 2) {
                f3.f۱۰۵۰۴f = true;
                if (f3.f۱۰۵۰۰b) {
                    n3.f۱۰۵۷۳h = true;
                    n3.f۱۰۵۷۴i = true;
                }
            } else {
                f3.f۱۰۵۰۵g = true;
            }
        }
        Q q3 = j3.G().f۱۰۷۳۴T;
        if (q3 != null) {
            q3.f۱۰۵۹۰o = true;
        }
        j3.g();
        Q q4 = j3.G().f۱۰۷۳۴T;
        if (q4 != null) {
            q4.f۱۰۵۹۰o = false;
        }
        Integer num = (Integer) f3.f۱۰۵۰۷i.get(r7);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f۱۰۵۹۹x.put(r7, Integer.valueOf(iIntValue));
        return iIntValue;
    }
}
