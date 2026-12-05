package p۰۴۶n;

import Y1.n;
import Z.c;
import p۰۴۱l2.a;
import p۰۴۵m2.k;
import p۰۵۶q0.r;

/* JADX INFO: loaded from: classes.dex */
public final class V extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۳۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f۹۳۶۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V(X x3, int i3) {
        super(0);
        this.f۹۳۶۳i = i3;
        this.f۹۳۶۴j = x3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۹۳۶۳i) {
            case 0:
                r rVar = (r) this.f۹۳۶۴j.f۹۳۷۳H.getValue();
                return new c(rVar != null ? rVar.z(0L) : 9205357640488583168L);
            case 1:
                return new c(this.f۹۳۶۴j.f۹۳۷۵J);
            default:
                this.f۹۳۶۴j.K0();
                return n.f۶۷۷۲a;
        }
    }
}
