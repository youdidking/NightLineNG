package p۰۶۶t1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import P.a;
import Q.c;
import Y0.d;
import Y1.n;
import p۰۴۱l2.e;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class p extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۴۸۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f۱۱۴۸۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f۱۱۴۸۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۴۸۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(c cVar, a aVar, int i3, int i4) {
        super(2);
        this.f۱۱۴۸۱i = i4;
        this.f۱۱۴۸۲j = cVar;
        this.f۱۱۴۸۳k = aVar;
        this.f۱۱۴۸۴l = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        Number number = (Number) obj2;
        switch (this.f۱۱۴۸۱i) {
            case 0:
                if ((number.intValue() & 11) == 2 && r3.F()) {
                    r3.U();
                } else {
                    int i3 = ((this.f۱۱۴۸۴l >> 3) & 112) | 8;
                    d.g(this.f۱۱۴۸۲j, (a) this.f۱۱۴۸۳k, r3, i3);
                }
                break;
            default:
                number.intValue();
                int iZ = C۰۱۸۱d.Z(this.f۱۱۴۸۴l | 1);
                d.g(this.f۱۱۴۸۲j, (a) this.f۱۱۴۸۳k, r3, iZ);
                break;
        }
        return n.f۶۷۷۲a;
    }
}
