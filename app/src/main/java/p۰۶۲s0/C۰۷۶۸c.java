package p۰۶۲s0;

import T.o;
import Y1.n;
import p۰۴۱l2.a;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۵۹r0.c;

/* JADX INFO: renamed from: s0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۶۸c extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۷۶۹d f۱۰۶۶۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۷۶۸c(C۰۷۶۹d r3, int i3) {
        super(0);
        this.f۱۰۶۶۲i = i3;
        this.f۱۰۶۶۳j = r3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۱۰۶۶۲i) {
            case 0:
                this.f۱۰۶۶۳j.K0();
                break;
            default:
                C۰۷۶۹d r3 = this.f۱۰۶۶۳j;
                o oVar = r3.f۱۰۶۶۵u;
                j.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((c) oVar).f(r3);
                break;
        }
        return n.f۶۷۷۲a;
    }
}
