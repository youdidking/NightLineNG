package O1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: renamed from: O1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۳۹b implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۳۲۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۳۳۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۵۳۳۱j;

    public /* synthetic */ C۰۳۳۹b(p۰۴۱l2.a aVar, int i3, int i4) {
        this.f۵۳۲۹h = i4;
        this.f۵۳۳۰i = aVar;
        this.f۵۳۳۱j = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۵۳۲۹h;
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        ((Integer) obj2).intValue();
        switch (i3) {
            case 0:
                AbstractC۰۳۸۷n.a(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            case 1:
                AbstractC۰۳۸۷n.d(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            case 2:
                AbstractC۰۳۸۷n.c(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            case 3:
                p۰۵۳o2.a.a(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            case 4:
                p۰۳۶k0.c.e(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            case 5:
                p۰۰۰a.a.I(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۰۰a.a.q(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                AbstractC۰۳۹۳o1.a(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                S2.b(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            case 9:
                S2.a(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
            default:
                S2.c(this.f۵۳۳۰i, r3, C۰۱۸۱d.Z(this.f۵۳۳۱j | 1));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
