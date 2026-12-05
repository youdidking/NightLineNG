package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class J0 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f۹۹۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۹۹۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۹۹۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۹۹۶l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(long j3, p۰۴۱l2.a aVar, boolean z3, int i3) {
        super(2);
        this.f۹۹۳i = j3;
        this.f۹۹۴j = aVar;
        this.f۹۹۵k = z3;
        this.f۹۹۶l = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C۰۱۸۱d.Z(this.f۹۹۶l | 1);
        p۰۴۱l2.a aVar = this.f۹۹۴j;
        boolean z3 = this.f۹۹۵k;
        L0.c(this.f۹۹۳i, aVar, z3, (C۰۲۰۷q) obj, iZ);
        return Y1.n.f۶۷۷۲a;
    }
}
