package T2;

import H.X0;
import M2.j;
import Y2.h;
import Y2.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p۰۳۳j1.i;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۵۰۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f۶۵۰۲b;

    public /* synthetic */ b(f fVar, int i3) {
        this.f۶۵۰۱a = i3;
        this.f۶۵۰۲b = fVar;
    }

    @Override // T2.g
    public final M2.e a() {
        L2.a aVar;
        b bVar;
        L2.a aVar2;
        L2.a aVar3;
        int i3 = 4;
        int i4 = 8;
        int i5 = 7;
        int i6 = 17;
        int i7 = 3;
        int i8 = 13;
        int i9 = 1;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        boolean z7 = true;
        boolean z8 = true;
        boolean z9 = true;
        boolean z10 = true;
        boolean z11 = true;
        boolean z12 = true;
        f fVar = this.f۶۵۰۲b;
        switch (this.f۶۵۰۱a) {
            case 0:
                fVar.f۶۵۱۶d.c(((X2.c) fVar.f۶۵۱۳a).j().f۶۷۸۶a);
                return new b(fVar, z3 ? 1 : 0).a();
            case 1:
                boolean zC = ((X2.c) fVar.f۶۵۱۳a).c(22);
                X2.b bVar2 = fVar.f۶۵۱۳a;
                if (zC) {
                    fVar.f۶۵۱۷e = new b(fVar, z4 ? 1 : 0);
                    return f.b(fVar, (Y2.e) ((X2.c) bVar2).j());
                }
                boolean zC2 = ((X2.c) bVar2).c(15);
                X0 x3 = fVar.f۶۵۱۵c;
                if (zC2) {
                    k kVarJ = ((X2.c) bVar2).j();
                    if (((X2.c) bVar2).c(15, 20, 3)) {
                        fVar.f۶۵۱۷e = new b(fVar, 2);
                        return f.a(fVar, kVarJ.f۶۷۸۷b);
                    }
                    x3.c(new b(fVar, 2));
                    return fVar.e(true, true);
                }
                boolean zC3 = ((X2.c) bVar2).c(3);
                X0 x4 = fVar.f۶۵۱۶d;
                X2.c cVar = (X2.c) bVar2;
                if (zC3) {
                    k kVarJ2 = cVar.j();
                    M2.g gVar = new M2.g(kVarJ2.f۶۷۸۶a, kVarJ2.f۶۷۸۷b, 0);
                    fVar.f۶۵۱۷e = (g) x3.b();
                    x4.b();
                    return gVar;
                }
                k kVarL = cVar.l();
                throw new J2.b("while parsing a block mapping", (L2.a) x4.b(), "expected <block end>, but found '" + A.k.w(kVarL.a()) + "'", kVarL.f۶۷۸۶a, null);
            case 2:
                boolean zC4 = ((X2.c) fVar.f۶۵۱۳a).c(20);
                X0 x5 = fVar.f۶۵۱۵c;
                X2.b bVar3 = fVar.f۶۵۱۳a;
                if (!zC4) {
                    if (((X2.c) bVar3).c(16)) {
                        bVar = new b(fVar, z6 ? 1 : 0);
                        x5.c(bVar);
                        return fVar.e(true, true);
                    }
                    fVar.f۶۵۱۷e = new b(fVar, z5 ? 1 : 0);
                    aVar = ((X2.c) bVar3).l().f۶۷۸۶a;
                    return f.a(fVar, aVar);
                }
                k kVarJ3 = ((X2.c) bVar3).j();
                if (((X2.c) bVar3).c(22)) {
                    c cVar2 = new c(fVar);
                    fVar.f۶۵۱۷e = cVar2;
                    return cVar2.a();
                }
                if (((X2.c) bVar3).c(15, 20, 3)) {
                    fVar.f۶۵۱۷e = new b(fVar, z7 ? 1 : 0);
                    aVar = kVarJ3.f۶۷۸۷b;
                    return f.a(fVar, aVar);
                }
                bVar = new b(fVar, z8 ? 1 : 0);
                x5.c(bVar);
                return fVar.e(true, true);
            case 3:
                HashMap map = f.f۶۵۱۲g;
                return fVar.e(true, false);
            case 4:
                boolean zC5 = ((X2.c) fVar.f۶۵۱۳a).c(22);
                X2.b bVar4 = fVar.f۶۵۱۳a;
                if (zC5) {
                    fVar.f۶۵۱۷e = new b(fVar, i3);
                    return f.b(fVar, (Y2.e) ((X2.c) bVar4).j());
                }
                if (((X2.c) bVar4).c(4)) {
                    return new d(fVar, (Y2.d) ((X2.c) bVar4).j(), 0).a();
                }
                boolean zC6 = ((X2.c) bVar4).c(3);
                X0 x6 = fVar.f۶۵۱۶d;
                X2.c cVar3 = (X2.c) bVar4;
                if (zC6) {
                    k kVarJ4 = cVar3.j();
                    M2.g gVar2 = new M2.g(kVarJ4.f۶۷۸۶a, kVarJ4.f۶۷۸۷b, 1);
                    fVar.f۶۵۱۷e = (g) fVar.f۶۵۱۵c.b();
                    x6.b();
                    return gVar2;
                }
                k kVarL2 = cVar3.l();
                throw new J2.b("while parsing a block collection", (L2.a) x6.b(), "expected <block end>, but found '" + A.k.w(kVarL2.a()) + "'", kVarL2.f۶۷۸۶a, null);
            case 5:
                fVar.f۶۵۱۶d.c(((X2.c) fVar.f۶۵۱۳a).j().f۶۷۸۶a);
                return new b(fVar, i3).a();
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean zC7 = ((X2.c) fVar.f۶۵۱۳a).c(22);
                X2.b bVar5 = fVar.f۶۵۱۳a;
                if (zC7) {
                    fVar.f۶۵۱۷e = new b(fVar, 6);
                    return f.b(fVar, (Y2.e) ((X2.c) bVar5).j());
                }
                if (!((X2.c) bVar5).c(7, 9, 8, 17)) {
                    HashMap map2 = f.f۶۵۱۲g;
                    return fVar.e(true, false);
                }
                j jVarA = f.a(fVar, ((X2.c) bVar5).l().f۶۷۸۶a);
                fVar.f۶۵۱۷e = (g) fVar.f۶۵۱۵c.b();
                return jVarA;
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                L2.a aVar4 = ((X2.c) fVar.f۶۵۱۳a).l().f۶۷۸۶a;
                X2.b bVar6 = fVar.f۶۵۱۳a;
                M2.d dVar = new M2.d(aVar4, ((X2.c) bVar6).c(8) ? ((X2.c) bVar6).j().f۶۷۸۷b : aVar4, 0);
                fVar.f۶۵۱۷e = new b(fVar, i4);
                return dVar;
            case i.BYTES_FIELD_NUMBER /* 8 */:
                break;
            case 9:
                M2.c cVarB = f.b(fVar, (Y2.e) ((X2.c) fVar.f۶۵۱۳a).j());
                if (!((X2.c) fVar.f۶۵۱۳a).c(22)) {
                    fVar.f۶۵۱۷e = (g) fVar.f۶۵۱۵c.b();
                }
                return cVarB;
            case 10:
                fVar.f۶۵۱۷e = new e(fVar, false, 0 == true ? 1 : 0);
                return f.a(fVar, ((X2.c) fVar.f۶۵۱۳a).l().f۶۷۸۶a);
            case 11:
                fVar.f۶۵۱۶d.c(((X2.c) fVar.f۶۵۱۳a).j().f۶۷۸۶a);
                return new e(fVar, z9 ? 1 : 0, 0).a();
            case 12:
                boolean zC8 = ((X2.c) fVar.f۶۵۱۳a).c(20);
                X2.b bVar7 = fVar.f۶۵۱۳a;
                if (zC8) {
                    k kVarJ5 = ((X2.c) bVar7).j();
                    if (!((X2.c) bVar7).c(10, 11)) {
                        fVar.f۶۵۱۵c.c(new e(fVar, false, 0 == true ? 1 : 0));
                        return fVar.e(false, false);
                    }
                    fVar.f۶۵۱۷e = new e(fVar, false, 0 == true ? 1 : 0);
                    aVar2 = kVarJ5.f۶۷۸۷b;
                } else {
                    fVar.f۶۵۱۷e = new e(fVar, false, 0 == true ? 1 : 0);
                    aVar2 = ((X2.c) bVar7).l().f۶۷۸۶a;
                }
                return f.a(fVar, aVar2);
            case 13:
                fVar.f۶۵۱۷e = new e(fVar, false, z10 ? 1 : 0);
                k kVarL3 = ((X2.c) fVar.f۶۵۱۳a).l();
                return new M2.g(kVarL3.f۶۷۸۶a, kVarL3.f۶۷۸۷b, 0);
            case 14:
                k kVarJ6 = ((X2.c) fVar.f۶۵۱۳a).j();
                if (((X2.c) fVar.f۶۵۱۳a).c(20, 10, 13)) {
                    fVar.f۶۵۱۷e = new b(fVar, 15);
                    return f.a(fVar, kVarJ6.f۶۷۸۷b);
                }
                fVar.f۶۵۱۵c.c(new b(fVar, 15));
                return fVar.e(false, false);
            case 15:
                boolean zC9 = ((X2.c) fVar.f۶۵۱۳a).c(20);
                X2.b bVar8 = fVar.f۶۵۱۳a;
                if (zC9) {
                    k kVarJ7 = ((X2.c) bVar8).j();
                    if (!((X2.c) bVar8).c(10, 13)) {
                        fVar.f۶۵۱۵c.c(new b(fVar, i8));
                        return fVar.e(false, false);
                    }
                    fVar.f۶۵۱۷e = new b(fVar, i8);
                    aVar3 = kVarJ7.f۶۷۸۷b;
                } else {
                    fVar.f۶۵۱۷e = new b(fVar, i8);
                    aVar3 = ((X2.c) bVar8).l().f۶۷۸۶a;
                }
                return f.a(fVar, aVar3);
            case 16:
                fVar.f۶۵۱۶d.c(((X2.c) fVar.f۶۵۱۳a).j().f۶۷۸۶a);
                return new e(fVar, z12 ? 1 : 0, z11 ? 1 : 0).a();
            case 17:
                boolean zC10 = ((X2.c) fVar.f۶۵۱۳a).c(22);
                X2.b bVar9 = fVar.f۶۵۱۳a;
                if (zC10) {
                    fVar.f۶۵۱۷e = new b(fVar, i6);
                    return f.b(fVar, (Y2.e) ((X2.c) bVar9).j());
                }
                if (((X2.c) bVar9).c(7, 9, 17)) {
                    return new b(fVar, i4).a();
                }
                L2.a aVar5 = ((X2.c) bVar9).l().f۶۷۸۶a;
                M2.d dVar2 = new M2.d(aVar5, aVar5, 1);
                fVar.f۶۵۱۵c.c(new b(fVar, i5));
                fVar.f۶۵۱۷e = new b(fVar, i7);
                return dVar2;
            case 18:
                boolean zC11 = ((X2.c) fVar.f۶۵۱۳a).c(22);
                X2.b bVar10 = fVar.f۶۵۱۳a;
                if (zC11) {
                    fVar.f۶۵۱۷e = new b(fVar, 18);
                    return f.b(fVar, (Y2.e) ((X2.c) bVar10).j());
                }
                X2.c cVar4 = (X2.c) bVar10;
                X2.c cVar5 = (X2.c) bVar10;
                if (cVar4.c(4)) {
                    return new d(fVar, (Y2.d) cVar5.j(), i9).a();
                }
                k kVarL4 = cVar5.l();
                M2.g gVar3 = new M2.g(kVarL4.f۶۷۸۶a, kVarL4.f۶۷۸۷b, 1);
                fVar.f۶۵۱۷e = (g) fVar.f۶۵۱۵c.b();
                return gVar3;
            default:
                Y2.i iVar = (Y2.i) ((X2.c) fVar.f۶۵۱۳a).j();
                M2.d dVar3 = new M2.d(iVar.f۶۷۸۶a, iVar.f۶۷۸۷b, 3);
                fVar.f۶۵۱۷e = new b(fVar, i6);
                return dVar3;
        }
        while (true) {
            boolean zC12 = ((X2.c) fVar.f۶۵۱۳a).c(8);
            X2.b bVar11 = fVar.f۶۵۱۳a;
            if (!zC12) {
                boolean zC13 = ((X2.c) bVar11).c(17);
                X0 x7 = fVar.f۶۵۱۵c;
                Object obj = null;
                if (!zC13) {
                    X2.c cVar6 = (X2.c) bVar11;
                    cVar6.f۶۶۹۲a.f۶۵۴۶h = 0;
                    L2.a aVar6 = cVar6.l().f۶۷۸۶a;
                    HashMap map3 = new HashMap((Map) fVar.f۶۵۱۸f.f۱۲۳۰۶j);
                    HashMap map4 = f.f۶۵۱۲g;
                    Iterator it = map4.keySet().iterator();
                    while (it.hasNext()) {
                        map3.remove((String) it.next());
                    }
                    fVar.f۶۵۱۸f = new s(obj, i8, map3);
                    while (true) {
                        X2.c cVar7 = (X2.c) bVar11;
                        if (cVar7.c(i5)) {
                            Y2.f fVar2 = (Y2.f) cVar7.j();
                            boolean zEquals = fVar2.f۶۷۸۰c.equals("YAML");
                            List list = fVar2.f۶۷۸۱d;
                            L2.a aVar7 = fVar2.f۶۷۸۶a;
                            if (zEquals) {
                                if (((H2.c) fVar.f۶۵۱۸f.f۱۲۳۰۵i) != null) {
                                    throw new J2.b(null, null, "found duplicate YAML directive", aVar7, null);
                                }
                                if (((Integer) list.get(0)).intValue() != 1) {
                                    throw new J2.b(null, null, "found incompatible YAML document (version 1.* is required)", aVar7, null);
                                }
                                fVar.f۶۵۱۸f = ((Integer) list.get(1)).intValue() == 0 ? new s(H2.c.V1_0, i8, map3) : new s(H2.c.V1_1, i8, map3);
                            } else if (fVar2.f۶۷۸۰c.equals("TAG")) {
                                String str = (String) list.get(0);
                                String str2 = (String) list.get(1);
                                if (map3.containsKey(str)) {
                                    throw new J2.b(null, null, "duplicate tag handle " + str, aVar7, null);
                                }
                                map3.put(str, str2);
                            } else {
                                continue;
                            }
                            i5 = 7;
                        } else {
                            new HashMap();
                            if (!map3.isEmpty()) {
                                new HashMap(map3);
                            }
                            for (String str3 : map4.keySet()) {
                                if (!map3.containsKey(str3)) {
                                    map3.put(str3, map4.get(str3));
                                }
                            }
                            Object obj2 = fVar.f۶۵۱۸f.f۱۲۳۰۵i;
                            while (((X2.c) bVar11).c(22)) {
                                ((X2.c) bVar11).j();
                            }
                            if (!((X2.c) bVar11).c(17)) {
                                if (((X2.c) bVar11).c(9)) {
                                    M2.d dVar4 = new M2.d(aVar6, ((X2.c) bVar11).j().f۶۷۸۷b, 1);
                                    x7.c(new b(fVar, 7));
                                    fVar.f۶۵۱۷e = new b(fVar, 6);
                                    return dVar4;
                                }
                                throw new J2.b(null, null, "expected '<document start>', but found '" + A.k.w(((X2.c) bVar11).l().a()) + "'", ((X2.c) bVar11).l().f۶۷۸۶a, null);
                            }
                        }
                    }
                }
                h hVar = (h) ((X2.c) bVar11).j();
                M2.d dVar5 = new M2.d(hVar.f۶۷۸۶a, hVar.f۶۷۸۷b, 2);
                if (!x7.f۲۷۲۸h.isEmpty()) {
                    throw new L2.b("Unexpected end of stream. States left: " + x7);
                }
                X0 x8 = fVar.f۶۵۱۶d;
                if (x8.f۲۷۲۸h.isEmpty()) {
                    fVar.f۶۵۱۷e = null;
                    return dVar5;
                }
                throw new L2.b("Unexpected end of stream. Marks left: " + x8);
            }
            ((X2.c) bVar11).j();
        }
    }
}
