package N1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۸۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۴۶۸۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۸۲j;

    public /* synthetic */ p(int i3, int i4, Object obj) {
        this.f۴۶۸۰h = i4;
        this.f۴۶۸۱i = obj;
        this.f۴۶۸۲j = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۴۶۸۰h;
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        ((Integer) obj2).intValue();
        switch (i3) {
            case 0:
                p۰۰۰a.a.d((String) this.f۴۶۸۱i, r3, C۰۱۸۱d.Z(this.f۴۶۸۲j | 1));
                break;
            case 1:
                p۰۰۰a.a.n((String) this.f۴۶۸۱i, r3, C۰۱۸۱d.Z(this.f۴۶۸۲j | 1));
                break;
            case 2:
                p۰۰۰a.a.i((String) this.f۴۶۸۱i, r3, C۰۱۸۱d.Z(this.f۴۶۸۲j | 1));
                break;
            default:
                p۰۰۰a.a.f((p۰۴۱l2.c) this.f۴۶۸۱i, r3, C۰۱۸۱d.Z(this.f۴۶۸۲j | 1));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
