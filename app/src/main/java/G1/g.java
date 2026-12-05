package G1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import Y1.n;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۲۴۹۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۲۴۹۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۲۴۹۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۲۴۹۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Y1.c f۲۵۰۰l;

    public /* synthetic */ g(boolean z3, boolean z4, Y1.c cVar, int i3, int i4) {
        this.f۲۴۹۶h = i4;
        this.f۲۴۹۷i = z3;
        this.f۲۴۹۸j = z4;
        this.f۲۵۰۰l = cVar;
        this.f۲۴۹۹k = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        Integer num = (Integer) obj2;
        switch (this.f۲۴۹۶h) {
            case 0:
                num.getClass();
                int iZ = C۰۱۸۱d.Z(this.f۲۴۹۹k | 1);
                k.a(this.f۲۴۹۷i, this.f۲۴۹۸j, (P.a) ((p۰۴۱l2.e) this.f۲۵۰۰l), r4, iZ);
                break;
            default:
                num.intValue();
                p۰۵۳o2.a.c(this.f۲۴۹۷i, this.f۲۴۹۸j, (p۰۴۱l2.a) this.f۲۵۰۰l, r4, C۰۱۸۱d.Z(this.f۲۴۹۹k | 1));
                break;
        }
        return n.f۶۷۷۲a;
    }
}
