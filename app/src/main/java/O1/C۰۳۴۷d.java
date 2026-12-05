package O1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: renamed from: O1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۴۷d implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۳۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۵۳۸۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۵۳۸۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۵۳۸۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۵۳۸۹l;

    public /* synthetic */ C۰۳۴۷d(int i3, int i4, int i5, int i6, p۰۴۱l2.a aVar) {
        this.f۵۳۸۵h = i6;
        this.f۵۳۸۶i = i3;
        this.f۵۳۸۷j = i4;
        this.f۵۳۸۸k = aVar;
        this.f۵۳۸۹l = i5;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۵۳۸۵h;
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        ((Integer) obj2).intValue();
        switch (i3) {
            case 0:
                AbstractC۰۳۸۷n.b(this.f۵۳۸۶i, this.f۵۳۸۷j, this.f۵۳۸۸k, r4, C۰۱۸۱d.Z(this.f۵۳۸۹l | 1));
                break;
            default:
                S2.d(this.f۵۳۸۶i, this.f۵۳۸۷j, this.f۵۳۸۸k, r4, C۰۱۸۱d.Z(this.f۵۳۸۹l | 1));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
