package B;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final class S extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۱۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T.q f۲۱۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۲۱۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۲۱۳l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(T.q qVar, p۰۴۱l2.e eVar, int i3, int i4) {
        super(2);
        this.f۲۱۰i = i4;
        this.f۲۱۱j = qVar;
        this.f۲۱۲k = eVar;
        this.f۲۱۳l = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۲۱۰i;
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                int iZ = C۰۱۸۱d.Z(this.f۲۱۳l | 1);
                p۰۵۳o2.a.t(this.f۲۱۱j, (P.a) this.f۲۱۲k, r3, iZ);
                break;
            case 1:
                int iZ2 = C۰۱۸۱d.Z(this.f۲۱۳l | 1);
                p۰۰۰a.a.J(this.f۲۱۱j, (P.a) this.f۲۱۲k, r3, iZ2);
                break;
            default:
                p۰۵۶q0.V.b(this.f۲۱۱j, this.f۲۱۲k, r3, C۰۱۸۱d.Z(this.f۲۱۳l | 1));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
