package N1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import O1.AbstractC۰۳۸۷n;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۶۲h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۴۶۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۶۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۶۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۴۶۶۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Y1.c f۴۶۶۷m;

    public /* synthetic */ m(String str, int i3, p۰۶۰r2.d dVar, p۰۴۱l2.c cVar, int i4) {
        this.f۴۶۶۶l = str;
        this.f۴۶۶۴j = i3;
        this.f۴۶۶۳i = dVar;
        this.f۴۶۶۷m = cVar;
        this.f۴۶۶۵k = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۴۶۶۲h) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = C۰۱۸۱d.Z(this.f۴۶۶۵k | 1);
                p۰۴۱l2.c cVar = (p۰۴۱l2.c) this.f۴۶۶۷m;
                T.q qVar = (T.q) this.f۴۶۶۳i;
                p۰۰۰a.a.C((List) this.f۴۶۶۶l, this.f۴۶۶۴j, cVar, qVar, (C۰۲۰۷q) obj, iZ);
                break;
            case 1:
                ((Integer) obj2).intValue();
                p۰۰۰a.a.B((String) this.f۴۶۶۶l, (p۰۴۱l2.a) this.f۴۶۶۷m, (T.q) this.f۴۶۶۳i, (C۰۲۰۷q) obj, C۰۱۸۱d.Z(this.f۴۶۶۴j | 1), this.f۴۶۶۵k);
                break;
            default:
                ((Integer) obj2).intValue();
                AbstractC۰۳۸۷n.e((String) this.f۴۶۶۶l, this.f۴۶۶۴j, (p۰۶۰r2.d) this.f۴۶۶۳i, (p۰۴۱l2.c) this.f۴۶۶۷m, (C۰۲۰۷q) obj, C۰۱۸۱d.Z(this.f۴۶۶۵k | 1));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ m(String str, p۰۴۱l2.a aVar, T.q qVar, int i3, int i4) {
        this.f۴۶۶۶l = str;
        this.f۴۶۶۷m = aVar;
        this.f۴۶۶۳i = qVar;
        this.f۴۶۶۴j = i3;
        this.f۴۶۶۵k = i4;
    }

    public /* synthetic */ m(List list, int i3, p۰۴۱l2.c cVar, T.q qVar, int i4) {
        this.f۴۶۶۶l = list;
        this.f۴۶۶۴j = i3;
        this.f۴۶۶۷m = cVar;
        this.f۴۶۶۳i = qVar;
        this.f۴۶۶۵k = i4;
    }
}
