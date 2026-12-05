package p۰۳۸l;

import N0.j;
import Z1.o;
import Z1.x;
import java.util.List;
import java.util.NoSuchElementException;
import p۰۰۰a.a;
import p۰۵۶q0.G;
import p۰۵۶q0.H;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۰r2.d;

/* JADX INFO: renamed from: l.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۰۲g implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۶۰۷l f۸۷۹۰a;

    public C۰۶۰۲g(C۰۶۰۷l r3) {
        this.f۸۷۹۰a = r3;
    }

    @Override // p۰۵۶q0.H
    public final int a(InterfaceC۰۷۳۰o r6, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).c(i3));
            int iR = o.R(list);
            int i4 = 1;
            if (1 <= iR) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i4)).c(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i4 == iR) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p۰۵۶q0.H
    public final int b(InterfaceC۰۷۳۰o r6, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).A(i3));
            int iR = o.R(list);
            int i4 = 1;
            if (1 <= iR) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i4)).A(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i4 == iR) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p۰۵۶q0.H
    public final I c(J j3, List list, long j4) {
        P p3;
        P p4;
        int i3;
        int i4;
        int size = list.size();
        P[] pArr = new P[size];
        int size2 = list.size();
        long j5 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            p3 = null;
            if (i6 >= size2) {
                break;
            }
            G g3 = (G) list.get(i6);
            Object objQ = g3.q();
            C۰۶۰۴i r12 = objQ instanceof C۰۶۰۴i ? (C۰۶۰۴i) objQ : null;
            if (r12 != null && ((Boolean) r12.f۸۷۹۱b.getValue()).booleanValue()) {
                P pA = g3.a(j4);
                long jM = a.m(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i);
                pArr[i6] = pA;
                j5 = jM;
            }
            i6++;
        }
        int size3 = list.size();
        for (int i7 = 0; i7 < size3; i7++) {
            G g4 = (G) list.get(i7);
            if (pArr[i7] == null) {
                pArr[i7] = g4.a(j4);
            }
        }
        if (j3.H()) {
            i3 = (int) (j5 >> 32);
        } else {
            if (size == 0) {
                p4 = null;
            } else {
                p4 = pArr[0];
                int i8 = size - 1;
                if (i8 != 0) {
                    int i9 = p4 != null ? p4.f۱۰۰۴۴h : 0;
                    int i10 = new d(1, i8, 1).f۱۰۳۰۲i;
                    boolean z3 = 1 <= i10;
                    int i11 = z3 ? 1 : i10;
                    while (z3) {
                        if (i11 != i10) {
                            i11++;
                            z3 = z3;
                        } else {
                            if (!z3) {
                                throw new NoSuchElementException();
                            }
                            z3 = false;
                            i11 = i11;
                        }
                        P p5 = pArr[i11];
                        int i12 = p5 != null ? p5.f۱۰۰۴۴h : 0;
                        if (i9 < i12) {
                            p4 = p5;
                            i9 = i12;
                        }
                    }
                }
            }
            i3 = p4 != null ? p4.f۱۰۰۴۴h : 0;
        }
        if (j3.H()) {
            i5 = (int) (4294967295L & j5);
        } else {
            if (size != 0) {
                p3 = pArr[0];
                int i13 = size - 1;
                if (i13 != 0) {
                    int i14 = p3 != null ? p3.f۱۰۰۴۵i : 0;
                    int i15 = new d(1, i13, 1).f۱۰۳۰۲i;
                    boolean z4 = 1 <= i15;
                    int i16 = z4 ? 1 : i15;
                    while (z4) {
                        if (i16 != i15) {
                            i4 = i16 + 1;
                            z4 = z4;
                        } else {
                            if (!z4) {
                                throw new NoSuchElementException();
                            }
                            z4 = false;
                            i4 = i16;
                        }
                        P p6 = pArr[i16];
                        int i17 = p6 != null ? p6.f۱۰۰۴۵i : 0;
                        i16 = i4;
                        if (i14 < i17) {
                            p3 = p6;
                            i14 = i17;
                        }
                    }
                }
            }
            if (p3 != null) {
                i5 = p3.f۱۰۰۴۵i;
            }
        }
        if (!j3.H()) {
            this.f۸۷۹۰a.f۸۸۰۰c.setValue(new j(a.m(i3, i5)));
        }
        return j3.v0(i3, i5, x.f۶۸۷۸h, new C۰۶۰۱f(pArr, this, i3, i5));
    }

    @Override // p۰۵۶q0.H
    public final int g(InterfaceC۰۷۳۰o r6, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).V(i3));
            int iR = o.R(list);
            int i4 = 1;
            if (1 <= iR) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i4)).V(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i4 == iR) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p۰۵۶q0.H
    public final int i(InterfaceC۰۷۳۰o r6, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).M(i3));
            int iR = o.R(list);
            int i4 = 1;
            if (1 <= iR) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i4)).M(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i4 == iR) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
