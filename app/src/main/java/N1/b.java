package N1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import O1.C۰۳۹۷p1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۲۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۶۲۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۲۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۴۶۲۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Y1.c f۴۶۲۴l;

    public /* synthetic */ b(Object obj, boolean z3, Y1.c cVar, int i3, int i4) {
        this.f۴۶۲۰h = i4;
        this.f۴۶۲۳k = obj;
        this.f۴۶۲۱i = z3;
        this.f۴۶۲۴l = cVar;
        this.f۴۶۲۲j = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۴۶۲۰h;
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        ((Integer) obj2).intValue();
        switch (i3) {
            case 0:
                d.a((String) this.f۴۶۲۳k, this.f۴۶۲۱i, (p۰۴۱l2.c) this.f۴۶۲۴l, r4, C۰۱۸۱d.Z(this.f۴۶۲۲j | 1));
                break;
            default:
                p۰۳۶k0.c.h((C۰۳۹۷p1) this.f۴۶۲۳k, this.f۴۶۲۱i, (p۰۴۱l2.a) this.f۴۶۲۴l, r4, C۰۱۸۱d.Z(this.f۴۶۲۲j | 1));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
