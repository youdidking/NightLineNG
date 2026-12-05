package p۰۰۳b;

import Y1.n;
import p۰۴۱l2.a;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class x extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۷۰۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f۷۷۰۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(D d3, int i3) {
        super(0);
        this.f۷۷۰۲i = i3;
        this.f۷۷۰۳j = d3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۷۷۰۲i) {
            case 0:
                this.f۷۷۰۳j.d();
                break;
            case 1:
                this.f۷۷۰۳j.c();
                break;
            default:
                this.f۷۷۰۳j.d();
                break;
        }
        return n.f۶۷۷۲a;
    }
}
