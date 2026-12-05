package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;

/* JADX INFO: loaded from: classes.dex */
public final class S1 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۰۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۰۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۰۹۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۰۹۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f۱۱۰۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f۱۱۰۱n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S1(boolean z3, p۰۴۱l2.e eVar, P.a aVar, p۰۴۱l2.e eVar2, long j3, long j4) {
        super(2);
        this.f۱۰۹۶i = z3;
        this.f۱۰۹۷j = eVar;
        this.f۱۰۹۸k = aVar;
        this.f۱۰۹۹l = eVar2;
        this.f۱۱۰۰m = j3;
        this.f۱۱۰۱n = j4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r12 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r12.F()) {
            r12.U();
        } else {
            B0.J jA = j2.a(G.l.f۲۲۸۹e, r12);
            B0.J jA2 = j2.a(10, r12);
            C۰۲۱۱s0 r13 = h2.f۱۴۹۰a.a(jA);
            long j3 = this.f۱۱۰۱n;
            C۰۱۸۱d.a(r13, P.b.c(835891690, new R1(this.f۱۰۹۶i, this.f۱۰۹۷j, (P.a) this.f۱۰۹۸k, this.f۱۰۹۹l, jA2, this.f۱۱۰۰m, j3), r12), r12, 56);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
