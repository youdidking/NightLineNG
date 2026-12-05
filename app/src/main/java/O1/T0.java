package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T0 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۱۸۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۱۹۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۱۹۱j;

    public /* synthetic */ T0(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, int i3) {
        this.f۵۱۸۹h = i3;
        this.f۵۱۹۰i = r3;
        this.f۵۱۹۱j = r4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        InterfaceC۰۱۸۲d0 r3 = this.f۵۱۹۱j;
        InterfaceC۰۱۸۲d0 r4 = this.f۵۱۹۰i;
        switch (this.f۵۱۸۹h) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                if (!AbstractC۰۳۵۷f1.b(r4)) {
                    r3.setValue(num);
                }
                break;
            case 1:
                String str = (String) obj;
                p۰۴۵m2.j.f(str, "it");
                if (!AbstractC۰۳۵۷f1.b(r4)) {
                    r3.setValue(str);
                }
                break;
            case 2:
                String str2 = (String) obj;
                p۰۴۵m2.j.f(str2, "it");
                List list = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r4.setValue(str2);
                r3.setValue(null);
                break;
            case 3:
                String str3 = (String) obj;
                p۰۴۵m2.j.f(str3, "it");
                List list2 = AbstractC۰۳۹۳o1.f۵۷۳۷a;
                r4.setValue(str3);
                r3.setValue(null);
                break;
            default:
                String str4 = (String) obj;
                p۰۴۵m2.j.f(str4, "it");
                r4.setValue(str4);
                r3.setValue(null);
                break;
        }
        return nVar;
    }
}
