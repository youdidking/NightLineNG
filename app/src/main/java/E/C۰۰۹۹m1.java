package E;

import java.util.List;
import java.util.NoSuchElementException;
import p۰۵۶q0.InterfaceC۰۷۳۰o;

/* JADX INFO: renamed from: E.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۹۹m1 implements p۰۵۶q0.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۴۱l2.c f۱۵۷۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۱۵۷۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۱۵۷۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p۰۵۸r.M f۱۵۷۴d;

    public C۰۰۹۹m1(p۰۴۱l2.c cVar, boolean z3, float f3, p۰۵۸r.M m3) {
        this.f۱۵۷۱a = cVar;
        this.f۱۵۷۲b = z3;
        this.f۱۵۷۳c = f3;
        this.f۱۵۷۴d = m3;
    }

    @Override // p۰۵۶q0.H
    public final int a(InterfaceC۰۷۳۰o r3, List list, int i3) {
        return d(r3, list, i3, C۰۱۲۳v.f۱۷۵۱s);
    }

    @Override // p۰۵۶q0.H
    public final int b(InterfaceC۰۷۳۰o r3, List list, int i3) {
        return e(r3, list, i3, C۰۱۲۳v.f۱۷۵۴v);
    }

    @Override // p۰۵۶q0.H
    public final p۰۵۶q0.I c(p۰۵۶q0.J j3, List list, long j4) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        p۰۵۶q0.P p3;
        Object obj5;
        Object obj6;
        Object obj7;
        p۰۵۸r.M m3 = this.f۱۵۷۴d;
        int iL = j3.l(m3.b());
        long jA = N0.a.a(j4, 0, 0, 0, 0, 10);
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i3);
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj), "Leading")) {
                break;
            }
            i3++;
        }
        p۰۵۶q0.G g3 = (p۰۵۶q0.G) obj;
        p۰۵۶q0.P pA = g3 != null ? g3.a(jA) : null;
        int iF = F.U.f(pA);
        int iMax = Math.max(0, F.U.e(pA));
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i4);
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj2), "Trailing")) {
                break;
            }
            i4++;
        }
        p۰۵۶q0.G g4 = (p۰۵۶q0.G) obj2;
        p۰۵۶q0.P pA2 = g4 != null ? g4.a(p۰۳۶k0.c.p0(jA, -iF, 0, 2)) : null;
        int iF2 = F.U.f(pA2) + iF;
        int iMax2 = Math.max(iMax, F.U.e(pA2));
        int size3 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i5);
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj3), "Prefix")) {
                break;
            }
            i5++;
        }
        p۰۵۶q0.G g5 = (p۰۵۶q0.G) obj3;
        p۰۵۶q0.P pA3 = g5 != null ? g5.a(p۰۳۶k0.c.p0(jA, -iF2, 0, 2)) : null;
        int iF3 = F.U.f(pA3) + iF2;
        int iMax3 = Math.max(iMax2, F.U.e(pA3));
        int size4 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i6);
            int i7 = size4;
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj4), "Suffix")) {
                break;
            }
            i6++;
            size4 = i7;
        }
        p۰۵۶q0.G g6 = (p۰۵۶q0.G) obj4;
        p۰۵۶q0.P pA4 = g6 != null ? g6.a(p۰۳۶k0.c.p0(jA, -iF3, 0, 2)) : null;
        int iF4 = F.U.f(pA4) + iF3;
        int iMax4 = Math.max(iMax3, F.U.e(pA4));
        p۰۵۶q0.J j5 = j3;
        int iL2 = j5.l(m3.a(j3.getLayoutDirection())) + j5.l(m3.c(j3.getLayoutDirection()));
        int i8 = -iF4;
        C۰۰۹۹m1 r15 = this;
        int iG0 = p۰۵۳o2.a.g0(r15.f۱۵۷۳c, i8 - iL2, -iL2);
        int i9 = -iL;
        p۰۵۶q0.P p4 = pA4;
        long jO0 = p۰۳۶k0.c.o0(iG0, i9, jA);
        int size5 = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size5) {
                p3 = p4;
                obj5 = null;
                break;
            }
            obj5 = list.get(i10);
            int i11 = size5;
            p3 = p4;
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj5), "Label")) {
                break;
            }
            i10++;
            p4 = p3;
            size5 = i11;
        }
        p۰۵۶q0.G g7 = (p۰۵۶q0.G) obj5;
        p۰۵۶q0.P pA5 = g7 != null ? g7.a(jO0) : null;
        r15.f۱۵۷۱a.i(new Z.f(pA5 != null ? X.d.h(pA5.f۱۰۰۴۴h, pA5.f۱۰۰۴۵i) : 0L));
        int size6 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list.get(i12);
            int i13 = size6;
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj6), "Supporting")) {
                break;
            }
            i12++;
            size6 = i13;
        }
        p۰۵۶q0.G g8 = (p۰۵۶q0.G) obj6;
        int iV = g8 != null ? g8.V(N0.a.j(j4)) : 0;
        int iMax5 = Math.max(F.U.e(pA5) / 2, j5.l(m3.d()));
        long jA2 = N0.a.a(p۰۳۶k0.c.o0(i8, (i9 - iMax5) - iV, j4), 0, 0, 0, 0, 11);
        int size7 = list.size();
        int i14 = 0;
        while (i14 < size7) {
            int i15 = size7;
            p۰۵۶q0.G g9 = (p۰۵۶q0.G) list.get(i14);
            int i16 = i14;
            if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a(g9), "TextField")) {
                p۰۵۶q0.P pA6 = g9.a(jA2);
                long jA3 = N0.a.a(jA2, 0, 0, 0, 0, 14);
                int size8 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i17);
                    int i18 = size8;
                    if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a((p۰۵۶q0.G) obj7), "Hint")) {
                        break;
                    }
                    i17++;
                    size8 = i18;
                }
                p۰۵۶q0.G g10 = (p۰۵۶q0.G) obj7;
                p۰۵۶q0.P pA7 = g10 != null ? g10.a(jA3) : null;
                int iMax6 = Math.max(iMax4, Math.max(F.U.e(pA6), F.U.e(pA7)) + iMax5 + iL);
                int iD = AbstractC۰۰۹۳k1.d(F.U.f(pA), F.U.f(pA2), F.U.f(pA3), F.U.f(p3), pA6.f۱۰۰۴۴h, F.U.f(pA5), F.U.f(pA7), r15.f۱۵۷۳c, j4, j3.b(), r15.f۱۵۷۴d);
                p۰۵۶q0.P pA8 = g8 != null ? g8.a(N0.a.a(p۰۳۶k0.c.p0(jA, 0, -iMax6, 1), 0, iD, 0, 0, 9)) : null;
                int iE = F.U.e(pA8);
                int iC = AbstractC۰۰۹۳k1.c(F.U.e(pA), F.U.e(pA2), F.U.e(pA3), F.U.e(p3), pA6.f۱۰۰۴۵i, F.U.e(pA5), F.U.e(pA7), F.U.e(pA8), r15.f۱۵۷۳c, j4, j3.b(), r15.f۱۵۷۴d);
                int i19 = iC - iE;
                int size9 = list.size();
                for (int i20 = 0; i20 < size9; i20++) {
                    p۰۵۶q0.G g11 = (p۰۵۶q0.G) list.get(i20);
                    if (p۰۴۵m2.j.a(androidx.compose.ui.layout.a.a(g11), "Container")) {
                        return j3.v0(iD, iC, Z1.x.f۶۸۷۸h, new C۰۰۹۶l1(iC, iD, pA, pA2, pA3, p3, pA6, pA5, pA7, g11.a(p۰۳۶k0.c.c(iD != Integer.MAX_VALUE ? iD : 0, iD, i19 != Integer.MAX_VALUE ? i19 : 0, i19)), pA8, this, j3));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i14 = i16 + 1;
            size7 = i15;
            r15 = this;
            j5 = j5;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int d(InterfaceC۰۷۳۰o r22, List list, int i3, p۰۴۱l2.e eVar) {
        Object obj;
        int iM;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int i4;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj), "Leading")) {
                break;
            }
            i5++;
        }
        p۰۵۶q0.G g3 = (p۰۵۶q0.G) obj;
        if (g3 != null) {
            iM = i3 == Integer.MAX_VALUE ? i3 : i3 - g3.M(Integer.MAX_VALUE);
            iIntValue = ((Number) eVar.invoke(g3, Integer.valueOf(i3))).intValue();
        } else {
            iM = i3;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        p۰۵۶q0.G g4 = (p۰۵۶q0.G) obj2;
        if (g4 != null) {
            int iM2 = g4.M(Integer.MAX_VALUE);
            if (iM != Integer.MAX_VALUE) {
                iM -= iM2;
            }
            iIntValue2 = ((Number) eVar.invoke(g4, Integer.valueOf(i3))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj3), "Label")) {
                break;
            }
            i7++;
        }
        Object obj8 = (p۰۵۶q0.G) obj3;
        int iIntValue4 = obj8 != null ? ((Number) eVar.invoke(obj8, Integer.valueOf(p۰۵۳o2.a.g0(this.f۱۵۷۳c, iM, i3)))).intValue() : 0;
        int size4 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i8);
            if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj4), "Prefix")) {
                break;
            }
            i8++;
        }
        p۰۵۶q0.G g5 = (p۰۵۶q0.G) obj4;
        if (g5 != null) {
            iIntValue3 = ((Number) eVar.invoke(g5, Integer.valueOf(iM))).intValue();
            int iM3 = g5.M(Integer.MAX_VALUE);
            if (iM != Integer.MAX_VALUE) {
                iM -= iM3;
            }
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i9);
            if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj5), "Suffix")) {
                break;
            }
            i9++;
        }
        p۰۵۶q0.G g6 = (p۰۵۶q0.G) obj5;
        if (g6 != null) {
            int iIntValue5 = ((Number) eVar.invoke(g6, Integer.valueOf(iM))).intValue();
            int iM4 = g6.M(Integer.MAX_VALUE);
            if (iM != Integer.MAX_VALUE) {
                iM -= iM4;
            }
            i4 = iIntValue5;
        } else {
            i4 = 0;
        }
        int size6 = list.size();
        for (int i10 = 0; i10 < size6; i10++) {
            Object obj9 = list.get(i10);
            if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj9), "TextField")) {
                int iIntValue6 = ((Number) eVar.invoke(obj9, Integer.valueOf(iM))).intValue();
                int size7 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i11);
                    if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj6), "Hint")) {
                        break;
                    }
                    i11++;
                }
                Object obj10 = (p۰۵۶q0.G) obj6;
                int iIntValue7 = obj10 != null ? ((Number) eVar.invoke(obj10, Integer.valueOf(iM))).intValue() : 0;
                int size8 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i12);
                    if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i12++;
                }
                Object obj12 = (p۰۵۶q0.G) obj7;
                return AbstractC۰۰۹۳k1.c(iIntValue, iIntValue2, iIntValue3, i4, iIntValue6, iIntValue4, iIntValue7, obj12 != null ? ((Number) eVar.invoke(obj12, Integer.valueOf(i3))).intValue() : 0, this.f۱۵۷۳c, F.U.f۱۹۶۴a, r22.b(), this.f۱۵۷۴d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int e(InterfaceC۰۷۳۰o r18, List list, int i3, p۰۴۱l2.e eVar) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj7 = list.get(i4);
            if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj7), "TextField")) {
                int iIntValue = ((Number) eVar.invoke(obj7, Integer.valueOf(i3))).intValue();
                int size2 = list.size();
                int i5 = 0;
                while (true) {
                    obj = null;
                    if (i5 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i5);
                    if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj2), "Label")) {
                        break;
                    }
                    i5++;
                }
                p۰۵۶q0.G g3 = (p۰۵۶q0.G) obj2;
                int iIntValue2 = g3 != null ? ((Number) eVar.invoke(g3, Integer.valueOf(i3))).intValue() : 0;
                int size3 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i6);
                    if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj3), "Trailing")) {
                        break;
                    }
                    i6++;
                }
                p۰۵۶q0.G g4 = (p۰۵۶q0.G) obj3;
                int iIntValue3 = g4 != null ? ((Number) eVar.invoke(g4, Integer.valueOf(i3))).intValue() : 0;
                int size4 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i7);
                    if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj4), "Leading")) {
                        break;
                    }
                    i7++;
                }
                p۰۵۶q0.G g5 = (p۰۵۶q0.G) obj4;
                int iIntValue4 = g5 != null ? ((Number) eVar.invoke(g5, Integer.valueOf(i3))).intValue() : 0;
                int size5 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i8);
                    if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj5), "Prefix")) {
                        break;
                    }
                    i8++;
                }
                p۰۵۶q0.G g6 = (p۰۵۶q0.G) obj5;
                int iIntValue5 = g6 != null ? ((Number) eVar.invoke(g6, Integer.valueOf(i3))).intValue() : 0;
                int size6 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i9);
                    if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj6), "Suffix")) {
                        break;
                    }
                    i9++;
                }
                p۰۵۶q0.G g7 = (p۰۵۶q0.G) obj6;
                int iIntValue6 = g7 != null ? ((Number) eVar.invoke(g7, Integer.valueOf(i3))).intValue() : 0;
                int size7 = list.size();
                for (int i10 = 0; i10 < size7; i10++) {
                    Object obj8 = list.get(i10);
                    if (p۰۴۵m2.j.a(F.U.d((p۰۵۶q0.G) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                p۰۵۶q0.G g8 = (p۰۵۶q0.G) obj;
                return AbstractC۰۰۹۳k1.d(iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, g8 != null ? ((Number) eVar.invoke(g8, Integer.valueOf(i3))).intValue() : 0, this.f۱۵۷۳c, F.U.f۱۹۶۴a, r18.b(), this.f۱۵۷۴d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // p۰۵۶q0.H
    public final int g(InterfaceC۰۷۳۰o r3, List list, int i3) {
        return d(r3, list, i3, C۰۱۲۳v.f۱۷۵۳u);
    }

    @Override // p۰۵۶q0.H
    public final int i(InterfaceC۰۷۳۰o r3, List list, int i3) {
        return e(r3, list, i3, C۰۱۲۳v.f۱۷۵۲t);
    }
}
