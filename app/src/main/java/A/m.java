package A;

import B0.C۰۰۳۴f;
import B0.F;
import B0.G;
import B0.J;
import B0.p;
import G0.o;
import Z1.w;
import java.util.List;
import p۰۰۱a0.u;
import p۰۰۱a0.v;
import p۰۶۲s0.AbstractC۰۷۷۲g;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f۷۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(n nVar, int i3) {
        super(1);
        this.f۷۵i = i3;
        this.f۷۶j = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        N0.b bVar;
        G g3;
        G g4;
        switch (this.f۷۵i) {
            case 0:
                List list = (List) obj;
                n nVar = this.f۷۶j;
                e eVarI0 = nVar.I0();
                J j3 = nVar.f۸۳v;
                v vVar = nVar.f۷۸B;
                J jE = J.e(j3, vVar != null ? vVar.a() : u.f۶۹۸۲g, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                N0.k kVar = eVarI0.f۴۲o;
                if (kVar == null || (bVar = eVarI0.f۳۶i) == null) {
                    g3 = null;
                } else {
                    C۰۰۳۴f r7 = new C۰۰۳۴f(eVarI0.f۲۸a, null, 6);
                    if (eVarI0.f۳۷j == null || eVarI0.f۴۱n == null) {
                        g3 = null;
                    } else {
                        long jA = N0.a.a(eVarI0.f۴۳p, 0, 0, 0, 0, 10);
                        w wVar = w.f۶۸۷۷h;
                        int i3 = eVarI0.f۳۳f;
                        boolean z3 = eVarI0.f۳۲e;
                        int i4 = eVarI0.f۳۱d;
                        o oVar = eVarI0.f۳۰c;
                        g3 = new G(new F(r7, jE, wVar, i3, z3, i4, bVar, kVar, oVar, jA), new B0.n(new p(r7, jE, wVar, bVar, oVar), jA, eVarI0.f۳۳f, p۰۵۳o2.a.Q(eVarI0.f۳۱d, 2)), eVarI0.f۳۹l);
                    }
                }
                if (g3 != null) {
                    list.add(g3);
                    g4 = g3;
                } else {
                    g4 = null;
                }
                return Boolean.valueOf(g4 != null);
            case 1:
                String str = ((C۰۰۳۴f) obj).f۴۶۳a;
                n nVar2 = this.f۷۶j;
                l lVar = nVar2.f۸۱F;
                if (lVar == null) {
                    l lVar2 = new l(nVar2.f۸۲u, str);
                    e eVar = new e(str, nVar2.f۸۳v, nVar2.f۸۴w, nVar2.f۸۵x, nVar2.f۸۶y, nVar2.f۸۷z, nVar2.f۷۷A);
                    eVar.c(nVar2.I0().f۳۶i);
                    lVar2.f۷۴d = eVar;
                    nVar2.f۸۱F = lVar2;
                } else if (!p۰۴۵m2.j.a(str, lVar.f۷۲b)) {
                    lVar.f۷۲b = str;
                    e eVar2 = lVar.f۷۴d;
                    if (eVar2 != null) {
                        J j4 = nVar2.f۸۳v;
                        o oVar2 = nVar2.f۸۴w;
                        int i5 = nVar2.f۸۵x;
                        boolean z4 = nVar2.f۸۶y;
                        int i6 = nVar2.f۸۷z;
                        int i7 = nVar2.f۷۷A;
                        eVar2.f۲۸a = str;
                        eVar2.f۲۹b = j4;
                        eVar2.f۳۰c = oVar2;
                        eVar2.f۳۱d = i5;
                        eVar2.f۳۲e = z4;
                        eVar2.f۳۳f = i6;
                        eVar2.f۳۴g = i7;
                        eVar2.f۳۷j = null;
                        eVar2.f۴۱n = null;
                        eVar2.f۴۲o = null;
                        eVar2.f۴۴q = -1;
                        eVar2.f۴۵r = -1;
                        eVar2.f۴۳p = p۰۳۶k0.c.S(0, 0, 0, 0);
                        eVar2.f۳۹l = p۰۰۰a.a.m(0, 0);
                        eVar2.f۳۸k = false;
                        Y1.n nVar3 = Y1.n.f۶۷۷۲a;
                    }
                }
                AbstractC۰۷۷۲g.o(nVar2);
                AbstractC۰۷۷۲g.n(nVar2);
                AbstractC۰۷۷۲g.m(nVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n nVar4 = this.f۷۶j;
                l lVar3 = nVar4.f۸۱F;
                if (lVar3 == null) {
                    return Boolean.FALSE;
                }
                lVar3.f۷۳c = zBooleanValue;
                AbstractC۰۷۷۲g.o(nVar4);
                AbstractC۰۷۷۲g.n(nVar4);
                AbstractC۰۷۷۲g.m(nVar4);
                return Boolean.TRUE;
        }
    }
}
