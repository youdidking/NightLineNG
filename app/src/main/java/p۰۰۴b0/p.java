package p۰۰۴b0;

import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class p extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۷۶۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f۷۷۶۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i3) {
        super(1);
        this.f۷۷۶۴i = i3;
        this.f۷۷۶۵j = qVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Number number = (Number) obj;
        switch (this.f۷۷۶۴i) {
            case 0:
                double dDoubleValue = number.doubleValue();
                q qVar = this.f۷۷۶۵j;
                return Double.valueOf(qVar.f۷۷۷۷n.d(X.k.q(dDoubleValue, qVar.f۷۷۶۸e, qVar.f۷۷۶۹f)));
            default:
                double dDoubleValue2 = number.doubleValue();
                q qVar2 = this.f۷۷۶۵j;
                return Double.valueOf(X.k.q(qVar2.f۷۷۷۴k.d(dDoubleValue2), qVar2.f۷۷۶۸e, qVar2.f۷۷۶۹f));
        }
    }
}
