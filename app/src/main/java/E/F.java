package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class F extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T.q f۹۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۹۳۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۹۳۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۹۳۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(T.q qVar, float f3, long j3, int i3) {
        super(2);
        this.f۹۳۱i = qVar;
        this.f۹۳۲j = f3;
        this.f۹۳۳k = j3;
        this.f۹۳۴l = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C۰۱۸۱d.Z(this.f۹۳۴l | 1);
        long j3 = this.f۹۳۳k;
        AbstractC۰۰۷۱d0.c(this.f۹۳۱i, this.f۹۳۲j, j3, (C۰۲۰۷q) obj, iZ);
        return Y1.n.f۶۷۷۲a;
    }
}
