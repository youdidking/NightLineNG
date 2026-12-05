package E;

import D.C۰۰۵۴b;
import D.C۰۰۵۶d;
import D.C۰۰۶۰h;
import p۰۶۲s0.AbstractC۰۷۷۲g;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f۹۰۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(D d3, int i3) {
        super(0);
        this.f۹۰۴i = i3;
        this.f۹۰۵j = d3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        C۰۰۶۰h r3;
        int i3 = 0;
        D d3 = this.f۹۰۵j;
        switch (this.f۹۰۴i) {
            case 0:
                C۰۱۰۲n1 r4 = (C۰۱۰۲n1) AbstractC۰۷۷۲g.i(d3, AbstractC۰۱۰۵o1.f۱۵۹۲b);
                return (r4 == null || (r3 = r4.f۱۵۸۵b) == null) ? AbstractC۰۰۷۱d0.f۱۳۷۱b : r3;
            default:
                if (((C۰۱۰۲n1) AbstractC۰۷۷۲g.i(d3, AbstractC۰۱۰۵o1.f۱۵۹۲b)) == null) {
                    D.y yVar = d3.f۹۱۳A;
                    if (yVar != null) {
                        d3.J0(yVar);
                    }
                } else if (d3.f۹۱۳A == null) {
                    B b3 = new B(0, d3);
                    C c3 = new C(d3, i3);
                    p۰۴۲m.l0 l0Var = D.w.f۸۱۱a;
                    boolean z3 = D.C.f۷۱۹a;
                    p۰۵۵q.k kVar = d3.f۹۱۴w;
                    boolean z4 = d3.f۹۱۵x;
                    float f3 = d3.f۹۱۶y;
                    D.y yVar2 = z3 ? new C۰۰۵۶d(kVar, z4, f3, b3, c3) : new C۰۰۵۴b(kVar, z4, f3, b3, c3);
                    d3.I0(yVar2);
                    d3.f۹۱۳A = yVar2;
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
