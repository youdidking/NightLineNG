package p۰۰۴b0;

import X.k;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۷۷۵۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f۷۷۵۹b;

    public /* synthetic */ m(q qVar, int i3) {
        this.f۷۷۵۸a = i3;
        this.f۷۷۵۹b = qVar;
    }

    @Override // p۰۰۴b0.i
    public final double d(double d3) {
        switch (this.f۷۷۵۸a) {
            case 0:
                q qVar = this.f۷۷۵۹b;
                return k.q(qVar.f۷۷۷۴k.d(d3), qVar.f۷۷۶۸e, qVar.f۷۷۶۹f);
            default:
                q qVar2 = this.f۷۷۵۹b;
                return qVar2.f۷۷۷۷n.d(k.q(d3, qVar2.f۷۷۶۸e, qVar2.f۷۷۶۹f));
        }
    }
}
