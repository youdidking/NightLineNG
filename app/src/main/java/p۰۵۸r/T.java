package p۰۵۸r;

import N0.a;
import T.h;
import Z1.x;
import java.io.Serializable;
import java.util.List;
import p۰۳۶k0.c;
import p۰۴۵m2.j;
import p۰۵۶q0.G;
import p۰۵۶q0.H;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;
import p۰۵۶q0.P;

/* JADX INFO: loaded from: classes.dex */
public final class T implements H, P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC۰۷۴۸h f۱۰۱۷۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f۱۰۱۷۱b;

    public T(InterfaceC۰۷۴۸h r3, h hVar) {
        this.f۱۰۱۷۰a = r3;
        this.f۱۰۱۷۱b = hVar;
    }

    @Override // p۰۵۶q0.H
    public final int a(InterfaceC۰۷۳۰o r11, List list, int i3) {
        int iL = r11.l(this.f۱۰۱۷۰a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iL, i3);
        int size = list.size();
        int iMax = 0;
        float f3 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            G g3 = (G) list.get(i4);
            float fC = AbstractC۰۷۴۵e.c(AbstractC۰۷۴۵e.b(g3));
            if (fC == 0.0f) {
                int iMin2 = Math.min(g3.M(Integer.MAX_VALUE), i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i3 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g3.c(iMin2));
            } else if (fC > 0.0f) {
                f3 += fC;
            }
        }
        int iRound = f3 == 0.0f ? 0 : i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i3 - iMin, 0) / f3);
        int size2 = list.size();
        for (int i5 = 0; i5 < size2; i5++) {
            G g4 = (G) list.get(i5);
            float fC2 = AbstractC۰۷۴۵e.c(AbstractC۰۷۴۵e.b(g4));
            if (fC2 > 0.0f) {
                iMax = Math.max(iMax, g4.c(iRound != Integer.MAX_VALUE ? Math.round(iRound * fC2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p۰۵۶q0.H
    public final int b(InterfaceC۰۷۳۰o r10, List list, int i3) {
        int iL = r10.l(this.f۱۰۱۷۰a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i4 = 0;
        float f3 = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            G g3 = (G) list.get(i5);
            float fC = AbstractC۰۷۴۵e.c(AbstractC۰۷۴۵e.b(g3));
            int iA = g3.A(i3);
            if (fC == 0.0f) {
                i4 += iA;
            } else if (fC > 0.0f) {
                f3 += fC;
                iMax = Math.max(iMax, Math.round(iA / fC));
            }
        }
        return ((list.size() - 1) * iL) + Math.round(iMax * f3) + i4;
    }

    @Override // p۰۵۶q0.H
    public final I c(J j3, List list, long j4) {
        return AbstractC۰۷۴۵e.d(this, a.j(j4), a.i(j4), a.h(j4), a.g(j4), j3.l(this.f۱۰۱۷۰a.a()), j3, list, new P[list.size()], list.size());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p۰۵۸r.P
    public final I d(P[] pArr, J j3, int[] iArr, int i3, int i4) {
        return j3.v0(i3, i4, x.f۶۸۷۸h, new H.G((Object) pArr, (Object) this, i4, (Serializable) iArr, 3));
    }

    @Override // p۰۵۸r.P
    public final void e(int i3, int[] iArr, int[] iArr2, J j3) {
        this.f۱۰۱۷۰a.b(j3, i3, iArr, j3.getLayoutDirection(), iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t3 = (T) obj;
        return j.a(this.f۱۰۱۷۰a, t3.f۱۰۱۷۰a) && j.a(this.f۱۰۱۷۱b, t3.f۱۰۱۷۱b);
    }

    @Override // p۰۵۸r.P
    public final int f(P p3) {
        return p3.f۱۰۰۴۵i;
    }

    @Override // p۰۵۶q0.H
    public final int g(InterfaceC۰۷۳۰o r11, List list, int i3) {
        int iL = r11.l(this.f۱۰۱۷۰a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iL, i3);
        int size = list.size();
        int iMax = 0;
        float f3 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            G g3 = (G) list.get(i4);
            float fC = AbstractC۰۷۴۵e.c(AbstractC۰۷۴۵e.b(g3));
            if (fC == 0.0f) {
                int iMin2 = Math.min(g3.M(Integer.MAX_VALUE), i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i3 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g3.V(iMin2));
            } else if (fC > 0.0f) {
                f3 += fC;
            }
        }
        int iRound = f3 == 0.0f ? 0 : i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i3 - iMin, 0) / f3);
        int size2 = list.size();
        for (int i5 = 0; i5 < size2; i5++) {
            G g4 = (G) list.get(i5);
            float fC2 = AbstractC۰۷۴۵e.c(AbstractC۰۷۴۵e.b(g4));
            if (fC2 > 0.0f) {
                iMax = Math.max(iMax, g4.V(iRound != Integer.MAX_VALUE ? Math.round(iRound * fC2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p۰۵۸r.P
    public final int h(P p3) {
        return p3.f۱۰۰۴۴h;
    }

    public final int hashCode() {
        return this.f۱۰۱۷۱b.hashCode() + (this.f۱۰۱۷۰a.hashCode() * 31);
    }

    @Override // p۰۵۶q0.H
    public final int i(InterfaceC۰۷۳۰o r10, List list, int i3) {
        int iL = r10.l(this.f۱۰۱۷۰a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i4 = 0;
        float f3 = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            G g3 = (G) list.get(i5);
            float fC = AbstractC۰۷۴۵e.c(AbstractC۰۷۴۵e.b(g3));
            int iM = g3.M(i3);
            if (fC == 0.0f) {
                i4 += iM;
            } else if (fC > 0.0f) {
                f3 += fC;
                iMax = Math.max(iMax, Math.round(iM / fC));
            }
        }
        return ((list.size() - 1) * iL) + Math.round(iMax * f3) + i4;
    }

    @Override // p۰۵۸r.P
    public final long j(int i3, int i4, int i5, boolean z3) {
        if (!z3) {
            return c.c(i3, i4, 0, i5);
        }
        int iMin = Math.min(i3, 262142);
        int iMin2 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int iB = c.B(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return c.c(iMin, iMin2, Math.min(iB, 0), i5 != Integer.MAX_VALUE ? Math.min(iB, i5) : Integer.MAX_VALUE);
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f۱۰۱۷۰a + ", verticalAlignment=" + this.f۱۰۱۷۱b + ')';
    }
}
