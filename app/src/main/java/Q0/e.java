package Q0;

import java.util.ArrayList;
import java.util.List;
import p۰۵۶q0.G;
import p۰۵۶q0.H;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۵۶q0.P;

/* JADX INFO: loaded from: classes.dex */
public final class e implements H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f۶۱۹۱b = new e(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f۶۱۹۲c = new e(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۹۳a;

    public /* synthetic */ e(int i3) {
        this.f۶۱۹۳a = i3;
    }

    @Override // p۰۵۶q0.H
    public final I c(J j3, List list, long j4) {
        Object obj;
        int iMax;
        switch (this.f۶۱۹۳a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(((G) list.get(i3)).a(j4));
                }
                int i4 = 1;
                Object obj2 = null;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList.get(0);
                    int i5 = ((P) obj).f۱۰۰۴۴h;
                    int iR = Z1.o.R(arrayList);
                    if (1 <= iR) {
                        int i6 = 1;
                        while (true) {
                            Object obj3 = arrayList.get(i6);
                            int i7 = ((P) obj3).f۱۰۰۴۴h;
                            if (i5 < i7) {
                                obj = obj3;
                                i5 = i7;
                            }
                            if (i6 != iR) {
                                i6++;
                            }
                        }
                    }
                }
                P p3 = (P) obj;
                int iJ = p3 != null ? p3.f۱۰۰۴۴h : N0.a.j(j4);
                if (!arrayList.isEmpty()) {
                    Object obj4 = arrayList.get(0);
                    int i8 = ((P) obj4).f۱۰۰۴۵i;
                    int iR2 = Z1.o.R(arrayList);
                    if (1 <= iR2) {
                        while (true) {
                            Object obj5 = arrayList.get(i4);
                            int i9 = ((P) obj5).f۱۰۰۴۵i;
                            if (i8 < i9) {
                                obj4 = obj5;
                                i8 = i9;
                            }
                            if (i4 != iR2) {
                                i4++;
                            }
                        }
                    }
                    obj2 = obj4;
                }
                P p4 = (P) obj2;
                return j3.v0(iJ, p4 != null ? p4.f۱۰۰۴۵i : N0.a.i(j4), Z1.x.f۶۸۷۸h, new B.P(4, arrayList));
            default:
                int size2 = list.size();
                Z1.x xVar = Z1.x.f۶۸۷۸h;
                int i10 = 0;
                if (size2 == 0) {
                    return j3.v0(0, 0, xVar, c.f۶۱۸۴n);
                }
                if (size2 == 1) {
                    P pA = ((G) list.get(0)).a(j4);
                    return j3.v0(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i, xVar, new A.i(pA, 2));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    arrayList2.add(((G) list.get(i11)).a(j4));
                }
                int iR3 = Z1.o.R(arrayList2);
                if (iR3 >= 0) {
                    int iMax2 = 0;
                    iMax = 0;
                    while (true) {
                        P p5 = (P) arrayList2.get(i10);
                        iMax2 = Math.max(iMax2, p5.f۱۰۰۴۴h);
                        iMax = Math.max(iMax, p5.f۱۰۰۴۵i);
                        if (i10 != iR3) {
                            i10++;
                        } else {
                            i10 = iMax2;
                        }
                    }
                } else {
                    iMax = 0;
                }
                return j3.v0(i10, iMax, xVar, new B.P(5, arrayList2));
        }
    }
}
