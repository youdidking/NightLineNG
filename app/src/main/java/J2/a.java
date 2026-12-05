package J2;

import A.k;
import B.X;
import F2.n;
import G0.C۰۱۷۲l;
import M2.j;
import S2.c;
import S2.d;
import S2.e;
import S2.g;
import S2.h;
import S2.i;
import T2.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T2.a f۴۲۴۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W2.a f۴۲۴۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f۴۲۴۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f۴۲۴۹d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X f۴۲۵۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۱۷۲l f۴۲۵۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۱۷۲l f۴۲۵۳h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۴۲۵۵j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۴۲۵۰e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۴۲۵۴i = 0;

    public a(f fVar, W2.a aVar, X x3) {
        if (aVar == null) {
            throw new NullPointerException("Resolver must be provided");
        }
        if (x3 == null) {
            throw new NullPointerException("LoaderOptions must be provided");
        }
        this.f۴۲۴۶a = fVar;
        this.f۴۲۴۷b = aVar;
        this.f۴۲۴۸c = new HashMap();
        this.f۴۲۴۹d = new HashSet();
        this.f۴۲۵۱f = x3;
        this.f۴۲۵۲g = new C۰۱۷۲l(fVar, new int[]{1, 2});
        this.f۴۲۵۳h = new C۰۱۷۲l(fVar, new int[]{3});
        this.f۴۲۵۵j = 50;
    }

    public final d a(S2.b bVar) {
        i iVarB;
        boolean z3;
        d gVar;
        i iVarB2;
        boolean z4;
        boolean z5;
        i iVarB3;
        C۰۱۷۲l r3 = this.f۴۲۵۲g;
        r3.b();
        HashSet hashSet = this.f۴۲۴۹d;
        if (bVar != null) {
            hashSet.add(bVar);
        }
        f fVar = (f) this.f۴۲۴۶a;
        boolean zC = fVar.c(1);
        HashMap map = this.f۴۲۴۸c;
        C۰۱۷۲l r8 = this.f۴۲۵۳h;
        X x3 = this.f۴۲۵۱f;
        if (zC) {
            M2.a aVar = (M2.a) fVar.d();
            String str = aVar.f۴۵۷۶c;
            if (!map.containsKey(str)) {
                throw new b(null, null, "found undefined alias " + str, aVar.f۴۵۷۰a, null);
            }
            gVar = (d) map.get(str);
            if (!(gVar instanceof g)) {
                int i3 = this.f۴۲۵۰e + 1;
                this.f۴۲۵۰e = i3;
                x3.getClass();
                if (i3 > 50) {
                    throw new L2.b("Number of aliases for non-scalar nodes exceeds the specified max=50");
                }
            }
            if (hashSet.remove(gVar)) {
                gVar.f۶۴۰۶e = true;
            }
            r3.c();
            r8.b();
            r8.c();
        } else {
            String str2 = ((M2.i) fVar.f()).f۴۵۷۶c;
            int i4 = this.f۴۲۵۴i;
            int i5 = this.f۴۲۵۵j;
            if (i4 > i5) {
                throw new L2.b(k.d(i5, "Nesting Depth exceeded max "));
            }
            this.f۴۲۵۴i = i4 + 1;
            boolean zC2 = fVar.c(7);
            W2.a aVar2 = this.f۴۲۴۷b;
            if (zC2) {
                r3.c();
                j jVar = (j) fVar.d();
                String str3 = jVar.f۴۵۷۷d;
                if (str3 == null || str3.equals("!")) {
                    z5 = true;
                    iVarB3 = aVar2.b(e.f۶۴۰۸h, jVar.f۴۵۷۹f, jVar.f۴۵۸۰g.f۴۵۷۳b);
                } else {
                    i iVar = new i(str3);
                    if (iVar.a()) {
                        ((n) x3.f۲۳۱h).getClass();
                        throw new b(null, null, "Global tag is not allowed: ".concat(str3), jVar.f۴۵۷۰a, null);
                    }
                    iVarB3 = iVar;
                    z5 = false;
                }
                gVar = new g(iVarB3, z5, jVar.f۴۵۷۹f, jVar.f۴۵۷۰a, jVar.f۴۵۷۱b, jVar.f۴۵۷۸e);
                if (str2 != null) {
                    map.put(str2, gVar);
                }
                r8.b();
                r8.c();
            } else {
                boolean zC3 = fVar.c(9);
                H2.a aVar3 = H2.a.FLOW;
                if (zC3) {
                    M2.k kVar = (M2.k) fVar.d();
                    String str4 = kVar.f۴۵۶۴d;
                    if (str4 == null || str4.equals("!")) {
                        iVarB2 = aVar2.b(e.f۶۴۰۹i, null, kVar.f۴۵۶۵e);
                        z4 = true;
                    } else {
                        i iVar2 = new i(str4);
                        if (iVar2.a()) {
                            ((n) x3.f۲۳۱h).getClass();
                            throw new b(null, null, "Global tag is not allowed: ".concat(str4), kVar.f۴۵۷۰a, null);
                        }
                        iVarB2 = iVar2;
                        z4 = false;
                    }
                    ArrayList arrayList = new ArrayList();
                    h hVar = new h(iVarB2, z4, arrayList, kVar.f۴۵۷۰a, kVar.f۴۵۶۶f);
                    H2.a aVar4 = kVar.f۴۵۶۶f;
                    if (aVar3 == aVar4) {
                        r3.c();
                    }
                    if (str2 != null) {
                        map.put(str2, hVar);
                    }
                    while (!fVar.c(8)) {
                        r3.b();
                        if (fVar.c(8)) {
                            break;
                        }
                        arrayList.add(a(hVar));
                    }
                    if (aVar3 == aVar4) {
                        r8.b();
                        r8.c();
                    }
                    hVar.f۶۴۰۴c = fVar.d().f۴۵۷۱b;
                    r8.b();
                    if (!((ArrayList) r8.f۲۴۴۱b).isEmpty()) {
                        r8.c();
                    }
                    gVar = hVar;
                } else {
                    M2.h hVar2 = (M2.h) fVar.d();
                    String str5 = hVar2.f۴۵۶۴d;
                    if (str5 == null || str5.equals("!")) {
                        iVarB = aVar2.b(e.f۶۴۱۰j, null, hVar2.f۴۵۶۵e);
                        z3 = true;
                    } else {
                        i iVar3 = new i(str5);
                        if (iVar3.a()) {
                            ((n) x3.f۲۳۱h).getClass();
                            throw new b(null, null, "Global tag is not allowed: ".concat(str5), hVar2.f۴۵۷۰a, null);
                        }
                        iVarB = iVar3;
                        z3 = false;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    c cVar = new c(iVarB, z3, arrayList2, hVar2.f۴۵۷۰a, hVar2.f۴۵۶۶f);
                    H2.a aVar5 = hVar2.f۴۵۶۶f;
                    if (aVar3 == aVar5) {
                        r3.c();
                    }
                    if (str2 != null) {
                        map.put(str2, cVar);
                    }
                    while (!fVar.c(5)) {
                        r3.b();
                        if (fVar.c(5)) {
                            break;
                        }
                        d dVarA = a(cVar);
                        if (dVarA.f۶۴۰۲a.equals(i.f۶۴۱۸d)) {
                            cVar.f۶۴۰۱h = true;
                        }
                        arrayList2.add(new S2.f(dVarA, a(cVar)));
                    }
                    if (aVar3 == aVar5) {
                        r8.b();
                        r8.c();
                    }
                    cVar.f۶۴۰۴c = fVar.d().f۴۵۷۱b;
                    r8.b();
                    if (!((ArrayList) r8.f۲۴۴۱b).isEmpty()) {
                        r8.c();
                    }
                    gVar = cVar;
                }
            }
            int i6 = this.f۴۲۵۴i;
            if (i6 <= 0) {
                throw new L2.b("Nesting Depth cannot be negative");
            }
            this.f۴۲۵۴i = i6 - 1;
        }
        hashSet.remove(bVar);
        return gVar;
    }
}
