package p۰۳۸l;

import H.C۰۱۹۸l0;
import N0.j;
import Z1.o;
import Z1.x;
import java.util.ArrayList;
import java.util.List;
import p۰۰۰a.a;
import p۰۵۶q0.G;
import p۰۵۶q0.H;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;
import p۰۵۶q0.P;

/* JADX INFO: renamed from: l.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۰۸m implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f۸۸۰۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۸۸۰۳b;

    public C۰۶۰۸m(r rVar) {
        this.f۸۸۰۲a = rVar;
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
        Object obj;
        C۰۱۹۸l0 r10;
        j jVar;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(((G) list.get(i3)).a(j4));
        }
        Object obj2 = null;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int i4 = ((P) obj).f۱۰۰۴۴h;
            int iR = o.R(arrayList);
            if (1 <= iR) {
                int i5 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i5);
                    int i6 = ((P) obj3).f۱۰۰۴۴h;
                    if (i4 < i6) {
                        obj = obj3;
                        i4 = i6;
                    }
                    if (i5 == iR) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            obj = null;
        }
        P p3 = (P) obj;
        int i7 = p3 != null ? p3.f۱۰۰۴۴h : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i8 = ((P) obj2).f۱۰۰۴۵i;
            int iR2 = o.R(arrayList);
            if (1 <= iR2) {
                int i9 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i9);
                    int i10 = ((P) obj4).f۱۰۰۴۵i;
                    if (i8 < i10) {
                        obj2 = obj4;
                        i8 = i10;
                    }
                    if (i9 == iR2) {
                        break;
                    }
                    i9++;
                }
            }
        }
        P p4 = (P) obj2;
        int i11 = p4 != null ? p4.f۱۰۰۴۵i : 0;
        boolean zH = j3.H();
        r rVar = this.f۸۸۰۲a;
        if (!zH) {
            if (!this.f۸۸۰۳b) {
                r10 = rVar.f۸۸۱۸a;
                jVar = new j(a.m(i7, i11));
            }
            return j3.v0(i7, i11, x.f۶۸۷۸h, new B.P(7, arrayList));
        }
        this.f۸۸۰۳b = true;
        r10 = rVar.f۸۸۱۸a;
        jVar = new j(a.m(i7, i11));
        r10.setValue(jVar);
        return j3.v0(i7, i11, x.f۶۸۷۸h, new B.P(7, arrayList));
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
