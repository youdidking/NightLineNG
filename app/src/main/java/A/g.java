package A;

import B0.C۰۰۳۴f;
import B0.F;
import B0.G;
import B0.J;
import G0.o;
import java.util.List;
import p۰۰۱a0.u;
import p۰۰۱a0.v;
import p۰۶۲s0.AbstractC۰۷۷۲g;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۵۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f۵۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(j jVar, int i3) {
        super(1);
        this.f۵۰i = i3;
        this.f۵۱j = jVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        G g3;
        switch (this.f۵۰i) {
            case 0:
                List list = (List) obj;
                j jVar = this.f۵۱j;
                G g4 = jVar.J0().f۲۵n;
                if (g4 != null) {
                    F f3 = g4.f۴۲۶a;
                    C۰۰۳۴f r5 = f3.f۴۱۶a;
                    J j3 = jVar.f۶۶v;
                    v vVar = jVar.f۵۹E;
                    g3 = new G(new F(r5, J.e(j3, vVar != null ? vVar.a() : u.f۶۹۸۲g, 0L, null, null, null, 0L, null, 0, 0L, 16777214), f3.f۴۱۸c, f3.f۴۱۹d, f3.f۴۲۰e, f3.f۴۲۱f, f3.f۴۲۲g, f3.f۴۲۳h, f3.f۴۲۴i, f3.f۴۲۵j), g4.f۴۲۷b, g4.f۴۲۸c);
                    list.add(g3);
                } else {
                    g3 = null;
                }
                return Boolean.valueOf(g3 != null);
            case 1:
                C۰۰۳۴f r3 = (C۰۰۳۴f) obj;
                j jVar2 = this.f۵۱j;
                f fVar = jVar2.f۶۴J;
                if (fVar == null) {
                    f fVar2 = new f(jVar2.f۶۵u, r3);
                    d dVar = new d(r3, jVar2.f۶۶v, jVar2.f۶۷w, jVar2.f۶۹y, jVar2.f۷۰z, jVar2.f۵۶A, jVar2.f۵۷B, jVar2.C);
                    dVar.c(jVar2.J0().f۲۲k);
                    fVar2.f۴۹d = dVar;
                    jVar2.f۶۴J = fVar2;
                } else if (!p۰۴۵m2.j.a(r3, fVar.f۴۷b)) {
                    fVar.f۴۷b = r3;
                    d dVar2 = fVar.f۴۹d;
                    if (dVar2 != null) {
                        J j4 = jVar2.f۶۶v;
                        o oVar = jVar2.f۶۷w;
                        int i3 = jVar2.f۶۹y;
                        boolean z3 = jVar2.f۷۰z;
                        int i4 = jVar2.f۵۶A;
                        int i5 = jVar2.f۵۷B;
                        List list2 = jVar2.C;
                        dVar2.f۱۲a = r3;
                        dVar2.f۱۳b = j4;
                        dVar2.f۱۴c = oVar;
                        dVar2.f۱۵d = i3;
                        dVar2.f۱۶e = z3;
                        dVar2.f۱۷f = i4;
                        dVar2.f۱۸g = i5;
                        dVar2.f۱۹h = list2;
                        dVar2.f۲۳l = null;
                        dVar2.f۲۵n = null;
                        dVar2.f۲۷p = -1;
                        dVar2.f۲۶o = -1;
                        Y1.n nVar = Y1.n.f۶۷۷۲a;
                    }
                }
                AbstractC۰۷۷۲g.o(jVar2);
                AbstractC۰۷۷۲g.n(jVar2);
                AbstractC۰۷۷۲g.m(jVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j jVar3 = this.f۵۱j;
                f fVar3 = jVar3.f۶۴J;
                if (fVar3 == null) {
                    return Boolean.FALSE;
                }
                p۰۴۱l2.c cVar = jVar3.f۶۰F;
                if (cVar != null) {
                    cVar.i(fVar3);
                }
                f fVar4 = jVar3.f۶۴J;
                if (fVar4 != null) {
                    fVar4.f۴۸c = zBooleanValue;
                }
                AbstractC۰۷۷۲g.o(jVar3);
                AbstractC۰۷۷۲g.n(jVar3);
                AbstractC۰۷۷۲g.m(jVar3);
                return Boolean.TRUE;
        }
    }
}
