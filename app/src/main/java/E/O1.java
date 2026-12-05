package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class O1 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۴۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۰۴۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۰۴۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۰۵۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B0.J f۱۰۵۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f۱۰۵۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f۱۰۵۳o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۵۴p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O1(P.a aVar, p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, B0.J j3, long j4, long j5, int i3, int i4) {
        super(2);
        this.f۱۰۴۷i = i4;
        this.f۱۰۴۸j = aVar;
        this.f۱۰۴۹k = eVar;
        this.f۱۰۵۰l = eVar2;
        this.f۱۰۵۱m = j3;
        this.f۱۰۵۲n = j4;
        this.f۱۰۵۳o = j5;
        this.f۱۰۵۴p = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۱۰۴۷i) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C۰۱۸۱d.Z(this.f۱۰۵۴p | 1);
                B0.J j3 = this.f۱۰۵۱m;
                W1.c((P.a) this.f۱۰۴۸j, this.f۱۰۴۹k, this.f۱۰۵۰l, j3, this.f۱۰۵۲n, this.f۱۰۵۳o, (C۰۲۰۷q) obj, iZ);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ2 = C۰۱۸۱d.Z(this.f۱۰۵۴p | 1);
                B0.J j4 = this.f۱۰۵۱m;
                W1.d((P.a) this.f۱۰۴۸j, this.f۱۰۴۹k, this.f۱۰۵۰l, j4, this.f۱۰۵۲n, this.f۱۰۵۳o, (C۰۲۰۷q) obj, iZ2);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
