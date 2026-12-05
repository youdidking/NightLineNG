package E;

import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public final class F1 extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۳۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ K1 f۹۳۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F1(K1 k2, int i3) {
        super(0);
        this.f۹۳۷i = i3;
        this.f۹۳۸j = k2;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۹۳۷i) {
            case 0:
                InterfaceC۰۸۶۴f r3 = this.f۹۳۸j.f۱۰۱۳b;
                if (r3.a()) {
                    r3.resumeWith(X1.f۱۱۹۰h);
                }
                return Boolean.TRUE;
            case 1:
                InterfaceC۰۸۶۴f r4 = this.f۹۳۸j.f۱۰۱۳b;
                if (r4.a()) {
                    r4.resumeWith(X1.f۱۱۹۱i);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                InterfaceC۰۸۶۴f r5 = this.f۹۳۸j.f۱۰۱۳b;
                if (r5.a()) {
                    r5.resumeWith(X1.f۱۱۹۰h);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
