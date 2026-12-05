package p۰۵۸r;

import N0.a;
import T.c;
import T.g;
import Z1.x;
import java.util.List;
import p۰۴۵m2.j;
import p۰۵۶q0.G;
import p۰۵۶q0.H;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;
import p۰۵۶q0.P;

/* JADX INFO: renamed from: r.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۶۰u implements H, P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC۰۷۵۰j f۱۰۲۷۴a = AbstractC۰۷۵۲l.f۱۰۲۴۵b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۱۰۲۷۵b;

    public C۰۷۶۰u(g gVar) {
        this.f۱۰۲۷۵b = gVar;
    }

    @Override // p۰۵۶q0.H
    public final int a(InterfaceC۰۷۳۰o r10, List list, int i3) {
        int iL = r10.l(this.f۱۰۲۷۴a.a());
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
            int iC = g3.c(i3);
            if (fC == 0.0f) {
                i4 += iC;
            } else if (fC > 0.0f) {
                f3 += fC;
                iMax = Math.max(iMax, Math.round(iC / fC));
            }
        }
        return ((list.size() - 1) * iL) + Math.round(iMax * f3) + i4;
    }

    @Override // p۰۵۶q0.H
    public final int b(InterfaceC۰۷۳۰o r11, List list, int i3) {
        int iL = r11.l(this.f۱۰۲۷۴a.a());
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
                int iMin2 = Math.min(g3.c(Integer.MAX_VALUE), i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i3 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g3.A(iMin2));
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
                iMax = Math.max(iMax, g4.A(iRound != Integer.MAX_VALUE ? Math.round(iRound * fC2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p۰۵۶q0.H
    public final I c(J j3, List list, long j4) {
        return AbstractC۰۷۴۵e.d(this, a.i(j4), a.j(j4), a.g(j4), a.h(j4), j3.l(this.f۱۰۲۷۴a.a()), j3, list, new P[list.size()], list.size());
    }

    @Override // p۰۵۸r.P
    public final I d(P[] pArr, J j3, int[] iArr, int i3, int i4) {
        return j3.v0(i4, i3, x.f۶۸۷۸h, new C۰۷۵۹t(pArr, this, i4, j3, iArr));
    }

    @Override // p۰۵۸r.P
    public final void e(int i3, int[] iArr, int[] iArr2, J j3) {
        this.f۱۰۲۷۴a.c(j3, i3, iArr, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۷۶۰u)) {
            return false;
        }
        C۰۷۶۰u r5 = (C۰۷۶۰u) obj;
        return j.a(this.f۱۰۲۷۴a, r5.f۱۰۲۷۴a) && j.a(this.f۱۰۲۷۵b, r5.f۱۰۲۷۵b);
    }

    @Override // p۰۵۸r.P
    public final int f(P p3) {
        return p3.f۱۰۰۴۴h;
    }

    @Override // p۰۵۶q0.H
    public final int g(InterfaceC۰۷۳۰o r10, List list, int i3) {
        int iL = r10.l(this.f۱۰۲۷۴a.a());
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
            int iV = g3.V(i3);
            if (fC == 0.0f) {
                i4 += iV;
            } else if (fC > 0.0f) {
                f3 += fC;
                iMax = Math.max(iMax, Math.round(iV / fC));
            }
        }
        return ((list.size() - 1) * iL) + Math.round(iMax * f3) + i4;
    }

    @Override // p۰۵۸r.P
    public final int h(P p3) {
        return p3.f۱۰۰۴۵i;
    }

    public final int hashCode() {
        return this.f۱۰۲۷۵b.hashCode() + (this.f۱۰۲۷۴a.hashCode() * 31);
    }

    @Override // p۰۵۶q0.H
    public final int i(InterfaceC۰۷۳۰o r11, List list, int i3) {
        int iL = r11.l(this.f۱۰۲۷۴a.a());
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
                int iMin2 = Math.min(g3.c(Integer.MAX_VALUE), i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i3 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g3.M(iMin2));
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
                iMax = Math.max(iMax, g4.M(iRound != Integer.MAX_VALUE ? Math.round(iRound * fC2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p۰۵۸r.P
    public final long j(int i3, int i4, int i5, boolean z3) {
        if (!z3) {
            return p۰۳۶k0.c.c(0, i5, i3, i4);
        }
        int iMin = Math.min(i3, 262142);
        int iMin2 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int iB = p۰۳۶k0.c.B(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return p۰۳۶k0.c.c(Math.min(iB, 0), i5 != Integer.MAX_VALUE ? Math.min(iB, i5) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f۱۰۲۷۴a + ", horizontalAlignment=" + this.f۱۰۲۷۵b + ')';
    }
}
