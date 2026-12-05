package I1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: I1.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۲۱y extends p۰۴۵m2.h implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f۳۹۷۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f۳۹۷۲q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۲۱y(ArrayList arrayList, int i3) {
        super(2, p۰۴۵m2.i.class, "add", "proxyEntry$add(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", 0);
        this.f۳۹۷۱p = i3;
        switch (i3) {
            case 1:
                this.f۳۹۷۲q = arrayList;
                super(2, p۰۴۵m2.i.class, "add", "proxyEntry$add(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", 0);
                break;
            default:
                this.f۳۹۷۲q = arrayList;
                break;
        }
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        switch (this.f۳۹۷۱p) {
            case 0:
                p۰۴۵m2.j.f(str, "p0");
                p۰۴۵m2.j.f(str2, "p1");
                C1.l0((ArrayList) this.f۳۹۷۲q, str, str2);
                break;
            default:
                p۰۴۵m2.j.f(str, "p0");
                p۰۴۵m2.j.f(str2, "p1");
                C1.l0((ArrayList) this.f۳۹۷۲q, str, str2);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
