package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۲۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T f۱۲۰۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۰۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۲۱۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۲۱۱m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(p۰۴۱l2.e eVar, T t3, boolean z3, p۰۴۱l2.e eVar2, P.a aVar) {
        super(2);
        this.f۱۲۰۷i = eVar;
        this.f۱۲۰۸j = t3;
        this.f۱۲۰۹k = z3;
        this.f۱۲۱۰l = eVar2;
        this.f۱۲۱۱m = aVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r9 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r9.F()) {
            r9.U();
        } else {
            r9.Z(1264683960);
            boolean z3 = this.f۱۲۰۹k;
            T t3 = this.f۱۲۰۸j;
            p۰۴۱l2.e eVar = this.f۱۲۰۷i;
            if (eVar != null) {
                C۰۱۸۱d.a(A.f۸۸۹a.a(new p۰۰۱a0.u(z3 ? t3.f۱۱۰۳b : t3.f۱۱۰۶e)), P.b.c(2035552199, new X(eVar, 0), r9), r9, 56);
            }
            r9.r(false);
            H.A a3 = A.f۸۸۹a;
            C۰۲۱۱s0 r4 = a3.a(new p۰۰۱a0.u(z3 ? t3.f۱۱۰۲a : t3.f۱۱۰۵d));
            P.a aVar = (P.a) this.f۱۲۱۱m;
            p۰۴۱l2.e eVar2 = this.f۱۲۱۰l;
            C۰۱۸۱d.a(r4, P.b.c(-1728894036, new Y(eVar, eVar2, aVar), r9), r9, 56);
            if (eVar2 != null) {
                C۰۱۸۱d.a(a3.a(new p۰۰۱a0.u(z3 ? t3.f۱۱۰۴c : t3.f۱۱۰۷f)), P.b.c(580312062, new X(eVar2, 1), r9), r9, 56);
            }
        }
        return Y1.n.f۶۷۷۲a;
    }
}
