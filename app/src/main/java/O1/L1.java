package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.Set;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L1 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۴۹۸۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۸۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۸۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۸۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۴۹۹۰m;

    public /* synthetic */ L1(Object obj, InterfaceC۰۸۸۲y r3, InterfaceC۰۱۸۲d0 r4, String str, String str2, int i3) {
        this.f۴۹۸۵h = i3;
        this.f۴۹۹۰m = obj;
        this.f۴۹۸۶i = r3;
        this.f۴۹۸۷j = r4;
        this.f۴۹۸۸k = str;
        this.f۴۹۸۹l = str2;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۴۹۸۵h) {
            case 0:
                H1.z zVar = ((C۰۳۹۷p1) this.f۴۹۹۰m).f۵۸۰۲a;
                if (zVar != null) {
                    InterfaceC۰۱۸۲d0 r3 = this.f۴۹۸۷j;
                    Set set = (Set) r3.getValue();
                    String str = zVar.f۳۳۰۳a;
                    if (!set.contains(str)) {
                        r3.setValue(Z1.H.W((Set) r3.getValue(), str));
                        AbstractC۰۸۸۳z.r(this.f۴۹۸۶i, null, 0, new U1(zVar, r3, this.f۴۹۸۸k, this.f۴۹۸۹l, null), 3);
                    }
                }
                break;
            default:
                p۰۰۰a.a.M(this.f۴۹۸۶i, this.f۴۹۸۷j, this.f۴۹۸۸k, this.f۴۹۸۹l, (H1.z) this.f۴۹۹۰m);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
