package E;

import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class R1 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۰۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۰۸۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۰۸۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۰۸۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B0.J f۱۰۸۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f۱۰۸۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f۱۰۹۰o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R1(boolean z3, p۰۴۱l2.e eVar, P.a aVar, p۰۴۱l2.e eVar2, B0.J j3, long j4, long j5) {
        super(2);
        this.f۱۰۸۴i = z3;
        this.f۱۰۸۵j = eVar;
        this.f۱۰۸۶k = aVar;
        this.f۱۰۸۷l = eVar2;
        this.f۱۰۸۸m = j3;
        this.f۱۰۸۹n = j4;
        this.f۱۰۹۰o = j5;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r12 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r12.F()) {
            r12.U();
        } else {
            p۰۴۱l2.e eVar = this.f۱۰۸۶k;
            if (!this.f۱۰۸۴i || this.f۱۰۸۵j == null) {
                r12.Z(-810701708);
                W1.d((P.a) eVar, this.f۱۰۸۵j, this.f۱۰۸۷l, this.f۱۰۸۸m, this.f۱۰۸۹n, this.f۱۰۹۰o, r12, 0);
            } else {
                r12.Z(-810715387);
                W1.c((P.a) eVar, this.f۱۰۸۵j, this.f۱۰۸۷l, this.f۱۰۸۸m, this.f۱۰۸۹n, this.f۱۰۹۰o, r12, 0);
            }
            r12.r(false);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
