package p۰۵۶q0;

import H.AbstractC۰۲۱۰s;
import Y1.n;
import p۰۴۱l2.e;
import p۰۴۵m2.k;
import p۰۶۲s0.E;

/* JADX INFO: loaded from: classes.dex */
public final class X extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۰۵۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y f۱۰۰۵۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(Y y3, int i3) {
        super(2);
        this.f۱۰۰۵۸i = i3;
        this.f۱۰۰۵۹j = y3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        E e3 = (E) obj;
        switch (this.f۱۰۰۵۸i) {
            case 0:
                this.f۱۰۰۵۹j.a().f۱۰۰۱۹i = (AbstractC۰۲۱۰s) obj2;
                break;
            case 1:
                D dA = this.f۱۰۰۵۹j.a();
                e3.a0(new A(dA, (e) obj2, dA.f۱۰۰۳۳w));
                break;
            default:
                D d3 = e3.f۱۰۴۷۱E;
                Y y3 = this.f۱۰۰۵۹j;
                if (d3 == null) {
                    d3 = new D(e3, y3.f۱۰۰۶۰a);
                    e3.f۱۰۴۷۱E = d3;
                }
                y3.f۱۰۰۶۱b = d3;
                y3.a().e();
                D dA2 = y3.a();
                b0 b0Var = dA2.f۱۰۰۲۰j;
                b0 b0Var2 = y3.f۱۰۰۶۰a;
                if (b0Var != b0Var2) {
                    dA2.f۱۰۰۲۰j = b0Var2;
                    dA2.f(false);
                    E.U(dA2.f۱۰۰۱۸h, false, 7);
                }
                break;
        }
        return n.f۶۷۷۲a;
    }
}
