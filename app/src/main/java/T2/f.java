package T2;

import A.k;
import B.X;
import H.X0;
import M2.h;
import M2.i;
import M2.j;
import java.util.HashMap;
import java.util.Map;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f۶۵۱۲g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X2.b f۶۵۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M2.e f۶۵۱۴b = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s f۶۵۱۸f = new s(null, 13, new HashMap(f۶۵۱۲g));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X0 f۶۵۱۵c = new X0(100);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X0 f۶۵۱۶d = new X0(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f۶۵۱۷e = new b(this, 19);

    static {
        HashMap map = new HashMap();
        f۶۵۱۲g = map;
        map.put("!", "!");
        map.put("!!", "tag:yaml.org,2002:");
    }

    public f(U2.b bVar, X x3) {
        this.f۶۵۱۳a = new X2.c(bVar, x3);
    }

    public static j a(f fVar, L2.a aVar) {
        fVar.getClass();
        return new j(null, null, new M2.f(true, false), "", aVar, aVar, H2.b.PLAIN);
    }

    public static M2.c b(f fVar, Y2.e eVar) {
        fVar.getClass();
        return new M2.c(eVar.f۶۷۷۸c, eVar.f۶۷۷۹d, eVar.f۶۷۸۶a, eVar.f۶۷۸۷b);
    }

    public final boolean c(int i3) {
        f();
        M2.e eVar = this.f۶۵۱۴b;
        return eVar != null && eVar.b() == i3;
    }

    public final M2.e d() {
        f();
        M2.e eVar = this.f۶۵۱۴b;
        this.f۶۵۱۴b = null;
        return eVar;
    }

    public final i e(boolean z3, boolean z4) {
        s sVar;
        L2.a aVar;
        String str;
        L2.a aVar2;
        L2.a aVar3;
        L2.a aVar4;
        L2.a aVar5;
        i jVar;
        g bVar;
        i hVar;
        b bVar2;
        M2.f fVar;
        M2.f fVar2;
        L2.a aVar6;
        X2.c cVar = (X2.c) this.f۶۵۱۳a;
        boolean zC = cVar.c(1);
        X0 x3 = this.f۶۵۱۵c;
        if (!zC) {
            String strK = null;
            if (cVar.c(2)) {
                Y2.b bVar3 = (Y2.b) cVar.j();
                L2.a aVar7 = bVar3.f۶۷۸۶a;
                if (cVar.c(19)) {
                    Y2.j jVar2 = (Y2.j) cVar.j();
                    aVar6 = jVar2.f۶۷۸۶a;
                    aVar = jVar2.f۶۷۸۷b;
                    sVar = jVar2.f۶۷۸۵c;
                } else {
                    aVar = bVar3.f۶۷۸۷b;
                    sVar = null;
                    aVar6 = null;
                }
                str = bVar3.f۶۷۷۶c;
                aVar2 = aVar7;
                aVar3 = aVar6;
            } else if (cVar.c(19)) {
                Y2.j jVar3 = (Y2.j) cVar.j();
                L2.a aVar8 = jVar3.f۶۷۸۶a;
                boolean zC2 = cVar.c(2);
                s sVar2 = jVar3.f۶۷۸۵c;
                if (zC2) {
                    Y2.b bVar4 = (Y2.b) cVar.j();
                    aVar = bVar4.f۶۷۸۷b;
                    str = bVar4.f۶۷۷۶c;
                    aVar2 = aVar8;
                    aVar3 = aVar2;
                } else {
                    aVar = jVar3.f۶۷۸۷b;
                    aVar2 = aVar8;
                    aVar3 = aVar2;
                    str = null;
                }
                sVar = sVar2;
            } else {
                sVar = null;
                aVar = null;
                str = null;
                aVar2 = null;
                aVar3 = null;
            }
            if (sVar != null) {
                String str2 = (String) sVar.f۱۲۳۰۵i;
                strK = (String) sVar.f۱۲۳۰۶j;
                if (str2 != null) {
                    if (!((Map) this.f۶۵۱۸f.f۱۲۳۰۶j).containsKey(str2)) {
                        throw new J2.b("while parsing a node", aVar2, "found undefined tag handle ".concat(str2), aVar3, null);
                    }
                    strK = k.k(new StringBuilder(), (String) ((Map) this.f۶۵۱۸f.f۱۲۳۰۶j).get(str2), strK);
                }
            }
            String str3 = strK;
            if (aVar2 == null) {
                aVar5 = cVar.l().f۶۷۸۶a;
                aVar4 = aVar5;
            } else {
                aVar4 = aVar;
                aVar5 = aVar2;
            }
            boolean z5 = str3 == null || str3.equals("!");
            H2.a aVar9 = H2.a.BLOCK;
            if (z4 && cVar.c(4)) {
                jVar = new M2.k(str, str3, z5, aVar5, cVar.l().f۶۷۸۷b, aVar9);
                bVar = new b(this, 18);
            } else {
                if (!cVar.c(16)) {
                    boolean zC3 = cVar.c(14);
                    H2.a aVar10 = H2.a.FLOW;
                    if (zC3) {
                        hVar = new M2.k(str, str3, z5, aVar5, cVar.l().f۶۷۸۷b, aVar10);
                        bVar2 = new b(this, 16);
                    } else if (cVar.c(12)) {
                        hVar = new h(str, str3, z5, aVar5, cVar.l().f۶۷۸۷b, aVar10);
                        bVar2 = new b(this, 11);
                    } else if (z3 && cVar.c(6)) {
                        jVar = new M2.k(str, str3, z5, aVar5, cVar.l().f۶۷۸۶a, aVar9);
                        bVar = new b(this, 5);
                    } else if (z3 && cVar.c(5)) {
                        jVar = new h(str, str3, z5, aVar5, cVar.l().f۶۷۸۶a, aVar9);
                        bVar = new b(this, 0);
                    } else {
                        if (str == null && str3 == null) {
                            Y2.k kVarL = cVar.l();
                            throw new J2.b(k.k(new StringBuilder("while parsing a "), z3 ? "block" : "flow", " node"), aVar5, "expected the node content, but found '" + k.w(kVarL.a()) + "'", kVarL.f۶۷۸۶a, null);
                        }
                        jVar = new j(str, str3, new M2.f(z5, false), "", aVar5, aVar4, H2.b.PLAIN);
                    }
                    this.f۶۵۱۷e = bVar2;
                    return hVar;
                }
                Y2.g gVar = (Y2.g) cVar.j();
                L2.a aVar11 = gVar.f۶۷۸۷b;
                if ((gVar.f۶۷۸۳d && str3 == null) || "!".equals(str3)) {
                    fVar2 = new M2.f(true, false);
                } else {
                    if (str3 == null) {
                        fVar2 = new M2.f(false, true);
                    } else {
                        fVar = new M2.f(false, false);
                    }
                    jVar = new j(str, str3, fVar, gVar.f۶۷۸۲c, aVar5, aVar11, gVar.f۶۷۸۴e);
                }
                fVar = fVar2;
                jVar = new j(str, str3, fVar, gVar.f۶۷۸۲c, aVar5, aVar11, gVar.f۶۷۸۴e);
            }
            this.f۶۵۱۷e = bVar;
            return jVar;
        }
        Y2.a aVar12 = (Y2.a) cVar.j();
        String str4 = aVar12.f۶۷۷۵c;
        jVar = new M2.a(str4, aVar12.f۶۷۸۶a, aVar12.f۶۷۸۷b);
        if (str4 == null) {
            throw new NullPointerException("anchor is not specified for alias");
        }
        bVar = (g) x3.b();
        this.f۶۵۱۷e = bVar;
        return jVar;
    }

    public final M2.e f() {
        g gVar;
        if (this.f۶۵۱۴b == null && (gVar = this.f۶۵۱۷e) != null) {
            this.f۶۵۱۴b = gVar.a();
        }
        return this.f۶۵۱۴b;
    }
}
