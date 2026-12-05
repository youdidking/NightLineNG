package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: E.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۱۱q1 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۶۱۹i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۱۶۲۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Y1.c f۱۶۲۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۶۲۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۱۶۲۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۱۶۲۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f۱۶۲۵o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f۱۶۲۶p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۱۱q1(int i3, p۰۴۱l2.e eVar, P.a aVar, p۰۴۱l2.e eVar2, p۰۴۱l2.e eVar3, F.G g3, p۰۴۱l2.e eVar4) {
        super(2);
        this.f۱۶۲۰j = i3;
        this.f۱۶۲۲l = eVar;
        this.f۱۶۲۱k = aVar;
        this.f۱۶۲۳m = eVar2;
        this.f۱۶۲۴n = eVar3;
        this.f۱۶۲۶p = g3;
        this.f۱۶۲۵o = eVar4;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0278  */
    /* JADX WARN: Code duplicated, block: B:107:0x027f  */
    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        Integer num;
        Object obj3;
        Object obj4;
        Object obj5;
        ArrayList arrayList;
        G g3;
        Object obj6;
        Integer numValueOf;
        int iIntValue;
        int iL;
        int iD;
        Object obj7;
        Object obj8;
        int iL2;
        switch (this.f۱۶۱۹i) {
            case 0:
                C۰۲۰۷q r10 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r10.F()) {
                    r10.U();
                } else {
                    AbstractC۰۱۲۲u1.b(this.f۱۶۲۰j, (p۰۴۱l2.e) this.f۱۶۲۲l, (P.a) ((p۰۴۱l2.f) this.f۱۶۲۱k), (p۰۴۱l2.e) this.f۱۶۲۳m, (p۰۴۱l2.e) this.f۱۶۲۴n, (F.G) this.f۱۶۲۶p, (p۰۴۱l2.e) this.f۱۶۲۵o, r10, 0);
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r3.F()) {
                    r3.U();
                } else {
                    p۰۵۸r.Z z3 = (p۰۵۸r.Z) this.f۱۶۲۲l;
                    p۰۵۶q0.Z z4 = (p۰۵۶q0.Z) this.f۱۶۲۳m;
                    p۰۵۸r.E e3 = new p۰۵۸r.E(z3, z4);
                    ((p۰۴۱l2.f) this.f۱۶۲۱k).f(new p۰۵۸r.N(androidx.compose.foundation.layout.a.c(e3, z4.getLayoutDirection()), ((List) this.f۱۶۲۴n).isEmpty() ? e3.d() : z4.l0(this.f۱۶۲۰j), androidx.compose.foundation.layout.a.b(e3, z4.getLayoutDirection()), (((List) this.f۱۶۲۵o).isEmpty() || (num = (Integer) this.f۱۶۲۶p) == null) ? e3.b() : z4.l0(num.intValue())), r3, 0);
                }
                return Y1.n.f۶۷۷۲a;
            case 2:
                p۰۵۶q0.Z z5 = (p۰۵۶q0.Z) obj;
                long j3 = ((N0.a) obj2).f۴۵۹۱a;
                int iH = N0.a.h(j3);
                int iG = N0.a.g(j3);
                long jA = N0.a.a(j3, 0, 0, 0, 0, 10);
                List listJ0 = z5.j0(EnumC۰۱۲۵v1.f۱۷۵۹h, (p۰۴۱l2.e) this.f۱۶۲۲l);
                ArrayList arrayList2 = new ArrayList(listJ0.size());
                int size = listJ0.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList2.add(((p۰۵۶q0.G) listJ0.get(i3)).a(jA));
                }
                if (arrayList2.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList2.get(0);
                    int i4 = ((p۰۵۶q0.P) obj3).f۱۰۰۴۵i;
                    int iR = Z1.o.R(arrayList2);
                    if (1 <= iR) {
                        int i5 = 1;
                        while (true) {
                            Object obj9 = arrayList2.get(i5);
                            int i6 = ((p۰۵۶q0.P) obj9).f۱۰۰۴۵i;
                            if (i4 < i6) {
                                obj3 = obj9;
                                i4 = i6;
                            }
                            if (i5 != iR) {
                                i5++;
                            }
                        }
                    }
                }
                p۰۵۶q0.P p3 = (p۰۵۶q0.P) obj3;
                int i7 = p3 != null ? p3.f۱۰۰۴۵i : 0;
                List listJ1 = z5.j0(EnumC۰۱۲۵v1.f۱۷۶۱j, (p۰۴۱l2.e) this.f۱۶۲۳m);
                ArrayList arrayList3 = new ArrayList(listJ1.size());
                int size2 = listJ1.size();
                int i8 = 0;
                while (true) {
                    p۰۵۸r.Z z6 = (p۰۵۸r.Z) this.f۱۶۲۶p;
                    if (i8 >= size2) {
                        int i9 = iG;
                        if (arrayList3.isEmpty()) {
                            obj4 = null;
                        } else {
                            obj4 = arrayList3.get(0);
                            int i10 = ((p۰۵۶q0.P) obj4).f۱۰۰۴۵i;
                            int iR2 = Z1.o.R(arrayList3);
                            if (1 <= iR2) {
                                Object obj10 = obj4;
                                int i11 = i10;
                                int i12 = 1;
                                while (true) {
                                    Object obj11 = arrayList3.get(i12);
                                    int i13 = ((p۰۵۶q0.P) obj11).f۱۰۰۴۵i;
                                    if (i11 < i13) {
                                        obj10 = obj11;
                                        i11 = i13;
                                    }
                                    if (i12 != iR2) {
                                        i12++;
                                    } else {
                                        obj4 = obj10;
                                    }
                                }
                            }
                        }
                        p۰۵۶q0.P p4 = (p۰۵۶q0.P) obj4;
                        int i14 = p4 != null ? p4.f۱۰۰۴۵i : 0;
                        if (arrayList3.isEmpty()) {
                            obj5 = null;
                        } else {
                            obj5 = arrayList3.get(0);
                            int i15 = ((p۰۵۶q0.P) obj5).f۱۰۰۴۴h;
                            int iR3 = Z1.o.R(arrayList3);
                            if (1 <= iR3) {
                                Object obj12 = obj5;
                                int i16 = i15;
                                int i17 = 1;
                                while (true) {
                                    Object obj13 = arrayList3.get(i17);
                                    int i18 = ((p۰۵۶q0.P) obj13).f۱۰۰۴۴h;
                                    if (i16 < i18) {
                                        obj12 = obj13;
                                        i16 = i18;
                                    }
                                    if (i17 != iR3) {
                                        i17++;
                                    } else {
                                        obj5 = obj12;
                                    }
                                }
                            }
                        }
                        p۰۵۶q0.P p5 = (p۰۵۶q0.P) obj5;
                        int i19 = p5 != null ? p5.f۱۰۰۴۴h : 0;
                        List listJ2 = z5.j0(EnumC۰۱۲۵v1.f۱۷۶۲k, (p۰۴۱l2.e) this.f۱۶۲۴n);
                        ArrayList arrayList4 = new ArrayList(listJ2.size());
                        int size3 = listJ2.size();
                        int i20 = 0;
                        while (i20 < size3) {
                            List list = listJ2;
                            int i21 = size3;
                            ArrayList arrayList5 = arrayList3;
                            p۰۵۶q0.P pA = ((p۰۵۶q0.G) listJ2.get(i20)).a(p۰۳۶k0.c.o0((-z6.b(z5, z5.getLayoutDirection())) - z6.c(z5, z5.getLayoutDirection()), -z6.d(z5), jA));
                            if (pA.f۱۰۰۴۵i == 0 || pA.f۱۰۰۴۴h == 0) {
                                pA = null;
                            }
                            if (pA != null) {
                                arrayList4.add(pA);
                            }
                            i20++;
                            listJ2 = list;
                            size3 = i21;
                            arrayList3 = arrayList5;
                        }
                        ArrayList arrayList6 = arrayList3;
                        boolean z7 = !arrayList4.isEmpty();
                        int i22 = this.f۱۶۲۰j;
                        if (z7) {
                            if (arrayList4.isEmpty()) {
                                obj7 = null;
                            } else {
                                obj7 = arrayList4.get(0);
                                int i23 = ((p۰۵۶q0.P) obj7).f۱۰۰۴۴h;
                                int iR4 = Z1.o.R(arrayList4);
                                if (1 <= iR4) {
                                    int i24 = i23;
                                    int i25 = 1;
                                    while (true) {
                                        Object obj14 = arrayList4.get(i25);
                                        Object obj15 = obj7;
                                        int i26 = ((p۰۵۶q0.P) obj14).f۱۰۰۴۴h;
                                        if (i24 < i26) {
                                            i24 = i26;
                                            obj7 = obj14;
                                        } else {
                                            obj7 = obj15;
                                        }
                                        if (i25 != iR4) {
                                            i25++;
                                        }
                                    }
                                }
                            }
                            p۰۴۵m2.j.c(obj7);
                            int i27 = ((p۰۵۶q0.P) obj7).f۱۰۰۴۴h;
                            if (arrayList4.isEmpty()) {
                                arrayList = arrayList4;
                                obj8 = null;
                            } else {
                                obj8 = arrayList4.get(0);
                                int i28 = ((p۰۵۶q0.P) obj8).f۱۰۰۴۵i;
                                int iR5 = Z1.o.R(arrayList4);
                                if (1 <= iR5) {
                                    int i29 = 1;
                                    Object obj16 = obj8;
                                    int i30 = i28;
                                    while (true) {
                                        Object obj17 = arrayList4.get(i29);
                                        arrayList = arrayList4;
                                        int i31 = ((p۰۵۶q0.P) obj17).f۱۰۰۴۵i;
                                        if (i30 < i31) {
                                            i30 = i31;
                                            obj16 = obj17;
                                        }
                                        if (i29 != iR5) {
                                            i29++;
                                            arrayList4 = arrayList;
                                        } else {
                                            obj8 = obj16;
                                        }
                                    }
                                } else {
                                    arrayList = arrayList4;
                                }
                            }
                            p۰۴۵m2.j.c(obj8);
                            int i32 = ((p۰۵۶q0.P) obj8).f۱۰۰۴۵i;
                            boolean z8 = i22 == 0;
                            N0.k kVar = N0.k.f۴۶۰۷h;
                            if (z8) {
                                if (z5.getLayoutDirection() == kVar) {
                                    iL2 = z5.l(AbstractC۰۱۲۲u1.f۱۷۴۱a);
                                } else {
                                    iL2 = (iH - z5.l(AbstractC۰۱۲۲u1.f۱۷۴۱a)) - i27;
                                }
                            } else if (i22 != 2 && i22 != 3) {
                                iL2 = (iH - i27) / 2;
                            } else if (z5.getLayoutDirection() == kVar) {
                                iL2 = (iH - z5.l(AbstractC۰۱۲۲u1.f۱۷۴۱a)) - i27;
                            } else {
                                iL2 = z5.l(AbstractC۰۱۲۲u1.f۱۷۴۱a);
                            }
                            g3 = new G(iL2, i32);
                        } else {
                            arrayList = arrayList4;
                            g3 = null;
                        }
                        int i33 = i19;
                        List listJ3 = z5.j0(EnumC۰۱۲۵v1.f۱۷۶۳l, new P.a(-2146438447, new X((p۰۴۱l2.e) this.f۱۶۲۵o, 2), true));
                        ArrayList arrayList7 = new ArrayList(listJ3.size());
                        int size4 = listJ3.size();
                        for (int i34 = 0; i34 < size4; i34++) {
                            arrayList7.add(((p۰۵۶q0.G) listJ3.get(i34)).a(jA));
                        }
                        if (arrayList7.isEmpty()) {
                            obj6 = null;
                        } else {
                            obj6 = arrayList7.get(0);
                            int i35 = ((p۰۵۶q0.P) obj6).f۱۰۰۴۵i;
                            int iR6 = Z1.o.R(arrayList7);
                            int i36 = 1;
                            if (1 <= iR6) {
                                while (true) {
                                    Object obj18 = arrayList7.get(i36);
                                    Object obj19 = obj6;
                                    int i37 = ((p۰۵۶q0.P) obj18).f۱۰۰۴۵i;
                                    if (i35 < i37) {
                                        i35 = i37;
                                        obj6 = obj18;
                                    } else {
                                        obj6 = obj19;
                                    }
                                    if (i36 != iR6) {
                                        i36++;
                                    }
                                }
                            }
                        }
                        p۰۵۶q0.P p6 = (p۰۵۶q0.P) obj6;
                        Integer numValueOf2 = p6 != null ? Integer.valueOf(p6.f۱۰۰۴۵i) : null;
                        if (g3 != null) {
                            int i38 = g3.f۹۴۰b;
                            if (numValueOf2 == null || i22 == 3) {
                                iL = z5.l(AbstractC۰۱۲۲u1.f۱۷۴۱a) + i38;
                                iD = z6.d(z5);
                            } else {
                                iL = numValueOf2.intValue() + i38;
                                iD = z5.l(AbstractC۰۱۲۲u1.f۱۷۴۱a);
                            }
                            numValueOf = Integer.valueOf(iD + iL);
                        } else {
                            numValueOf = null;
                        }
                        if (i14 != 0) {
                            iIntValue = i14 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : z6.d(z5));
                        } else {
                            iIntValue = 0;
                        }
                        G g4 = g3;
                        List listJ4 = z5.j0(EnumC۰۱۲۵v1.f۱۷۶۰i, new P.a(-1213360416, new C۰۱۱۱q1((p۰۵۸r.Z) this.f۱۶۲۶p, z5, arrayList2, i7, arrayList7, numValueOf2, (P.a) ((p۰۴۱l2.f) this.f۱۶۲۱k)), true));
                        ArrayList arrayList8 = new ArrayList(listJ4.size());
                        int size5 = listJ4.size();
                        for (int i39 = 0; i39 < size5; i39++) {
                            arrayList8.add(((p۰۵۶q0.G) listJ4.get(i39)).a(jA));
                        }
                        return z5.v0(iH, i9, Z1.x.f۶۸۷۸h, new C۰۱۱۶s1(arrayList8, arrayList2, arrayList6, arrayList7, g4, iH, i33, (p۰۵۸r.Z) this.f۱۶۲۶p, z5, i9, iIntValue, numValueOf2, arrayList, numValueOf));
                    }
                    arrayList3.add(((p۰۵۶q0.G) listJ1.get(i8)).a(p۰۳۶k0.c.o0((-z6.b(z5, z5.getLayoutDirection())) - z6.c(z5, z5.getLayoutDirection()), -z6.d(z5), jA)));
                    i8++;
                    iG = iG;
                }
                break;
            default:
                ((Number) obj2).intValue();
                X.d.a((p۰۴۲m.g0) this.f۱۶۲۲l, (T.q) this.f۱۶۲۳m, (p۰۴۱l2.c) this.f۱۶۲۴n, (T.d) this.f۱۶۲۵o, (p۰۴۱l2.c) this.f۱۶۲۱k, (P.a) ((p۰۴۱l2.g) this.f۱۶۲۶p), (C۰۲۰۷q) obj, C۰۱۸۱d.Z(this.f۱۶۲۰j | 1));
                return Y1.n.f۶۷۷۲a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۱۱q1(p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, p۰۴۱l2.e eVar3, int i3, p۰۵۸r.Z z3, p۰۴۱l2.e eVar4, P.a aVar) {
        super(2);
        this.f۱۶۲۲l = eVar;
        this.f۱۶۲۳m = eVar2;
        this.f۱۶۲۴n = eVar3;
        this.f۱۶۲۰j = i3;
        this.f۱۶۲۶p = z3;
        this.f۱۶۲۵o = eVar4;
        this.f۱۶۲۱k = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۱۱q1(p۰۴۲m.g0 g0Var, T.q qVar, p۰۴۱l2.c cVar, T.d dVar, p۰۴۱l2.c cVar2, P.a aVar, int i3) {
        super(2);
        this.f۱۶۲۲l = g0Var;
        this.f۱۶۲۳m = qVar;
        this.f۱۶۲۴n = cVar;
        this.f۱۶۲۵o = dVar;
        this.f۱۶۲۱k = cVar2;
        this.f۱۶۲۶p = aVar;
        this.f۱۶۲۰j = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۱۱q1(p۰۵۸r.Z z3, p۰۵۶q0.Z z4, ArrayList arrayList, int i3, ArrayList arrayList2, Integer num, P.a aVar) {
        super(2);
        this.f۱۶۲۲l = z3;
        this.f۱۶۲۳m = z4;
        this.f۱۶۲۴n = arrayList;
        this.f۱۶۲۰j = i3;
        this.f۱۶۲۵o = arrayList2;
        this.f۱۶۲۶p = num;
        this.f۱۶۲۱k = aVar;
    }
}
