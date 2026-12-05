package N1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۲۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۶۲۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۴۶۲۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۴۶۲۹l;

    public /* synthetic */ c(Object obj, Object obj2, Y1.c cVar, int i3, int i4) {
        this.f۴۶۲۵h = i4;
        this.f۴۶۲۷j = obj;
        this.f۴۶۲۸k = obj2;
        this.f۴۶۲۹l = cVar;
        this.f۴۶۲۶i = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        Integer num = (Integer) obj2;
        switch (this.f۴۶۲۵h) {
            case 0:
                num.getClass();
                int iZ = C۰۱۸۱d.Z(this.f۴۶۲۶i | 1);
                d.b((ArrayList) ((List) this.f۴۶۲۷j), (String) this.f۴۶۲۸k, (p۰۴۱l2.c) this.f۴۶۲۹l, r4, iZ);
                break;
            case 1:
                num.intValue();
                p۰۵۳o2.a.g((p۰۴۱l2.a) this.f۴۶۲۷j, (p۰۴۱l2.a) this.f۴۶۲۸k, (p۰۴۱l2.a) this.f۴۶۲۹l, r4, C۰۱۸۱d.Z(this.f۴۶۲۶i | 1));
                break;
            default:
                num.getClass();
                int iZ2 = C۰۱۸۱d.Z(this.f۴۶۲۶i | 1);
                p۰۳۶k0.c.g((String) this.f۴۶۲۸k, (p۰۴۱l2.a) this.f۴۶۲۷j, (T.q) this.f۴۶۲۹l, r4, iZ2);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ c(String str, p۰۴۱l2.a aVar, T.q qVar, int i3) {
        this.f۴۶۲۵h = 2;
        this.f۴۶۲۸k = str;
        this.f۴۶۲۷j = aVar;
        this.f۴۶۲۹l = qVar;
        this.f۴۶۲۶i = i3;
    }
}
