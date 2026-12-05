package N1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import O1.AbstractC۰۳۵۷f1;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۳۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۴۶۳۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۳۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۴۶۳۸k;

    public /* synthetic */ f(int i3, int i4, Object obj, Object obj2) {
        this.f۴۶۳۵h = i4;
        this.f۴۶۳۶i = obj;
        this.f۴۶۳۸k = obj2;
        this.f۴۶۳۷j = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        Integer num = (Integer) obj2;
        switch (this.f۴۶۳۵h) {
            case 0:
                num.getClass();
                int iZ = C۰۱۸۱d.Z(this.f۴۶۳۷j | 1);
                p۰۰۰a.a.u((p۰۴۱l2.a) this.f۴۶۳۶i, (P.a) ((p۰۴۱l2.f) this.f۴۶۳۸k), r3, iZ);
                break;
            case 1:
                num.intValue();
                p۰۰۰a.a.b((p۰۴۱l2.a) this.f۴۶۳۶i, (String) this.f۴۶۳۸k, r3, C۰۱۸۱d.Z(this.f۴۶۳۷j | 1));
                break;
            case 2:
                num.getClass();
                p۰۰۰a.a.c((String) this.f۴۶۳۶i, (e) this.f۴۶۳۸k, r3, C۰۱۸۱d.Z(this.f۴۶۳۷j | 1));
                break;
            case 3:
                num.getClass();
                p۰۰۰a.a.o((List) this.f۴۶۳۶i, (T.q) this.f۴۶۳۸k, r3, C۰۱۸۱d.Z(this.f۴۶۳۷j | 1));
                break;
            default:
                num.intValue();
                AbstractC۰۳۵۷f1.a((p۰۴۱l2.a) this.f۴۶۳۶i, (p۰۴۱l2.a) this.f۴۶۳۸k, r3, C۰۱۸۱d.Z(this.f۴۶۳۷j | 1));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
