package E;

import java.io.Serializable;
import java.util.List;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class G0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۴۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۹۴۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۹۴۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۹۴۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Serializable f۹۴۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۹۴۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f۹۴۷o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G0(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, int i3) {
        super(1);
        this.f۹۴۱i = i3;
        this.f۹۴۲j = obj;
        this.f۹۴۳k = obj2;
        this.f۹۴۴l = obj3;
        this.f۹۴۵m = serializable;
        this.f۹۴۶n = obj4;
        this.f۹۴۷o = obj5;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj2 = this.f۹۴۷o;
        Object obj3 = this.f۹۴۶n;
        Serializable serializable = this.f۹۴۵m;
        Object obj4 = this.f۹۴۴l;
        Object obj5 = this.f۹۴۳k;
        int i3 = 0;
        Object obj6 = this.f۹۴۲j;
        switch (this.f۹۴۱i) {
            case 0:
                p۰۸۸z0.j jVar = (p۰۸۸z0.j) obj;
                D0 d3 = new D0((p۰۴۱l2.a) obj3, 0);
                p۰۶۳s2.e[] eVarArr = p۰۸۸z0.s.f۱۲۴۴۹a;
                jVar.c(p۰۸۸z0.i.f۱۲۳۸۲t, new p۰۸۸z0.a((String) obj5, d3));
                D1 d4 = (D1) obj6;
                E1 e3 = (E1) d4.f۹۲۲c.f۲۰۴۲g.getValue();
                E1 e4 = E1.f۹۲۹j;
                InterfaceC۰۸۸۲y r3 = (InterfaceC۰۸۸۲y) obj2;
                if (e3 == e4) {
                    jVar.c(p۰۸۸z0.i.f۱۲۳۸۰r, new p۰۸۸z0.a((String) obj4, new C۰۱۳۶z0(d4, (B2.e) r3, d4, 1)));
                } else if (d4.f۹۲۲c.d().f۱۹۰۳a.containsKey(e4)) {
                    jVar.c(p۰۸۸z0.i.f۱۲۳۸۱s, new p۰۸۸z0.a((String) serializable, new B.e0(d4, 1, (B2.e) r3)));
                }
                break;
            default:
                p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
                p۰۵۶q0.P[] pArr = (p۰۵۶q0.P[]) obj6;
                int i4 = 0;
                for (int length = pArr.length; i3 < length; length = length) {
                    p۰۵۶q0.P p3 = pArr[i3];
                    p۰۴۵m2.j.d(p3, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    AbstractC۰۷۵۶p.b(o3, p3, (p۰۵۶q0.G) ((List) obj5).get(i4), ((p۰۵۶q0.J) obj4).getLayoutDirection(), ((p۰۴۵m2.s) serializable).f۹۳۱۰h, ((p۰۴۵m2.s) obj3).f۹۳۱۰h, ((p۰۵۸r.r) obj2).f۱۰۲۶۶a);
                    i3++;
                    i4++;
                }
                break;
        }
        return nVar;
    }
}
