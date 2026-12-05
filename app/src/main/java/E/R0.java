package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class R0 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T.q f۱۰۷۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۱۰۷۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۱۰۷۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f۱۰۸۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۵۸r.Z f۱۰۸۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.f f۱۰۸۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۸۳o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(T.q qVar, long j3, long j4, float f3, p۰۵۸r.Z z3, P.a aVar, int i3) {
        super(2);
        this.f۱۰۷۷i = qVar;
        this.f۱۰۷۸j = j3;
        this.f۱۰۷۹k = j4;
        this.f۱۰۸۰l = f3;
        this.f۱۰۸۱m = z3;
        this.f۱۰۸۲n = aVar;
        this.f۱۰۸۳o = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C۰۱۸۱d.Z(this.f۱۰۸۳o | 1);
        float f3 = this.f۱۰۸۰l;
        P.a aVar = (P.a) this.f۱۰۸۲n;
        AbstractC۰۰۶۳a1.a(this.f۱۰۷۷i, this.f۱۰۷۸j, this.f۱۰۷۹k, f3, this.f۱۰۸۱m, aVar, (C۰۲۰۷q) obj, iZ);
        return Y1.n.f۶۷۷۲a;
    }
}
