package F;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f۱۹۵۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۹۶۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۱۹۶۱k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(long j3, p۰۴۱l2.e eVar, int i3) {
        super(2);
        this.f۱۹۵۹i = j3;
        this.f۱۹۶۰j = eVar;
        this.f۱۹۶۱k = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C۰۱۸۱d.Z(this.f۱۹۶۱k | 1);
        U.c(this.f۱۹۵۹i, this.f۱۹۶۰j, (C۰۲۰۷q) obj, iZ);
        return Y1.n.f۶۷۷۲a;
    }
}
