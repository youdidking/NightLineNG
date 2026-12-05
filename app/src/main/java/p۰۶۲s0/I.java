package p۰۶۲s0;

import Y1.n;
import p۰۴۱l2.a;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۵۶q0.O;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class I extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ N f۱۰۵۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h0 f۱۰۵۱۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۱۰۵۱۴k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(N n3, h0 h0Var, long j3) {
        super(0);
        this.f۱۰۵۱۲i = n3;
        this.f۱۰۵۱۳j = h0Var;
        this.f۱۰۵۱۴k = j3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        b0 b0Var;
        P pO0;
        N n3 = this.f۱۰۵۱۲i;
        O placementScope = null;
        if (!AbstractC۰۷۷۲g.p(n3.f۱۰۵۶۶a) ? !((b0Var = n3.a().f۱۰۶۵۷v) == null || (pO0 = b0Var.O0()) == null) : (pO0 = n3.a().f۱۰۶۵۷v) != null) {
            placementScope = pO0.f۱۰۵۹۱p;
        }
        if (placementScope == null) {
            placementScope = ((C۰۸۴۵t) this.f۱۰۵۱۳j).getPlacementScope();
        }
        Q qO0 = n3.a().O0();
        j.c(qO0);
        O.e(placementScope, qO0, this.f۱۰۵۱۴k);
        return n.f۶۷۷۲a;
    }
}
