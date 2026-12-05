package B0;

import android.util.Log;
import io.nekohasekai.libbox.Libbox;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p۰۰۱a0.N;

/* JADX INFO: loaded from: classes.dex */
public final class z extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۵۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z f۵۵۵j = new z(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z f۵۵۶k = new z(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final z f۵۵۷l = new z(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final z f۵۵۸m = new z(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final z f۵۵۹n = new z(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final z f۵۶۰o = new z(1, 5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final z f۵۶۱p = new z(1, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final z f۵۶۲q = new z(1, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final z f۵۶۳r = new z(1, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final z f۵۶۴s = new z(1, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final z f۵۶۵t = new z(1, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final z f۵۶۶u = new z(1, 11);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final z f۵۶۷v = new z(1, 12);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final z f۵۶۸w = new z(1, 13);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final z f۵۶۹x = new z(1, 14);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final z f۵۷۰y = new z(1, 15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final z f۵۷۱z = new z(1, 16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final z f۵۵۱A = new z(1, 17);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final z f۵۵۲B = new z(1, 18);
    public static final z C = new z(1, 19);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final z f۵۵۳D = new z(1, 20);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final z f۵۵۴E = new z(1, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i3, int i4) {
        super(i3);
        this.f۵۷۲i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int i3 = 0;
        List list = null;
        c = null;
        C c3 = null;
        mVar = null;
        N0.m mVar = null;
        n = null;
        N n3 = null;
        oVar = null;
        M0.o oVar = null;
        h = null;
        H h3 = null;
        h = null;
        H h4 = null;
        c۰۰۳۸j = null;
        C۰۰۳۸j r9 = null;
        c۰۰۳۹k = null;
        C۰۰۳۹k r10 = null;
        k = null;
        K k2 = null;
        l = null;
        L l3 = null;
        c = null;
        C c4 = null;
        tVar = null;
        t tVar = null;
        list = null;
        switch (this.f۵۷۲i) {
            case 0:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj2 = list2.get(1);
                p۰۸۷z.s sVar = B.f۳۷۴a;
                Boolean bool = Boolean.FALSE;
                List list3 = (p۰۴۵m2.j.a(obj2, bool) || obj2 == null) ? null : (List) ((p۰۴۱l2.c) sVar.f۱۲۳۰۶j).i(obj2);
                Object obj3 = list2.get(2);
                List list4 = (p۰۴۵m2.j.a(obj3, bool) || obj3 == null) ? null : (List) ((p۰۴۱l2.c) sVar.f۱۲۳۰۶j).i(obj3);
                Object obj4 = list2.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                p۰۴۵m2.j.c(str);
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                Object obj5 = list2.get(3);
                if (!p۰۴۵m2.j.a(obj5, bool) && obj5 != null) {
                    list = (List) ((p۰۴۱l2.c) sVar.f۱۲۳۰۶j).i(obj5);
                }
                return new C۰۰۳۴f(str, list3, list4, list);
            case 1:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(list5.size());
                int size = list5.size();
                while (i3 < size) {
                    Object obj6 = list5.get(i3);
                    C۰۰۳۲d r3 = (p۰۴۵m2.j.a(obj6, Boolean.FALSE) || obj6 == null) ? null : (C۰۰۳۲d) ((p۰۴۱l2.c) B.f۳۷۵b.f۱۲۳۰۶j).i(obj6);
                    p۰۴۵m2.j.c(r3);
                    arrayList.add(r3);
                    i3++;
                }
                return arrayList;
            case 2:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                Object obj7 = list6.get(0);
                EnumC۰۰۳۶h r4 = obj7 != null ? (EnumC۰۰۳۶h) obj7 : null;
                p۰۴۵m2.j.c(r4);
                Object obj8 = list6.get(2);
                Integer num = obj8 != null ? (Integer) obj8 : null;
                p۰۴۵m2.j.c(num);
                int iIntValue = num.intValue();
                Object obj9 = list6.get(3);
                Integer num2 = obj9 != null ? (Integer) obj9 : null;
                p۰۴۵m2.j.c(num2);
                int iIntValue2 = num2.intValue();
                Object obj10 = list6.get(4);
                String str2 = obj10 != null ? (String) obj10 : null;
                p۰۴۵m2.j.c(str2);
                switch (r4.ordinal()) {
                    case 0:
                        Object obj11 = list6.get(1);
                        p۰۸۷z.s sVar2 = B.f۳۸۰g;
                        if (!p۰۴۵m2.j.a(obj11, Boolean.FALSE) && obj11 != null) {
                            tVar = (t) ((p۰۴۱l2.c) sVar2.f۱۲۳۰۶j).i(obj11);
                        }
                        p۰۴۵m2.j.c(tVar);
                        return new C۰۰۳۲d(tVar, iIntValue, iIntValue2, str2);
                    case 1:
                        Object obj12 = list6.get(1);
                        p۰۸۷z.s sVar3 = B.f۳۸۱h;
                        if (!p۰۴۵m2.j.a(obj12, Boolean.FALSE) && obj12 != null) {
                            c4 = (C) ((p۰۴۱l2.c) sVar3.f۱۲۳۰۶j).i(obj12);
                        }
                        p۰۴۵m2.j.c(c4);
                        return new C۰۰۳۲d(c4, iIntValue, iIntValue2, str2);
                    case 2:
                        Object obj13 = list6.get(1);
                        p۰۸۷z.s sVar4 = B.f۳۷۶c;
                        if (!p۰۴۵m2.j.a(obj13, Boolean.FALSE) && obj13 != null) {
                            l3 = (L) ((p۰۴۱l2.c) sVar4.f۱۲۳۰۶j).i(obj13);
                        }
                        p۰۴۵m2.j.c(l3);
                        return new C۰۰۳۲d(l3, iIntValue, iIntValue2, str2);
                    case 3:
                        Object obj14 = list6.get(1);
                        p۰۸۷z.s sVar5 = B.f۳۷۷d;
                        if (!p۰۴۵m2.j.a(obj14, Boolean.FALSE) && obj14 != null) {
                            k2 = (K) ((p۰۴۱l2.c) sVar5.f۱۲۳۰۶j).i(obj14);
                        }
                        p۰۴۵m2.j.c(k2);
                        return new C۰۰۳۲d(k2, iIntValue, iIntValue2, str2);
                    case 4:
                        Object obj15 = list6.get(1);
                        p۰۸۷z.s sVar6 = B.f۳۷۸e;
                        if (!p۰۴۵m2.j.a(obj15, Boolean.FALSE) && obj15 != null) {
                            r10 = (C۰۰۳۹k) ((p۰۴۱l2.c) sVar6.f۱۲۳۰۶j).i(obj15);
                        }
                        p۰۴۵m2.j.c(r10);
                        return new C۰۰۳۲d(r10, iIntValue, iIntValue2, str2);
                    case 5:
                        Object obj16 = list6.get(1);
                        p۰۸۷z.s sVar7 = B.f۳۷۹f;
                        if (!p۰۴۵m2.j.a(obj16, Boolean.FALSE) && obj16 != null) {
                            r9 = (C۰۰۳۸j) ((p۰۴۱l2.c) sVar7.f۱۲۳۰۶j).i(obj16);
                        }
                        p۰۴۵m2.j.c(r9);
                        return new C۰۰۳۲d(r9, iIntValue, iIntValue2, str2);
                    case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                        Object obj17 = list6.get(1);
                        String str3 = obj17 != null ? (String) obj17 : null;
                        p۰۴۵m2.j.c(str3);
                        return new C۰۰۳۲d(str3, iIntValue, iIntValue2, str2);
                    default:
                        throw new B1.c();
                }
            case 3:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Float");
                return new M0.a(((Float) obj).floatValue());
            case 4:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list7 = (List) obj;
                Object obj18 = list7.get(0);
                String str4 = obj18 != null ? (String) obj18 : null;
                p۰۴۵m2.j.c(str4);
                Object obj19 = list7.get(1);
                p۰۸۷z.s sVar8 = B.f۳۸۲i;
                if (!p۰۴۵m2.j.a(obj19, Boolean.FALSE) && obj19 != null) {
                    h4 = (H) ((p۰۴۱l2.c) sVar8.f۱۲۳۰۶j).i(obj19);
                }
                return new C۰۰۳۸j(str4, h4);
            case 5:
                if (p۰۴۵m2.j.a(obj, Boolean.FALSE)) {
                    return new p۰۰۱a0.u(p۰۰۱a0.u.f۶۹۸۲g);
                }
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Int");
                return new p۰۰۱a0.u(p۰۰۱a0.K.c(((Integer) obj).intValue()));
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Int");
                return new G0.z(((Integer) obj).intValue());
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list8 = (List) obj;
                Object obj20 = list8.get(0);
                String str5 = obj20 != null ? (String) obj20 : null;
                p۰۴۵m2.j.c(str5);
                Object obj21 = list8.get(1);
                p۰۸۷z.s sVar9 = B.f۳۸۲i;
                if (!p۰۴۵m2.j.a(obj21, Boolean.FALSE) && obj21 != null) {
                    h3 = (H) ((p۰۴۱l2.c) sVar9.f۱۲۳۰۶j).i(obj21);
                }
                return new C۰۰۳۹k(str5, h3);
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list9 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list9.size());
                int size2 = list9.size();
                while (i3 < size2) {
                    Object obj22 = list9.get(i3);
                    I0.a aVar = (p۰۴۵m2.j.a(obj22, Boolean.FALSE) || obj22 == null) ? null : (I0.a) ((p۰۴۱l2.c) B.f۳۹۳t.f۱۲۳۰۶j).i(obj22);
                    p۰۴۵m2.j.c(aVar);
                    arrayList2.add(aVar);
                    i3++;
                }
                return new I0.b(arrayList2);
            case 9:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) obj;
                I0.c.f۳۴۰۰a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag(str6);
                if (p۰۴۵m2.j.a(localeForLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", "The language tag " + str6 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new I0.a(localeForLanguageTag);
            case 10:
                if (p۰۴۵m2.j.a(obj, Boolean.FALSE)) {
                    return new Z.c(9205357640488583168L);
                }
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list10 = (List) obj;
                Object obj23 = list10.get(0);
                Float f3 = obj23 != null ? (Float) obj23 : null;
                p۰۴۵m2.j.c(f3);
                float fFloatValue = f3.floatValue();
                Object obj24 = list10.get(1);
                Float f4 = obj24 != null ? (Float) obj24 : null;
                p۰۴۵m2.j.c(f4);
                return new Z.c(X.d.g(fFloatValue, f4.floatValue()));
            case 11:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list11 = (List) obj;
                Object obj25 = list11.get(0);
                M0.i iVar = obj25 != null ? (M0.i) obj25 : null;
                p۰۴۵m2.j.c(iVar);
                Object obj26 = list11.get(1);
                M0.k kVar = obj26 != null ? (M0.k) obj26 : null;
                p۰۴۵m2.j.c(kVar);
                Object obj27 = list11.get(2);
                N0.n[] nVarArr = N0.m.f۴۶۱۱b;
                A a3 = B.f۳۹۰q;
                Boolean bool2 = Boolean.FALSE;
                N0.m mVar2 = ((!p۰۴۵m2.j.a(obj27, bool2) || (a3 instanceof A)) && obj27 != null) ? (N0.m) a3.f۳۷۳i.i(obj27) : null;
                p۰۴۵m2.j.c(mVar2);
                Object obj28 = list11.get(3);
                M0.o oVar2 = M0.o.f۴۵۰۲c;
                p۰۸۷z.s sVar10 = B.f۳۸۵l;
                if (!p۰۴۵m2.j.a(obj28, bool2) && obj28 != null) {
                    oVar = (M0.o) ((p۰۴۱l2.c) sVar10.f۱۲۳۰۶j).i(obj28);
                }
                return new t(iVar.f۴۴۹۲a, kVar.f۴۴۹۷a, mVar2.f۴۶۱۳a, oVar, null, null, 0, Integer.MIN_VALUE, null);
            case 12:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list12 = (List) obj;
                Object obj29 = list12.get(0);
                int i4 = p۰۰۱a0.u.f۶۹۸۳h;
                A a4 = B.f۳۸۹p;
                Boolean bool3 = Boolean.FALSE;
                p۰۰۱a0.u uVar = ((!p۰۴۵m2.j.a(obj29, bool3) || (a4 instanceof A)) && obj29 != null) ? (p۰۰۱a0.u) a4.f۳۷۳i.i(obj29) : null;
                p۰۴۵m2.j.c(uVar);
                Object obj30 = list12.get(1);
                A a5 = B.f۳۹۱r;
                Z.c cVar = ((!p۰۴۵m2.j.a(obj30, bool3) || (a5 instanceof A)) && obj30 != null) ? (Z.c) a5.f۳۷۳i.i(obj30) : null;
                p۰۴۵m2.j.c(cVar);
                Object obj31 = list12.get(2);
                Float f5 = obj31 != null ? (Float) obj31 : null;
                p۰۴۵m2.j.c(f5);
                return new N(uVar.f۶۹۸۴a, cVar.f۶۷۹۴a, f5.floatValue());
            case 13:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list13 = (List) obj;
                Object obj32 = list13.get(0);
                int i5 = p۰۰۱a0.u.f۶۹۸۳h;
                A a6 = B.f۳۸۹p;
                Boolean bool4 = Boolean.FALSE;
                p۰۰۱a0.u uVar2 = ((!p۰۴۵m2.j.a(obj32, bool4) || (a6 instanceof A)) && obj32 != null) ? (p۰۰۱a0.u) a6.f۳۷۳i.i(obj32) : null;
                p۰۴۵m2.j.c(uVar2);
                Object obj33 = list13.get(1);
                N0.n[] nVarArr2 = N0.m.f۴۶۱۱b;
                A a7 = B.f۳۹۰q;
                N0.m mVar3 = ((!p۰۴۵m2.j.a(obj33, bool4) || (a7 instanceof A)) && obj33 != null) ? (N0.m) a7.f۳۷۳i.i(obj33) : null;
                p۰۴۵m2.j.c(mVar3);
                Object obj34 = list13.get(2);
                G0.z zVar = G0.z.f۲۴۶۳i;
                G0.z zVar2 = (p۰۴۵m2.j.a(obj34, bool4) || obj34 == null) ? null : (G0.z) ((p۰۴۱l2.c) B.f۳۸۶m.f۱۲۳۰۶j).i(obj34);
                Object obj35 = list13.get(3);
                G0.v vVar = obj35 != null ? (G0.v) obj35 : null;
                Object obj36 = list13.get(4);
                G0.w wVar = obj36 != null ? (G0.w) obj36 : null;
                Object obj37 = list13.get(6);
                String str7 = obj37 != null ? (String) obj37 : null;
                Object obj38 = list13.get(7);
                N0.m mVar4 = ((!p۰۴۵m2.j.a(obj38, bool4) || (a7 instanceof A)) && obj38 != null) ? (N0.m) a7.f۳۷۳i.i(obj38) : null;
                p۰۴۵m2.j.c(mVar4);
                Object obj39 = list13.get(8);
                M0.a aVar2 = (p۰۴۵m2.j.a(obj39, bool4) || obj39 == null) ? null : (M0.a) ((p۰۴۱l2.c) B.f۳۸۷n.f۱۲۳۰۶j).i(obj39);
                Object obj40 = list13.get(9);
                M0.n nVar = (p۰۴۵m2.j.a(obj40, bool4) || obj40 == null) ? null : (M0.n) ((p۰۴۱l2.c) B.f۳۸۴k.f۱۲۳۰۶j).i(obj40);
                Object obj41 = list13.get(10);
                I0.b bVar = I0.b.f۳۳۹۷j;
                I0.b bVar2 = (p۰۴۵m2.j.a(obj41, bool4) || obj41 == null) ? null : (I0.b) ((p۰۴۱l2.c) B.f۳۹۲s.f۱۲۳۰۶j).i(obj41);
                Object obj42 = list13.get(11);
                p۰۰۱a0.u uVar3 = ((!p۰۴۵m2.j.a(obj42, bool4) || (a6 instanceof A)) && obj42 != null) ? (p۰۰۱a0.u) a6.f۳۷۳i.i(obj42) : null;
                p۰۴۵m2.j.c(uVar3);
                Object obj43 = list13.get(12);
                M0.j jVar = (p۰۴۵m2.j.a(obj43, bool4) || obj43 == null) ? null : (M0.j) ((p۰۴۱l2.c) B.f۳۸۳j.f۱۲۳۰۶j).i(obj43);
                Object obj44 = list13.get(13);
                N n4 = N.f۶۹۲۲d;
                p۰۸۷z.s sVar11 = B.f۳۸۸o;
                if (!p۰۴۵m2.j.a(obj44, bool4) && obj44 != null) {
                    n3 = (N) ((p۰۴۱l2.c) sVar11.f۱۲۳۰۶j).i(obj44);
                }
                return new C(uVar2.f۶۹۸۴a, mVar3.f۴۶۱۳a, zVar2, vVar, wVar, null, str7, mVar4.f۴۶۱۳a, aVar2, nVar, bVar2, uVar3.f۶۹۸۴a, jVar, n3, 49184);
            case 14:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.Int");
                return new M0.j(((Integer) obj).intValue());
            case 15:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list14 = (List) obj;
                return new M0.n(((Number) list14.get(0)).floatValue(), ((Number) list14.get(1)).floatValue());
            case 16:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list15 = (List) obj;
                Object obj45 = list15.get(0);
                N0.n[] nVarArr3 = N0.m.f۴۶۱۱b;
                A a8 = B.f۳۹۰q;
                Boolean bool5 = Boolean.FALSE;
                N0.m mVar5 = ((!p۰۴۵m2.j.a(obj45, bool5) || (a8 instanceof A)) && obj45 != null) ? (N0.m) a8.f۳۷۳i.i(obj45) : null;
                p۰۴۵m2.j.c(mVar5);
                Object obj46 = list15.get(1);
                if ((!p۰۴۵m2.j.a(obj46, bool5) || (a8 instanceof A)) && obj46 != null) {
                    mVar = (N0.m) a8.f۳۷۳i.i(obj46);
                }
                p۰۴۵m2.j.c(mVar);
                return new M0.o(mVar5.f۴۶۱۳a, mVar.f۴۶۱۳a);
            case 17:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list16 = (List) obj;
                Object obj47 = list16.get(0);
                p۰۸۷z.s sVar12 = B.f۳۸۱h;
                Boolean bool6 = Boolean.FALSE;
                C c5 = (p۰۴۵m2.j.a(obj47, bool6) || obj47 == null) ? null : (C) ((p۰۴۱l2.c) sVar12.f۱۲۳۰۶j).i(obj47);
                Object obj48 = list16.get(1);
                C c6 = (p۰۴۵m2.j.a(obj48, bool6) || obj48 == null) ? null : (C) ((p۰۴۱l2.c) sVar12.f۱۲۳۰۶j).i(obj48);
                Object obj49 = list16.get(2);
                C c7 = (p۰۴۵m2.j.a(obj49, bool6) || obj49 == null) ? null : (C) ((p۰۴۱l2.c) sVar12.f۱۲۳۰۶j).i(obj49);
                Object obj50 = list16.get(3);
                if (!p۰۴۵m2.j.a(obj50, bool6) && obj50 != null) {
                    c3 = (C) ((p۰۴۱l2.c) sVar12.f۱۲۳۰۶j).i(obj50);
                }
                return new H(c5, c6, c7, c3);
            case 18:
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list17 = (List) obj;
                Object obj51 = list17.get(0);
                Integer num3 = obj51 != null ? (Integer) obj51 : null;
                p۰۴۵m2.j.c(num3);
                int iIntValue3 = num3.intValue();
                Object obj52 = list17.get(1);
                Integer num4 = obj52 != null ? (Integer) obj52 : null;
                p۰۴۵m2.j.c(num4);
                return new I(p۰۳۶k0.c.u(iIntValue3, num4.intValue()));
            case 19:
                if (p۰۴۵m2.j.a(obj, Boolean.FALSE)) {
                    return new N0.m(N0.m.f۴۶۱۲c);
                }
                p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list18 = (List) obj;
                Object obj53 = list18.get(0);
                Float f6 = obj53 != null ? (Float) obj53 : null;
                p۰۴۵m2.j.c(f6);
                float fFloatValue2 = f6.floatValue();
                Object obj54 = list18.get(1);
                N0.n nVar2 = obj54 != null ? (N0.n) obj54 : null;
                p۰۴۵m2.j.c(nVar2);
                return new N0.m(p۰۳۶k0.c.q0(fFloatValue2, nVar2.f۴۶۱۴a));
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                String str8 = obj != null ? (String) obj : null;
                p۰۴۵m2.j.c(str8);
                return new K(str8);
            default:
                String str9 = obj != null ? (String) obj : null;
                p۰۴۵m2.j.c(str9);
                return new L(str9);
        }
    }
}
