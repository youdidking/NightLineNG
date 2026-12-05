package p۰۴۲m;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import H.Y0;

/* JADX INFO: renamed from: m.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۲۴m implements Y0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m0 f۹۱۴۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۱۹۸l0 f۹۱۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public r f۹۱۴۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f۹۱۴۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f۹۱۴۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۹۱۴۸m;

    public /* synthetic */ C۰۶۲۴m(m0 m0Var, Object obj, r rVar, int i3) {
        this(m0Var, obj, (i3 & 4) != 0 ? null : rVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // H.Y0
    public final Object getValue() {
        return this.f۹۱۴۴i.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f۹۱۴۴i.getValue() + ", velocity=" + this.f۹۱۴۳h.f۹۱۵۰b.i(this.f۹۱۴۵j) + ", isRunning=" + this.f۹۱۴۸m + ", lastFrameTimeNanos=" + this.f۹۱۴۶k + ", finishedTimeNanos=" + this.f۹۱۴۷l + ')';
    }

    public C۰۶۲۴m(m0 m0Var, Object obj, r rVar, long j3, long j4, boolean z3) {
        r rVarE;
        this.f۹۱۴۳h = m0Var;
        this.f۹۱۴۴i = C۰۱۸۱d.O(obj, X.f۲۷۲۶m);
        if (rVar != null) {
            rVarE = AbstractC۰۶۱۶e.e(rVar);
        } else {
            rVarE = (r) m0Var.f۹۱۴۹a.i(obj);
            rVarE.d();
        }
        this.f۹۱۴۵j = rVarE;
        this.f۹۱۴۶k = j3;
        this.f۹۱۴۷l = j4;
        this.f۹۱۴۸m = z3;
    }
}
