package E;

import java.util.List;
import java.util.NoSuchElementException;
import p۰۵۶q0.AbstractC۰۷۱۸c;
import p۰۵۶q0.C۰۷۲۹n;

/* JADX INFO: loaded from: classes.dex */
public final class Q1 implements p۰۵۶q0.H {
    @Override // p۰۵۶q0.H
    public final p۰۵۶q0.I c(p۰۵۶q0.J j3, List list, long j4) {
        Object obj;
        Object obj2;
        int iMax;
        int i3;
        int i4;
        int iZ;
        List list2 = list;
        int iMin = Math.min(N0.a.h(j4), j3.l(W1.f۱۱۷۷a));
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i5);
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj), "action")) {
                break;
            }
            i5++;
        }
        p۰۵۶q0.G g3 = (p۰۵۶q0.G) obj;
        p۰۵۶q0.P pA = g3 != null ? g3.a(j4) : null;
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i6);
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj2), "dismissAction")) {
                break;
            }
            i6++;
        }
        p۰۵۶q0.G g4 = (p۰۵۶q0.G) obj2;
        p۰۵۶q0.P pA2 = g4 != null ? g4.a(j4) : null;
        int i7 = pA != null ? pA.f۱۰۰۴۴h : 0;
        int i8 = pA != null ? pA.f۱۰۰۴۵i : 0;
        int i9 = pA2 != null ? pA2.f۱۰۰۴۴h : 0;
        int i10 = pA2 != null ? pA2.f۱۰۰۴۵i : 0;
        int iL = ((iMin - i7) - i9) - (i9 == 0 ? j3.l(W1.f۱۱۸۳g) : 0);
        int iJ = N0.a.j(j4);
        if (iL >= iJ) {
            iJ = iL;
        }
        int size3 = list.size();
        int i11 = 0;
        while (i11 < size3) {
            p۰۵۶q0.G g5 = (p۰۵۶q0.G) list2.get(i11);
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a(g5), "text")) {
                p۰۵۶q0.P pA3 = g5.a(N0.a.a(j4, 0, iJ, 0, 0, 9));
                C۰۷۲۹n r3 = AbstractC۰۷۱۸c.f۱۰۰۶۸a;
                int iZ2 = pA3.Z(r3);
                int iZ3 = pA3.Z(AbstractC۰۷۱۸c.f۱۰۰۶۹b);
                boolean z3 = true;
                boolean z4 = (iZ2 == Integer.MIN_VALUE || iZ3 == Integer.MIN_VALUE) ? false : true;
                if (iZ2 != iZ3 && z4) {
                    z3 = false;
                }
                int i12 = iMin - i9;
                int i13 = i12 - i7;
                if (z3) {
                    iMax = Math.max(j3.l(G.l.f۲۲۹۰f), Math.max(i8, i10));
                    int i14 = (iMax - pA3.f۱۰۰۴۵i) / 2;
                    i4 = (pA == null || (iZ = pA.Z(r3)) == Integer.MIN_VALUE) ? 0 : (iZ2 + i14) - iZ;
                    i3 = i14;
                } else {
                    int iL2 = j3.l(W1.f۱۱۷۸b) - iZ2;
                    iMax = Math.max(j3.l(G.l.f۲۲۹۱g), pA3.f۱۰۰۴۵i + iL2);
                    i3 = iL2;
                    i4 = pA != null ? (iMax - pA.f۱۰۰۴۵i) / 2 : 0;
                }
                return j3.v0(iMin, iMax, Z1.x.f۶۸۷۸h, new P1(pA3, i3, pA2, i12, pA2 != null ? (iMax - pA2.f۱۰۰۴۵i) / 2 : 0, pA, i13, i4));
            }
            i11++;
            list2 = list;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
