package B0;

import io.nekohasekai.libbox.Libbox;
import java.util.ArrayList;
import java.util.List;
import p۰۰۱a0.N;

/* JADX INFO: loaded from: classes.dex */
public final class y extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۵۵۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y f۵۳۳j = new y(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final y f۵۳۴k = new y(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final y f۵۳۵l = new y(2, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final y f۵۳۶m = new y(2, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final y f۵۳۷n = new y(2, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final y f۵۳۸o = new y(2, 5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final y f۵۳۹p = new y(2, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final y f۵۴۰q = new y(2, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final y f۵۴۱r = new y(2, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final y f۵۴۲s = new y(2, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final y f۵۴۳t = new y(2, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final y f۵۴۴u = new y(2, 11);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final y f۵۴۵v = new y(2, 12);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final y f۵۴۶w = new y(2, 13);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final y f۵۴۷x = new y(2, 14);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final y f۵۴۸y = new y(2, 15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final y f۵۴۹z = new y(2, 16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final y f۵۲۹A = new y(2, 17);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final y f۵۳۰B = new y(2, 18);
    public static final y C = new y(2, 19);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final y f۵۳۱D = new y(2, 20);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final y f۵۳۲E = new y(2, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(int i3, int i4) {
        super(i3);
        this.f۵۵۰i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        EnumC۰۰۳۶h r3;
        Object obj3;
        p۰۸۷z.s sVar;
        int i3 = 0;
        switch (this.f۵۵۰i) {
            case 0:
                Q.b bVar = (Q.b) obj;
                C۰۰۳۴f r4 = (C۰۰۳۴f) obj2;
                String str = r4.f۴۶۳a;
                p۰۸۷z.s sVar2 = B.f۳۷۴a;
                List listA = r4.a();
                p۰۸۷z.s sVar3 = B.f۳۷۴a;
                Object objA = B.a(listA, sVar3, bVar);
                Object obj4 = r4.f۴۶۵c;
                if (obj4 == null) {
                    obj4 = Z1.w.f۶۸۷۷h;
                }
                return Z1.o.Q(str, objA, B.a(obj4, sVar3, bVar), B.a(r4.f۴۶۶d, sVar3, bVar));
            case 1:
                Q.b bVar2 = (Q.b) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                while (i3 < size) {
                    arrayList.add(B.a((C۰۰۳۲d) list.get(i3), B.f۳۷۵b, bVar2));
                    i3++;
                }
                return arrayList;
            case 2:
                Q.b bVar3 = (Q.b) obj;
                C۰۰۳۲d r5 = (C۰۰۳۲d) obj2;
                Object obj5 = r5.f۴۵۹a;
                if (obj5 instanceof t) {
                    r3 = EnumC۰۰۳۶h.f۴۶۸h;
                } else if (obj5 instanceof C) {
                    r3 = EnumC۰۰۳۶h.f۴۶۹i;
                } else if (obj5 instanceof L) {
                    r3 = EnumC۰۰۳۶h.f۴۷۰j;
                } else if (obj5 instanceof K) {
                    r3 = EnumC۰۰۳۶h.f۴۷۱k;
                } else if (obj5 instanceof C۰۰۳۹k) {
                    r3 = EnumC۰۰۳۶h.f۴۷۲l;
                } else {
                    r3 = obj5 instanceof C۰۰۳۸j ? EnumC۰۰۳۶h.f۴۷۳m : EnumC۰۰۳۶h.f۴۷۴n;
                }
                int iOrdinal = r3.ordinal();
                Object objA2 = r5.f۴۵۹a;
                switch (iOrdinal) {
                    case 0:
                        p۰۴۵m2.j.d(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        obj3 = (t) objA2;
                        sVar = B.f۳۸۰g;
                        objA2 = B.a(obj3, sVar, bVar3);
                        return Z1.o.Q(r3, objA2, Integer.valueOf(r5.f۴۶۰b), Integer.valueOf(r5.f۴۶۱c), r5.f۴۶۲d);
                    case 1:
                        p۰۴۵m2.j.d(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        obj3 = (C) objA2;
                        sVar = B.f۳۸۱h;
                        objA2 = B.a(obj3, sVar, bVar3);
                        return Z1.o.Q(r3, objA2, Integer.valueOf(r5.f۴۶۰b), Integer.valueOf(r5.f۴۶۱c), r5.f۴۶۲d);
                    case 2:
                        p۰۴۵m2.j.d(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        obj3 = (L) objA2;
                        sVar = B.f۳۷۶c;
                        objA2 = B.a(obj3, sVar, bVar3);
                        return Z1.o.Q(r3, objA2, Integer.valueOf(r5.f۴۶۰b), Integer.valueOf(r5.f۴۶۱c), r5.f۴۶۲d);
                    case 3:
                        p۰۴۵m2.j.d(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        obj3 = (K) objA2;
                        sVar = B.f۳۷۷d;
                        objA2 = B.a(obj3, sVar, bVar3);
                        return Z1.o.Q(r3, objA2, Integer.valueOf(r5.f۴۶۰b), Integer.valueOf(r5.f۴۶۱c), r5.f۴۶۲d);
                    case 4:
                        p۰۴۵m2.j.d(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        obj3 = (C۰۰۳۹k) objA2;
                        sVar = B.f۳۷۸e;
                        objA2 = B.a(obj3, sVar, bVar3);
                        return Z1.o.Q(r3, objA2, Integer.valueOf(r5.f۴۶۰b), Integer.valueOf(r5.f۴۶۱c), r5.f۴۶۲d);
                    case 5:
                        p۰۴۵m2.j.d(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        obj3 = (C۰۰۳۸j) objA2;
                        sVar = B.f۳۷۹f;
                        objA2 = B.a(obj3, sVar, bVar3);
                        return Z1.o.Q(r3, objA2, Integer.valueOf(r5.f۴۶۰b), Integer.valueOf(r5.f۴۶۱c), r5.f۴۶۲d);
                    case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                        p۰۸۷z.s sVar4 = B.f۳۷۴a;
                        return Z1.o.Q(r3, objA2, Integer.valueOf(r5.f۴۶۰b), Integer.valueOf(r5.f۴۶۱c), r5.f۴۶۲d);
                    default:
                        throw new B1.c();
                }
            case 3:
                return Float.valueOf(((M0.a) obj2).f۴۴۷۶a);
            case 4:
                C۰۰۳۸j r6 = (C۰۰۳۸j) obj2;
                return Z1.o.Q(r6.f۴۷۷a, B.a(r6.f۴۷۸b, B.f۳۸۲i, (Q.b) obj));
            case 5:
                long j3 = ((p۰۰۱a0.u) obj2).f۶۹۸۴a;
                return j3 == 16 ? Boolean.FALSE : Integer.valueOf(p۰۰۱a0.K.C(j3));
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                return Integer.valueOf(((G0.z) obj2).f۲۴۷۰h);
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                C۰۰۳۹k r7 = (C۰۰۳۹k) obj2;
                return Z1.o.Q(r7.f۴۷۹a, B.a(r7.f۴۸۰b, B.f۳۸۲i, (Q.b) obj));
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                Q.b bVar4 = (Q.b) obj;
                List list2 = ((I0.b) obj2).f۳۳۹۸h;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                while (i3 < size2) {
                    arrayList2.add(B.a((I0.a) list2.get(i3), B.f۳۹۳t, bVar4));
                    i3++;
                }
                return arrayList2;
            case 9:
                return ((I0.a) obj2).f۳۳۹۶a.toLanguageTag();
            case 10:
                long j4 = ((Z.c) obj2).f۶۷۹۴a;
                if (Z.c.b(j4, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(Z.c.d(j4));
                p۰۸۷z.s sVar5 = B.f۳۷۴a;
                return Z1.o.Q(fValueOf, Float.valueOf(Z.c.e(j4)));
            case 11:
                Q.b bVar5 = (Q.b) obj;
                t tVar = (t) obj2;
                M0.i iVar = new M0.i(tVar.f۵۱۲a);
                p۰۸۷z.s sVar6 = B.f۳۷۴a;
                M0.k kVar = new M0.k(tVar.f۵۱۳b);
                Object objA3 = B.a(new N0.m(tVar.f۵۱۴c), B.f۳۹۰q, bVar5);
                M0.o oVar = M0.o.f۴۵۰۲c;
                return Z1.o.Q(iVar, kVar, objA3, B.a(tVar.f۵۱۵d, B.f۳۸۵l, bVar5));
            case 12:
                Q.b bVar6 = (Q.b) obj;
                N n3 = (N) obj2;
                return Z1.o.Q(B.a(new p۰۰۱a0.u(n3.f۶۹۲۳a), B.f۳۸۹p, bVar6), B.a(new Z.c(n3.f۶۹۲۴b), B.f۳۹۱r, bVar6), Float.valueOf(n3.f۶۹۲۵c));
            case 13:
                Q.b bVar7 = (Q.b) obj;
                C c3 = (C) obj2;
                p۰۰۱a0.u uVar = new p۰۰۱a0.u(c3.f۳۹۴a.b());
                A a3 = B.f۳۸۹p;
                Object objA4 = B.a(uVar, a3, bVar7);
                N0.m mVar = new N0.m(c3.f۳۹۵b);
                A a4 = B.f۳۹۰q;
                Object objA5 = B.a(mVar, a4, bVar7);
                G0.z zVar = G0.z.f۲۴۶۳i;
                Object objA6 = B.a(c3.f۳۹۶c, B.f۳۸۶m, bVar7);
                Object objA7 = B.a(new N0.m(c3.f۴۰۱h), a4, bVar7);
                Object objA8 = B.a(c3.f۴۰۲i, B.f۳۸۷n, bVar7);
                Object objA9 = B.a(c3.f۴۰۳j, B.f۳۸۴k, bVar7);
                I0.b bVar8 = I0.b.f۳۳۹۷j;
                Object objA10 = B.a(c3.f۴۰۴k, B.f۳۹۲s, bVar7);
                Object objA11 = B.a(new p۰۰۱a0.u(c3.f۴۰۵l), a3, bVar7);
                Object objA12 = B.a(c3.f۴۰۶m, B.f۳۸۳j, bVar7);
                N n4 = N.f۶۹۲۲d;
                return Z1.o.Q(objA4, objA5, objA6, c3.f۳۹۷d, c3.f۳۹۸e, -1, c3.f۴۰۰g, objA7, objA8, objA9, objA10, objA11, objA12, B.a(c3.f۴۰۷n, B.f۳۸۸o, bVar7));
            case 14:
                return Integer.valueOf(((M0.j) obj2).f۴۴۹۶a);
            case 15:
                M0.n nVar = (M0.n) obj2;
                return Z1.o.Q(Float.valueOf(nVar.f۴۵۰۰a), Float.valueOf(nVar.f۴۵۰۱b));
            case 16:
                Q.b bVar9 = (Q.b) obj;
                M0.o oVar2 = (M0.o) obj2;
                N0.m mVar2 = new N0.m(oVar2.f۴۵۰۳a);
                A a5 = B.f۳۹۰q;
                return Z1.o.Q(B.a(mVar2, a5, bVar9), B.a(new N0.m(oVar2.f۴۵۰۴b), a5, bVar9));
            case 17:
                Q.b bVar10 = (Q.b) obj;
                H h3 = (H) obj2;
                C c4 = h3.f۴۳۲a;
                p۰۸۷z.s sVar7 = B.f۳۸۱h;
                return Z1.o.Q(B.a(c4, sVar7, bVar10), B.a(h3.f۴۳۳b, sVar7, bVar10), B.a(h3.f۴۳۴c, sVar7, bVar10), B.a(h3.f۴۳۵d, sVar7, bVar10));
            case 18:
                long j5 = ((I) obj2).f۴۳۸a;
                int i4 = I.f۴۳۷c;
                Integer numValueOf = Integer.valueOf((int) (j5 >> 32));
                p۰۸۷z.s sVar8 = B.f۳۷۴a;
                return Z1.o.Q(numValueOf, Integer.valueOf((int) (j5 & 4294967295L)));
            case 19:
                long j6 = ((N0.m) obj2).f۴۶۱۳a;
                if (N0.m.a(j6, N0.m.f۴۶۱۲c)) {
                    return Boolean.FALSE;
                }
                Float fValueOf2 = Float.valueOf(N0.m.c(j6));
                p۰۸۷z.s sVar9 = B.f۳۷۴a;
                return Z1.o.Q(fValueOf2, new N0.n(N0.m.b(j6)));
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                String str2 = ((K) obj2).f۴۴۳a;
                p۰۸۷z.s sVar10 = B.f۳۷۴a;
                return str2;
            default:
                String str3 = ((L) obj2).f۴۴۴a;
                p۰۸۷z.s sVar11 = B.f۳۷۴a;
                return str3;
        }
    }
}
